// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Profit and loss of the account in a market.
 *
 * @since 6.0.2
 */
public class NGMarketProfitAndLoss {
    // As received, e.g. "1.234567890"
    private String marketId;
    private double commissionApplied;
    private List<NGRunnerProfitAndLoss> profitAndLosses = new ArrayList<>(1);

    private NGMarketProfitAndLoss() {
    }

    /**
     * {@return the market id, for example {@code 1.234567890}}
     *
     * @since 6.0.39
     */
    public String getMarketId() {
        return marketId;
    }

    /**
     * {@return the commission rate applied} Only when the request asks for values net of
     * commission.
     *
     * @since 6.0.13
     */
    public double getCommissionApplied() {
        return commissionApplied;
    }

    /**
     * {@return the profit and loss per runner}
     */
    public List<NGRunnerProfitAndLoss> getProfitAndLosses() {
        return profitAndLosses == null ? Collections.emptyList() : Collections.unmodifiableList(profitAndLosses);
    }
}
