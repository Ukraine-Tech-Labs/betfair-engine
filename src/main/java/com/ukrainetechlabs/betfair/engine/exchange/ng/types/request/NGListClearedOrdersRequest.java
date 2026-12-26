// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGBetStatus;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGGroupBy;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGRunnerId;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSide;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeRange;
import java.time.LocalDateTime;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listClearedOrders(NGListClearedOrdersRequest)}.
 * The bet status is required. Criteria not set select all settled orders. Betfair returns at most
 * 1000 orders per page.
 *
 * @since 6.0.2
 */
public class NGListClearedOrdersRequest {
    private String locale;
    private NGTimeRange settledDateRange;
    private NGBetStatus betStatus;
    private NGSide side;
    private Boolean includeItemDescription;
    private int recordCount;
    private int fromRecord;
    private NGGroupBy groupBy;
    // As sent: ids are strings, and a list stays null until it has an item, so empty
    // criteria are left out of the request
    private Set<String> eventTypeIds;
    private Set<String> eventIds;
    private Set<String> marketIds;
    private Set<String> betIds;
    private Set<NGRunnerId> runnerIds;
    private Set<String> customerOrderRefs;
    private Set<String> customerStrategyRefs;
    private boolean includeSourceId;

    /**
     * Creates a request without criteria.
     */
    public NGListClearedOrdersRequest() {
    }

    private static <T> Set<T> add(Set<T> set, T item) {
        Set<T> s = set != null ? set : new LinkedHashSet<>();
        s.add(item);
        return s;
    }

