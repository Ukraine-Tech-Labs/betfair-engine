// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

/**
 * Result of a login: one of {@link NGLoginInteractiveResponse}, {@link NGLoginNonInteractiveResponse}
 * or {@link NGLoginInteractiveDesktopResponse}. Betfair has no common type for them: each has the
 * fields its own login returns.
 *
 * @since 6.0.2
 */
public abstract class NGLoginResponse {

    /**
     * Creates a response.
     */
    NGLoginResponse() {
    }
}
