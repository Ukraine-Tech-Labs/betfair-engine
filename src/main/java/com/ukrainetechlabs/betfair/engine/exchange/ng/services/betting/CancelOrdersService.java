// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGCancelExecutionReport;

import retrofit2.Call;
import retrofit2.Response;

public class CancelOrdersService extends SuperService {

    public NGCancelExecutionReport cancelOrders(RequestContext ctx, NGCancelOrdersRequest request)  throws IOException {

        POSTCancelOrders retrofit = getRetrofit(ctx)
                                                .create(POSTCancelOrders.class);

        Call<NGCancelExecutionReport> call = retrofit.cancelOrders(ctx.appKey(), ctx.sessionToken(), request);
        Response<NGCancelExecutionReport> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
