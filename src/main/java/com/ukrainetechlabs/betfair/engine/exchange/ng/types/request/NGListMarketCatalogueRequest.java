// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketFilter;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketSort;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listMarketCatalogue(NGListMarketCatalogueRequest)}.
 *
 * @since 6.0.2
 */
public class NGListMarketCatalogueRequest {
    // Null until it has an item, so an empty projection is left out of the request
    private Set<NGMarketProjection> marketProjection;
    private NGMarketSort sort;
    // Betfair requires a filter, so an empty one stands in until one is set
    private NGMarketFilter filter = new NGMarketFilter();
    // Null unless set: Betfair takes only more than 0, so a 0 the caller never chose is not sent
    private Integer maxResults;
    private String locale;

    /**
     * Creates a request for all markets, without projections.
     */
    public NGListMarketCatalogueRequest() {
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
     * {@return the data to return beyond the market id and name}
     */
    public Set<NGMarketProjection> getMarketProjection() {
        return marketProjection != null ? Collections.unmodifiableSet(marketProjection) : Collections.emptySet();
    }

    /**
     * Asks for more data.
     *
     * @param marketProjection the data
     */
    public void addMarketProjection(NGMarketProjection marketProjection) {
        if (this.marketProjection == null) {
            this.marketProjection = new LinkedHashSet<>();
        }
        this.marketProjection.add(marketProjection);
    }

    /**
     * {@return the order of the markets, or {@code null} for the Betfair default}
     *
     * @since 6.0.26
     */
    public NGMarketSort getSort() {
        return sort;
    }

    /**
     * Sets the order of the markets.
     *
     * @param marketSort the order
     * @since 6.0.26
     */
    public void setSort(NGMarketSort marketSort) {
        this.sort = marketSort;
    }

    /**
     * {@return the number of markets to return, or 0 when not set}
     *
     * @since 6.0.26
     */
    public int getMaxResults() {
        return maxResults == null ? 0 : maxResults;
    }

    /**
     * Sets the number of markets to return. Betfair requires it: more than 0, at most 1000, and fewer
     * when more data is asked for. Not sent unless set.
     *
     * @param maxItemsToFetch the number of markets
     * @since 6.0.26
     */
    public void setMaxResults(int maxItemsToFetch) {
        this.maxResults = maxItemsToFetch;
    }
}
