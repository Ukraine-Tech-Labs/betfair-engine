// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * Progress of a horse or greyhound race. Betfair provides it for UK, Irish and South African races,
 * for information only.
 *
 * @since 6.0.25
 */
public class NGRaceDetails {
    // Numbers as received; anything unparsable reads as 0
    private String meetingId;
    private String raceId;
    private NGRaceStatus raceStatus;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String lastUpdated;
    private transient LocalDateTime lastUpdatedParsed;
    private String sequence;
    private NGResponseCode responseCode;

    private NGRaceDetails() {
    }

    /**
     * {@return the id of this update of the data, or 0 if it is not a number}
     */
    public long getSequence() {
        return parseOrZero(sequence);
    }

    /**
     * {@return the meeting id, the event id of the race meeting}
     *
     * @since 6.0.39
     */
    public String getMeetingId() {
        return meetingId;
    }

    private static long parseOrZero(String number) {
        try {
            return Long.parseLong(number);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    /**
     * {@return the race id, for example {@code 27247020.1115}}
     */
    public String getRaceId() {
        return raceId;
    }

    /**
     * {@return the status of the race}
     */
    public NGRaceStatus getRaceStatus() {
        return raceStatus;
    }

    /**
     * {@return when the data was last updated}
     */
    public LocalDateTime getLastUpdated() {
        if (lastUpdatedParsed == null) {
            lastUpdatedParsed = DatesTools.parseISOString(lastUpdated);
        }
        return lastUpdatedParsed;
    }

    /**
     * {@return the outcome of the request for this race}
     */
    public NGResponseCode getResponseCode() {
        return responseCode;
    }
}
