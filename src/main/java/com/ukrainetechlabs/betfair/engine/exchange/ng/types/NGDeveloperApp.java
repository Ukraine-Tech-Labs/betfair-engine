// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * An application of a developer, with its versions and their application keys.
 *
 * @since 6.0.14
 */
public class NGDeveloperApp {
    private String appName;
    private long appId;
    private List<NGDeveloperAppVersion> appVersions = new ArrayList<>();

    private NGDeveloperApp() {
    }

    /**
     * {@return the unique name of the application}
     */
    public String getAppName() {
        return appName;
    }

    /**
     * {@return the unique id of the application}
     */
    public long getAppId() {
        return appId;
    }

    /**
     * {@return the versions of the application, with their application keys} The live key and the
     * delayed key are two versions.
     */
    public List<NGDeveloperAppVersion> getAppVersions() {
        return appVersions == null ? Collections.emptyList() : Collections.unmodifiableList(appVersions);
    }
}
