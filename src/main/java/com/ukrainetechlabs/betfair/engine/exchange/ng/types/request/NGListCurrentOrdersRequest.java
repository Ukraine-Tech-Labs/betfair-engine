// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderBy;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSortDir;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeRange;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listCurrentOrders(NGListCurrentOrdersRequest)}.
 * Criteria not set select all current orders. Betfair returns at most 1000 orders per page.
 *
 * @since 6.0.2
 */
public class NGListCurrentOrdersRequest {
    // Bet ids as sent: strings
    private final Set<String> betIds = new LinkedHashSet<>(1);
    private final Set<String> marketIds = new LinkedHashSet<>(1);
    private NGOrderProjection orderProjection;
    private NGTimeRange dateRange;
    private NGOrderBy orderBy;
    private NGSortDir sortDir;
    private int fromRecord;
    private int recordCount;
    private final Set<String> customerStrategyRefs = new LinkedHashSet<>(1);
    private final Set<String> customerOrderRefs = new LinkedHashSet<>(1);
    private boolean includeItemDescription;
    private boolean includeSourceId;

    /**
     * Creates a request for all current orders.
     */
    public NGListCurrentOrdersRequest() {
    }

    /**
     * {@return whether to return the item description of each order}
     */
    public boolean isIncludeItemDescription() {
        return includeItemDescription;
    }

    /**
     * {@return whether to return the source of each order}
     */
    public boolean isIncludeSourceId() {
        return includeSourceId;
    }

    /**
     * Sets whether to return the application key and the source each order was placed with.
     *
     * @param isInclude {@code true} to return them
     * @since 6.0.26
     */
    public void setIncludeSourceId(boolean isInclude) {
        includeSourceId = isInclude;
    }

    /**
     * Sets whether to return the item description of each order.
     *
     * @param isInclude {@code true} to return it
     * @since 6.0.26
     */
    public void setIncludeItemDescription(boolean isInclude) {
        includeItemDescription = isInclude;
    }

    /**
     * {@return the strategy references}
     *
     * @since 6.0.26
     */
    public Set<String> getCustomerStrategyRefs() {
        return Collections.unmodifiableSet(customerStrategyRefs);
    }

    /**
     * Adds a strategy reference: selects orders placed with it.
     *
     * @param strategyRef the reference. {@code null} is ignored.
     * @since 6.0.26
     */
    public void addCustomerStrategyRef(String strategyRef) {
        if (strategyRef != null) {
            customerStrategyRefs.add(strategyRef);
        }
    }

    /**
     * {@return the order references}
     *
     * @since 6.0.26
     */
    public Set<String> getCustomerOrderRefs() {
        return Collections.unmodifiableSet(customerOrderRefs);
    }

    /**
     * Adds an order reference: selects orders placed with it.
     *
     * @param orderRef the reference. {@code null} is ignored.
     * @since 6.0.26
     */
    public void addCustomerOrderRef(String orderRef) {
        if (orderRef != null) {
            customerOrderRefs.add(orderRef);
        }
    }

    /**
     * {@return the index of the first order to return}
     */
    public Integer getFromRecord() {
        return fromRecord;
    }

    /**
     * Sets the index of the first order to return, for paging.
     *
     * @param fromRecord the index, from 0. {@code null} stands for 0.
     */
    public void setFromRecord(Integer fromRecord) {
        this.fromRecord = fromRecord != null ? fromRecord : 0;
    }

    /**
     * {@return the number of orders to return, 0 for as many as Betfair allows}
     */
    public Integer getRecordCount() {
        return recordCount;
    }

    /**
     * Sets the number of orders to return.
     *
     * @param recordCount the number, 0 or {@code null} for as many as Betfair allows
     */
    public void setRecordCount(Integer recordCount) {
        this.recordCount = recordCount != null ? recordCount : 0;
    }

    /**
     * {@return the bet ids}
     *
     * @since 6.0.39
     */
    public Set<String> getBetIds() {
        return Collections.unmodifiableSet(betIds);
    }

    /**
     * Adds a bet id: selects that bet. Betfair accepts at most 250 bet and market ids together.
     *
     * @param betId the bet id
     * @since 6.0.39
     */
    public void addBetId(String betId) {
        this.betIds.add(betId);
    }

    /**
     * {@return the market ids, for example {@code 1.234567890}}
     */
    public Set<String> getMarketIds() {
        return Collections.unmodifiableSet(marketIds);
    }

    /**
     * Adds a market id: selects the orders on that market.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @since 6.0.39
     */
    public void addMarketId(String marketId) {
        this.marketIds.add(marketId);
    }

    /**
     * {@return the execution states to select, or {@code null} for all}
     */
    public NGOrderProjection getOrderProjection() {
        return orderProjection;
    }

    /**
     * Selects orders by their execution state.
     *
     * @param orderProjection the states
     */
    public void setOrderProjection(NGOrderProjection orderProjection) {
        this.orderProjection = orderProjection;
    }

    /**
     * {@return the date range of the orders, or {@code null}} The {@link #setOrderBy(NGOrderBy) order} sets which date of the orders it applies to.
     *
     * @since 6.0.26
     */
    public NGTimeRange getDateRange() {
        return dateRange;
    }

    /**
     * Sets the date range of the orders. The {@link #setOrderBy(NGOrderBy) order} sets which date of the orders it applies to.
     *
     * @param dateRange the range, or {@code null} for none
     * @since 6.0.26
     */
    public void setDateRange(NGTimeRange dateRange) {
        this.dateRange = dateRange;
    }

    /**
     * {@return the order of the orders, or {@code null} for the Betfair default}
     */
    public NGOrderBy getOrderBy() {
        return orderBy;
    }

    /**
     * Sets the order of the orders. Betfair's default is {@link NGOrderBy#BY_BET}.
     *
     * @param orderBy the order
     */
    public void setOrderBy(NGOrderBy orderBy) {
        this.orderBy = orderBy;
    }

    /**
     * {@return the sort direction, or {@code null} for the Betfair default}
     */
    public NGSortDir getSortDir() {
        return sortDir;
    }

    /**
     * Sets the sort direction. Betfair's default is {@link NGSortDir#EARLIEST_TO_LATEST}.
     *
     * @param sortDir the direction
     */
    public void setSortDir(NGSortDir sortDir) {
        this.sortDir = sortDir;
    }
}
