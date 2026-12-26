// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import okhttp3.OkHttpClient;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

/**
 * configure applies the whole configuration and keeps a copy of it.
 */
class EngineConfigTest {

    @AfterEach
    void backToDefault() {
        BetfairAPINGClient.configure(new EngineConfig());
    }

    @Test
    void aNewConfigHoldsTheDefaults() {
        EngineConfig config = BetfairAPINGClient.getConfig();

        assertEquals(0, config.getMaxConcurrentRequestsInFlight());
        assertEquals(0, config.getMaxPlaceInstructionsPerSecond());
        assertNull(config.getOkHttpClient());
    }

    @Test
    void configureKeepsACopy() {
        OkHttpClient http = new OkHttpClient();
        EngineConfig config = new EngineConfig()
                .maxConcurrentRequestsInFlight(3)
                .maxPlaceInstructionsPerSecond(1000)
                .okHttpClient(http);
        BetfairAPINGClient.configure(config);
        config.maxConcurrentRequestsInFlight(7);

        EngineConfig inForce = BetfairAPINGClient.getConfig();
        assertEquals(3, inForce.getMaxConcurrentRequestsInFlight());
        assertEquals(1000, inForce.getMaxPlaceInstructionsPerSecond());
        assertSame(http, inForce.getOkHttpClient());

        inForce.maxPlaceInstructionsPerSecond(5);
        assertEquals(1000, BetfairAPINGClient.getConfig().getMaxPlaceInstructionsPerSecond());
    }

    @Test
    void configureReplacesTheWholeConfiguration() {
        BetfairAPINGClient.configure(new EngineConfig().maxConcurrentRequestsInFlight(3).maxPlaceInstructionsPerSecond(1000));
        BetfairAPINGClient.configure(new EngineConfig().maxPlaceInstructionsPerSecond(500));

        assertEquals(0, BetfairAPINGClient.getConfig().getMaxConcurrentRequestsInFlight());
        assertEquals(500, BetfairAPINGClient.getConfig().getMaxPlaceInstructionsPerSecond());
    }

    @Test
    void negativeLimitsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> new EngineConfig().maxConcurrentRequestsInFlight(-1));
        assertThrows(IllegalArgumentException.class, () -> new EngineConfig().maxPlaceInstructionsPerSecond(-1));
    }
}
