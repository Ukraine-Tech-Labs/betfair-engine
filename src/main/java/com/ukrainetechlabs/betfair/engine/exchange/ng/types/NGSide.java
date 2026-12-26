// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Side of a bet.
 *
 * @since 6.0.2
 */
public enum NGSide {
    /**
     * A bet that the selection wins. On line markets, a sell of the line, which wins if the outcome
     * is less than the line.
     */
    BACK,
    /**
     * A bet that the selection loses. On line markets, a buy of the line, which wins if the outcome
     * is more than the line.
     */
    LAY;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGSide safeValueOf(String s) {
        return SafeEnum.valueOf(NGSide.class, s);
    }
}
