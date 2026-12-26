// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGReplaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGReplaceExecutionReport;

import retrofit2.Call;
import retrofit2.Response;

public class ReplaceOrdersService extends SuperService {

    public NGReplaceExecutionReport replaceOrders(RequestContext ctx, NGReplaceOrdersRequest request)  throws IOException {

        POSTReplaceOrders retrofit = getRetrofit(ctx)
                                                .create(POSTReplaceOrders.class);

        Call<NGReplaceExecutionReport> call = retrofit.replaceOrders(ctx.appKey(), ctx.sessionToken(), request);
        Response<NGReplaceExecutionReport> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
