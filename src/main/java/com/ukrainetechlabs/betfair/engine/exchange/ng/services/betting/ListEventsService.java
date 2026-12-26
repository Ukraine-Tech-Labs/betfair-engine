// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListEventsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventResult;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class ListEventsService extends SuperService {

    public List<NGEventResult> getEventList(RequestContext ctx, NGListEventsRequest request)  throws IOException {

        POSTListEvents retrofit = getRetrofit(ctx)
                                             .create(POSTListEvents.class);

        Call<List<NGEventResult>> call = retrofit.listEvents(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGEventResult>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
