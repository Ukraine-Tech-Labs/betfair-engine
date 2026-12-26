// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IVendorServicesAPI#activateApplicationSubscription(NGActivateApplicationSubscriptionRequest)}.
 *
 * @since 6.0.2
 */
public class NGActivateApplicationSubscriptionRequest {
    private String subscriptionToken;

    /**
     * Creates an empty request.
     */
    public NGActivateApplicationSubscriptionRequest() {
    }

    /**
     * {@return the subscription token}
     */
    public String getSubscriptionToken() {
        return subscriptionToken;
    }

    /**
     * Sets the subscription token to activate. Betfair requires it.
     *
     * @param subscriptionToken the token
     */
    public void setSubscriptionToken(String subscriptionToken) {
        this.subscriptionToken = subscriptionToken;
    }
}
