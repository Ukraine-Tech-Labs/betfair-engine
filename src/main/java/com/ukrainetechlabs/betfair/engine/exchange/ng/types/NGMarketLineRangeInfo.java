// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Range of a line market. Valid lines run from the minimum to the maximum in steps of the interval.
 *
 * @since 6.0.2
 */
public class NGMarketLineRangeInfo {
    private double maxUnitValue;
    private double minUnitValue;
    private double interval;
    // No default: null in the empty stand-in for a line range Betfair did not send
    private String marketUnit;

    NGMarketLineRangeInfo() {
    }

    /**
     * {@return the highest line, in market units}
     */
    public double getMaxUnitValue() {
        return maxUnitValue;
    }

    /**
     * {@return the lowest line, in market units}
     */
    public double getMinUnitValue() {
        return minUnitValue;
    }

    /**
     * {@return the step between lines}
     */
    public double getInterval() {
        return interval;
    }

    /**
     * {@return the unit of the lines, for example {@code runs} or {@code goals}, or {@code null} in
     * the empty line range that stands in when Betfair did not send one}
     */
    public String getMarketUnit() {
        return marketUnit;
    }
}
