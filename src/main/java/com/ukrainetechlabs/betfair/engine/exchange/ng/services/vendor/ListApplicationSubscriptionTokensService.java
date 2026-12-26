// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGApplicationSubscription;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListApplicationSubscriptionTokensRequest;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListApplicationSubscriptionTokensService extends SuperService {
    public List<NGApplicationSubscription> listApplicationSubscriptionTokens(RequestContext ctx,
            NGListApplicationSubscriptionTokensRequest request)  throws IOException {
        POSTListApplicationSubscriptionTokens retrofit = getRetrofit(ctx)
                                                                    .create(POSTListApplicationSubscriptionTokens.class);

        Call<List<NGApplicationSubscription>> call = retrofit.listTokens(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGApplicationSubscription>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
