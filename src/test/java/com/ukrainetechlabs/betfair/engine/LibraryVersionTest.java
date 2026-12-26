// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LibraryVersionTest {

    @Test
    void versionComesFromPomViaResourceFiltering() {
        String version = IBetfairAPI.getLibraryVersion();
        // "unknown" = resource missing; "${...}" = Maven filtering did not run
        assertTrue(version.matches("\\d+\\.\\d+\\.\\d+.*"), "unexpected version: " + version);
    }
}
