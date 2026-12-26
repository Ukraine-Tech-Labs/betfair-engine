// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

/**
 * Response of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IAccountsAPI#getAccountFunds(NGGetAccountFundsRequest)}:
 * the funds of the account.
 *
 * @since 6.0.25
 */
public class NGAccountFundsResponse {
    private double availableToBetBalance;
    private double exposure;
    private double retainedCommission;
    private double exposureLimit;
    private double discountRate;
    private int pointsBalance;

    private NGAccountFundsResponse() {
    }

    /**
     * {@return the amount available to bet}
     */
    public double getAvailableToBetBalance() {
        return availableToBetBalance;
    }

    /**
     * {@return the current exposure}
     */
    public double getExposure() {
        return exposure;
    }

    /**
     * {@return the retained commission}
     */
    public double getRetainedCommission() {
        return retainedCommission;
    }

    /**
     * {@return the exposure limit}
     */
    public double getExposureLimit() {
        return exposureLimit;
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
