// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/**
 * Prices to return in a market book.
 *
 * @since 6.0.2
 */
public class NGPriceProjection {
    // An EnumSet, so the request lists them in the same order every time
    private final Set<NGPriceData> priceData = EnumSet.noneOf(NGPriceData.class);
    private NGExBestOffersOverrides exBestOffersOverrides;
    private Boolean virtualise;
    private Boolean rolloverStakes;

    /**
     * Creates a projection that asks for no prices.
     */
    public NGPriceProjection() {
    }

    /**
     * {@return the price data asked for}
     */
    public Set<NGPriceData> getPriceData() {
        return Collections.unmodifiableSet(priceData);
    }

    /**
     * Asks for more price data.
     *
     * @param priceData the price data
     */
    public void addPriceData(NGPriceData priceData) {
        this.priceData.add(priceData);
    }

    /**
     * Asks for this price data only.
     *
     * @param priceData the price data
     */
    public void setPriceData(NGPriceData priceData) {
        this.priceData.clear();
        this.priceData.add(priceData);
    }

    /**
     * {@return the options for the best offers, or {@code null}}
     */
    public NGExBestOffersOverrides getExBestOffersOverrides() {
        return exBestOffersOverrides;
    }

    /**
     * Sets the options for {@link NGPriceData#EX_BEST_OFFERS}.
     *
     * @param exBestOffersOverrides the options
     */
    public void setExBestOffersOverrides(NGExBestOffersOverrides exBestOffersOverrides) {
        this.exBestOffersOverrides = exBestOffersOverrides;
    }

    /**
     * {@return whether to include virtual prices, or {@code null} if not set}
     */
    public Boolean getVirtualise() {
        return virtualise;
    }

    /**
     * Sets whether to include virtual prices, from cross matching. Set {@code true} to get the
     * prices the Betfair website shows. Betfair's default is {@code false}.
     *
     * @param virtualise the flag, or {@code null} for the default
     */
    public void setVirtualise(Boolean virtualise) {
        this.virtualise = virtualise;
    }

    /**
     * {@return whether the amounts are cumulative, or {@code null} if not set}
     */
    public Boolean getRolloverStakes() {
        return rolloverStakes;
    }

    /**
     * Sets whether each amount includes the amounts at better prices. Not supported by Betfair yet.
     *
     * @param rolloverStakes the flag, or {@code null} for the default
     */
    public void setRolloverStakes(Boolean rolloverStakes) {
        this.rolloverStakes = rolloverStakes;
    }
}
