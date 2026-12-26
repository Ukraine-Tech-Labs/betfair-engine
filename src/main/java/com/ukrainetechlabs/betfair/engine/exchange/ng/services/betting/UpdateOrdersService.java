// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGUpdateExecutionReport;

import retrofit2.Call;
import retrofit2.Response;

public class UpdateOrdersService extends SuperService {

    public NGUpdateExecutionReport updateOrders(RequestContext ctx, NGUpdateOrdersRequest request)  throws IOException {

        POSTUpdateOrders retrofit = getRetrofit(ctx)
                                               .create(POSTUpdateOrders.class);

        Call<NGUpdateExecutionReport> call = retrofit.updateOrders(ctx.appKey(), ctx.sessionToken(), request);
        Response<NGUpdateExecutionReport> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
