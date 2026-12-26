// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

/**
 * AccountAPINGException json representation
 * 
 * {
 *  "detail":{
 *               "AccountAPINGException": {
 *                                           "errorDetails":"","errorCode":"INVALID_SESSION_INFORMATION","requestUUID":"null"
 *                                        },
 *                "exceptionname":"AccountAPINGException"
 *            },
 *  "faultcode":"Client",
 *  "faultstring":"AANGX-0002"
 * }
 */

/**
 * The {@code AccountAPINGException} object of a Betfair error.
 *
 * @since 6.0.12
 */
public class AccountAPINGException implements java.io.Serializable {
    private static final long serialVersionUID = 20251008L;
    /** More details on the error. */
    private String errorDetails = "";
    /** The error code. */
    private String errorCode = "";
    /** The id Betfair gave the request. */
    private String requestUUID = "";

    /**
     * Creates an object with empty values.
     */
    public AccountAPINGException() {
    }

    /**
     * {@return more details on the error, or an empty string}
     */
    public String getErrorDetails() {
        return errorDetails;
    }

    /**
     * Sets the error details.
     *
     * @param errorDetails the details
     */
    void setErrorDetails(String errorDetails) {
        this.errorDetails = errorDetails;
    }

    /**
     * {@return the error code, for example {@code INVALID_SESSION_INFORMATION}, or an empty string}
     */
    public String getErrorCode() {
        return errorCode;
    }

    /**
     * Sets the error code.
     *
     * @param errorCode the error code
     */
    void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    /**
     * {@return the id Betfair gave the request, to quote to Betfair support}
     */
    public String getRequestUUID() {
        return requestUUID;
    }

    /**
     * Sets the request id.
     *
     * @param requestUUID the id
     */
    void setRequestUUID(String requestUUID) {
        this.requestUUID = requestUUID;
    }
}
