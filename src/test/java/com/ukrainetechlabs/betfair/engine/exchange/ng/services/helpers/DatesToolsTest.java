// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.DateTimeException;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class DatesToolsTest {

    @Test
    void parseNullOrEmptyReturnsNull() {
        assertNull(DatesTools.parseISOString(null));
        assertNull(DatesTools.parseISOString(""));
    }

    @Test
    void parseMillisZThenConvertDropsFraction() {
        LocalDateTime local = DatesTools.parseISOString("2014-09-15T15:53:30.000Z");
        assertEquals("2014-09-15T15:53:30Z", DatesTools.convertToISOString(local));
    }

    @Test
    void roundTripLocalTimeTruncatesNanos() {
        LocalDateTime withNanos = LocalDateTime.of(2014, 9, 15, 15, 53, 30, 123_000_000);
        LocalDateTime roundTrip = DatesTools.parseISOString(DatesTools.convertToISOString(withNanos));
        assertEquals(LocalDateTime.of(2014, 9, 15, 15, 53, 30), roundTrip);
    }

    @Test
    void parseGarbageThrows() {
        assertThrows(DateTimeException.class, () -> DatesTools.parseISOString("not-a-date"));
    }
}
