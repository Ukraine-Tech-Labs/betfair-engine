// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGApplicationSubscription;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListApplicationSubscriptionTokensRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTListApplicationSubscriptionTokens {
    @POST("exchange/account/rest/v1.0/listApplicationSubscriptionTokens/")
    Call<List<NGApplicationSubscription>> listTokens(@Header("X-Application")String appKey,
                                                     @Header("X-Authentication")String token,
                                                     @Body NGListApplicationSubscriptionTokensRequest request);
}
