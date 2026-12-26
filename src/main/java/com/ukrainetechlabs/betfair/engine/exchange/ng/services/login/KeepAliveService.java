// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.login;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGKeepAliveResponse;
import retrofit2.Call;
import retrofit2.Response;

public class KeepAliveService extends SuperService {

    public NGKeepAliveResponse keepAlive(RequestContext ctx)  throws IOException {

        POSTKeepAlive retrofit = getRetrofit(ctx)
                                            .create(POSTKeepAlive.class);

        Call<NGKeepAliveResponse> call = retrofit.keepAlive(ctx.appKey(), ctx.sessionToken());
        Response<NGKeepAliveResponse> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
