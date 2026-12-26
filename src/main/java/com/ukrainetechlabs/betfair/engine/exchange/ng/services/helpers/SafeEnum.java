// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import org.slf4j.LoggerFactory;

/**
 * Reads the values Betfair sends for an enum. A value unknown to this library is logged as a
 * warning and read as {@code null}, so a value Betfair adds later never fails a whole response.
 */
public final class SafeEnum {
    private SafeEnum() {
    }

    /**
     * Converts a Betfair value to a constant without throwing.
     *
     * @param type the enum
     * @param name the value sent by Betfair
     * @param <E> the enum type
     * @return the constant named {@code name}, or {@code null} if {@code name} is {@code null}, empty
     *         or unknown
     */
    public static <E extends Enum<E>> E valueOf(Class<E> type, String name) {
        // Betfair may send an empty string for no value: no warning
        if (name == null || name.isEmpty()) {
            return null;
        }
        try {
            return Enum.valueOf(type, name);
        } catch (IllegalArgumentException e) {
            LoggerFactory.getLogger(type).warn("Unknown {} value: {}", type.getSimpleName(), name);
            return null;
        }
    }
}
