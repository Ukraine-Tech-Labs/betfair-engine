// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IVendorServicesAPI#getApplicationSubscriptionHistory(NGGetApplicationSubscriptionHistoryRequest)}.
 *
 * @since 6.0.2
 */
public class NGGetApplicationSubscriptionHistoryRequest {
    private String vendorClientId;
    private String applicationKey;

    /**
     * Creates an empty request.
     */
    public NGGetApplicationSubscriptionHistoryRequest() {
    }

    /**
     * {@return the vendor client id}
     */
    public String getVendorClientId() {
        return vendorClientId;
    }

    /**
     * Sets the vendor client id of the account.
     *
     * @param vendorClientId the id
     */
    public void setVendorClientId(String vendorClientId) {
        this.vendorClientId = vendorClientId;
    }

    /**
     * {@return the application key}
     */
    public String getApplicationKey() {
        return applicationKey;
    }

    /**
     * Sets the application key of the vendor.
     *
     * @param applicationKey the key
     */
    public void setApplicationKey(String applicationKey) {
        this.applicationKey = applicationKey;
    }
}
