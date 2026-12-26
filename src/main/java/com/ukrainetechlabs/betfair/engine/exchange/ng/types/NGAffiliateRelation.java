// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * The affiliate relation of one customer.
 *
 * @since 6.0.16
 */
public class NGAffiliateRelation {
    private String vendorClientId;
    private NGAffiliateRelationStatus status;

    private NGAffiliateRelation() {
    }

    /**
     * {@return the vendor client id of the customer}
     */
    public String getVendorClientId() {
        return vendorClientId;
    }

    /**
     * {@return the affiliate relation status}
     */
    public NGAffiliateRelationStatus getStatus() {
        return status;
    }
}
