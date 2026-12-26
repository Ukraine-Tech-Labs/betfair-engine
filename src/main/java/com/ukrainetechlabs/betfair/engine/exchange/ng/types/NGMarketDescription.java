// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Set;

/**
 * Description of a market: its rules, times, commission and betting type.
 *
 * @since 6.0.2
 */
public class NGMarketDescription {
    private boolean persistenceEnabled;
    private boolean bspMarket;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String marketTime;
    private String suspendTime;
    private String settleTime;
    private transient LocalDateTime marketTimeParsed;
    private transient LocalDateTime suspendTimeParsed;
    private transient LocalDateTime settleTimeParsed;
    private NGMarketBettingType bettingType;
    private boolean turnInPlayEnabled;
    private String marketType;
    private String regulator;
    private double marketBaseRate;
    private boolean discountAllowed;
    private String wallet;
    private String rules;
    private boolean rulesHasDate;
    private double eachWayDivisor;
    private String clarifications;
    // Defaults stand in when Betfair omits the object
    private NGMarketLineRangeInfo lineRangeInfo = new NGMarketLineRangeInfo();
    private String raceType;
    private NGPriceLadderDescription priceLadderDescription = new NGPriceLadderDescription();
    // Null when Betfair omits it; a Set<String> in the reference
    private Set<String> betDelayModels;

    private NGMarketDescription() {
    }

    /**
     * {@return the bet delay models of the market, {@code PASSIVE}, {@code DYNAMIC} or both} Empty
     * if it has none.
     *
     * @since 6.0.45
     */
    public Set<String> getBetDelayModels() {
        return betDelayModels == null ? Collections.emptySet() : Collections.unmodifiableSet(betDelayModels);
    }

    /**
     * {@return the fraction of the win odds at which the place part of an each-way bet is settled}
     * Each-way markets only.
     */
    public double getEachWayDivisor() {
        return eachWayDivisor;
    }

    /**
     * {@return the line range} Line markets only. Empty if Betfair did not send it.
     */
    public NGMarketLineRangeInfo getLineRangeInfo() {
        return lineRangeInfo;
    }

    /**
     * {@return the race type, an external identifier, or {@code null}}
     */
    public String getRaceType() {
        return raceType;
    }

    /**
     * {@return the price ladder} Empty if Betfair did not send it.
     */
    public NGPriceLadderDescription getPriceLadderDescription() {
        return priceLadderDescription;
    }

    /**
     * {@return whether bets can be kept when the market turns in-play}
     */
    public boolean isPersistenceEnabled() {
        return persistenceEnabled;
    }

    /**
     * {@return whether the market supports Betfair Starting Price bets}
     */
    public boolean isBspMarket() {
        return bspMarket;
    }

    /**
     * {@return the scheduled start time of the market}
     */
    public LocalDateTime getMarketTime() {
        if (marketTimeParsed == null) {
            marketTimeParsed = DatesTools.parseISOString(marketTime);
        }
        return marketTimeParsed;
    }

    /**
     * {@return when the market will next be suspended, usually the start time}
     */
    public LocalDateTime getSuspendTime() {
        if (suspendTimeParsed == null) {
            suspendTimeParsed = DatesTools.parseISOString(suspendTime);
        }
        return suspendTimeParsed;
    }

    /**
     * {@return when the market was settled, or {@code null}}
     */
    public LocalDateTime getSettleTime() {
        if (settleTimeParsed == null) {
            settleTimeParsed = DatesTools.parseISOString(settleTime);
        }
        return settleTimeParsed;
    }

    /**
     * {@return the betting type}
     */
    public NGMarketBettingType getBettingType() {
        return bettingType;
    }

    /**
     * {@return whether the market turns in-play}
     */
    public boolean isTurnInPlayEnabled() {
        return turnInPlayEnabled;
    }

    /**
     * {@return the market type, for example {@code MATCH_ODDS}}
     */
    public String getMarketType() {
        return marketType;
    }

    /**
     * {@return the regulator of the market, for example {@code GIBRALTAR REGULATOR}, {@code MR_ESP}
     * or {@code MR_IT}}
     */
    public String getRegulator() {
        return regulator;
    }

    /**
     * {@return the commission rate of the market}
     */
    public double getMarketBaseRate() {
        return marketBaseRate;
    }

    /**
     * {@return whether the discount rate of the account applies to the commission}
     */
    public boolean isDiscountAllowed() {
        return discountAllowed;
    }

    /**
     * {@return the wallet the market belongs to}
     */
    public String getWallet() {
        return wallet;
    }

    /**
     * {@return the market rules}
     */
    public String getRules() {
        return rules;
    }

    /**
     * {@return whether the rules include a date}
     */
    public boolean isRulesHasDate() {
        return rulesHasDate;
    }

    /**
     * {@return extra information on the market, or {@code null}}
     */
    public String getClarifications() {
        return clarifications;
    }
}
