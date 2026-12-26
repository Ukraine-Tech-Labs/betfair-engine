// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

/**
 * Response of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IAccountsAPI#getAccountDetails(NGGetAccountDetailsRequest)}:
 * the details of the account.
 *
 * @since 6.0.25
 */
public class NGAccountDetailsResponse {
    private String currencyCode;
    private String firstName;
    private String lastName;
    private String localeCode;
    private String region;
    private String timezone;
    private double discountRate;
    private int pointsBalance;
    private String countryCode;

    private NGAccountDetailsResponse() {
    }

    /**
     * {@return the country of residence, an ISO 3166-1 alpha-2 code}
     */
    public String getCountryCode() {
        return countryCode;
    }

    /**
     * {@return the currency of the account}
     */
    public String getCurrencyCode() {
        return currencyCode;
    }

    /**
     * {@return the first name}
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * {@return the last name}
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * {@return the language of the account}
     */
    public String getLocaleCode() {
        return localeCode;
    }

    /**
     * {@return the region}
     */
    public String getRegion() {
        return region;
    }

    /**
     * {@return the time zone of the account}
     */
    public String getTimezone() {
        return timezone;
    }

    /**
     * {@return the commission discount rate} Betfair AUS/NZ customers should not rely on it: their
     * discount rates are applied at the account level.
     */
    public double getDiscountRate() {
        return discountRate;
    }

    /**
     * {@return the Betfair points balance}
     */
    public int getPointsBalance() {
        return pointsBalance;
    }

}
