// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateApplicationSubscriptionRequest;

import retrofit2.Call;
import retrofit2.Response;

public class UpdateApplicationSubscriptionService extends SuperService {
    public String update(RequestContext ctx, NGUpdateApplicationSubscriptionRequest request)  throws IOException {
        POSTUpdateAppSubscription retrofit = getRetrofit(ctx)
                                                        .create(POSTUpdateAppSubscription.class);
        Call<String> call = retrofit.update(ctx.appKey(), ctx.sessionToken(), request);
        Response<String> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
