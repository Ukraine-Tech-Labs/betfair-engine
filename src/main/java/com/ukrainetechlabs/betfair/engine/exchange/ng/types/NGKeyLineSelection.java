// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A runner of the key line of a market, with the handicap of the line.
 *
 * @since 6.0.3
 */
public class NGKeyLineSelection {
    private long selectionId;
    private double handicap;

    private NGKeyLineSelection() {
    }

    /**
     * {@return the selection id}
     */
    public long getSelectionId() {
        return selectionId;
    }

    /**
     * {@return the handicap of the key line}
     */
    public double getHandicap() {
        return handicap;
    }
}
