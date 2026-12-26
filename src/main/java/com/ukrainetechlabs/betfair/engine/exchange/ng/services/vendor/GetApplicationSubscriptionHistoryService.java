// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionHistoryRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSubscriptionHistory;

import java.io.IOException;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Response;

/**
 * Sent without the X-Application header: the application key of the vendor goes in the
 * {@code applicationKey} field of the request.
 */
public class GetApplicationSubscriptionHistoryService extends SuperService {
    public ArrayList<NGSubscriptionHistory> getSubscriptionHistory(RequestContext ctx, NGGetApplicationSubscriptionHistoryRequest request)  throws IOException {

        POSTGetAppSubscriptionHistory retrofit = getRetrofit(ctx)
                                                            .create(POSTGetAppSubscriptionHistory.class);

        Call<ArrayList<NGSubscriptionHistory>> call = retrofit.getHistory(ctx.sessionToken(), request);
        Response<ArrayList<NGSubscriptionHistory>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
