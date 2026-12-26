// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.Objects;

/**
 * Identifies a runner of a market.
 *
 * @since 6.0.2
 */
public class NGRunnerId {
    private String marketId;
    private Long selectionId;
    private Double handicap;

    /**
     * Creates a runner id. Betfair requires {@code marketId} and {@code selectionId}.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @param selectionId the selection id
     * @param handicap the handicap
     * @since 6.0.39
     */
    public NGRunnerId(String marketId, long selectionId, double handicap) {
        this.marketId = marketId;
        this.selectionId = selectionId;
        this.handicap = handicap;
    }

    /**
     * Creates a runner id with handicap 0. Betfair requires {@code marketId} and
     * {@code selectionId}.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @param selectionId the selection id
     * @since 6.0.39
     */
    public NGRunnerId(String marketId, long selectionId) {
        this(marketId, selectionId, 0.0);
    }

    /**
     * {@return the market id, for example {@code 1.234567890}}
     */
    public String getMarketId() {
        return marketId;
    }

    /**
     * {@return the selection id}
     */
    public Long getSelectionId() {
        return selectionId;
    }

    /**
     * {@return the handicap}
     */
    public Double getHandicap() {
        return handicap;
    }

    /**
     * {@return whether {@code o} is a runner id with the same market id, selection id and handicap}
     *
     * @param o the object to compare with
     * @since 6.0.34
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NGRunnerId)) return false;
        NGRunnerId that = (NGRunnerId) o;
        return Objects.equals(marketId, that.marketId)
                && Objects.equals(selectionId, that.selectionId)
                && Objects.equals(handicap, that.handicap);
    }

    /**
     * {@return a hash code of the market id, selection id and handicap}
     *
     * @since 6.0.34
     */
    @Override
    public int hashCode() {
        return Objects.hash(marketId, selectionId, handicap);
    }
}
