// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IVendorServicesAPI#getAffiliateRelation(NGGetAffiliateRelationRequest)}.
 *
 * @since 6.0.16
 */
public class NGGetAffiliateRelationRequest {
    private final List<String> vendorClientIds = new ArrayList<>();

    /**
     * Creates a request without customers.
     */
    public NGGetAffiliateRelationRequest() {
    }

    /**
     * {@return the vendor client ids of the customers to check}
     */
    public List<String> getVendorClientIds() {
        return Collections.unmodifiableList(vendorClientIds);
    }

    /**
     * Adds a customer to check. Betfair requires {@code vendorClientIds}.
     *
     * @param vendorClientId the vendor client id
     */
    public void addVendorClientId(String vendorClientId) {
        vendorClientIds.add(vendorClientId);
    }
}
