// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGAffiliateRelation;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAffiliateRelationRequest;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class GetAffiliateRelationService extends SuperService {
    public List<NGAffiliateRelation> getAffiliateRelation(RequestContext ctx, NGGetAffiliateRelationRequest request)  throws IOException {
        POSTGetAffiliateRelation retrofit = getRetrofit(ctx)
                                                       .create(POSTGetAffiliateRelation.class);

        Call<List<NGAffiliateRelation>> call = retrofit.getRelation(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGAffiliateRelation>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
