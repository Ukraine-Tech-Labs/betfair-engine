// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;


import java.time.LocalDateTime;
import java.util.Objects;

/**
 * An order of the account that is not settled yet, as returned by a current orders request.
 *
 * @since 6.0.25
 */
public class NGCurrentOrderSummary {
    private String betId;
    // As received, e.g. "1.234567890"
    private String marketId;
    private long selectionId;
    private double handicap;
    private NGPriceSize priceSize;
    private double bspLiability;
    private NGSide side;
    private NGOrderStatus status;
    private NGPersistenceType persistenceType;
    private NGOrderType orderType;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String placedDate;
    private String matchedDate;
    private transient LocalDateTime placedDateParsed;
    private transient LocalDateTime matchedDateParsed;
    private double averagePriceMatched;
    private double sizeMatched;
    private double sizeRemaining;
    private double sizeLapsed;
    private double sizeCancelled;
    private double sizeVoided;
    private String regulatorAuthCode;
    private String regulatorCode;
    private String customerOrderRef;
    private String customerStrategyRef;
    private String sourceIdKey;
    private String sourceIdDescription;
    private NGCurrentItemDescription currentItemDescription;

    /**
     * Creates an empty order.
     */
    private NGCurrentOrderSummary() {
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
     * {@return extra data on the order, or {@code null} if not requested}
     */
    public NGCurrentItemDescription getCurrentItemDescription() {
        return currentItemDescription;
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
     * {@return the requested price and size}
     */
    public NGPriceSize getPriceSize() {
        return priceSize;
    }

    /**
     * {@return the liability of a Betfair Starting Price bet} Not the size.
     */
    public double getBspLiability() {
        return bspLiability;
    }

    /**
     * {@return the side of the bet}
     */
    public NGSide getSide() {
        return side;
    }

    /**
     * {@return the execution state, or {@code null} if absent or unknown to this library}
     */
    public NGOrderStatus getStatus() {
        return status;
    }

    /**
     * {@return what happens to the unmatched part when the market turns in-play}
     */
    public NGPersistenceType getPersistenceType() {
        return persistenceType;
    }

    /**
     * {@return the order type}
     */
    public NGOrderType getOrderType() {
        return orderType;
    }

    /**
     * {@return when the bet was placed, to the second}
     */
    public LocalDateTime getPlacedDate() {
        if (placedDateParsed == null) {
            placedDateParsed = DatesTools.parseISOString(placedDate);
        }
        return placedDateParsed;
    }

    /**
     * {@return when the last fragment was matched, to the second, or {@code null}}
     */
    public LocalDateTime getMatchedDate() {
        if (matchedDateParsed == null) {
            matchedDateParsed = DatesTools.parseISOString(matchedDate);
        }
        return matchedDateParsed;
    }

    /**
     * {@return the average matched price} Voided fragments are left out, and the price is adjusted
     * for removed runners. Not meaningful on line markets.
     */
    public double getAveragePriceMatched() {
        return averagePriceMatched;
    }

    /**
     * {@return the matched amount}
     */
    public double getSizeMatched() {
        return sizeMatched;
    }

    /**
     * {@return the unmatched amount}
     */
    public double getSizeRemaining() {
        return sizeRemaining;
    }

    /**
     * {@return the lapsed amount}
     */
    public double getSizeLapsed() {
        return sizeLapsed;
    }

    /**
     * {@return the cancelled amount}
     */
    public double getSizeCancelled() {
        return sizeCancelled;
    }

    /**
     * {@return the voided amount}
     */
    public double getSizeVoided() {
        return sizeVoided;
    }

    /**
     * {@return the regulator authorisation code}
     */
    public String getRegulatorAuthCode() {
        return regulatorAuthCode;
    }

    /**
     * {@return the regulator code}
     */
    public String getRegulatorCode() {
        return regulatorCode;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NGCurrentOrderSummary)) return false;

        NGCurrentOrderSummary that = (NGCurrentOrderSummary) o;

        if (!Objects.equals(betId, that.betId)) return false;
        if (!Objects.equals(marketId, that.marketId)) return false;
        if (selectionId != that.selectionId) return false;
        if (!Objects.equals(priceSize, that.priceSize)) return false;
        if (Double.compare(handicap, that.handicap) != 0) return false;
        if (Double.compare(bspLiability, that.bspLiability) != 0) return false;
        if (side != that.side) return false;
        if (getStatus() != that.getStatus()) return false;
        if (persistenceType != that.persistenceType) return false;
        if (orderType != that.orderType) return false;
        if (!Objects.equals(getPlacedDate(), that.getPlacedDate())) return false;
        if (!Objects.equals(getMatchedDate(), that.getMatchedDate())) return false;
        if (Double.compare(averagePriceMatched, that.averagePriceMatched) != 0) return false;
        if (Double.compare(sizeMatched, that.sizeMatched) != 0) return false;
        if (Double.compare(sizeRemaining, that.sizeRemaining) != 0) return false;
        if (Double.compare(sizeLapsed, that.sizeLapsed) != 0) return false;
        if (Double.compare(sizeCancelled, that.sizeCancelled) != 0) return false;
        if (Double.compare(sizeVoided, that.sizeVoided) != 0) return false;
        if (!Objects.equals(regulatorAuthCode, that.regulatorAuthCode)) return false;
        if (!Objects.equals(regulatorCode, that.regulatorCode)) return false;
        if (!Objects.equals(customerOrderRef, that.customerOrderRef)) return false;
        return Objects.equals(customerStrategyRef, that.customerStrategyRef);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(betId);
        result = 31 * result + Objects.hashCode(marketId);
        result = 31 * result + Long.hashCode(selectionId);
        result = 31 * result + Double.hashCode(handicap);
        result = 31 * result + Objects.hashCode(priceSize);
        result = 31 * result + Double.hashCode(bspLiability);
        result = 31 * result + Objects.hashCode(side);
        result = 31 * result + Objects.hashCode(getStatus());
        result = 31 * result + Objects.hashCode(persistenceType);
        result = 31 * result + Objects.hashCode(orderType);
        result = 31 * result + Objects.hashCode(getPlacedDate());
        result = 31 * result + Objects.hashCode(getMatchedDate());
        result = 31 * result + Double.hashCode(averagePriceMatched);
        result = 31 * result + Double.hashCode(sizeMatched);
        result = 31 * result + Double.hashCode(sizeRemaining);
        result = 31 * result + Double.hashCode(sizeLapsed);
        result = 31 * result + Double.hashCode(sizeCancelled);
        result = 31 * result + Double.hashCode(sizeVoided);
        result = 31 * result + Objects.hashCode(regulatorAuthCode);
        result = 31 * result + Objects.hashCode(regulatorCode);
        result = 31 * result + Objects.hashCode(customerOrderRef);
        result = 31 * result + Objects.hashCode(customerStrategyRef);
        return result;
    }

}
