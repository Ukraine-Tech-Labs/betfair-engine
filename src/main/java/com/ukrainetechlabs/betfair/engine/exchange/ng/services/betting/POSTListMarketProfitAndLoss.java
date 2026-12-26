// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import java.util.List;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketProfitAndLossRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketProfitAndLoss;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTListMarketProfitAndLoss {
    @POST("exchange/betting/rest/v1.0/listMarketProfitAndLoss/")
    Call<List<NGMarketProfitAndLoss>> listMarketProfitAndLoss(@Header("X-Application")String appKey,
                                                                @Header("X-Authentication")String token,
                                                                @Body NGListMarketProfitAndLossRequest request);
}

