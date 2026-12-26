// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginResponse;

/**
 * Thrown when Betfair refuses a login.
 *
 * @since 6.0.12
 */
public class LoginException extends Exception implements java.io.Serializable {
    private static final long serialVersionUID = 20251008L;

    private transient final NGLoginResponse mNGLoginResponse;

    /**
     * Creates the exception.
     *
     * @param response the login response
     */
    public LoginException(NGLoginResponse response) {
        super();
        mNGLoginResponse = response;
    }

    /**
     * Creates the exception.
     *
     * @param message the message
     * @param cause the cause
     * @param response the login response
     */
    public LoginException(String message, Throwable cause, NGLoginResponse response) {
        super(message, cause);
        mNGLoginResponse = response;
    }

    /**
     * Creates the exception.
     *
     * @param message the message
     * @param response the login response
     */
    public LoginException(String message, NGLoginResponse response) {
        super(message);
        mNGLoginResponse = response;
    }

    /**
     * Creates the exception.
     *
     * @param cause the cause
     * @param response the login response
     */
    public LoginException(Throwable cause, NGLoginResponse response) {
        super(cause);
        mNGLoginResponse = response;
    }

    /**
     * {@return the login response, with the error that tells why the login failed} {@code null}
     * after the exception is deserialized.
     */
    public NGLoginResponse getResponse() {
        return mNGLoginResponse;
    }

    @Override
    public String toString() {
        return "LoginException{" +
                "message=" + getMessage() + ", response=" + mNGLoginResponse + '}';
    }
}
