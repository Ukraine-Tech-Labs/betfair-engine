// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * A match of an order of the account, or matches rolled up by price, depending on the {@link
 * NGMatchProjection} of the request.
 *
 * @since 6.0.2
 */
public class NGMatch {
    private String betId;
    private String matchId;
    private NGSide side;
    private double price;
    private double size;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String matchDate;
    private transient LocalDateTime matchDateParsed;

    private NGMatch() {
    }

    /**
     * {@return the bet id, or {@code null} if the matches are rolled up}
     *
     * @since 6.0.39
     */
    public String getBetId() {
        return betId;
    }

    /**
     * {@return the match id, or {@code null} if the matches are rolled up}
     *
     * @since 6.0.39
     */
    public String getMatchId() {
        return matchId;
    }

    /**
     * {@return the side of the bet}
     */
    public NGSide getSide() {
        return side;
    }

    /**
     * {@return the matched price, or the average matched price if rolled up} Not meaningful on line
     * markets.
     */
    public double getPrice() {
        return price;
    }

    /**
     * {@return the matched amount}
     */
    public double getSize() {
        return size;
    }

    /**
     * {@return when the match happened, or {@code null} if the matches are rolled up}
     */
    public LocalDateTime getMatchDate() {
        if (matchDateParsed == null) {
            matchDateParsed = DatesTools.parseISOString(matchDate);
        }
        return matchDateParsed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NGMatch ngMatch = (NGMatch) o;
        return Objects.equals(betId, ngMatch.betId)
                && Objects.equals(matchId, ngMatch.matchId)
                && Double.compare(price, ngMatch.price) == 0
                && Double.compare(size, ngMatch.size) == 0
                && side == ngMatch.side
                && Objects.equals(getMatchDate(), ngMatch.getMatchDate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(betId, matchId, side, price, size, getMatchDate());
    }
}
