// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

import com.google.gson.annotations.JsonAdapter;
import java.io.IOException;

/**
 * Thrown when Betfair rejects a Betting API call with an {@code APINGException}.
 * <p>
 * The message is the error code, its details if any and the fault string, for example {@code
 * TOO_MANY_REQUESTS (ANGX-0008)}. Each part is also at hand: the code in {@code
 * getDetail().getAPINGException().getErrorCode()}, such as {@code INVALID_SESSION_INFORMATION} or
 * {@code TOO_MANY_REQUESTS}, and the fault string in {@link #getFaultString()}.
 *
 * @since 6.0.12
 */
// Only the adapter fills it in: the setters are package-private, so callers cannot change it
@JsonAdapter(value = LAPINGExceptionAdapter.class, nullSafe = false)
public class LAPINGException extends IOException implements java.io.Serializable {
    private static final long serialVersionUID = 20251008L;
    /** The fault code. */
    private String faultcode;
    /** The fault string. */
    private String faultstring;
    /** The details of the error. */
    private APINGExceptionDetail detail;
    /** The error as Betfair sent it, in JSON. */
    private String json;

    /**
     * Creates an exception with empty details.
     */
    public LAPINGException() {
        detail = new APINGExceptionDetail();
    }

    /**
     * {@return the error code, its details and the fault string, or {@code null} if Betfair sent
     * none of them}
     */
    @Override
    public String getMessage() {
        APINGException e = detail != null ? detail.getAPINGException() : null;
        return ErrorMessage.of(e != null ? e.getErrorCode() : null, e != null ? e.getErrorDetails() : null,
                faultstring);
    }

    /**
     * {@return the fault code, for example {@code Client}}
     *
     * @since 6.0.49
     */
    public String getFaultCode() {
        return faultcode;
    }

    /**
     * Sets the fault code.
     *
     * @param faultcode the fault code
     */
    void setFaultCode(String faultcode) {
        this.faultcode = faultcode;
    }

    /**
     * {@return the fault string, a Betfair code such as {@code ANGX-0002}}
     *
     * @since 6.0.49
     */
    public String getFaultString() {
        return faultstring;
    }

    /**
     * Sets the fault string.
     *
     * @param faultstring the fault string
     */
    void setFaultString(String faultstring) {
        this.faultstring = faultstring;
    }

    /**
     * {@return the details of the error}
     */
    public APINGExceptionDetail getDetail() {
        return detail;
    }

    /**
     * Sets the details of the error.
     *
     * @param detail the details
     */
    void setDetail(APINGExceptionDetail detail) {
        this.detail = detail;
    }

    /**
     * {@return the error as Betfair sent it, in JSON}
     */
    public String getJson() {
        return json;
    }

    /**
     * Sets the error as Betfair sent it.
     *
     * @param json the JSON
     */
    void setJson(String json) {
        this.json = json;
    }
}
