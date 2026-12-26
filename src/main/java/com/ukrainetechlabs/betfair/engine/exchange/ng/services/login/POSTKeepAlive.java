// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.login;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGKeepAliveResponse;
import retrofit2.Call;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTKeepAlive {
    @POST("api/keepAlive")
    Call<NGKeepAliveResponse> keepAlive(@Header("X-Application")String appKey, @Header("X-Authentication")String token);
}
