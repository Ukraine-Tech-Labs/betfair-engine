// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCountriesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCountryCodeResult;

import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class ListCountriesService extends SuperService {

    public List<NGCountryCodeResult> getCountries(RequestContext ctx, NGListCountriesRequest request)  throws IOException {

        POSTListCountries retrofit = getRetrofit(ctx)
                                                .create(POSTListCountries.class);

        Call<List<NGCountryCodeResult>> call = retrofit.listCountries(ctx.appKey(), ctx.sessionToken(), request);
        Response<List<NGCountryCodeResult>> response = call.execute();

        return getResponseBodyOrThrowException(response);
    }

}
