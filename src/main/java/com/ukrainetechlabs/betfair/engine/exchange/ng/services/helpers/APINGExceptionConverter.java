// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAPINGException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reads an error body of the Betting API into an LAPINGException.
 */
public class APINGExceptionConverter {
    private static final Logger log = LoggerFactory.getLogger(APINGExceptionConverter.class);

    public static final APINGExceptionConverter INSTANCE = new APINGExceptionConverter();

    // LAPINGException carries its own adapter
    private static final Gson GSON = new Gson();

    /**
     * Reads an error body.
     *
     * @param json the error body
     * @return the exception, or {@code null} if the body is not an APINGException
     */
    public LAPINGException convert(String json) {
        try {
            // The raw text goes in as the "json" field, since only the adapter may set it
            JsonObject tree = JsonParser.parseString(json).getAsJsonObject();
            tree.addProperty("json", json);
            LAPINGException exception = GSON.fromJson(tree, LAPINGException.class);
            // Any JSON object reads into one; only a body Betfair marks as APINGException is
            if (exception.getDetail() == null || !"APINGException".equals(exception.getDetail().getExceptionname())) {
                return null;
            }
            return exception;
        } catch (JsonParseException | IllegalStateException e) {
            log.warn("Can't read LAPINGException from the error body - {}", json, e);
            return null;
        }
    }
}
