// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

/**
 * Details of an {@link LAccountingException}.
 *
 * @since 6.0.12
 */
public class AccountExceptionDetail implements java.io.Serializable {
    private static final long serialVersionUID = 20251008L;
    /** The name of the Betfair exception. */
    private String exceptionname;
    /** The Betfair exception. */
    private AccountAPINGException AccountAPINGException;

    /**
     * Creates empty details.
     */
    public AccountExceptionDetail() {
        exceptionname = "";
        AccountAPINGException = new AccountAPINGException();
    }

    /**
     * {@return the name of the Betfair exception, {@code AccountAPINGException}, or an empty
     * string}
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
    public AccountAPINGException getAccountAPINGException() {
        return AccountAPINGException;
    }

    /**
     * Sets the Betfair exception.
     *
     * @param e the exception
     */
    void setAccountAPINGException(AccountAPINGException e) {
        this.AccountAPINGException = e;
    }
}
