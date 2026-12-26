// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketCatalogueRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketCatalogue;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface POSTListMarketCatalogue {
    @POST("exchange/betting/rest/v1.0/listMarketCatalogue/")
    Call<List<NGMarketCatalogue>> listMarketCatalogue(@Header("X-Application")String appKey,
                                                        @Header("X-Authentication")String token,
                                                        @Body NGListMarketCatalogueRequest request);
}
