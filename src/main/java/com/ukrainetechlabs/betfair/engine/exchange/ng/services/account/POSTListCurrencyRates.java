// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCurrencyRate;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrencyRatesRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTListCurrencyRates {
    @POST("exchange/account/rest/v1.0/listCurrencyRates/")
    Call<List<NGCurrencyRate>> listCurrencyRates(@Header("X-Application")String appKey,
                                                 @Header("X-Authentication")String token,
                                                 @Body NGListCurrencyRatesRequest request);
}
