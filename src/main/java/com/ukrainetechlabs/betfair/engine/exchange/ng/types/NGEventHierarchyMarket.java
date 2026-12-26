// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * A market node of the navigation tree.
 *
 * @since 6.0.2
 */
public class NGEventHierarchyMarket extends NGEventHierarchyChild {
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String marketStartTime;
    private transient LocalDateTime marketStartTimeParsed;
    private String marketType;
    // As received; empty means any number of winners
    private String numberOfWinners;
    private String exchangeId;

    private NGEventHierarchyMarket() {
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
     * {@return the market type, for example {@code WIN}}
     */
    public String getMarketType() {
        return marketType;
    }

    /**
     * {@return the number of winners, or 0 for any number}
     */
    public int getNumberOfWinners() {
        return numberOfWinners == null || numberOfWinners.isEmpty() ? 0 : Integer.parseInt(numberOfWinners);
    }

    /**
     * {@return the exchange id of the market, the prefix of its id, or {@code null} if Betfair did
     * not send it}
     *
     * @since 6.0.39
     */
    public String getExchangeId() {
        return exchangeId;
    }

}
