// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A limit order: a normal exchange bet for immediate execution.
 *
 * @since 6.0.2
 */
public class NGLimitOrder {
    // Null for a bet target order: Betfair refuses a size together with a bet target
    private Double size;
    private double price;
    private NGPersistenceType persistenceType;
    private NGTimeInForce timeInForce;
    // Null unless set: Betfair reads 0 as a given minimum, and a fill-or-kill order fails on it
    private Double minFillSize;
    // Null unless set, so a normal order sends neither
    private NGBetTargetType betTargetType;
    private Double betTargetSize;

    private NGLimitOrder() {
    }

    // A copy, so a report can hand out its instruction without exposing it
    NGLimitOrder(NGLimitOrder other) {
        size = other.size;
        price = other.price;
        persistenceType = other.persistenceType;
        timeInForce = other.timeInForce;
        minFillSize = other.minFillSize;
        betTargetType = other.betTargetType;
        betTargetSize = other.betTargetSize;
    }

    /**
     * Creates a limit order. Betfair requires {@code size}, {@code price} and
     * {@code persistenceType}.
     *
     * @param size the size. On each-way markets the total stake is twice the size.
     * @param price the price. On line markets, the line.
     * @param persistenceType what happens to the unmatched part at turn-in-play
     */
    public NGLimitOrder(double size, double price, NGPersistenceType persistenceType) {
        this.size = size;
        this.price = price;
        this.persistenceType = persistenceType;
    }

    /**
     * Creates a limit order without a persistence type. Betfair requires {@code persistenceType}
     * too: set it with {@link #setPersistenceType}.
     *
     * @param size the size. On each-way markets the total stake is twice the size.
     * @param price the price. On line markets, the line.
     */
    public NGLimitOrder(double size, double price) {
        this.size = size;
        this.price = price;
    }

    /**
     * Creates a limit order that bets towards a target instead of a size. Betfair computes the
     * size, and matches at the price or better up to the target. What is not matched at once stays
     * unmatched. Not allowed on line markets. Betfair requires {@code persistenceType} too: set it
     * with {@link #setPersistenceType}.
     *
     * @param betTargetType what the target sets: the payout or the profit of the backer
     * @param betTargetSize the target, in the account currency
     * @param price the price
     * @since 6.0.3
     */
    public NGLimitOrder(NGBetTargetType betTargetType, double betTargetSize, double price) {
        this.betTargetType = betTargetType;
        this.betTargetSize = betTargetSize;
        this.price = price;
    }

    /**
     * {@return the size, or 0 for an order with a bet target}
     */
    public double getSize() {
        return size == null ? 0.0d : size;
    }

    /**
     * Sets the size. Betfair requires it, except on an order with a bet target.
     *
     * @param size the size
     */
    public void setSize(double size) {
        this.size = size;
    }

    /**
     * {@return the price}
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price. Betfair requires it.
     *
     * @param price the price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * {@return what happens to the unmatched part at turn-in-play}
     */
    public NGPersistenceType getPersistenceType() {
        return persistenceType;
    }

    /**
     * Sets what happens to the unmatched part at turn-in-play. Betfair requires it.
     *
     * @param persistenceType the persistence type
     */
    public void setPersistenceType(NGPersistenceType persistenceType) {
        this.persistenceType = persistenceType;
    }

    /**
     * {@return the time in force, or {@code null}}
     */
    public NGTimeInForce getTimeInForce() {
        return timeInForce;
    }

    /**
     * Sets the time in force. When set, Betfair ignores the persistence type.
     *
     * @param timeInForce the time in force
     */
    public void setTimeInForce(NGTimeInForce timeInForce) {
        this.timeInForce = timeInForce;
    }

    /**
     * {@return the smallest amount that must match at once, or 0 when not set}
     */
    public double getMinFillSize() {
        return minFillSize == null ? 0.0d : minFillSize;
    }

    /**
     * Sets the smallest amount that must match at once. Used only with a time in force. Without it,
     * a fill-or-kill order must match in full.
     *
     * @param minFillSize the amount, at most the size
     */
    public void setMinFillSize(double minFillSize) {
        this.minFillSize = minFillSize;
    }

    /**
     * {@return what the bet target sets, or {@code null} for an order with a size}
     *
     * @since 6.0.3
     */
    public NGBetTargetType getBetTargetType() {
        return betTargetType;
    }

    /**
     * Sets what the bet target sets.
     *
     * @param betTargetType the bet target type
     * @since 6.0.3
     */
    public void setBetTargetType(NGBetTargetType betTargetType) {
        this.betTargetType = betTargetType;
    }

    /**
     * {@return the bet target, or 0 for an order with a size}
     *
     * @since 6.0.3
     */
    public double getBetTargetSize() {
        return betTargetSize == null ? 0.0d : betTargetSize;
    }

    /**
     * Sets the bet target.
     *
     * @param betTargetSize the target, in the account currency
     * @since 6.0.3
     */
    public void setBetTargetSize(double betTargetSize) {
        this.betTargetSize = betTargetSize;
    }
}
