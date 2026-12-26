// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * A time range. Either end can be left open.
 *
 * @since 6.0.2
 */
public class NGTimeRange {
    // ISO instants as sent; an unset end stays null and is left out
    private String from;
    private String to;

    /**
     * Creates an open range.
     */
    public NGTimeRange() {
    }

    /**
     * Creates a range.
     *
     * @param from the start, or {@code null} for an open start
     * @param to the end, or {@code null} for an open end
     * @since 6.0.26
     */
    public NGTimeRange(LocalDateTime from, LocalDateTime to) {
        setFrom(from);
        setTo(to);
    }

    // A copy, so a response can hand out its range without exposing it
    NGTimeRange(NGTimeRange other) {
        this.from = other.from;
        this.to = other.to;
    }

    /**
     * {@return the start, or {@code null}}
     */
    public LocalDateTime getFrom() {
        return DatesTools.parseISOString(from);
    }

    /**
     * Sets the start.
     *
     * @param from the start, or {@code null}
     */
    public final void setFrom(LocalDateTime from) {
        this.from = from == null ? null : DatesTools.convertToISOString(from);
    }

    /**
     * {@return the end, or {@code null}}
     */
    public LocalDateTime getTo() {
        return DatesTools.parseISOString(to);
    }

    /**
     * Sets the end.
     *
     * @param to the end, or {@code null}
     */
    public final void setTo(LocalDateTime to) {
        this.to = to == null ? null : DatesTools.convertToISOString(to);
    }
}
