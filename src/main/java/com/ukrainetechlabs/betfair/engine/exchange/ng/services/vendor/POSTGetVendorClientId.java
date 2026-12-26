// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import retrofit2.Call;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTGetVendorClientId {
    @POST("exchange/account/rest/v1.0/getVendorClientId/")
    Call<String> getVendorClientId(@Header("X-Authentication")String userSessionToken);
}
