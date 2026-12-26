// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

public class ApplicationKey {
    private final String mApplicationKey;

    public ApplicationKey(String appKey) {
        if (appKey == null) {
            throw new IllegalArgumentException("Application key cant be null");
        } else {
            mApplicationKey = appKey;
        }
    }
    
    public String getAppKey() {
        return mApplicationKey;
    }
}
