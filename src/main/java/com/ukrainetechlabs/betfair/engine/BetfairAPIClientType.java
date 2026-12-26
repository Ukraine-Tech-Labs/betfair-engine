// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine;

import com.ukrainetechlabs.betfair.engine.exchange.ng.BetfairAPINGClient;
import com.ukrainetechlabs.betfair.engine.exchange.stream.BetfairAPIStreamClient;
import com.ukrainetechlabs.betfair.engine.games.BetfairAPIGamesClient;

/**
 * Betfair API client types.
 * <p>
 * Each value creates a client of its type. Only the Exchange API-NG client is implemented. The
 * Stream and Games clients are placeholders.
 *
 * @see IBetfairAPI
 * @since 6.0.2
 */
public enum BetfairAPIClientType {
    /**
     * Exchange API-NG client, a {@link BetfairAPINGClient}.
     */
    BETFAIR_EXCHANGE_NG_API_CLIENT {
        @Override
        public IBetfairAPI create() {
            return new BetfairAPINGClient();
        }
    },
    /**
     * Exchange Stream API client. Not implemented: {@link #create()} throws
     * {@link UnsupportedOperationException}.
     */
    BETFAIR_EXCHANGE_STREAM_API_CLIENT {
        @Override
        public IBetfairAPI create() {
            return new BetfairAPIStreamClient();
        }
    },
    /**
     * Games API client. Not implemented: {@link #create()} throws
     * {@link UnsupportedOperationException}.
     */
    BETFAIR_GAMES_API_CLIENT {
        @Override
        public IBetfairAPI create() {
            return new BetfairAPIGamesClient();
        }
    };

    /**
     * Creates a client of this type.
     * <p>
     * The Exchange API-NG client is created without an application key or a session token, for
     * the {@link com.ukrainetechlabs.betfair.engine.exchange.ng.ExchangeJurisdiction#INTERNATIONAL
     * INTERNATIONAL} exchange. To get a logged-in client, use the {@code login*} methods of
     * {@link BetfairAPINGClient} instead.
     *
     * @return a new client
     * @throws UnsupportedOperationException if this client type is not implemented
     */
    public abstract IBetfairAPI create();
}
