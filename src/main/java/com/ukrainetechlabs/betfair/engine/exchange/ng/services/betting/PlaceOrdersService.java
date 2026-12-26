// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGPlaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGPlaceExecutionReport;

import retrofit2.Call;
import retrofit2.Response;

public class PlaceOrdersService extends SuperService {

    public NGPlaceExecutionReport placeOrders(RequestContext ctx, NGPlaceOrdersRequest request)  throws IOException {
        POSTPlaceOrders retrofit = getRetrofit(ctx)
                                              .create(POSTPlaceOrders.class);

        Call<NGPlaceExecutionReport> call = retrofit.placeOrders(ctx.appKey(), ctx.sessionToken(), request);
        Response<NGPlaceExecutionReport> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
