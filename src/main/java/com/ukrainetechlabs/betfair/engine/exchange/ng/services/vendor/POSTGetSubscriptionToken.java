// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionTokenRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTGetSubscriptionToken {
    @POST("exchange/account/rest/v1.0/getApplicationSubscriptionToken/")
    Call<String> getToken(@Header("X-Application")String appKey,
                          @Header("X-Authentication")String vendorToken,
                          @Body NGGetApplicationSubscriptionTokenRequest request);
}
