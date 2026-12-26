// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The data of a runner that changes: prices, traded volume, status and the orders of the account.
 *
 * @since 6.0.2
 */
public class NGRunner {
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String removalDate;
    private transient LocalDateTime removalDateParsed;
    private NGRunnerStatus status;
    private long selectionId;
    private double handicap;
    private double adjustmentFactor;
    private double lastPriceTraded;
    private double totalMatched;
    private NGStartingPrices sp;
    private NGExchangePrices ex;
    private List<NGOrder> orders = new ArrayList<>();
    private List<NGMatch> matches = new ArrayList<>();
    // Null when Betfair omits it
    private Map<String, NGMatches> matchesByStrategy;

    private NGRunner() {
    }

    /**
     * {@return when the runner was removed, or {@code null}}
     */
    public LocalDateTime getRemovalDate() {
        if (removalDateParsed == null) {
            removalDateParsed = DatesTools.parseISOString(removalDate);
        }
        return removalDateParsed;
    }

    /**
     * {@return the status of the runner}
     */
    public NGRunnerStatus getStatus() {
        return status;
    }

    /**
     * {@return the selection id} The same runner has the same id in all markets.
     */
    public long getSelectionId() {
        return selectionId;
    }

    /**
     * {@return the handicap, 0 outside Asian handicap markets}
     */
    public double getHandicap() {
        return handicap;
    }

    /**
     * {@return the adjustment factor applied if the runner is removed}
     */
    public double getAdjustmentFactor() {
        return adjustmentFactor;
    }

    /**
     * {@return the price of the last bet matched on the runner}
     */
    public double getLastPriceTraded() {
        return lastPriceTraded;
    }

    /**
     * {@return the total amount matched on the runner}
     */
    public double getTotalMatched() {
        return totalMatched;
    }

    /**
     * {@return the Betfair Starting Price data, or {@code null} if not requested or not a BSP
     * market}
     */
    public NGStartingPrices getSp() {
        return sp;
    }

    /**
     * {@return the exchange prices, or {@code null} if not requested}
     */
    public NGExchangePrices getEx() {
        return ex;
    }

    /**
     * {@return the orders of the account on the runner}
     */
    public List<NGOrder> getOrders() {
        return orders == null ? Collections.emptyList() : Collections.unmodifiableList(orders);
    }

    /**
     * {@return the matches of the account on the runner}
     */
    public List<NGMatch> getMatches() {
        return matches == null ? Collections.emptyList() : Collections.unmodifiableList(matches);
    }

    /**
     * {@return the matches of the account on the runner by strategy reference} Empty unless the
     * market book request asks for orders and for matches by strategy.
     *
     * @since 6.0.3
     */
    public Map<String, NGMatches> getMatchesByStrategy() {
        return matchesByStrategy == null ? Collections.emptyMap() : Collections.unmodifiableMap(matchesByStrategy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NGRunner other = (NGRunner) o;
        return this.selectionId == other.selectionId
                && Double.compare(this.handicap, other.handicap) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(selectionId, handicap);
    }
}
