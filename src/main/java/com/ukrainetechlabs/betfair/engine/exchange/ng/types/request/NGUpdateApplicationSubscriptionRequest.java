// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IVendorServicesAPI#updateApplicationSubscription(NGUpdateApplicationSubscriptionRequest)}.
 *
 * @since 6.0.16
 */
public class NGUpdateApplicationSubscriptionRequest {
    private String vendorClientId;
    // Null unless set: any length sent replaces the subscription of the customer, so no 0 by default
    private Integer subscriptionLength;

    /**
     * Creates an empty request.
     */
    public NGUpdateApplicationSubscriptionRequest() {
    }

    /**
     * {@return the vendor client id of the customer, or {@code null}}
     */
    public String getVendorClientId() {
        return vendorClientId;
    }

    /**
     * Sets the customer whose subscription to update. Betfair requires it.
     *
     * @param vendorClientId the vendor client id
     */
    public void setVendorClientId(String vendorClientId) {
        this.vendorClientId = vendorClientId;
    }

    /**
     * {@return the length of the subscription, in days, or 0 when not set}
     */
    public int getSubscriptionLength() {
        return subscriptionLength == null ? 0 : subscriptionLength;
    }

    /**
     * Sets how many days the subscription lasts. The expiry is rounded up to midnight of its day.
     * The new length replaces the existing subscription of the customer. Not sent unless set.
     * Betfair requires it.
     *
     * @param subscriptionLength the length, in days
     */
    public void setSubscriptionLength(int subscriptionLength) {
        this.subscriptionLength = subscriptionLength;
    }
}
