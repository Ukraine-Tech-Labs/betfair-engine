// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * An event, for example a football match or a race meeting.
 *
 * @since 6.0.2
 */
public class NGEvent {
    private String id;
    private String name;
    private String countryCode;
    private String timezone;
    private String venue;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String openDate;
    private transient LocalDateTime openDateParsed;

    /**
     * Creates an empty event.
     */
    private NGEvent() {
    }

    /**
     * {@return the event id}
     *
     * @since 6.0.39
     */
    public String getId() {
        return id;
    }

    /**
     * {@return the event name}
     */
    public String getName() {
        return name;
    }

    /**
     * {@return the ISO 3166-1 alpha-2 country code} {@code GB} when Betfair cannot tell.
     */
    public String getCountryCode() {
        return countryCode;
    }

    /**
     * {@return the time zone of the event}
     */
    public String getTimezone() {
        return timezone;
    }

    /**
     * {@return the venue, or {@code null}}
     */
    public String getVenue() {
        return venue;
    }

    /**
     * {@return the scheduled start of the event}
     */
    public LocalDateTime getOpenDate() {
        if (openDateParsed == null) {
            openDateParsed = DatesTools.parseISOString(openDate);
        }
        return openDateParsed;
    }

}
