// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * A settled order of the account, or settled orders grouped as the {@link NGGroupBy} of the request
 * asks. Each value is only set for the groupings that can have it.
 *
 * @since 6.0.25
 */
public class NGClearedOrderSummary {
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String placedDate;
    private String settledDate;
    private String lastMatchedDate;
    private transient LocalDateTime placedDateParsed;
    private transient LocalDateTime settledDateParsed;
    private transient LocalDateTime lastMatchedDateParsed;
    private NGOrderType orderType;
    private NGSide side;
    private String eventTypeId;
    private String eventId;
    // As received, e.g. "1.234567890"
    private String marketId;
    private long selectionId;
    private double handicap;
    private String betId;
    private NGPersistenceType persistenceType;
    // Betfair omits it unless asked for; an empty description stands in
    private NGItemDescription itemDescription = new NGItemDescription();
    private double priceRequested;
    private int betCount;
    private double commission;
    private double priceMatched;
    private boolean priceReduced;
    private double sizeSettled;
    private double profit;
    private double sizeCancelled;
    private String betOutcome;
    private String customerOrderRef;
    private String customerStrategyRef;
    private String sourceIdKey;
    private String sourceIdDescription;

    private NGClearedOrderSummary() {
    }

    /**
     * {@return the order reference given by the customer, or {@code null}}
     */
    public String getCustomerOrderRef() {
        return customerOrderRef;
    }

    /**
     * {@return the strategy reference given by the customer, or {@code null}}
     */
    public String getCustomerStrategyRef() {
        return customerStrategyRef;
    }

    /**
     * {@return the application key the order was placed with}
     */
    public String getSourceIdKey() {
        return sourceIdKey;
    }

    /**
     * {@return the description of the source of the order, for example {@code Desktop}, {@code
     * Mobile} or {@code API}}
     */
    public String getSourceIdDescription() {
        return sourceIdDescription;
    }

    /**
     * {@return the outcome of the bet: {@code WIN}, {@code LOSE} or {@code PLACE}} {@code PLACE} is
     * for each-way bets whose place part won and win part lost.
     */
    public String getBetOutcome() {
        return betOutcome;
    }

    /**
     * {@return when the last fragment was matched}
     */
    public LocalDateTime getLastMatchedDate() {
        if (lastMatchedDateParsed == null) {
            lastMatchedDateParsed = DatesTools.parseISOString(lastMatchedDate);
        }
        return lastMatchedDateParsed;
    }

    /**
     * {@return when the bet was placed}
     */
    public LocalDateTime getPlacedDate() {
        if (placedDateParsed == null) {
            placedDateParsed = DatesTools.parseISOString(placedDate);
        }
        return placedDateParsed;
    }

    /**
     * {@return when the bet was settled}
     */
    public LocalDateTime getSettledDate() {
        if (settledDateParsed == null) {
            settledDateParsed = DatesTools.parseISOString(settledDate);
        }
        return settledDateParsed;
    }

    /**
     * {@return the order type} A market-on-close order with the persistence type {@link
     * NGPersistenceType#MARKET_ON_CLOSE} was a limit order moved into the starting price auction.
     */
    public NGOrderType getOrderType() {
        return orderType;
    }

    /**
     * {@return the side of the bet}
     */
    public NGSide getSide() {
        return side;
    }

    /**
     * {@return the event type id}
     *
     * @since 6.0.39
     */
    public String getEventTypeId() {
        return eventTypeId;
    }

    /**
     * {@return the event id}
     *
     * @since 6.0.39
     */
    public String getEventId() {
        return eventId;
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
     * {@return the selection id}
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
     * {@return the bet id}
     *
     * @since 6.0.39
     */
    public String getBetId() {
        return betId;
    }

    /**
     * {@return the persistence type at placement, or {@code null} for starting price bets}
     */
    public NGPersistenceType getPersistenceType() {
        return persistenceType;
    }

    /**
     * {@return descriptive texts for display} Empty if not requested.
     */
    public NGItemDescription getItemDescription() {
        return itemDescription;
    }

    /**
     * {@return the average requested price} On line markets, the line.
     */
    public double getPriceRequested() {
        return priceRequested;
    }

    /**
     * {@return the number of bets in this group} 1 when grouped by bet.
     */
    public int getBetCount() {
        return betCount;
    }

    /**
     * {@return the commission paid, in the account currency}
     */
    public double getCommission() {
        return commission;
    }

    /**
     * {@return the average matched price} On line markets, the line.
     */
    public double getPriceMatched() {
        return priceMatched;
    }

    /**
     * {@return whether a reduction factor for a removed horse changed the matched price}
     */
    public boolean isPriceReduced() {
        return priceReduced;
    }

    /**
     * {@return the amount settled as matched or voided, in the account currency}
     */
    public double getSizeSettled() {
        return sizeSettled;
    }

    /**
     * {@return the profit, negative for a loss, in the account currency}
     */
    public double getProfit() {
        return profit;
    }

    /**
     * {@return the amount that was available to match before it was cancelled or lapsed, in the
     * account currency}
     */
    public double getSizeCancelled() {
        return sizeCancelled;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NGClearedOrderSummary)) {
            return false;
        }
        NGClearedOrderSummary that = (NGClearedOrderSummary) o;
        return Objects.equals(betId, that.betId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(betId);
    }
}
