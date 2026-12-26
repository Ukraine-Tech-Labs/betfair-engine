// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import com.ukrainetechlabs.betfair.engine.exchange.ng.BetfairAPINGClient;
import com.ukrainetechlabs.betfair.engine.exchange.ng.EngineConfig;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.security.KeyStore;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class OkHttpClientTest {

    private final SuperService service = new SuperService() { };
    private final Interceptor appInterceptor = chain -> chain.proceed(chain.request());
    private final ConnectionPool appPool = new ConnectionPool();
    private final OkHttpClient appClient = new OkHttpClient.Builder()
            .connectionPool(appPool)
            .addInterceptor(appInterceptor)
            .readTimeout(30, TimeUnit.SECONDS)
            .build();

    @AfterEach
    void backToDefault() {
        BetfairAPINGClient.configure(new EngineConfig());
    }

    @Test
    void callsAreBuiltOnTheClientOfTheApplication() {
        BetfairAPINGClient.configure(new EngineConfig().okHttpClient(appClient));
        OkHttpClient call = callClient();

        assertSame(appPool, call.connectionPool());
        assertSame(appInterceptor, call.interceptors().get(0), "the interceptors of the application run first");
        assertEquals(30_000, call.readTimeoutMillis(), "the calls keep the timeouts of the application");
    }

    @Test
    void callsGetTheTlsOfTheClientOfTheApplication() throws Exception {
        Retrofit before = retrofit();
        SSLSocketFactory factory = SSLContext.getDefault().getSocketFactory();
        BetfairAPINGClient.configure(new EngineConfig().okHttpClient(new OkHttpClient.Builder()
                .sslSocketFactory(factory, trustManager())
                .build()));

        assertNotSame(before, retrofit(), "the calls that follow use the new client");
        assertSame(factory, callClient().sslSocketFactory());
    }

    @Test
    void nullGoesBackToAClientOfTheLibrary() {
        BetfairAPINGClient.configure(new EngineConfig().okHttpClient(appClient));
        BetfairAPINGClient.configure(new EngineConfig());
        OkHttpClient call = callClient();

        assertNotSame(appPool, call.connectionPool());
        assertFalse(call.interceptors().contains(appInterceptor));
        assertEquals(15_000, call.connectTimeoutMillis(), "the client of the library waits 15 seconds");
        assertEquals(15_000, call.readTimeoutMillis());
        assertEquals(15_000, call.writeTimeoutMillis());
    }

    @Test
    void replacingTheClientClosesTheIdleConnectionsOfThePreviousOne() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 0);
        server.createContext("/", exchange -> {
            exchange.sendResponseHeaders(200, -1);
            exchange.close();
        });
        server.start();
        try {
            BetfairAPINGClient.configure(new EngineConfig().okHttpClient(appClient));
            get(server);
            assertEquals(1, appPool.idleConnectionCount());

            BetfairAPINGClient.configure(new EngineConfig().okHttpClient(appClient));
            assertEquals(1, appPool.idleConnectionCount(), "the same client again keeps its connections");

            BetfairAPINGClient.configure(new EngineConfig());
            assertEquals(0, appPool.idleConnectionCount(), "a replaced client loses its idle connections");
        } finally {
            server.stop(0);
        }
    }

    private void get(HttpServer server) throws IOException {
        String url = "http://127.0.0.1:" + server.getAddress().getPort() + "/";
        try (Response response = appClient.newCall(new Request.Builder().url(url).build()).execute()) {
            response.body().string();
        }
    }

    private OkHttpClient callClient() {
        return (OkHttpClient) retrofit().callFactory();
    }

    private Retrofit retrofit() {
        return service.getRetrofit("https://api.betfair.com/exchange/betting/rest/v1.0/");
    }

    private static X509TrustManager trustManager() throws Exception {
        TrustManagerFactory factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        factory.init((KeyStore) null);
        return (X509TrustManager) factory.getTrustManagers()[0];
    }
}
