// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGLogoutStatus;

/**
 * Result of a logout call.
 *
 * @since 6.0.2
 */
public class NGLogoutResponse {
    private String token;
    private String product;
    private String error;
    private NGLogoutStatus status;

    private NGLogoutResponse() {
    }

    /**
     * {@return why the logout failed, or {@code null}}
     *
     * @since 6.0.22
     */
    public String getError() {
        return error;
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
     * {@return the status of the logout, or {@code null} if absent or unknown to this library}
     */
    public NGLogoutStatus getStatus() {
        return status;
    }

    /**
     * {@return whether the status is {@link NGLogoutStatus#SUCCESS}}
     */
    public boolean isSuccess() {
        return status == NGLogoutStatus.SUCCESS;
    }
}
