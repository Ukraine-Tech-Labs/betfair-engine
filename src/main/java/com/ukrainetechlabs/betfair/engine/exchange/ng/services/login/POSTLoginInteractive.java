// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.login;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginInteractiveResponse;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTLoginInteractive {
    @FormUrlEncoded
    @POST("api/login")
    Call<NGLoginInteractiveResponse> login(@Header("X-Application")String appKey,
                                             @Field("username") String username,
                                             @Field("password") String password);
}
