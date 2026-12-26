// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCompetitionsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCompetitionResult;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class ListCompetitionsService extends SuperService {

    public List<NGCompetitionResult> getCompetitions(RequestContext ctx, NGListCompetitionsRequest request)  throws IOException {

        POSTListCompetitions retrofit = getRetrofit(ctx)
                                                   .create(POSTListCompetitions.class);

        Call<List<NGCompetitionResult>> call = retrofit.listCompetitions(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGCompetitionResult>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }

}
