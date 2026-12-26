// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class OkHttpClientInterceptor implements Interceptor {
    private final String mHeader_Connection;
    private final String mHeader_Accept;

    public OkHttpClientInterceptor() {
        mHeader_Connection = "keep-alive";
        mHeader_Accept = "application/json";
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request original = chain.request();
        Request.Builder builder = original.newBuilder();

        Request request = builder
                .header("Connection", mHeader_Connection)
                .header("Accept", mHeader_Accept)
                .method(original.method(), original.body())
                .build();

        Response response = chain.proceed(request);

        return response;
    }
}
