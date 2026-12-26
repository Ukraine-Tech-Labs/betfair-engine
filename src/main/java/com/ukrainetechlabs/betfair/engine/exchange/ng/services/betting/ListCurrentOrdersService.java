// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrentOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGCurrentOrderSummaryReport;

import retrofit2.Call;
import retrofit2.Response;

public class ListCurrentOrdersService extends SuperService {

    public NGCurrentOrderSummaryReport getCurrentOrders(RequestContext ctx, NGListCurrentOrdersRequest request)  throws IOException {
        boolean acquiredGlobal = false;

        try {
            BetfairGlobalRequestsManager.acquire();
            acquiredGlobal = true;

            POSTListCurrentOrders retrofit = getRetrofit(ctx)
                    .create(POSTListCurrentOrders.class);

            Call<NGCurrentOrderSummaryReport> call = retrofit.listCurrentOrders(ctx.appKey(), ctx.sessionToken(), request);
            Response<NGCurrentOrderSummaryReport> response = call.execute();

            return getResponseBodyOrThrowException(response);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for concurrency permit in getCurrentOrders()", e);
        } finally {
            // Forced release in any case, endless blockage otherwise
            if (acquiredGlobal) {
                BetfairGlobalRequestsManager.release();
            }
        }
    }
}
