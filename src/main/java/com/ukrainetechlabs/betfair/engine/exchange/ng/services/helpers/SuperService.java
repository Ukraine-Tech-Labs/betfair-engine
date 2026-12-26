// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.BetfairHTMLEncodedException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.Strictness;

import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAccountingException;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAPINGException;

import java.io.IOException;
import java.io.InputStream;

import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.SecureRandom;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * A SuperService is a superclass of all Betfair API NG services.
 * <p>
 * The purpose of a SuperService is to gather the common features of all
 * services in order to make calls to the API.
 * <p>
 * This is a superclass intended to be inherited by functional client classes that
 * communicate with the Betfair API using retrofit library.
 */
public abstract class SuperService {
    /**
     * A thread-safe cache of Retrofit instances, keyed by endpoint (baseUrl).
     * <p>
     * Betfair services use different base URLs depending on the exchange jurisdiction
     * (e.g., INTERNATIONAL, ROMANIAN, AUSTRALIAN, etc.) and API type (login, betting, keep-alive, etc.).
     * Since Retrofit instances are tightly bound to a single baseUrl, each unique endpoint
     * requires a separate Retrofit object.
     * <p>
     * This cache ensures that:
     * - Only one Retrofit instance is created per endpoint.
     * - The same OkHttpClient is reused where applicable.
     * - TLS sessions, connection pools, and converters are reused across calls.
     * - Performance is significantly improved by avoiding repeated object creation.
     * <p>
     * All entries in this cache are lazily initialized using computeIfAbsent(), which is safe
     * in multithreaded environments.
     * <p>
     * {@link #setOkHttpClient} replaces the whole map rather than clearing it: a Retrofit built
     * from the previous OkHttpClient while the setter runs lands in the old map and is dropped.
     */
    private static volatile Map<String, Retrofit> retrofitCache = new ConcurrentHashMap<>();
    private static final Logger log = LoggerFactory.getLogger(SuperService.class);

    // One instance of OkHttpClient must be shared among the all services
    // https://square.github.io/okhttp/3.x/okhttp/okhttp3/OkHttpClient.html
    // The client of the application (EngineConfig.okHttpClient), or one of the engine's own
    private static volatile OkHttpClient mOkHttpClient = defaultClient();

    private static final Gson GSON = new GsonBuilder()
            .registerTypeAdapterFactory(new NGEnumTypeAdapterFactory())
            .registerTypeAdapterFactory(new EventHierarchyAdapterFactory())
            .serializeSpecialFloatingPointValues()
            .setStrictness(Strictness.LENIENT)
            .create();

    /**
     * {@return the JSON reader of the engine, for an answer that does not come through Retrofit}
     */
    protected static Gson gson() {
        return GSON;
    }

    /**
     * Sets the HTTP client the calls that follow are built on, in the whole process. The public
     * entry is {@code BetfairAPINGClient.configure}.
     *
     * @param client the client of the application, or {@code null} for one of the engine's own
     */
    public static synchronized void setOkHttpClient(OkHttpClient client) {
        OkHttpClient previous = mOkHttpClient;

        // The new client first: a getRetrofit() that sees the new map also sees the new client
        mOkHttpClient = client != null ? client : defaultClient();
        retrofitCache = new ConcurrentHashMap<>();

        // The idle connections of the replaced client were opened with its settings. Calls in
        // flight finish on their connections.
        if (previous != mOkHttpClient) {
            previous.connectionPool().evictAll();
        }
    }

    // The timeouts of the engine default client
    private static final long CONNECT_TIMEOUT_SECONDS = 15;
    private static final long READ_TIMEOUT_SECONDS = 15;
    private static final long WRITE_TIMEOUT_SECONDS = 15;

