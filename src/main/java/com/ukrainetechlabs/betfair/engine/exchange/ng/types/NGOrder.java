// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * An order of the account on a runner, as returned in a market book.
 *
 * @since 6.0.2
 */
public class NGOrder {
    private String betId;
    private NGOrderType orderType;
    private NGOrderStatus status;
    private NGPersistenceType persistenceType;
    private NGSide side;
    private double size;
    private double price;
    private double bspLiability;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String placedDate;
    private transient LocalDateTime placedDateParsed;
    private double avgPriceMatched;
    private double sizeMatched;
    private double sizeRemaining;
    private double sizeLapsed;
    private double sizeCancelled;
    private double sizeVoided;
    private String customerOrderRef;
    private String customerStrategyRef;

    private NGOrder() {
    }

    /**
     * {@return the average matched price} Voided fragments are left out. For market-on-close bets,
     * the starting price after reconciliation. Not meaningful on line markets.
     */
    public double getAvgPriceMatched() {
        return avgPriceMatched;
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
     * {@return when the bet was placed, to the second}
     */
    public LocalDateTime getPlacedDate() {
        if (placedDateParsed == null) {
            placedDateParsed = DatesTools.parseISOString(placedDate);
        }
        return placedDateParsed;
    }

    /**
     * {@return the size of the bet}
     */
    public double getSize() {
        return size;
    }

    /**
     * {@return the price of the bet} On line markets, the line.
     */
    public double getPrice() {
        return price;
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
     * {@return what happens to the unmatched part when the market turns in-play}
     */
    public NGPersistenceType getPersistenceType() {
        return persistenceType;
    }


    /**
     * {@return the execution state, or {@code null} if Betfair did not send it or sent an unknown
     * one}
     */
    public NGOrderStatus getStatus() {
        return status;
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
     * {@return the order type}
     */
    public NGOrderType getOrderType() {
        return orderType;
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
        if (o == null || getClass() != o.getClass()) return false;
        NGOrder ngOrder = (NGOrder) o;
        return Objects.equals(betId, ngOrder.betId)
                && Double.compare(size, ngOrder.size) == 0
                && Double.compare(price, ngOrder.price) == 0
                && Double.compare(bspLiability, ngOrder.bspLiability) == 0
                && Double.compare(avgPriceMatched, ngOrder.avgPriceMatched) == 0
                && Double.compare(sizeMatched, ngOrder.sizeMatched) == 0
                && Double.compare(sizeRemaining, ngOrder.sizeRemaining) == 0
                && Double.compare(sizeLapsed, ngOrder.sizeLapsed) == 0
                && Double.compare(sizeCancelled, ngOrder.sizeCancelled) == 0
                && Double.compare(sizeVoided, ngOrder.sizeVoided) == 0
                && orderType == ngOrder.orderType
                && status == ngOrder.status
                && persistenceType == ngOrder.persistenceType
                && side == ngOrder.side
                && Objects.equals(getPlacedDate(), ngOrder.getPlacedDate())
                && Objects.equals(customerOrderRef, ngOrder.customerOrderRef)
                && Objects.equals(customerStrategyRef, ngOrder.customerStrategyRef);
    }

    @Override
    public int hashCode() {
        return Objects.hash(betId, orderType, status, persistenceType, side, size, price,
                bspLiability, getPlacedDate(), avgPriceMatched, sizeMatched, sizeRemaining,
                sizeLapsed, sizeCancelled, sizeVoided, customerOrderRef, customerStrategyRef);
    }
}
