// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGReplaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGReplaceExecutionReport;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTReplaceOrders {
    @POST("exchange/betting/rest/v1.0/replaceOrders/")
    Call<NGReplaceExecutionReport> replaceOrders(@Header("X-Application")String appKey,
                                                   @Header("X-Authentication")String token,
                                                   @Body NGReplaceOrdersRequest request);
}