    // The engine default client: OkHttp's defaults, gzip included, with the timeouts above. An
    // application that wants other settings gives its own client in EngineConfig.
    private static OkHttpClient defaultClient() {
        return new OkHttpClient.Builder()
                .connectTimeout(CONNECT_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .readTimeout(READ_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .writeTimeout(WRITE_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .build();
    }

    public Retrofit getRetrofit(RequestContext ctx) {
        return getRetrofit(ctx.endpoint());
    }

    public Retrofit getRetrofitWithTwoWayAuthentication(InputStream keyStoreFile, String keyStorePassword, RequestContext ctx) {
        return getRetrofitWithTwoWayAuthentication(keyStoreFile, keyStorePassword, ctx.endpoint());
    }

    public Retrofit getRetrofit(String endPoint) {
        return retrofitCache.computeIfAbsent(endPoint, key -> {
            OkHttpClient.Builder httpClient = mOkHttpClient.newBuilder();

            httpClient.addInterceptor(new OkHttpClientInterceptor());

            return new Retrofit.Builder()
                .baseUrl(endPoint)
                .addConverterFactory(StringConverterFactory.create())
                .addConverterFactory(GsonConverterFactory.create(GSON))
                .client(httpClient.build())
                .build();
        });
    }

    public Retrofit getRetrofitWithTwoWayAuthentication(InputStream keyStoreFile, String keyStorePassword, String endPoint) {
        OkHttpClient.Builder httpClient = mOkHttpClient.newBuilder();

        httpClient.addInterceptor(new OkHttpClientInterceptor());

        // Setup TLS connection using client private key
        initSSL(httpClient, keyStoreFile, keyStorePassword);

        return new Retrofit.Builder()
                .baseUrl(endPoint)
                .addConverterFactory(StringConverterFactory.create())
                .addConverterFactory(GsonConverterFactory.create(GSON))
                .client(httpClient.build())
                .build();
    }

    private static void initSSL(OkHttpClient.Builder httpClientBuilder, InputStream keyStoreFile, String keyStorePassword) {

        SSLContext sslContext = null;
        try {
            // Keystore with user private key
            sslContext = createTLSContext(keyStoreFile, keyStorePassword);
        } catch (Exception e) {
            log.error("Can't set TLS config - {}", e.getLocalizedMessage());
        }

        if (sslContext != null){
            httpClientBuilder.sslSocketFactory(sslContext.getSocketFactory(), systemDefaultTrustManager());
        }

    }

    private static SSLContext createTLSContext(InputStream keyStoreFile, String keyStorePassword) throws Exception {

        SSLContext sslContext = SSLContext.getInstance("TLS");
        KeyManager[] keyManagers;
        keyManagers = getPKCS12KeyManagers(keyStoreFile, keyStorePassword);
        sslContext.init(keyManagers, null, new SecureRandom());
        return sslContext;
    }

    private static KeyManager[] getPKCS12KeyManagers(InputStream keyStoreFile, String keyStorePassword) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("pkcs12");
        keyStore.load(keyStoreFile, keyStorePassword.toCharArray());
        KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        kmf.init(keyStore, keyStorePassword.toCharArray());
        return kmf.getKeyManagers();
    }

    private static X509TrustManager systemDefaultTrustManager() {

        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            }
            return (X509TrustManager) trustManagers[0];
        } catch (GeneralSecurityException e) {
            throw new AssertionError(); // The system has no TLS. Just give up.
        }
    }
    /**
     * Get response body or throw exception in case of unsuccessful request.
     *
     * @param <T> The type of the response body.
     * @param response The Retrofit response to process.
     * @return The response body if the request was successful.
     * @throws IOException If the request was unsuccessful or a network error occurred.
     */
    public <T> T getResponseBodyOrThrowException(Response<T> response) throws IOException {
        T body;

        // Processing successful response
        if (response.isSuccessful()) {
            body = response.body();
        } else {
            // Processing error response
            ResponseBody responseBody = response.errorBody();
            String errorMsg;
            MediaType mediaType;

            if (responseBody != null) {
                errorMsg = responseBody.string();
                mediaType = responseBody.contentType();
            } else {
                throw new IOException("Unknown network error occurred");
            }

            // Check whether we got APINGException
            LAPINGException apiNGException = APINGExceptionConverter.INSTANCE.convert(errorMsg);
            if (apiNGException != null) {
                throw apiNGException;
            }
            // Check whether we got LAccountingException
            LAccountingException accountingException = AccountExceptionConverter.INSTANCE.convert(errorMsg);
            if (accountingException != null) {
                throw accountingException;
            }
            // Check whether we got BetfairHTMLEncodedException
            if (mediaType != null && "html".equalsIgnoreCase(mediaType.subtype())
                    || errorMsg.toUpperCase().contains("DOCTYPE HTML")
                    || errorMsg.stripLeading().regionMatches(true, 0, "<html", 0, 5)) {
                throw new BetfairHTMLEncodedException(response.code(),
                        mediaType,
                        "JSON is expected but text/html is received",
                        errorMsg);
            }
            // errorBody() is already consumed by string() above, so report the body we read
            throw new IOException("Error code " + response.code() + " was returned: " + errorMsg);
        }
        return body;
    }
}
