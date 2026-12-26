// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * An instruction to move an unmatched bet to a new price. Betfair cancels it and places a new bet
 * at the new price.
 *
 * @since 6.0.2
 */
public class NGReplaceInstruction extends NGModifiableInstruction {
    private double newPrice;

    /**
     * Creates an instruction. Betfair requires {@code betId} and {@code newPrice}.
     *
     * @param betId the bet id
     * @param newprice the new price
     * @since 6.0.39
     */
    public NGReplaceInstruction(String betId, double newprice) {
        super(betId);
        newPrice = newprice;
    }

    /**
     * {@return the new price}
     */
    public double getNewPrice() {
        return newPrice;
    }

    /**
     * Sets the new price. Betfair requires it.
     *
     * @param newPrice the new price
     */
    public void setNewPrice(double newPrice) {
        this.newPrice = newPrice;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Double.hashCode(newPrice);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && Double.compare(newPrice, ((NGReplaceInstruction) obj).newPrice) == 0;
    }
}
