// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Key line of a market: the main line of a handicap or total market, given as runners and their
 * handicaps.
 *
 * @since 6.0.3
 */
public class NGKeyLineDescription {
    private List<NGKeyLineSelection> keyLine = new ArrayList<>();

    private NGKeyLineDescription() {
    }

    /**
     * {@return the runners of the key line, with their handicaps}
     */
    public List<NGKeyLineSelection> getKeyLine() {
        return keyLine == null ? Collections.emptyList() : Collections.unmodifiableList(keyLine);
    }
}
