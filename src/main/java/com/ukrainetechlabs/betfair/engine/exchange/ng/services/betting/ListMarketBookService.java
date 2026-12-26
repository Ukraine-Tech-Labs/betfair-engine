// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketBook;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class ListMarketBookService extends SuperService {
    // TOO_MANY_REQUESTS: listMarketBook with Order/Match projection counts in the shared pool of
    // calls in flight (BetfairGlobalRequestsManager), with listCurrentOrders,
    // listMarketProfitAndLoss and listClearedOrders.
    //
    // https://support.developer.betfair.com/hc/en-us/articles/360000406111-Why-am-I-receiving-the-TOO-MANY-REQUESTS-error
    // https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687450/Betting+Exceptions
    static boolean usesSharedTooManyRequestsPool(NGListMarketBookRequest request) {
        return request != null
                && (request.getOrderProjection() != null || request.getMatchProjection() != null);
    }

    public List<NGMarketBook> listMarketBook(RequestContext ctx, NGListMarketBookRequest request)  throws IOException {
        boolean acquiredGlobal = false;

        try {
            if (usesSharedTooManyRequestsPool(request)) {
                BetfairGlobalRequestsManager.acquire();
                acquiredGlobal = true;
            }

            POSTListMarketBook retrofit = getRetrofit(ctx)
                                                     .create(POSTListMarketBook.class);

            Call<List<NGMarketBook>> call = retrofit.listMarketBook(ctx.appKey(), ctx.sessionToken(), request);
            Response<List<NGMarketBook>> response = call.execute();
            return getResponseBodyOrThrowException(response);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for concurrency permit in listMarketBook()", e);
        } finally {
            if (acquiredGlobal) {
                BetfairGlobalRequestsManager.release();
            }
        }
    }
}
