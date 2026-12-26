// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * An instruction to place a bet. Set the order that matches the order type: {@link
 * #setLimitOrder(NGLimitOrder) limit}, {@link #setLimitOnCloseOrder(NGLimitOnCloseOrder)
 * limit-on-close} or {@link #setMarketOnCloseOrder(NGMarketOnCloseOrder) market-on-close}.
 *
 * @since 6.0.2
 */
public class NGPlaceInstruction extends NGPlacableInstruction {
    private NGOrderType orderType;
    private long selectionId;
    private double handicap;
    private NGSide side;
    private NGLimitOrder limitOrder;
    private NGLimitOnCloseOrder limitOnCloseOrder;
    private NGMarketOnCloseOrder marketOnCloseOrder;
    private String customerOrderRef;

    /**
     * Creates an empty instruction.
     */
    public NGPlaceInstruction() {
    }

    /**
     * Creates a copy. The orders are shared, not copied.
     *
     * @param i the instruction to copy
     */
    public NGPlaceInstruction(NGPlaceInstruction i) {
        orderType = i.orderType;
        selectionId = i.selectionId;
        handicap = i.handicap;
        side = i.side;
        limitOrder = i.limitOrder;
        limitOnCloseOrder = i.limitOnCloseOrder;
        marketOnCloseOrder = i.marketOnCloseOrder;
        customerOrderRef = i.customerOrderRef;
    }
    
    /**
     * Creates an instruction without an order. Betfair requires {@code orderType},
     * {@code selectionId} and {@code side}.
     *
     * @param orderType the order type
     * @param selectionId the selection id
     * @param handicap the handicap, 0 outside Asian handicap markets
     * @param side the side
     */
    public NGPlaceInstruction(NGOrderType orderType, long selectionId, double handicap, NGSide side) {
        this.orderType = orderType;
        this.selectionId = selectionId;
        this.handicap = handicap;
        this.side = side;
    }

    /**
     * {@return the order reference given by the customer, or {@code null}}
     */
    public String getCustomerOrderRef() {
        return customerOrderRef;
    }

    /**
     * Sets an order reference, to find the bet later. Betfair limits its length.
     *
     * @param customerOrderRef the reference
     */
    public void setCustomerOrderRef(String customerOrderRef) {
        this.customerOrderRef = customerOrderRef;
    }

    /**
     * {@return the order type}
     */
    public NGOrderType getOrderType() {
        return orderType;
    }

    /**
     * Sets the order type. Betfair requires it.
     *
     * @param orderType the order type
     */
    public void setOrderType(NGOrderType orderType) {
        this.orderType = orderType;
    }

    /**
     * {@return the selection id}
     */
    public long getSelectionId() {
        return selectionId;
    }

    /**
     * Sets the selection id. Betfair requires it.
     *
     * @param selectionId the selection id
     */
    public void setSelectionId(long selectionId) {
        this.selectionId = selectionId;
    }

    /**
     * {@return the handicap}
     */
    public double getHandicap() {
        return handicap;
    }

    /**
     * Sets the handicap. Needed on Asian handicap markets.
     *
     * @param handicap the handicap
     */
    public void setHandicap(double handicap) {
        this.handicap = handicap;
    }

    /**
     * {@return the side}
     */
    public NGSide getSide() {
        return side;
    }

    /**
     * Sets the side. Betfair requires it.
     *
     * @param side the side
     */
    public void setSide(NGSide side) {
        this.side = side;
    }

    /**
     * {@return the limit order, or {@code null}}
     */
    public NGLimitOrder getLimitOrder() {
        return limitOrder;
    }

    /**
     * Sets the limit order, for the order type {@link NGOrderType#LIMIT}.
     *
     * @param limitOrder the order
     */
    public void setLimitOrder(NGLimitOrder limitOrder) {
        this.limitOrder = limitOrder;
    }

    /**
     * {@return the limit-on-close order, or {@code null}}
     */
    public NGLimitOnCloseOrder getLimitOnCloseOrder() {
        return limitOnCloseOrder;
    }

    /**
     * Sets the limit-on-close order, for the order type {@link NGOrderType#LIMIT_ON_CLOSE}.
     *
     * @param limitOnCloseOrder the order
     */
    public void setLimitOnCloseOrder(NGLimitOnCloseOrder limitOnCloseOrder) {
        this.limitOnCloseOrder = limitOnCloseOrder;
    }

    /**
     * {@return the market-on-close order, or {@code null}}
     */
    public NGMarketOnCloseOrder getMarketOnCloseOrder() {
        return marketOnCloseOrder;
    }

    /**
     * Sets the market-on-close order, for the order type {@link NGOrderType#MARKET_ON_CLOSE}.
     *
     * @param marketOnCloseOrder the order
     */
    public void setMarketOnCloseOrder(NGMarketOnCloseOrder marketOnCloseOrder) {
        this.marketOnCloseOrder = marketOnCloseOrder;
    }

    @Override
    public String toString() {
        NGOrderType orderType = getOrderType();
        NGSide side = getSide();
        if (orderType == NGOrderType.LIMIT) {
            NGLimitOrder order = getLimitOrder();
            return "LimitOrder: " + side + " " + order.getSize() + "@" + order.getPrice() + " " + order.getPersistenceType().toString() + ", customerOrderRef: " + getCustomerOrderRef();
        } else  if (orderType == NGOrderType.LIMIT_ON_CLOSE) {
            NGLimitOnCloseOrder order = getLimitOnCloseOrder();
            return "LimitOnCloseOrder: " + side + " " + order.getPrice() + " with liability" + order.getLiability() + ", customerOrderRef: " + getCustomerOrderRef();
        } else  if (orderType == NGOrderType.MARKET_ON_CLOSE) {
            NGMarketOnCloseOrder order = getMarketOnCloseOrder();
            return "LimitOnCloseOrder: " + side + " " + " with liability" + order.getLiability() + ", customerOrderRef: " + getCustomerOrderRef();
        } else {
            return "Unknown type of order!";
        }
    }
}
