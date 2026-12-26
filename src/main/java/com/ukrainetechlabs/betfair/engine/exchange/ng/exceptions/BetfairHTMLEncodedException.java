// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

import java.io.IOException;

import okhttp3.MediaType;

/**
 * Thrown when Betfair answers an API call with an HTML page instead of JSON, for example during
 * maintenance.
 *
 * @since 6.0.12
 */
public class BetfairHTMLEncodedException extends IOException implements java.io.Serializable {
    private static final long serialVersionUID = 20251008L;
    /** The HTTP status code. */
    private final int faultCode;
    /** The message. */
    private final String faultString;
    /** The body of the response. */
    private final String HtmlDetails;
    private transient final MediaType mediaType;

    /**
     * Creates the exception.
     *
     * @param fc the HTTP status code
     * @param mt the media type of the response, or {@code null}
     * @param fs the message
     * @param html the body of the response
     */
    public BetfairHTMLEncodedException(int fc, MediaType mt, String fs, String html) {
        faultCode = fc;
        mediaType = mt;
        faultString = fs;
        HtmlDetails = html;
    }

    /**
     * {@return the media type of the response, or {@code null}} Not kept when the exception is
     * serialized.
     */
    public MediaType getMediaType() {
        return mediaType;
    }

    /**
     * {@return the HTTP status code}
     */
    public int getFaultCode() {
        return faultCode;
    }

    /**
     * {@return the message}
     */
    public String getFaultString() {
        return faultString;
    }

    /**
     * {@return the body of the response}
     */
    public String getHtmlDetails() {
        return HtmlDetails;
    }
}
