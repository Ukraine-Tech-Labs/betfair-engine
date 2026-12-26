// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListVenuesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGVenueResult;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListVenuesService extends SuperService {

    public List<NGVenueResult> listVenues(RequestContext ctx, NGListVenuesRequest request)  throws IOException {
        POSTListVenues retrofit = getRetrofit(ctx)
                                             .create(POSTListVenues.class);

        Call<List<NGVenueResult>> call = retrofit.listVenues(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGVenueResult>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
