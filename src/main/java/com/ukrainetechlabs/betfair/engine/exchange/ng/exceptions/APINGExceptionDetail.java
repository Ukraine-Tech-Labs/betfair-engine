// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

/**
 * Details of an {@link LAPINGException}.
 *
 * @since 6.0.12
 */
public class APINGExceptionDetail implements java.io.Serializable {
    private static final long serialVersionUID = 20251008L;
    /** The name of the Betfair exception. */
    private String exceptionname;
    /** The Betfair exception. */
    private APINGException APINGException;

    /**
     * Creates empty details.
     */
    public APINGExceptionDetail() {
        exceptionname = "";
        APINGException = new APINGException();
    }

    /**
     * {@return the name of the Betfair exception, {@code APINGException}, or an empty string}
     */
    public String getExceptionname() {
        return exceptionname;
    }

    /**
     * Sets the name of the Betfair exception.
     *
     * @param exceptionname the name
     */
    void setExceptionname(String exceptionname) {
        this.exceptionname = exceptionname;
    }

    /**
     * {@return the Betfair exception}
     */
    public APINGException getAPINGException() {
        return APINGException;
    }

    /**
     * Sets the Betfair exception.
     *
     * @param e the exception
     * @since 6.0.13
     */
    void setAPINGException(APINGException e) {
        this.APINGException = e;
    }
}
