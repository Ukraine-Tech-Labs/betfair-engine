// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import retrofit2.Call;
import retrofit2.Response;

public class GetVendorClientIdService extends SuperService {

    public String getVendorClientId(RequestContext ctx)  throws IOException {
        POSTGetVendorClientId retrofit = getRetrofit(ctx)
                                                     .create(POSTGetVendorClientId.class);

        Call<String> call = retrofit.getVendorClientId(ctx.sessionToken());
        Response<String> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
