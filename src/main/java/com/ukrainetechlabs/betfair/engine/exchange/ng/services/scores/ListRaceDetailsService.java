// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.scores;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;
import java.util.List;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRaceDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGRaceDetails;

import retrofit2.Call;
import retrofit2.Response;

public class ListRaceDetailsService extends SuperService {

    // The answer comes in a JSON-RPC envelope: only its result goes out
    public List<NGRaceDetails> getRaceDetails(RequestContext ctx, NGListRaceDetailsRequest request) throws IOException {

        POSTListRaceDetails retrofit = getRetrofit(ctx)
                                                   .create(POSTListRaceDetails.class);

        Call<ListRaceDetailsEnvelope> call = retrofit.raceDetails(ctx.appKey(), ctx.sessionToken(), request);
        Response<ListRaceDetailsEnvelope> response = call.execute();

        ListRaceDetailsEnvelope envelope = getResponseBodyOrThrowException(response);
        return envelope != null ? envelope.getResult() : null;
    }
}