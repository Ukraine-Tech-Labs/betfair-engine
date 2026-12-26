// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Profit and loss of the account in a market, depending on the result of one runner.
 *
 * @since 6.0.2
 */
public class NGRunnerProfitAndLoss {
    private double ifPlace;
    private double ifLose;
    private double ifWin;
    private long selectionId;

    private NGRunnerProfitAndLoss() {
    }

    /**
     * {@return the profit or loss for the market if the runner is placed} Each-way markets only.
     */
    public double getIfPlace() {
        return ifPlace;
    }

    /**
     * {@return the profit or loss for the market if the runner loses} Multi-winner odds markets
     * only.
     *
     * @since 6.0.13
     */
    public double getIfLose() {
        return ifLose;
    }

    /**
     * {@return the profit or loss for the market if the runner wins}
     */
    public double getIfWin() {
        return ifWin;
    }

    /**
     * {@return the selection id}
     */
    public long getSelectionId() {
        return selectionId;
    }

}
