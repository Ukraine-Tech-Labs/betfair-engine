// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * An event node of the navigation tree.
 *
 * @since 6.0.2
 */
public class NGEventHierarchyEvent extends NGEventHierarchyChild {

    private String countryCode;

    private NGEventHierarchyEvent() {
    }

    /**
     * {@return the country code of the event}
     *
     * @since 6.0.13
     */
    public String getCountryCode() {
        return countryCode;
    }
}
