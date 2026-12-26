// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IAccountsAPI#listCurrencyRates(NGListCurrencyRatesRequest)}.
 *
 * @since 6.0.15
 */
public class NGListCurrencyRatesRequest {
    private String fromCurrency;

    /**
     * Creates an empty request.
     */
    public NGListCurrencyRatesRequest() {
    }

    /**
     * {@return the currency the rates are computed from, or {@code null}}
     */
    public String getFromCurrency() {
        return fromCurrency;
    }

    /**
     * Sets the currency the rates are computed from. {@code GBP} is the only one Betfair supports
     * now.
     *
     * @param fromCurrency the three-letter currency code
     */
    public void setFromCurrency(String fromCurrency) {
        this.fromCurrency = fromCurrency;
    }
}
