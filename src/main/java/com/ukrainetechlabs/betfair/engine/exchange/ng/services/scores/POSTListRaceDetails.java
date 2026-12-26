// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.scores;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRaceDetailsRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTListRaceDetails {
    @POST("exchange/scores/json-rpc/v1")
    Call<ListRaceDetailsEnvelope> raceDetails(@Header("X-Application")String appKey,
                                                       @Header("X-Authentication")String token,
                                                       @Body NGListRaceDetailsRequest request);
}
