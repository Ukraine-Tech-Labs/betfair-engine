// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ErrorMessageTest {

    @Test
    void codeAndFaultString() {
        assertEquals("TOO_MANY_REQUESTS (ANGX-0008)", ErrorMessage.of("TOO_MANY_REQUESTS", "", "ANGX-0008"));
    }

    @Test
    void codeDetailsAndFaultString() {
        assertEquals("INVALID_INPUT_DATA: market id passed is invalid (ANGX-0002)",
                ErrorMessage.of("INVALID_INPUT_DATA", "market id passed is invalid", "ANGX-0002"));
    }

    @Test
    void faultStringAloneWhenNoDetails() {
        assertEquals("DSC-0008", ErrorMessage.of(null, null, "DSC-0008"));
    }

    @Test
    void nullWhenNothingSent() {
        assertNull(ErrorMessage.of("", null, null));
        assertNull(new LAPINGException().getMessage());
    }
}
