// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * The data of a market that rarely changes. Which parts are filled depends on the {@link
 * NGMarketProjection} of the request.
 *
 * @since 6.0.2
 */
public class NGMarketCatalogue {
    // As received, e.g. "1.234567890"
    private String marketId;
    private String marketName;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String marketStartTime;
    private transient LocalDateTime marketStartTimeParsed;
    private NGMarketDescription description;
    private double totalMatched;
    private NGEvent event;
    private NGEventType eventType;
    private NGCompetition competition;
    private List<NGRunnerCatalog> runners;

    private NGMarketCatalogue() {
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(marketId);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final NGMarketCatalogue other = (NGMarketCatalogue) obj;
        return Objects.equals(this.marketId, other.marketId);
    }

    /**
     * {@return the event type, or {@code null} if not requested}
     */
    public NGEventType getEventType() {
        return eventType;
    }

    /**
     * {@return the competition, or {@code null} if not requested or the market has none}
     */
    public NGCompetition getCompetition() {
        return competition;
    }

    /**
     * {@return the market id, for example {@code 1.234567890}}
     *
     * @since 6.0.39
     */
    public String getMarketId() {
        return marketId;
    }

    /**
     * {@return the market name}
     */
    public String getMarketName() {
        return marketName;
    }

    /**
     * {@return the start time of the market, or {@code null} if not requested}
     */
    public LocalDateTime getMarketStartTime() {
        if (marketStartTimeParsed == null) {
            marketStartTimeParsed = DatesTools.parseISOString(marketStartTime);
        }
        return marketStartTimeParsed;
    }

    /**
     * {@return the market description, or {@code null} if not requested}
     */
    public NGMarketDescription getDescription() {
        return description;
    }

    /**
     * {@return the total amount matched} Cached by Betfair: the market book has the live value.
     */
    public double getTotalMatched() {
        return totalMatched;
    }

    /**
     * {@return the event, or {@code null} if not requested}
     */
    public NGEvent getEvent() {
        return event;
    }

    /**
     * {@return the runners} Empty if not requested.
     */
    public List<NGRunnerCatalog> getRunners() {
        return runners == null ? Collections.emptyList() : Collections.unmodifiableList(runners);
    }
}
