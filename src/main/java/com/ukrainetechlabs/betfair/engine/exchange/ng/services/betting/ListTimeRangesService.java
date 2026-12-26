// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListTimeRangesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeRangeResult;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListTimeRangesService extends SuperService {

    public List<NGTimeRangeResult> listTimeRanges(RequestContext ctx, NGListTimeRangesRequest request)  throws IOException {
        POSTListTimeRanges retrofit = getRetrofit(ctx)
                                                 .create(POSTListTimeRanges.class);

        Call<List<NGTimeRangeResult>> call = retrofit.listTimeRanges(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGTimeRangeResult>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
