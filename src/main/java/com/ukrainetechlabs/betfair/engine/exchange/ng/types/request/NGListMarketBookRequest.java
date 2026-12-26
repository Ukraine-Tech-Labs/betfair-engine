// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMatchProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGPriceProjection;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listMarketBook(NGListMarketBookRequest)}.
 *
 * @since 6.0.2
 */
public class NGListMarketBookRequest {
    private final List<String> marketIds = new ArrayList<>();
    private final Set<String> customerStrategyRefs = new LinkedHashSet<>();
    private NGPriceProjection priceProjection;
    private NGOrderProjection orderProjection;
    private NGMatchProjection matchProjection;
    private String locale;
    private String currencyCode;
    // Null until set, so Betfair applies its defaults
    private Boolean includeOverallPosition;
    private Boolean partitionMatchedByStrategyRef;
    // As sent: an ISO instant
    private String matchedSince;
    // As sent: bet ids are strings, and the list stays null until it has an item
    private Set<String> betIds;

    /**
     * Creates a request without markets.
     */
    public NGListMarketBookRequest() {
    }

    /**
     * Adds a strategy reference: returns only the orders placed with it.
     *
     * @param customerStrategyRefs the reference
     */
    public void addCustomerStrategyRef(String customerStrategyRefs) {
        this.customerStrategyRefs.add(customerStrategyRefs);
    }

    /**
     * {@return the strategy references}
     */
    public Set<String> getCustomerStrategyRefs() {
        return Collections.unmodifiableSet(customerStrategyRefs);
    }

    /**
     * {@return the market ids, for example {@code 1.234567890}}
     */
    public List<String> getMarketIds() {
        return Collections.unmodifiableList(marketIds);
    }

    /**
     * Adds a market, unless already there. Betfair requires {@code marketIds}.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @since 6.0.39
     */
    public void addMarketId(String marketId) {
        addMarket(marketId);
    }

    private boolean addMarket(String m) {
        boolean added = false;
        if (!marketIds.contains(m)) {
            added = this.marketIds.add(m);
        }
        return added;
    }

    /**
     * {@return the language of the names, or {@code null} for the language of the account}
     */
    public String getLocale() {
        return locale;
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
     * {@return the currency of the amounts, or {@code null} for the currency of the account}
     */
    public String getCurrencyCode() {
        return currencyCode;
    }

    /**
     * Sets the currency of the amounts.
     *
     * @param currencyCode the three-letter currency code. {@code null} or an empty string stands
     *                     for the currency of the account.
     */
    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode != null && currencyCode.isEmpty() ? null : currencyCode;
    }

    /**
     * {@return the orders of the account to return, or {@code null} for none}
     */
    public NGOrderProjection getOrderProjection() {
        return orderProjection;
    }

    /**
     * Asks for the orders of the account in these execution states.
     *
     * @param orderProjection the states
     */
    public void setOrderProjection(NGOrderProjection orderProjection) {
        this.orderProjection = orderProjection;
    }

    /**
     * {@return how matches are rolled up, or {@code null} for no matches}
     */
    public NGMatchProjection getMatchProjection() {
        return matchProjection;
    }

    /**
     * Asks for the matches of the account, rolled up this way.
     *
     * @param matchProjection the rollup
     */
    public void setMatchProjection(NGMatchProjection matchProjection) {
        this.matchProjection = matchProjection;
    }

    /**
     * {@return the prices to return, or {@code null} for none}
     */
    public NGPriceProjection getPriceProjection() {
        return priceProjection;
    }

    /**
     * Sets the prices to return.
     *
     * @param priceProjection the prices
     */
    public void setPriceProjection(NGPriceProjection priceProjection) {
        this.priceProjection = priceProjection;
    }

    /**
     * {@return whether to return the matches of the account on each runner, or {@code null} for
     * the Betfair default}
     *
     * @since 6.0.3
     */
    public Boolean getIncludeOverallPosition() {
        return includeOverallPosition;
    }

    /**
     * Sets whether to return the matches of the account on each runner, when orders are asked
     * for. Betfair's default is {@code true}.
     *
     * @param includeOverallPosition the flag, or {@code null} for the default
     * @since 6.0.3
     */
    public void setIncludeOverallPosition(Boolean includeOverallPosition) {
        this.includeOverallPosition = includeOverallPosition;
    }

    /**
     * {@return whether to return the matches by strategy, or {@code null} for the Betfair default}
     *
     * @since 6.0.3
     */
    public Boolean getPartitionMatchedByStrategyRef() {
        return partitionMatchedByStrategyRef;
    }

    /**
     * Sets whether to return the matches of each runner by strategy reference, when orders are
     * asked for. They come in
     * {@link com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGRunner#getMatchesByStrategy()}.
     * Betfair's default is {@code false}. The strategy references of the request limit which
     * strategies are returned.
     *
     * @param partitionMatchedByStrategyRef the flag, or {@code null} for the default
     * @since 6.0.3
     */
    public void setPartitionMatchedByStrategyRef(Boolean partitionMatchedByStrategyRef) {
        this.partitionMatchedByStrategyRef = partitionMatchedByStrategyRef;
    }

    /**
     * {@return the matched-since time, or {@code null}}
     *
     * @since 6.0.3
     */
    public LocalDateTime getMatchedSince() {
        return DatesTools.parseISOString(matchedSince);
    }

    /**
     * Returns only orders with a fragment matched since this time, when orders are asked for. All
     * the matched fragments of such an order are returned, also the earlier ones. Executable orders
     * are returned whatever their matched time.
     *
     * @param matchedSince the time, or {@code null} for no limit
     * @since 6.0.3
     */
    public void setMatchedSince(LocalDateTime matchedSince) {
        this.matchedSince = matchedSince == null ? null : DatesTools.convertToISOString(matchedSince);
    }

    /**
     * {@return the bet ids}
     *
     * @since 6.0.39
     */
    public Set<String> getBetIds() {
        return betIds == null ? Collections.emptySet() : Collections.unmodifiableSet(betIds);
    }

    /**
     * Adds a bet id: returns only the orders with these ids, when orders are asked for. Betfair
     * accepts at most 250.
     *
     * @param betId the bet id
     * @since 6.0.39
     */
    public void addBetId(String betId) {
        if (betIds == null) {
            betIds = new LinkedHashSet<>();
        }
        betIds.add(betId);
    }
}
