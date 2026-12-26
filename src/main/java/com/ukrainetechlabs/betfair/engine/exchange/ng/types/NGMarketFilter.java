// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

import java.time.LocalDateTime;

/**
 * Selects markets. A market must meet every criterion set. Criteria not set select all markets.
 *
 * @since 6.0.2
 */
public class NGMarketFilter {
    // As sent: ids are strings, and a set stays null until it has an item, so empty
    // criteria are left out of the request. Sets, as in the Betfair reference: an item added twice
    // is sent once, in the order of the first adding
    private Set<String> exchangeIds;
    private Set<String> eventTypeIds;
    private Set<String> eventIds;
    private Set<String> competitionIds;
    private Set<String> marketIds;
    private Set<String> venues;
    private Set<NGMarketBettingType> marketBettingTypes;
    private Set<String> marketCountries;
    private Set<String> marketTypeCodes;
    private Set<NGOrderStatus> withOrders;
    private Set<String> raceTypes;
    private Set<String> betDelayModels;
    private String textQuery;
    private Boolean bspOnly;
    private Boolean turnInPlayEnabled;
    private Boolean inPlayOnly;
    private NGTimeRange marketStartTime;

    /**
     * Creates a filter that selects all markets.
     */
    public NGMarketFilter() {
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
     * {@return the exchange ids} Deprecated by Betfair.
     *
     * @since 6.0.39
     */
    public Set<String> getExchangeIds() {
        return orEmpty(exchangeIds);
    }

    /**
     * Adds an exchange id. Deprecated by Betfair.
     *
     * @param exchangeId the exchange id
     * @since 6.0.39
     */
    public void addExchangeId(String exchangeId) {
        exchangeIds = add(exchangeIds, exchangeId);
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
     * Adds an event type id, unless already there.
     *
     * @param eventTypeId the event type id
     * @since 6.0.39
     */
    public void addEventTypeId(String eventTypeId) {
        eventTypeIds = add(eventTypeIds, eventTypeId);
    }

    /**
     * Replaces the event type ids.
     *
     * @param ids the event type ids
     * @since 6.0.39
     */
    public void setEventTypeIds(Collection<String> ids) {
        eventTypeIds = null;
        ids.forEach(id -> eventTypeIds = add(eventTypeIds, id));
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
     * Adds an event id, unless already there.
     *
     * @param eventId the event id
     * @since 6.0.39
     */
    public void addEventId(String eventId) {
        eventIds = add(eventIds, eventId);
    }

    /**
     * {@return the competition ids}
     *
     * @since 6.0.39
     */
    public Set<String> getCompetitionIds() {
        return orEmpty(competitionIds);
    }

    /**
     * Adds a competition id.
     *
     * @param competitionId the competition id
     * @since 6.0.39
     */
    public void addCompetitionId(String competitionId) {
        competitionIds = add(competitionIds, competitionId);
    }

    /**
     * Replaces the competition ids.
     *
     * @param ids the competition ids
     * @since 6.0.39
     */
    public void setCompetitionIds(Collection<String> ids) {
        competitionIds = null;
        ids.forEach(id -> competitionIds = add(competitionIds, id));
    }

    /**
     * {@return the market ids, for example {@code 1.234567890}}
     */
    public Set<String> getMarketIds() {
        return orEmpty(marketIds);
    }

    /**
     * Adds a market id, unless already there.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @since 6.0.39
     */
    public void addMarketId(String marketId) {
        marketIds = add(marketIds, marketId);
    }

    /**
     * {@return the venues}
     */
    public Set<String> getVenues() {
        return orEmpty(venues);
    }

    /**
     * Adds a venue. Only horse and greyhound racing markets have venues.
     *
     * @param venue the venue
     */
    public void addVenue(String venue) {
        venues = add(venues, venue);
    }

    /**
     * {@return the betting types}
     */
    public Set<NGMarketBettingType> getMarketBettingTypes() {
        return orEmpty(marketBettingTypes);
    }

    /**
     * Adds a betting type.
     *
     * @param marketBettingType the betting type
     */
    public void addMarketBettingType(NGMarketBettingType marketBettingType) {
        marketBettingTypes = add(marketBettingTypes, marketBettingType);
    }

    /**
     * Adds betting types.
     *
     * @param marketBettingTypes the betting types
     */
    public void addMarketBettingTypes(NGMarketBettingType[] marketBettingTypes) {
        Arrays.stream(marketBettingTypes).forEach(this::addMarketBettingType);
    }

    /**
     * {@return the country codes}
     */
    public Set<String> getMarketCountries() {
        return orEmpty(marketCountries);
    }

    /**
     * Adds a country.
     *
     * @param marketCountrie the ISO 3166-1 alpha-2 country code
     */
    public void addMarketCountry(String marketCountrie) {
        marketCountries = add(marketCountries, marketCountrie);
    }

    /**
     * {@return the market types}
     */
    public Set<String> getMarketTypeCodes() {
        return orEmpty(marketTypeCodes);
    }

    /**
     * Adds a market type. Market types, unlike market names, are the same in all languages.
     *
     * @param marketTypeCode the market type, for example {@code MATCH_ODDS}
     */
    public void addMarketTypeCode(String marketTypeCode) {
        marketTypeCodes = add(marketTypeCodes, marketTypeCode);
    }

    /**
     * Adds market types.
     *
     * @param marketTypeCode the market types
     */
    public void addMarketTypeCodes(Collection<String> marketTypeCode) {
        marketTypeCode.forEach(this::addMarketTypeCode);
    }

    /**
     * {@return the order states}
     */
    public Set<NGOrderStatus> getWithOrders() {
        return orEmpty(withOrders);
    }

    /**
     * Selects only markets where the account has orders in this state. Several states select
     * markets with orders in any of them.
     *
     * @param withOrders the order state
     */
    public void addWithOrders(NGOrderStatus withOrders) {
        this.withOrders = add(this.withOrders, withOrders);
    }

    /**
     * {@return the race types}
     *
     * @since 6.0.3
     */
    public Set<String> getRaceTypes() {
        return orEmpty(raceTypes);
    }

    /**
     * Adds a race type. Betfair lists {@code Harness}, {@code Flat}, {@code Hurdle},
     * {@code Chase}, {@code Bumper}, {@code NH Flat}, {@code Steeple} for Australian and New
     * Zealand races, and {@code NO_VALUE} for a race without a known type.
     *
     * @param raceType the race type
     * @since 6.0.3
     */
    public void addRaceType(String raceType) {
        raceTypes = add(raceTypes, raceType);
    }

    /**
     * {@return the bet delay models}
     *
     * @since 6.0.3
     */
    public Set<String> getBetDelayModels() {
        return orEmpty(betDelayModels);
    }

    /**
     * Selects only markets with this bet delay model. Several models select markets with any of
     * them.
     *
     * @param betDelayModel the model: {@code PASSIVE} or {@code DYNAMIC}
     * @since 6.0.3
     */
    public void addBetDelayModel(String betDelayModel) {
        betDelayModels = add(betDelayModels, betDelayModel);
    }

    /**
     * {@return the text query, or {@code null}}
     */
    public String getTextQuery() {
        return textQuery;
    }

    /**
     * Selects markets by the text of their event name. A {@code *} wildcard is allowed, except as
     * the first character. Market and runner names are not searched.
     *
     * @param textQuery the text
     */
    public void setTextQuery(String textQuery) {
        this.textQuery = textQuery;
    }

    /**
     * {@return the Betfair Starting Price criterion, or {@code null} if not set}
     */
    public Boolean getBspOnly() {
        return bspOnly;
    }

    /**
     * Selects only markets that support the Betfair Starting Price, or only markets that do not.
     *
     * @param bspOnly {@code true} for BSP markets, {@code false} for the others
     */
    public void setBspOnly(boolean bspOnly) {
        this.bspOnly = bspOnly;
    }

    /**
     * {@return the turn-in-play criterion, or {@code null} if not set}
     */
    public Boolean getTurnInPlayEnabled() {
        return turnInPlayEnabled;
    }

    /**
     * Selects only markets that will turn in-play, or only markets that will not.
     *
     * @param turnInPlayEnabled {@code true} for markets that turn in-play, {@code false} for the
     *                          others
     */
    public void setTurnInPlayEnabled(boolean turnInPlayEnabled) {
        this.turnInPlayEnabled = turnInPlayEnabled;
    }

    /**
     * {@return the in-play criterion, or {@code null} if not set}
     */
    public Boolean getInPlayOnly() {
        return inPlayOnly;
    }

    /**
     * Selects only markets that are in-play, or only markets that are not.
     *
     * @param inPlayOnly {@code true} for in-play markets, {@code false} for the others
     */
    public void setInPlayOnly(boolean inPlayOnly) {
        this.inPlayOnly = inPlayOnly;
    }

    /**
     * {@return the range of the market start times, or {@code null}}
     *
     * @since 6.0.26
     */
    public NGTimeRange getMarketStartTime() {
        return marketStartTime;
    }

    /**
     * Restricts the markets to those starting in the range.
     *
     * @param marketStartTime the range, or {@code null} for none
     * @since 6.0.26
     */
    public void setMarketStartTime(NGTimeRange marketStartTime) {
        this.marketStartTime = marketStartTime;
    }
}
