// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListClearedOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGClearedOrderSummaryReport;

import retrofit2.Call;
import retrofit2.Response;

public class ListClearedOrdersService extends SuperService {
    // Counted in the shared pool of calls in flight, see BetfairGlobalRequestsManager
    public NGClearedOrderSummaryReport listClearedOrders(RequestContext ctx, NGListClearedOrdersRequest request)  throws IOException {
        boolean acquired = false;

        try {
            // Waits while the pool is full
            BetfairGlobalRequestsManager.acquire();
            acquired = true;

            POSTListClearedOrders retrofit = getRetrofit(ctx)
                                                                 .create(POSTListClearedOrders.class);

            Call<NGClearedOrderSummaryReport> call = retrofit.listClearedOrders(ctx.appKey(), ctx.sessionToken(), request);
            Response<NGClearedOrderSummaryReport> response = call.execute();

            return getResponseBodyOrThrowException(response);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for concurrency permit in listClearedOrders()", e);
        } finally {
            // Only a permit that was taken goes back: a failed acquire() took none
            if (acquired) {
                BetfairGlobalRequestsManager.release();
            }
        }
    }
}
