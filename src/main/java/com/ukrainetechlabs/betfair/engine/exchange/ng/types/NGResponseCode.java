// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Outcome of a race details request for one race.
 *
 * @since 6.0.21
 */
public enum NGResponseCode {
    /**
     * Data returned successfully.
     */
    OK,
    /**
     * No updates since the update sequence passed.
     */
    NO_NEW_UPDATES,
    /**
     * The data is no longer available, or the event is not on the schedule.
     */
    NO_LIVE_DATA_AVAILABLE,
    /**
     * The data feed for the event type is currently unavailable.
     */
    SERVICE_UNAVAILABLE,
    /**
     * An unexpected error occurred while retrieving the data.
     */
    UNEXPECTED_ERROR,
    /**
     * The live data feed for the event is temporarily unavailable: the data may be stale.
     */
    LIVE_DATA_TEMPORARILY_UNAVAILABLE;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGResponseCode safeValueOf(String s) {
        return SafeEnum.valueOf(NGResponseCode.class, s);
    }
}
