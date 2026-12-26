// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListEventTypesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventTypeResult;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class ListEventTypesService extends SuperService {

    public List<NGEventTypeResult> getEventTypesList(RequestContext ctx, NGListEventTypesRequest request)  throws IOException {

        POSTListEventTypes retrofit = getRetrofit(ctx)
                                                 .create(POSTListEventTypes.class);

        Call<List<NGEventTypeResult>> call = retrofit.listEventTypes(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGEventTypeResult>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }

}
