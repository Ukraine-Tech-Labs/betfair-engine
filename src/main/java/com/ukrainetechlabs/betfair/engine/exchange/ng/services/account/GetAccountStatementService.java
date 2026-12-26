// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountStatementRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountStatementReport;

import retrofit2.Call;
import retrofit2.Response;

public class GetAccountStatementService extends SuperService {

    public NGAccountStatementReport getAccountStatement(RequestContext ctx, NGGetAccountStatementRequest request)  throws IOException {

        POSTGetAccountStatement retrofit = getRetrofit(ctx)
                                                      .create(POSTGetAccountStatement.class);

        Call<NGAccountStatementReport> call = retrofit.getAccountStatement(ctx.appKey(), ctx.sessionToken(), request);
        Response<NGAccountStatementReport> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}

