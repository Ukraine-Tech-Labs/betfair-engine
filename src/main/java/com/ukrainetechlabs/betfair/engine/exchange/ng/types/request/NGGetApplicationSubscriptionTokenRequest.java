// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IVendorServicesAPI#getApplicationSubscriptionToken(NGGetApplicationSubscriptionTokenRequest,
 * String)}.
 *
 * @since 6.0.2
 */
public class NGGetApplicationSubscriptionTokenRequest {
    // Null unless set: Betfair makes the subscription open ended only when the field is absent
    private Integer subscriptionLength;
    private String clientReference;

    /**
     * Creates an empty request.
     */
    public NGGetApplicationSubscriptionTokenRequest() {
    }

    /**
     * {@return the length of the subscription, in days, or 0 when not set: the subscription is open
     * ended}
     */
    public int getSubscriptionLength() {
        return subscriptionLength == null ? 0 : subscriptionLength;
    }

    /**
     * Sets the length of the subscription. Without it, the subscription is open ended. The expiry is
     * rounded up to midnight of the last day.
     *
     * @param subscriptionLength the length, in days
     */
    public void setSubscriptionLength(int subscriptionLength) {
        this.subscriptionLength = subscriptionLength;
    }

    /**
     * {@return the client reference, or {@code null}}
     */
    public String getClientReference() {
        return clientReference;
    }

    /**
     * Sets a client reference for the token.
     *
     * @param clientReference the reference
     */
    public void setClientReference(String clientReference) {
        this.clientReference = clientReference;
    }
}
