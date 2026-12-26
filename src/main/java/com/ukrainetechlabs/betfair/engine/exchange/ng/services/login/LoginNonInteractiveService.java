// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.login;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import java.io.IOException;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginNonInteractiveResponse;

import retrofit2.Call;
import retrofit2.Response;

import java.io.InputStream;

public class LoginNonInteractiveService extends SuperService {
    
    public NGLoginNonInteractiveResponse makeLogin(RequestContext ctx, String login, String pass, InputStream keyStoreFile, String keyStorePassword)  throws IOException {

        POSTLoginNonInteractive retrofit = getRetrofitWithTwoWayAuthentication(keyStoreFile, keyStorePassword, ctx)
                                                                              .create(POSTLoginNonInteractive.class);

        Call<NGLoginNonInteractiveResponse> call = retrofit.login(ctx.appKey(), login, pass);
        Response<NGLoginNonInteractiveResponse> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
