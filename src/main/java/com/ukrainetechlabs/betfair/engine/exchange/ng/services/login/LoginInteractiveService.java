// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.login;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginInteractiveResponse;

import retrofit2.Call;
import retrofit2.Response;

public class LoginInteractiveService extends SuperService {

    public NGLoginInteractiveResponse makeLogin(RequestContext ctx, String login, String pass)  throws IOException {

        POSTLoginInteractive retrofit = getRetrofit(ctx)
                                                   .create(POSTLoginInteractive.class);

        Call<NGLoginInteractiveResponse> call = retrofit.login(ctx.appKey(), login, pass);
        Response<NGLoginInteractiveResponse> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
