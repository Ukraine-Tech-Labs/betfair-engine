// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountDetailsResponse;

import retrofit2.Call;
import retrofit2.Response;

public class GetAccountDetailsService extends SuperService {

    public NGAccountDetailsResponse getAccountDetails(RequestContext ctx, NGGetAccountDetailsRequest request)  throws IOException {

        POSTGetAccountDetails retrofit = getRetrofit(ctx)
                                                    .create(POSTGetAccountDetails.class);

        Call<NGAccountDetailsResponse> call = retrofit.getDetails(ctx.appKey(), ctx.sessionToken(), request);
        Response<NGAccountDetailsResponse> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
