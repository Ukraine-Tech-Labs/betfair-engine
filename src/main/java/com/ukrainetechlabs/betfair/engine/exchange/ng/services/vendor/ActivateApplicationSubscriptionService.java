// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGActivateApplicationSubscriptionRequest;

import retrofit2.Call;
import retrofit2.Response;

public class ActivateApplicationSubscriptionService extends SuperService {
    public String activate(RequestContext ctx, NGActivateApplicationSubscriptionRequest request)  throws IOException {
        POSTActivateAppSubscription retrofit = getRetrofit(ctx)
                                                          .create(POSTActivateAppSubscription.class);
        Call<String> call = retrofit.activate(ctx.sessionToken(), request);
        Response<String> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
