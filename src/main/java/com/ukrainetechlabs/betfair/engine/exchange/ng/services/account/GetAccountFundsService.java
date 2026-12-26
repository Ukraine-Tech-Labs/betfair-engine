// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountFundsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountFundsResponse;

import retrofit2.Call;
import retrofit2.Response;

public class GetAccountFundsService extends SuperService {

    public NGAccountFundsResponse getAccountFunds(RequestContext ctx, NGGetAccountFundsRequest request)  throws IOException {


        POSTGetAccountFunds retrofit = getRetrofit(ctx)
                                                  .create(POSTGetAccountFunds.class);

        Call<NGAccountFundsResponse> call = retrofit.getFunds(ctx.appKey(), ctx.sessionToken(), request);
        Response<NGAccountFundsResponse> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
