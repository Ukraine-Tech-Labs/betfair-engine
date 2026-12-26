// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A competition, for example a football league.
 *
 * @since 6.0.2
 */
public class NGCompetition {
    private String id;
    private String name;

    private NGCompetition() {
    }

    /**
     * {@return the competition id}
     *
     * @since 6.0.39
     */
    public String getId() {
        return id;
    }

    /**
     * {@return the competition name}
     */
    public String getName() {
        return name;
    }
}
