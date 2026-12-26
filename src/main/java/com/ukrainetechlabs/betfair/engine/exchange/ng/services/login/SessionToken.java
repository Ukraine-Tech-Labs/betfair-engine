// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.login;

public class SessionToken {
    private final String mSessionToken;

    public SessionToken(String token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token key cant be null");
        } else {
            mSessionToken = token;
        }
    }
    
    public String getToken() {
        return mSessionToken;
    }
}
