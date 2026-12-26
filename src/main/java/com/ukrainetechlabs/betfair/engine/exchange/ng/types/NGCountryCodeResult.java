// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A country with its number of markets.
 *
 * @since 6.0.25
 */
public class NGCountryCodeResult {
    private int marketCount;
    private String countryCode;

    private NGCountryCodeResult() {
    }

    /**
     * {@return the number of markets selected by the filter}
     */
    public int getMarketCount() {
        return marketCount;
    }

    /**
     * {@return the ISO 3166-1 alpha-2 country code}
     */
    public String getCountryCode() {
        return countryCode;
    }
}
