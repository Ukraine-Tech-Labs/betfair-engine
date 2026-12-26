// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.navigation;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyRoot;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Response;

public class GetBetfairEventsHierarchyService extends SuperService {
    public NGEventHierarchyRoot getEventsHierarchy(RequestContext ctx, String locale)  throws IOException {

        GETGetBetfairEventsHierarchy retrofit = getRetrofit(ctx)
                                                           .create(GETGetBetfairEventsHierarchy.class);

        Call<NGEventHierarchyRoot> call = retrofit.getEventsHierarchy(ctx.appKey(), ctx.sessionToken(), locale);
        Response<NGEventHierarchyRoot> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
