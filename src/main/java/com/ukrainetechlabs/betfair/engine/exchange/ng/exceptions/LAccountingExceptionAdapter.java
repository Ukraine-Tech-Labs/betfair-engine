// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/**
 * Gson adapter for {@link LAccountingException}, in the format of Betfair errors.
 *
 * @since 6.0.2
 */
final class LAccountingExceptionAdapter extends TypeAdapter<LAccountingException> {

    /**
     * Creates an adapter.
     */
    public LAccountingExceptionAdapter() {
    }

    @Override
    public void write(JsonWriter out, LAccountingException value) throws IOException {
        out.beginObject();
        out.name("faultcode").value(value.getFaultCode());
        out.name("faultstring").value(value.getFaultString());
        out.name("detail");
        out.beginObject();
        out.name("exceptionname").value(value.getDetail().getExceptionname());
        out.name("AccountAPINGException");
        out.beginObject();
        AccountAPINGException accountAPINGException = value.getDetail().getAccountAPINGException();
        out.name("errorCode").value(accountAPINGException.getErrorCode());
        out.name("errorDetails").value(accountAPINGException.getErrorDetails());
        out.name("requestUUID").value(accountAPINGException.getRequestUUID());
        out.endObject();
        out.endObject();
        out.name("json").value(value.getJson());
        out.endObject();
    }

    @Override
    public LAccountingException read(JsonReader in) throws IOException {
        LAccountingException exception = new LAccountingException();
        in.beginObject();
        while (in.hasNext()) {
            String name = in.nextName();
            switch (name) {
                case "faultcode":
                    exception.setFaultCode(in.nextString());
                    break;
                case "faultstring":
                    exception.setFaultString(in.nextString());
                    break;
                case "detail":
                    exception.setDetail(parseDetail(in));
                    break;
                case "json":
                    exception.setJson(in.nextString());
                    break;
                default:
                    in.skipValue();
            }
        }
        in.endObject();
        return exception;
    }

    private AccountExceptionDetail parseDetail(JsonReader in) throws IOException {
        AccountExceptionDetail detail = new AccountExceptionDetail();
        in.beginObject();
        while (in.hasNext()) {
            String name = in.nextName();
            switch (name) {
                case "exceptionname":
                    detail.setExceptionname(in.nextString());
                    break;
                case "AccountAPINGException":
                    detail.setAccountAPINGException(parseAccountAPINGException(in));
                    break;
                default:
                    in.skipValue();
            }
        }
        in.endObject();
        return detail;
    }

    private AccountAPINGException parseAccountAPINGException(JsonReader in) throws IOException {
        AccountAPINGException accountAPINGException = new AccountAPINGException();
        in.beginObject();
        while (in.hasNext()) {
            switch (in.nextName()) {
                case "errorCode":
                    accountAPINGException.setErrorCode(in.nextString());
                    break;
                case "errorDetails":
                    accountAPINGException.setErrorDetails(in.nextString());
                    break;
                case "requestUUID":
                    accountAPINGException.setRequestUUID(in.nextString());
                    break;
                default:
                    in.skipValue();
            }
        }
        in.endObject();
        return accountAPINGException;
    }
}
