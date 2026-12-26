// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Converts between the ISO 8601 instants of Betfair, such as {@code 2014-09-15T15:53:30.000Z}, and
 * local date-times.
 * <p>
 * Local date-times are in the default time zone the JVM had when this class was loaded. A later
 * change of the default time zone is not seen.
 *
 * @since 6.0.2
 */
public final class DatesTools {
    /**
     * The machine's zone, read once. ZoneId.systemDefault() clones the default TimeZone on every
     * call, and parseISOString runs for every date of every response. A zone id, not an offset:
     * summer and winter time still come from its rules.
     */
    private static final ZoneId SYSTEM_ZONE = ZoneId.systemDefault();

    private DatesTools() {
    }

    /**
     * Converts a local date-time to an ISO 8601 instant, to the second.
     *
     * @param ldt the local date-time
     * @return the instant, for example {@code 2014-09-15T15:53:30Z}
     */
    public static String convertToISOString(LocalDateTime ldt) {
        return ldt.atZone(SYSTEM_ZONE).truncatedTo(ChronoUnit.SECONDS).format(DateTimeFormatter.ISO_INSTANT);
    }

    /**
     * Converts an ISO 8601 instant to a local date-time.
     *
     * @param iso the instant, for example {@code 2014-09-15T15:53:30.000Z}
     * @return the local date-time, or {@code null} if {@code iso} is {@code null} or empty
     * @throws java.time.format.DateTimeParseException if {@code iso} is not an instant
     */
    public static LocalDateTime parseISOString(String iso) {
        if (iso != null && !iso.isEmpty()) {
            // An instant, 2014-09-15T15:53:30.000Z: no ZonedDateTime to build and convert, the
            // instant read straight onto the machine's clock.
            return LocalDateTime.ofInstant(Instant.parse(iso), SYSTEM_ZONE);
        } else {
            return null;
        }
    }
}
