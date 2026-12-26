// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionTokenRequest;

import retrofit2.Call;
import retrofit2.Response;

public class GetApplicationSubscriptionTokenService extends SuperService {

    public String getToken(RequestContext ctx, String vendorSessionToken, NGGetApplicationSubscriptionTokenRequest request)  throws IOException {
        POSTGetSubscriptionToken retrofit = getRetrofit(ctx)
                                                       .create(POSTGetSubscriptionToken.class);

        Call<String> call = retrofit.getToken(ctx.appKey(), vendorSessionToken, request);
        Response<String> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
