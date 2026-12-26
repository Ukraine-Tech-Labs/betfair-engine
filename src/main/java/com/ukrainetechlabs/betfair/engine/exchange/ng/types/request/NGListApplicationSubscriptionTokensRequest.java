// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSubscriptionStatus;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IVendorServicesAPI#listApplicationSubscriptionTokens(NGListApplicationSubscriptionTokensRequest)}.
 *
 * @since 6.0.16
 */
public class NGListApplicationSubscriptionTokensRequest {
    private NGSubscriptionStatus subscriptionStatus;

    /**
     * Creates a request for the tokens of any status.
     */
    public NGListApplicationSubscriptionTokensRequest() {
    }

    /**
     * {@return the status of the tokens to return, or {@code null} for any status}
     */
    public NGSubscriptionStatus getSubscriptionStatus() {
        return subscriptionStatus;
    }

    /**
     * Returns only the tokens with this status.
     *
     * @param subscriptionStatus the status, or {@code null} for any status
     */
    public void setSubscriptionStatus(NGSubscriptionStatus subscriptionStatus) {
        this.subscriptionStatus = subscriptionStatus;
    }
}
