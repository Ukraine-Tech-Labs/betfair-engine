// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.scores;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGRaceDetails;

import java.util.List;

/**
 * The JSON-RPC answer of listRaceDetails, as the Scores API sends it. The race details are its
 * {@code result} member; the envelope stays inside the engine.
 */
public final class ListRaceDetailsEnvelope {
    private List<NGRaceDetails> result;

    private ListRaceDetailsEnvelope() {
    }

    public List<NGRaceDetails> getResult() {
        return result;
    }
}
