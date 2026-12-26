// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/**
 * Gson adapter for {@link LAPINGException}, in the format of Betfair errors.
 *
 * @since 6.0.2
 */
final class LAPINGExceptionAdapter extends TypeAdapter<LAPINGException> {

    /**
     * Creates an adapter.
     */
    public LAPINGExceptionAdapter() {
    }

    @Override
    public void write(JsonWriter out, LAPINGException value) throws IOException {
        out.beginObject();
        out.name("faultcode").value(value.getFaultCode());
        out.name("faultstring").value(value.getFaultString());
        out.name("detail");
        out.beginObject();
        out.name("exceptionname").value(value.getDetail().getExceptionname());
        out.name("APINGException");
        out.beginObject();
        APINGException aping = value.getDetail().getAPINGException();
        out.name("errorCode").value(aping.getErrorCode());
        out.name("errorDetails").value(aping.getErrorDetails());
        out.name("requestUUID").value(aping.getRequestUUID());
        out.endObject();
        out.endObject();
        out.name("json").value(value.getJson());
        out.endObject();
    }

    @Override
    public LAPINGException read(JsonReader in) throws IOException {
        LAPINGException exception = new LAPINGException();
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

    private APINGExceptionDetail parseDetail(JsonReader in) throws IOException {
        APINGExceptionDetail detail = new APINGExceptionDetail();
        in.beginObject();
        while (in.hasNext()) {
            String name = in.nextName();
            switch (name) {
                case "exceptionname":
                    detail.setExceptionname(in.nextString());
                    break;
                case "APINGException":
                    detail.setAPINGException(parseAPINGException(in));
                    break;
                default:
                    in.skipValue();
            }
        }
        in.endObject();
        return detail;
    }

    private APINGException parseAPINGException(JsonReader in) throws IOException {
        APINGException aping = new APINGException();
        in.beginObject();
        while (in.hasNext()) {
            switch (in.nextName()) {
                case "errorCode":
                    aping.setErrorCode(in.nextString());
                    break;
                case "errorDetails":
                    aping.setErrorDetails(in.nextString());
                    break;
                case "requestUUID":
                    aping.setRequestUUID(in.nextString());
                    break;
                default:
                    in.skipValue();
            }
        }
        in.endObject();
        return aping;
    }
}
