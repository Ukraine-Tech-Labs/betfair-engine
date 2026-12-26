// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IAccountsAPI#createDeveloperAppKeys(NGCreateDeveloperAppKeysRequest)}.
 *
 * @since 6.0.14
 */
public class NGCreateDeveloperAppKeysRequest {
    private String appName;

    /**
     * Creates an empty request.
     */
    public NGCreateDeveloperAppKeysRequest() {
    }

    /**
     * {@return the name of the application}
     */
    public String getAppName() {
        return appName;
    }

    /**
     * Sets the name of the application. It must be unique and must not contain the username of the
     * account. Betfair requires it.
     *
     * @param appName the name
     */
    public void setAppName(String appName) {
        this.appName = appName;
    }
}
