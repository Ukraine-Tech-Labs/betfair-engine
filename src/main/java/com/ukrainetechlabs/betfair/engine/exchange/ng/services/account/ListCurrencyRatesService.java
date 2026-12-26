// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.account;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCurrencyRate;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrencyRatesRequest;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListCurrencyRatesService extends SuperService {

    public List<NGCurrencyRate> listCurrencyRates(RequestContext ctx, NGListCurrencyRatesRequest request)  throws IOException {
        POSTListCurrencyRates retrofit = getRetrofit(ctx)
                                                    .create(POSTListCurrencyRates.class);

        Call<List<NGCurrencyRate>> call = retrofit.listCurrencyRates(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGCurrencyRate>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }
}
