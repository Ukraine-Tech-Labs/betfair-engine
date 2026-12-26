// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IVendorServicesAPI#cancelApplicationSubscription(NGCancelApplicationSubscriptionRequest)}.
 *
 * @since 6.0.14
 */
public class NGCancelApplicationSubscriptionRequest {
    private String subscriptionToken;

    /**
     * Creates an empty request.
     */
    public NGCancelApplicationSubscriptionRequest() {
    }

    /**
     * {@return the subscription token}
     */
    public String getSubscriptionToken() {
        return subscriptionToken;
    }

    /**
     * Sets the subscription token to cancel. Betfair requires it.
     *
     * @param subscriptionToken the token
     */
    public void setSubscriptionToken(String subscriptionToken) {
        this.subscriptionToken = subscriptionToken;
    }
}