    private static <T> Set<T> orEmpty(Set<T> set) {
        return set != null ? Collections.unmodifiableSet(set) : Collections.emptySet();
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
     * Sets the language of the names in the response.
     *
     * @param locale the language code, for example {@code en}. {@code null} or an empty string
     *               stands for the language of the account.
     */
    public void setLocale(String locale) {
        this.locale = locale != null && locale.isEmpty() ? null : locale;
    }

    /**
     * Sets how to group the orders.
     *
     * @param groupBy the grouping
     */
    public void setGroupBy(NGGroupBy groupBy) {
        this.groupBy = groupBy;
    }

    /**
     * Selects orders of one side.
     *
     * @param type the side
     */
    public void setSide(NGSide type) {
        this.side = type;
    }

    /**
     * Adds a bet id: selects that bet.
     *
     * @param betId the bet id
     * @since 6.0.39
     */
    public void addBetId(String betId) {
        betIds = add(betIds, betId);
    }

    /**
     * Adds a runner: selects the orders on it.
     *
     * @param runnerId the runner
     * @since 6.0.26
     */
    public void addRunnerId(NGRunnerId runnerId) {
        runnerIds = add(runnerIds, runnerId);
    }

    /**
     * Adds a market id: selects the orders on that market.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @since 6.0.39
     */
    public void addMarketId(String marketId) {
        marketIds = add(marketIds, marketId);
    }

    /**
     * Adds an event id: selects the orders on its markets.
     *
     * @param eventId the event id
     * @since 6.0.39
     */
    public void addEventId(String eventId) {
        eventIds = add(eventIds, eventId);
    }

    /**
     * Adds an event type id: selects the orders on its markets.
     *
     * @param eventTypeId the event type id
     * @since 6.0.39
     */
    public void addEventTypeId(String eventTypeId) {
        eventTypeIds = add(eventTypeIds, eventTypeId);
    }

    /**
     * Sets the index of the first order to return, for paging.
     *
     * @param startRecordToFetch the index, from 0
     * @since 6.0.26
     */
    public void setFromRecord(int startRecordToFetch) {
        this.fromRecord = startRecordToFetch;
    }

    /**
     * Sets the number of orders to return.
     *
     * @param maxItemsToFetch the number, 0 for as many as Betfair allows
     * @since 6.0.26
     */
    public void setRecordCount(int maxItemsToFetch) {
        this.recordCount = maxItemsToFetch;
    }

    /**
     * Sets the status of the orders to return. Betfair requires it.
     *
     * @param betStatus the status
     */
    public void setBetStatus(NGBetStatus betStatus) {
        this.betStatus = betStatus;
    }

    /**
     * Sets whether to return the item description of each order.
     *
     * @param includeItemDescriptor {@code true} to return it, or {@code null} for the Betfair
     *                              default
     * @since 6.0.26
     */
    public void setIncludeItemDescription(Boolean includeItemDescriptor) {
        this.includeItemDescription = includeItemDescriptor;
    }

    /**
     * {@return the language of the names, or {@code null} for the language of the account}
     */
    public String getLocale() {
        return locale;
    }

    /**
     * {@return the range of the settled dates, or {@code null}}
     *
     * @since 6.0.26
     */
    public NGTimeRange getSettledDateRange() {
        return settledDateRange;
    }

    /**
     * Sets the range of the settled dates.
     *
     * @param settledDateRange the range, or {@code null} for none
     * @since 6.0.26
     */
    public void setSettledDateRange(NGTimeRange settledDateRange) {
        this.settledDateRange = settledDateRange;
    }

    /**
     * {@return the status of the orders to return}
     */
    public NGBetStatus getBetStatus() {
        return betStatus;
    }

    /**
     * {@return the side to select, or {@code null} for both}
     */
    public NGSide getSide() {
        return side;
    }

    /**
     * {@return whether to return the item description, or {@code null} if not set}
     *
     * @since 6.0.26
     */
    public Boolean getIncludeItemDescription() {
        return includeItemDescription;
    }

    /**
     * {@return the number of orders to return}
     *
     * @since 6.0.26
     */
    public int getRecordCount() {
        return recordCount;
    }

    /**
     * {@return the index of the first order to return}
     *
     * @since 6.0.26
     */
    public int getFromRecord() {
        return fromRecord;
    }

    /**
     * {@return how to group the orders, or {@code null} for each bet on its own}
     */
    public NGGroupBy getGroupBy() {
        return groupBy;
    }

    /**
     * {@return the event type ids}
     *
     * @since 6.0.39
     */
    public Set<String> getEventTypeIds() {
        return orEmpty(eventTypeIds);
    }

    /**
     * {@return the event ids}
     *
     * @since 6.0.39
     */
    public Set<String> getEventIds() {
        return orEmpty(eventIds);
    }

    /**
     * {@return the market ids, for example {@code 1.234567890}}
     */
    public Set<String> getMarketIds() {
        return orEmpty(marketIds);
    }

    /**
     * {@return the bet ids}
     *
     * @since 6.0.39
     */
    public Set<String> getBetIds() {
        return orEmpty(betIds);
    }

    /**
     * {@return the runners}
     */
    public Set<NGRunnerId> getRunnerIds() {
        return orEmpty(runnerIds);
    }

    /**
     * {@return the order references}
     *
     * @since 6.0.26
     */
    public Set<String> getCustomerOrderRefs() {
        return orEmpty(customerOrderRefs);
    }

    /**
     * Adds an order reference: selects orders placed with it.
     *
     * @param orderRef the reference. {@code null} is ignored.
     * @since 6.0.26
     */
    public void addCustomerOrderRef(String orderRef) {
        if (orderRef != null) {
            customerOrderRefs = add(customerOrderRefs, orderRef);
        }
    }

    /**
     * {@return the strategy references}
     *
     * @since 6.0.26
     */
    public Set<String> getCustomerStrategyRefs() {
        return orEmpty(customerStrategyRefs);
    }

    /**
     * Adds a strategy reference: selects orders placed with it.
     *
     * @param strategyRef the reference. {@code null} is ignored.
     * @since 6.0.26
     */
    public void addCustomerStrategyRef(String strategyRef) {
        if (strategyRef != null) {
            customerStrategyRefs = add(customerStrategyRefs, strategyRef);
        }
    }
}
