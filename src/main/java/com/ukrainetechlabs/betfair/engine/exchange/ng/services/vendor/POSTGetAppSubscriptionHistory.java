// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionHistoryRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSubscriptionHistory;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTGetAppSubscriptionHistory {
    @POST("exchange/account/rest/v1.0/getApplicationSubscriptionHistory/")
    Call<ArrayList<NGSubscriptionHistory>> getHistory(@Header("X-Authentication")String token,
                                                        @Body NGGetApplicationSubscriptionHistoryRequest request);
}
