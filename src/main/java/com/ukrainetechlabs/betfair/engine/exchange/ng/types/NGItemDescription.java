// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * Descriptive texts of a settled order, for display. Betfair does not guarantee them.
 *
 * @since 6.0.25
 */
public class NGItemDescription {
    private String eventTypeDesc;
    private String eventDesc;
    private String marketDesc;
    private String runnerDesc;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String marketStartTime;
    private transient LocalDateTime marketStartTimeParsed;
    private int numberOfWinners;
    private String marketType;
    private double eachWayDivisor;

    NGItemDescription() {
    }

    /**
     * {@return the market type, for example {@code MATCH_ODDS}}
     */
    public String getMarketType() {
        return marketType;
    }

    /**
     * {@return the fraction of the win odds at which the place part of an each-way bet is settled}
     * Each-way markets only.
     */
    public double getEachWayDivisor() {
        return eachWayDivisor;
    }

    /**
     * {@return the event type name, in the requested language}
     */
    public String getEventTypeDesc() {
        return eventTypeDesc;
    }

    /**
     * {@return the event name, or its date and venue, in the requested language}
     */
    public String getEventDesc() {
        return eventDesc == null ? "" : eventDesc;
    }

    /**
     * {@return the market name, in the requested language}
     */
    public String getMarketDesc() {
        return marketDesc == null ? "" : marketDesc;
    }

    /**
     * {@return the start time of the market}
     */
    public LocalDateTime getMarketStartTime() {
        if (marketStartTimeParsed == null) {
            marketStartTimeParsed = DatesTools.parseISOString(marketStartTime);
        }
        return marketStartTimeParsed;
    }

    /**
     * {@return the runner name, maybe with the handicap, in the requested language}
     */
    public String getRunnerDesc() {
        return runnerDesc == null ? "" : runnerDesc;
    }

    /**
     * {@return the number of winners of the market}
     */
    public int getNumberOfWinners() {
        return numberOfWinners;
    }
}
