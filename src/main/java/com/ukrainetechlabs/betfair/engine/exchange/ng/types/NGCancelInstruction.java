// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * An instruction to cancel a bet, fully or in part.
 *
 * @since 6.0.2
 */
public class NGCancelInstruction extends NGModifiableInstruction {
    /**
     * If supplied then this is a partial cancel.
     * Should be set to 'null' if no size reduction is required.
     */
    private Double sizeReduction;

    /**
     * Creates an instruction without a bet id.
     */
    public NGCancelInstruction() {
        super();
    }

    /**
     * Creates an instruction to cancel a bet in full.
     *
     * @param betId the bet id
     * @since 6.0.39
     */
    public NGCancelInstruction(String betId) {
        super(betId);
    }

    /**
     * Creates an instruction to cancel part of a bet.
     *
     * @param betId the bet id
     * @param reduction the amount to cancel, or 0 to cancel in full
     * @since 6.0.39
     */
    public NGCancelInstruction(String betId, double reduction) {
        this(betId);
        setSizeReduction(reduction);
    }

    // A copy, so a report can hand out its instruction without exposing it
    NGCancelInstruction(NGCancelInstruction other) {
        super(other);
        sizeReduction = other.sizeReduction;
    }

    /**
     * {@return the amount to cancel, or 0 to cancel in full}
     */
    public double getSizeReduction() {
        return sizeReduction == null ? 0.0d : sizeReduction;
    }

    /**
     * Sets the amount to cancel.
     *
     * @param sizeReduction the amount, or 0 to cancel in full
     */
    public final void setSizeReduction(double sizeReduction) {
        this.sizeReduction = sizeReduction != 0.0d ? sizeReduction : null;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Double.hashCode(getSizeReduction());
    }

    // The getter, so that a reduction parsed as 0.0 equals one not set
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj)
                && Double.compare(getSizeReduction(), ((NGCancelInstruction) obj).getSizeReduction()) == 0;
    }
}
