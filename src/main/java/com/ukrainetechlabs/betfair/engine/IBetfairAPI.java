// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Common supertype of all Betfair API clients.
 *
 * @see BetfairAPIClientType
 * @since 6.0.2
 */
public interface IBetfairAPI {

    /**
     * {@return the version of this library, for example {@code "6.0.31"}, or {@code "unknown"} if
     * the version resource is missing from the jar}
     * <p>
     * It is static: call it as {@code IBetfairAPI.getLibraryVersion()}, no client needed.
     *
     * @since 6.0.31
     */
    static String getLibraryVersion() {
        // version.properties is filled from pom.xml <version> at build time (Maven resource filtering).
        // Unlike the jar manifest (Package.getImplementationVersion()), a resource is also found when the
        // jar is on the module path or packed into an Android APK.
        // Absolute path: R8 may move this class to another package, a relative lookup would then miss the file.
        try (InputStream in = IBetfairAPI.class.getResourceAsStream("/com/ukrainetechlabs/betfair/engine/version.properties")) {
            if (in != null) {
                Properties props = new Properties();
                props.load(in);
                return props.getProperty("version", "unknown");
            }
        } catch (IOException e) {
            // fall through to "unknown"
        }
        return "unknown";
    }
}
