// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGWallet;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IAccountsAPI#getAccountFunds(NGGetAccountFundsRequest)}.
 *
 * @since 6.0.2
 */
public class NGGetAccountFundsRequest {
    private NGWallet wallet = NGWallet.UK;

    /**
     * Creates a request for the {@link NGWallet#UK UK} wallet.
     */
    public NGGetAccountFundsRequest() {
    }

    /**
     * {@return the wallet} {@link NGWallet#UK} unless set.
     */
    public NGWallet getWallet() {
        return wallet;
    }

    /**
     * Sets the wallet.
     *
     * @param wallet the wallet
     */
    public void setWallet(NGWallet wallet) {
        this.wallet = wallet;
    }
}
