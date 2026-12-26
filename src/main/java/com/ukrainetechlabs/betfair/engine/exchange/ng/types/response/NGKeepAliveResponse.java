// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGKeepAliveStatus;

/**
 * Result of a keep-alive call.
 * <p>
 * A Betfair session ends after a time set by the jurisdiction, whatever the API activity. Call
 * keep-alive before then to extend it.
 *
 * @since 6.0.2
 */
public class NGKeepAliveResponse {

    private String token;
    private String product;
    private String error;
    private NGKeepAliveStatus status;

    private NGKeepAliveResponse() {
    }

    /**
     * {@return why the keep-alive failed, or {@code null}}
     *
     * @since 6.0.22
     */
    public String getError() {
        return error;
    }

    /**
     * {@return the status of the keep-alive, or {@code null} if absent or unknown to this library}
     */
    public NGKeepAliveStatus getStatus() {
        return status;
    }

    /**
     * {@return the session token, as Betfair echoes it from the request, or {@code null}}
     *
     * @since 6.0.22
     */
    public String getToken() {
        return token;
    }

    /**
     * {@return the application key, as Betfair echoes it from the request, or {@code null}}
     *
     * @since 6.0.22
     */
    public String getProduct() {
        return product;
    }

    /**
     * {@return whether the status is {@link NGKeepAliveStatus#SUCCESS}}
     */
    public boolean isSuccessfulKeepAlive() {
        return status == NGKeepAliveStatus.SUCCESS;
    }
}
