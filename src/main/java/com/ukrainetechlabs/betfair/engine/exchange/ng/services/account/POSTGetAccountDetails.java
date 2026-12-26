// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountDetailsResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTGetAccountDetails {
    @POST("exchange/account/rest/v1.0/getAccountDetails/")
    Call<NGAccountDetailsResponse> getDetails(@Header("X-Application")String appKey,
                                                   @Header("X-Authentication")String token,
                                                   @Body NGGetAccountDetailsRequest request);
}
