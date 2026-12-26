// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelApplicationSubscriptionRequest;

import retrofit2.Call;
import retrofit2.Response;

public class CancelApplicationSubscriptionService extends SuperService {
    public String cancel(RequestContext ctx, NGCancelApplicationSubscriptionRequest request)  throws IOException {
        POSTCancelAppSubscription retrofit = getRetrofit(ctx)
                                                        .create(POSTCancelAppSubscription.class);
        Call<String> call = retrofit.cancel(ctx.appKey(), ctx.sessionToken(), request);
        Response<String> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
