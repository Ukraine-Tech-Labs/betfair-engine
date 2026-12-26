// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.Objects;

/**
 * An instruction that changes an existing bet. Two such instructions are equal if they are of the
 * same class and have the same bet id and the same change.
 *
 * @since 6.0.2
 */
public class NGModifiableInstruction implements NGInstruction {
    // Betfair sends and expects bet ids as strings
    private String betId;

    /**
     * Creates an instruction without a bet id.
     */
    public NGModifiableInstruction() {
    }

    /**
     * Creates an instruction for a bet.
     *
     * @param id the bet id
     * @since 6.0.39
     */
    public NGModifiableInstruction(String id) {
        betId = id;
    }

    // A copy, so a report can hand out its instruction without exposing it
    NGModifiableInstruction(NGModifiableInstruction other) {
        betId = other.betId;
    }

    /**
     * {@return the bet id, or {@code null} if not set}
     *
     * @since 6.0.39
     */
    public String getBetId() {
        return betId;
    }

    /**
     * Sets the bet id.
     *
     * @param betId the bet id
     * @since 6.0.39
     */
    public void setBetId(String betId) {
        this.betId = betId;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(betId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final NGModifiableInstruction other = (NGModifiableInstruction) obj;

        return Objects.equals(this.betId, other.betId);
    }
}
