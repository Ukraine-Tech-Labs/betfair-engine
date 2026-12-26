// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRunnerBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketBook;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListRunnerBookService extends SuperService {

    public List<NGMarketBook> listRunnerBook(RequestContext ctx, NGListRunnerBookRequest request)  throws IOException {
        POSTListRunnerBook retrofit = getRetrofit(ctx)
                                                 .create(POSTListRunnerBook.class);

        Call<List<NGMarketBook>> call = retrofit.listRunnerBook(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGMarketBook>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
