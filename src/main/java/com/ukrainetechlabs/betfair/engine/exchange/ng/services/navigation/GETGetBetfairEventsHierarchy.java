// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.navigation;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyRoot;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;

public interface GETGetBetfairEventsHierarchy {
    @GET("exchange/betting/rest/v1/{locale}/navigation/menu.json")
    Call<NGEventHierarchyRoot> getEventsHierarchy(@Header("X-Application")String appKey,
                                                     @Header("X-Authentication")String token,
                                                     @Path("locale") String l);
}
