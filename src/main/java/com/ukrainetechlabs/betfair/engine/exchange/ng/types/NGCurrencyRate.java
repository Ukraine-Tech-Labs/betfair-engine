// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * The exchange rate of a currency.
 *
 * @since 6.0.15
 */
public class NGCurrencyRate {
    private String currencyCode;
    private double rate;

    private NGCurrencyRate() {
    }

    /**
     * {@return the three-letter ISO 4217 code of the currency}
     */
    public String getCurrencyCode() {
        return currencyCode;
    }

    /**
     * {@return the exchange rate from the currency of the request to this currency}
     */
    public double getRate() {
        return rate;
    }
}
