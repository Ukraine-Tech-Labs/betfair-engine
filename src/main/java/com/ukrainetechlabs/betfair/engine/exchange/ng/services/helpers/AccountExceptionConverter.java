// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAccountingException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reads an error body of the Accounts API into an LAccountingException.
 */
public class AccountExceptionConverter {
    private static final Logger log = LoggerFactory.getLogger(AccountExceptionConverter.class);

    public static final AccountExceptionConverter INSTANCE = new AccountExceptionConverter();

    // LAccountingException carries its own adapter
    private static final Gson GSON = new Gson();

    /**
     * Reads an error body.
     *
     * @param json the error body
     * @return the exception, or {@code null} if the body is not an AccountAPINGException
     */
    public LAccountingException convert(String json) {
        try {
            // The raw text goes in as the "json" field, since only the adapter may set it
            JsonObject tree = JsonParser.parseString(json).getAsJsonObject();
            tree.addProperty("json", json);
            LAccountingException exception = GSON.fromJson(tree, LAccountingException.class);
            // Any JSON object reads into one; only a body Betfair marks as AccountAPINGException is
            if (exception.getDetail() == null || !"AccountAPINGException".equals(exception.getDetail().getExceptionname())) {
                return null;
            }
            return exception;
        } catch (JsonParseException | IllegalStateException e) {
            log.warn("Can't read LAccountingException from the error body - {}", json, e);
            return null;
        }
    }
}
