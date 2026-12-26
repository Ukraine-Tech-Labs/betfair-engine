// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Whether a customer is affiliated to the vendor.
 *
 * @since 6.0.16
 */
public enum NGAffiliateRelationStatus {
    /**
     * The vendor client id is not valid.
     */
    INVALID_USER,
    /**
     * The vendor client id is valid and affiliated.
     */
    AFFILIATED,
    /**
     * The vendor client id is valid but not affiliated.
     */
    NOT_AFFILIATED;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGAffiliateRelationStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGAffiliateRelationStatus.class, s);
    }
}
