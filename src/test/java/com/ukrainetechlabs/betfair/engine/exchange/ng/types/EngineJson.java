// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.google.gson.Gson;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;

import java.lang.reflect.Field;

/**
 * The Gson of the services, with the type adapters of the engine, for the tests that read and
 * write the NG types as Betfair sends them.
 */
final class EngineJson {

    static final Gson GSON = engineGson();

    private EngineJson() {
    }

    private static Gson engineGson() {
        try {
            Field field = SuperService.class.getDeclaredField("GSON");
            field.setAccessible(true);
            return (Gson) field.get(null);
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
    }

    /** Reads JSON written with single quotes, to keep it readable in Java strings. */
    static <T> T read(String json, Class<T> type) {
        return GSON.fromJson(json.replace('\'', '"'), type);
    }
}
