// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketFilter;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeGranularity;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listTimeRanges(NGListTimeRangesRequest)}:
 * the time ranges that have markets selected by a filter.
 *
 * @since 6.0.15
 */
public class NGListTimeRangesRequest {
    // Betfair requires a filter, so an empty one stands in until one is set
    private NGMarketFilter filter = new NGMarketFilter();
    private NGTimeGranularity granularity;

    /**
     * Creates a request with a filter that selects all markets.
     */
    public NGListTimeRangesRequest() {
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
     * {@return the length of the time ranges, or {@code null}}
     */
    public NGTimeGranularity getGranularity() {
        return granularity;
    }

    /**
     * Sets the length of the time ranges. Betfair requires it.
     *
     * @param granularity the length
     */
    public void setGranularity(NGTimeGranularity granularity) {
        this.granularity = granularity;
    }
}
