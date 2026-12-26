// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGAccountSubscription;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListAccountSubscriptionTokensService extends SuperService {
    public List<NGAccountSubscription> listAccountSubscriptionTokens(RequestContext ctx)  throws IOException {

        POSTListAccountSubscriptionTokens retrofit = getRetrofit(ctx)
                                                                .create(POSTListAccountSubscriptionTokens.class);

        Call<List<NGAccountSubscription>> call = retrofit.listTokens(ctx.appKey(), ctx.sessionToken());
        Response<List<NGAccountSubscription>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
