// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;
import java.util.List;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketProfitAndLossRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketProfitAndLoss;

import retrofit2.Call;
import retrofit2.Response;

public class ListMarketProfitAndLossService extends SuperService {

    public List<NGMarketProfitAndLoss> listMarketProfitAndLoss(RequestContext ctx, NGListMarketProfitAndLossRequest request)  throws IOException {
        boolean acquiredGlobal = false;

        try {
            BetfairGlobalRequestsManager.acquire();
            acquiredGlobal = true;

            POSTListMarketProfitAndLoss retrofit = getRetrofit(ctx)
                                                              .create(POSTListMarketProfitAndLoss.class);

            Call<List<NGMarketProfitAndLoss>> call = retrofit.listMarketProfitAndLoss(ctx.appKey(), ctx.sessionToken(), request);
            Response<List<NGMarketProfitAndLoss>> response = call.execute();

            return getResponseBodyOrThrowException(response);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for concurrency permit in listMarketProfitAndLoss()", e);
        } finally {
            // Forced release in any case, endless blockage otherwise
            if (acquiredGlobal) {
                BetfairGlobalRequestsManager.release();
            }
        }
    }
}
