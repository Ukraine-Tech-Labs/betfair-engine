// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import com.google.gson.Gson;

import org.junit.jupiter.api.Test;

class NGModifiableInstructionEqualsTest {

    @Test
    void sameBetDifferentChangeIsNotEqual() {
        assertNotEquals(new NGCancelInstruction("1", 2.0), new NGCancelInstruction("1", 3.0));
        assertNotEquals(new NGCancelInstruction("1", 2.0), new NGCancelInstruction("1"));
        assertNotEquals(new NGReplaceInstruction("1", 2.0), new NGReplaceInstruction("1", 3.0));
        assertNotEquals(new NGUpdateInstruction("1", NGPersistenceType.LAPSE),
                new NGUpdateInstruction("1", NGPersistenceType.PERSIST));
    }

    @Test
    void sameBetSameChangeIsEqual() {
        assertEquals(new NGCancelInstruction("1", 2.0), new NGCancelInstruction("1", 2.0));
        assertEquals(new NGReplaceInstruction("1", 2.0).hashCode(), new NGReplaceInstruction("1", 2.0).hashCode());
        assertEquals(new NGUpdateInstruction("1", NGPersistenceType.LAPSE),
                new NGUpdateInstruction("1", NGPersistenceType.LAPSE));
    }

    @Test
    void zeroReductionFromJsonEqualsFullCancel() {
        NGCancelInstruction parsed = new Gson().fromJson("{\"betId\":\"1\",\"sizeReduction\":0.0}",
                NGCancelInstruction.class);
        assertEquals(new NGCancelInstruction("1"), parsed);
        assertEquals(new NGCancelInstruction("1").hashCode(), parsed.hashCode());
    }
}
