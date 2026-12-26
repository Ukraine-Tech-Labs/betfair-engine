// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.login;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLogoutResponse;

import retrofit2.Call;
import retrofit2.Response;

public class LogoutService extends SuperService {

    public NGLogoutResponse makeLogout(RequestContext ctx)  throws IOException {

        POSTLogout retrofit = getRetrofit(ctx)
                                         .create(POSTLogout.class);

        Call<NGLogoutResponse> call = retrofit.logout(ctx.appKey(), ctx.sessionToken());
        Response<NGLogoutResponse> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
