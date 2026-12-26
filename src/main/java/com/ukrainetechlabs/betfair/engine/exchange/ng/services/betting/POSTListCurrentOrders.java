// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrentOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGCurrentOrderSummaryReport;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTListCurrentOrders {
    @POST("exchange/betting/rest/v1.0/listCurrentOrders/")
    Call<NGCurrentOrderSummaryReport> listCurrentOrders(@Header("X-Application")String appKey,
                                                    @Header("X-Authentication")String token,
                                                    @Body NGListCurrentOrdersRequest request);
}
