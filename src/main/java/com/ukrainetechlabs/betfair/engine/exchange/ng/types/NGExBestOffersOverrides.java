// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Options for the best offers of a market book.
 *
 * @since 6.0.2
 */
public class NGExBestOffersOverrides {
    private Integer bestPricesDepth;
    private NGRollupModel rollupModel;
    private Integer rollupLimit;
    private Double rollupLiabilityThreshold;
    private Integer rollupLiabilityFactor;

    /**
     * Creates options that leave everything to the Betfair defaults.
     */
    public NGExBestOffersOverrides() {
    }

    /**
     * {@return the number of prices per side, or {@code null} if not set}
     */
    public Integer getBestPricesDepth() {
        return bestPricesDepth;
    }

    /**
     * Sets the number of prices to return on each side of each runner. Betfair's default is 3 and
     * the maximum 10.
     *
     * @param bestPricesDepth the number of prices
     */
    public void setBestPricesDepth(int bestPricesDepth) {
        this.bestPricesDepth = bestPricesDepth;
    }

    /**
     * {@return the rollup model, or {@code null} if not set}
     */
    public NGRollupModel getRollupModel() {
        return rollupModel;
    }

    /**
     * Sets how the available amounts are rolled up. Betfair's default is {@link
     * NGRollupModel#STAKE} with the minimum stake as the limit.
     *
     * @param rollupModel the rollup model
     */
    public void setRollupModel(NGRollupModel rollupModel) {
        this.rollupModel = rollupModel;
    }

    /**
     * {@return the rollup limit, or {@code null} if not set}
     */
    public Integer getRollupLimit() {
        return rollupLimit;
    }

    /**
     * Sets the rollup limit, whose meaning depends on the rollup model. Betfair's default is the
     * minimum stake.
     *
     * @param rollupLimit the limit
     */
    public void setRollupLimit(int rollupLimit) {
        this.rollupLimit = rollupLimit;
    }

    /**
     * {@return the rollup liability threshold, or {@code null} if not set}
     */
    public Double getRollupLiabilityThreshold() {
        return rollupLiabilityThreshold;
    }

    /**
     * Sets the rollup liability threshold. Only applicable when the rollup model is {@code
     * MANAGED_LIABILITY}: the rollup model switches from being stake-based to liability-based at
     * the smallest lay price which is at least this threshold. Not supported by Betfair as yet;
     * {@code MANAGED_LIABILITY} is not in the RollupModel table of the reference.
     *
     * @param rollupLiabilityThreshold the threshold
     */
    public void setRollupLiabilityThreshold(double rollupLiabilityThreshold) {
        this.rollupLiabilityThreshold = rollupLiabilityThreshold;
    }

    /**
     * {@return the rollup liability factor, or {@code null} if not set}
     */
    public Integer getRollupLiabilityFactor() {
        return rollupLiabilityFactor;
    }

    /**
     * Sets the rollup liability factor. Only applicable when the rollup model is {@code
     * MANAGED_LIABILITY}: the factor times the rollup limit is the minimum liability the user is
     * deemed to be comfortable with; after the rollup liability threshold price, subsequent
     * volumes are rolled up to the minimum value such that the liability is at least that minimum
     * liability. Betfair's default is 5. Not supported by Betfair as yet; {@code
     * MANAGED_LIABILITY} is not in the RollupModel table of the reference.
     *
     * @param rollupLiabilityFactor the factor
     */
    public void setRollupLiabilityFactor(int rollupLiabilityFactor) {
        this.rollupLiabilityFactor = rollupLiabilityFactor;
    }
}
