// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.Objects;

/**
 * An instruction to change the persistence type of an unmatched bet.
 *
 * @since 6.0.2
 */
public class NGUpdateInstruction extends NGModifiableInstruction {
    private NGPersistenceType newPersistenceType;

    NGUpdateInstruction() {
    }

    // A copy, so a report can hand out its instruction without exposing it
    NGUpdateInstruction(NGUpdateInstruction other) {
        super(other);
        newPersistenceType = other.newPersistenceType;
    }

    /**
     * Creates an instruction. Betfair requires {@code betId} and {@code newPersistenceType}.
     *
     * @param betId the bet id
     * @param newpersistence the new persistence type
     * @since 6.0.39
     */
    public NGUpdateInstruction(String betId, NGPersistenceType newpersistence) {
        super(betId);
        newPersistenceType = newpersistence;
    }

    /**
     * {@return the new persistence type}
     */
    public NGPersistenceType getNewPersistenceType() {
        return newPersistenceType;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Objects.hashCode(newPersistenceType);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && newPersistenceType == ((NGUpdateInstruction) obj).newPersistenceType;
    }
}
