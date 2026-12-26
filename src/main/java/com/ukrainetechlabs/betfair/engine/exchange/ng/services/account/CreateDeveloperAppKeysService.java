// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGDeveloperApp;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCreateDeveloperAppKeysRequest;

import retrofit2.Call;
import retrofit2.Response;

public class CreateDeveloperAppKeysService extends SuperService {

    public NGDeveloperApp createDeveloperAppKeys(RequestContext ctx, NGCreateDeveloperAppKeysRequest request)  throws IOException {
        POSTCreateDeveloperAppKeys retrofit = getRetrofit(ctx)
                                                         .create(POSTCreateDeveloperAppKeys.class);

        Call<NGDeveloperApp> call = retrofit.createKeys(ctx.sessionToken(), request);
        Response<NGDeveloperApp> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
