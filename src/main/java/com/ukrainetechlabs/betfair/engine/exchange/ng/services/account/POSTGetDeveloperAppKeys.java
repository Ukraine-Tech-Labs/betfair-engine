// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGDeveloperApp;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface POSTGetDeveloperAppKeys {
    @Headers("Content-Type: application/json")
    @POST("exchange/account/rest/v1.0/getDeveloperAppKeys/")
    Call<List<NGDeveloperApp>> getKeys(@Header("X-Authentication")String token);
}
