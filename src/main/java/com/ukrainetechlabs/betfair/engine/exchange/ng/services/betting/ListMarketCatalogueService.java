// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketCatalogueRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketCatalogue;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListMarketCatalogueService extends SuperService {

    public List<NGMarketCatalogue> getMarketCatalogue(RequestContext ctx, NGListMarketCatalogueRequest request)  throws IOException {

        POSTListMarketCatalogue retrofit = getRetrofit(ctx)
                                                             .create(POSTListMarketCatalogue.class);

        Call<List<NGMarketCatalogue>> call = retrofit.listMarketCatalogue(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGMarketCatalogue>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
