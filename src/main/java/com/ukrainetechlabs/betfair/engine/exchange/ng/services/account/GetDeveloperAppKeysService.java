// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGDeveloperApp;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class GetDeveloperAppKeysService extends SuperService {

    public List<NGDeveloperApp> getDeveloperAppKeys(RequestContext ctx)  throws IOException {
        POSTGetDeveloperAppKeys retrofit = getRetrofit(ctx)
                                                      .create(POSTGetDeveloperAppKeys.class);

        Call<List<NGDeveloperApp>> call = retrofit.getKeys(ctx.sessionToken());
        Response<List<NGDeveloperApp>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
