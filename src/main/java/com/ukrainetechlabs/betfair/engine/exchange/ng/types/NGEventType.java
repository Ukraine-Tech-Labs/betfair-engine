// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * An event type, that is a sport, for example soccer.
 *
 * @since 6.0.2
 */
public class NGEventType {
    private String id;
    private String name;

    private NGEventType() {
    }

    /**
     * {@return the event type id}
     *
     * @since 6.0.39
     */
    public String getId() {
        return id;
    }

    /**
     * {@return the event type name}
     */
    public String getName() {
        return name;
    }
}
