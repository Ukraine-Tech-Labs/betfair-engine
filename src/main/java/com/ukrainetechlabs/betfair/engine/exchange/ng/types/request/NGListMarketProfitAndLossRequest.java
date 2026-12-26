// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listMarketProfitAndLoss(NGListMarketProfitAndLossRequest)}.
 *
 * @since 6.0.2
 */
public class NGListMarketProfitAndLossRequest {
    private final Set<String> marketIds = new LinkedHashSet<>();
    private boolean includeSettledBets;
    private boolean includeBspBets;
    private boolean netOfCommission;

    /**
     * Creates a request without markets.
     */
    public NGListMarketProfitAndLossRequest() {
    }

    /**
     * Adds a market. Betfair requires {@code marketIds}.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @since 6.0.39
     */
    public void addMarketId(String marketId) {
        this.marketIds.add(marketId);
    }

    /**
     * {@return whether settled bets count}
     */
    public boolean isIncludeSettledBets() {
        return includeSettledBets;
    }

    /**
     * Sets whether settled bets count. Applies to partly settled markets.
     *
     * @param includeSettledBets {@code true} to count them
     */
    public void setIncludeSettledBets(boolean includeSettledBets) {
        this.includeSettledBets = includeSettledBets;
    }

    /**
     * {@return whether Betfair Starting Price bets count}
     */
    public boolean isIncludeBspBets() {
        return includeBspBets;
    }

    /**
     * Sets whether Betfair Starting Price bets count.
     *
     * @param includeBspBets {@code true} to count them
     */
    public void setIncludeBspBets(boolean includeBspBets) {
        this.includeBspBets = includeBspBets;
    }

    /**
     * {@return whether the values are net of commission}
     */
    public boolean isNetOfCommission() {
        return netOfCommission;
    }

    /**
     * Sets whether the values are net of the current commission rate of the account on the market.
     *
     * @param netOfCommission {@code true} for net values
     */
    public void setNetOfCommission(boolean netOfCommission) {
        this.netOfCommission = netOfCommission;
    }

    /**
     * {@return the market ids, for example {@code 1.234567890}}
     */
    public Set<String> getMarketIds() {
        return Collections.unmodifiableSet(marketIds);
    }
}
