// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Betfair Starting Price data of a runner. Only in BSP markets.
 *
 * @since 6.0.2
 */
public class NGStartingPrices {
    private double nearPrice;
    private double farPrice;
    private List<NGPriceSize> backStakeTaken = new ArrayList<>();
    private List<NGPriceSize> layLiabilityTaken = new ArrayList<>();
    private double actualSP;

    private NGStartingPrices() {
    }

    /**
     * {@return what the starting price would be if the market were reconciled now, counting SP bets
     * and unmatched exchange bets} Betfair updates it every 60 seconds. It can be infinite or NaN.
     */
    public double getNearPrice() {
        return nearPrice;
    }

    /**
     * {@return what the starting price would be if the market were reconciled now, counting SP bets
     * only} Betfair updates it every 60 seconds. It can be infinite or NaN.
     */
    public double getFarPrice() {
        return farPrice;
    }

    /**
     * {@return the back amounts matched at the starting price} Before reconciliation, only at 1.01
     * for market-on-close bets and at the limit price of limit-on-close bets.
     */
    public List<NGPriceSize> getBackStakeTaken() {
        return backStakeTaken == null ? Collections.emptyList() : Collections.unmodifiableList(backStakeTaken);
    }

    /**
     * {@return the lay liabilities matched at the starting price} Before reconciliation, only at
     * 1000 for market-on-close bets and at the limit price of limit-on-close bets.
     */
    public List<NGPriceSize> getLayLiabilityTaken() {
        return layLiabilityTaken == null ? Collections.emptyList() : Collections.unmodifiableList(layLiabilityTaken);
    }

    /**
     * {@return the final starting price} Only after reconciliation. NaN for removed runners and
     * infinite if none could be calculated.
     */
    public double getActualSP() {
        return actualSP;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NGStartingPrices that = (NGStartingPrices) o;
        return Double.compare(nearPrice, that.nearPrice) == 0
                && Double.compare(farPrice, that.farPrice) == 0
                && Double.compare(actualSP, that.actualSP) == 0
                && Objects.equals(backStakeTaken, that.backStakeTaken)
                && Objects.equals(layLiabilityTaken, that.layLiabilityTaken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nearPrice, farPrice, backStakeTaken, layLiabilityTaken, actualSP);
    }
}
