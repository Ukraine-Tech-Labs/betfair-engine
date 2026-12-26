// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelApplicationSubscriptionRequest;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTCancelAppSubscription {
    @POST("exchange/account/rest/v1.0/cancelApplicationSubscription/")
    Call<String> cancel(@Header("X-Application")String appKey,
                        @Header("X-Authentication")String userSessionToken,
                        @Body NGCancelApplicationSubscriptionRequest request);
}
