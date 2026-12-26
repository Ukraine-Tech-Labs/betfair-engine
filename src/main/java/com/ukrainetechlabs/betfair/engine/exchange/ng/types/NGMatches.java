// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The matches of one strategy on a runner.
 *
 * @see NGRunner#getMatchesByStrategy()
 * @since 6.0.3
 */
public class NGMatches {
    private List<NGMatch> matches = new ArrayList<>();

    private NGMatches() {
    }

    /**
     * {@return the matches, ordered by matched date}
     */
    public List<NGMatch> getMatches() {
        return matches == null ? Collections.emptyList() : Collections.unmodifiableList(matches);
    }
}
