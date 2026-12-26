// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketFilter;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listCompetitions(NGListCompetitionsRequest)}:
 * the competitions that have markets selected by a filter.
 *
 * @since 6.0.2
 */
public class NGListCompetitionsRequest {
    // Betfair requires a filter, so an empty one stands in until one is set
    private NGMarketFilter filter = new NGMarketFilter();
    private String locale;

    /**
     * Creates a request with a filter that selects all markets.
     */
    public NGListCompetitionsRequest() {
    }

    /**
     * {@return the market filter} Never {@code null}.
     *
     * @since 6.0.26
     */
    public NGMarketFilter getFilter() {
        return filter;
    }

    /**
     * Sets the market filter. Betfair requires it.
     *
     * @param marketFilter the filter, or {@code null} for one that selects all markets
     * @since 6.0.26
     */
    public void setFilter(NGMarketFilter marketFilter) {
        this.filter = marketFilter != null ? marketFilter : new NGMarketFilter();
    }

    /**
     * {@return the language of the names, or {@code null} for the language of the account}
     */
    public String getLocale() {
        return locale;
    }

    /**
     * Sets the language of the names in the response.
     *
     * @param locale the language code, for example {@code en}. {@code null} or an empty string
     *               stands for the language of the account.
     */
    public void setLocale(String locale) {
        this.locale = locale != null && locale.isEmpty() ? null : locale;
    }
}
