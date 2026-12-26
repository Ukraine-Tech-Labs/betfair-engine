// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * A horse or greyhound race node of the navigation tree. Its id, such as {@code 27247020.1115}, is
 * a Betfair race id.
 *
 * @since 6.0.2
 */
public class NGEventHierarchyRace extends NGEventHierarchyChild {
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String startTime;
    private transient LocalDateTime startTimeParsed;
    private String venue;
    private String countryCode;
    private String raceNumber;

    private NGEventHierarchyRace() {
    }

    /**
     * {@return the start time of the race}
     */
    public LocalDateTime getStartTime() {
        if (startTimeParsed == null) {
            startTimeParsed = DatesTools.parseISOString(startTime);
        }
        return startTimeParsed;
    }

    /**
     * {@return the venue}
     */
    public String getVenue() {
        return venue;
    }

    /**
     * {@return the country code}
     */
    public String getCountryCode() {
        return countryCode;
    }

    /**
     * {@return the number of the race at its meeting, for example {@code R1}, or {@code null}}
     * Betfair sends it for US races.
     *
     * @since 6.0.3
     */
    public String getRaceNumber() {
        return raceNumber;
    }
}
