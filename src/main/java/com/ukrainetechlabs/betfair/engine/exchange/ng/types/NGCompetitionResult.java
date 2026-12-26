// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A competition with its number of markets.
 *
 * @since 6.0.2
 */
public class NGCompetitionResult {
    private int marketCount;
    private NGCompetition competition;
    private String competitionRegion;

    private NGCompetitionResult() {
    }

    /**
     * {@return the number of markets selected by the filter}
     */
    public int getMarketCount() {
        return marketCount;
    }

    /**
     * {@return the competition}
     */
    public NGCompetition getCompetition() {
        return competition;
    }

    /**
     * {@return the region of the competition}
     */
    public String getCompetitionRegion() {
        return competitionRegion;
    }
}
