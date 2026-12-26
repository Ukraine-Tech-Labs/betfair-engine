// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

// The message of a Betfair error, from the parts Betfair sent
final class ErrorMessage {

    private ErrorMessage() {
    }

    // "TOO_MANY_REQUESTS (ANGX-0008)", "INVALID_INPUT_DATA: details (ANGX-0002)", "DSC-0008";
    // null when Betfair sent none of the parts
    static String of(String errorCode, String errorDetails, String faultstring) {
        String core = joined(errorCode, errorDetails);
        if (isEmpty(faultstring)) {
            return core;
        }
        return core == null ? faultstring : core + " (" + faultstring + ")";
    }

    private static String joined(String errorCode, String errorDetails) {
        if (isEmpty(errorCode)) {
            return isEmpty(errorDetails) ? null : errorDetails;
        }
        return isEmpty(errorDetails) ? errorCode : errorCode + ": " + errorDetails;
    }

    private static boolean isEmpty(String s) {
        return s == null || s.isEmpty();
    }
}
