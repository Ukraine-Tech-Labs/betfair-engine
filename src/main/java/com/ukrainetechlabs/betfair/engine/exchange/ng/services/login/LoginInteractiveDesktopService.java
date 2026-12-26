// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.login;

import com.google.gson.JsonObject;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginInteractiveDesktopResponse;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/**
 * Reads the form the Betfair login page posts to the redirect URL. It makes no network call.
 */
public class LoginInteractiveDesktopService extends SuperService {

    /**
     * {@return the answer in the form}
     *
     * @param postBody the URL-encoded body of the form; parameters other than the documented ones
     *                 are ignored, and the first of repeated ones is kept
     * @throws IllegalArgumentException if the body is not valid URL-encoded data
     */
    public NGLoginInteractiveDesktopResponse readLogin(String postBody) {
        JsonObject fields = new JsonObject();
        for (String pair : postBody.split("&")) {
            int eq = pair.indexOf('=');
            String name = decode(eq < 0 ? pair : pair.substring(0, eq));
            String value = eq < 0 ? "" : decode(pair.substring(eq + 1));
            if (!fields.has(name)) {
                fields.addProperty(name, value);
            }
        }
        return gson().fromJson(fields, NGLoginInteractiveDesktopResponse.class);
    }

    // The overload with a Charset needs Android API 33
    private static String decode(String s) {
        try {
            return URLDecoder.decode(s, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }
}
