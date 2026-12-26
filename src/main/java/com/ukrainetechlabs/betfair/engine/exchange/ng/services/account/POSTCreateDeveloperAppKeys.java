// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGDeveloperApp;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCreateDeveloperAppKeysRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTCreateDeveloperAppKeys {
    @POST("exchange/account/rest/v1.0/createDeveloperAppKeys/")
    Call<NGDeveloperApp> createKeys(@Header("X-Authentication")String token,
                                    @Body NGCreateDeveloperAppKeysRequest request);
}
