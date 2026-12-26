// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketTypesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketTypeResult;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListMarketTypesService extends SuperService {

    public List<NGMarketTypeResult> getMarketTypesList(RequestContext ctx, NGListMarketTypesRequest request)  throws IOException {

        POSTListMarketTypes retrofit = getRetrofit(ctx)
                                                  .create(POSTListMarketTypes.class);

        Call<List<NGMarketTypeResult>> call = retrofit.listMarketTypes(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGMarketTypeResult>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}