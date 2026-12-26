// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import java.util.List;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGInstructionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGExecutionReportStatus;

/**
 * Result of an order request: the status of the request and the reports of its instructions.
 *
 * @since 6.0.2
 */
public abstract class NGExecutionReport {
    private NGExecutionReportStatus status;
    private String errorCode;
    private String customerRef;
    // As received, e.g. "1.234567890"
    private String marketId;

    /**
     * Creates a report with the status {@link NGExecutionReportStatus#FAILURE}.
     */
    NGExecutionReport() {
    }

    /**
     * {@return the market id, for example {@code 1.234567890}}
     *
     * @since 6.0.39
     */
    public String getMarketId() {
        return marketId;
    }

    /**
     * {@return the status of the request, or {@code null} if absent or unknown to this library}
     */
    public NGExecutionReportStatus getStatus() {
        return status;
    }

    /**
     * {@return why the request failed, a Betfair {@code ExecutionReportErrorCode} such as {@code
     * INSUFFICIENT_FUNDS}, or {@code null}} A String, not an enum, so that a code Betfair adds later
     * is kept.
     */
    public String getErrorCode() {
        return errorCode;
    }

    /**
     * {@return the customer reference of the request, or {@code null}}
     */
    public String getCustomerRef() {
        return customerRef;
    }

    // Each report keeps its own typed list, so the JSON reader knows which report class to build;
    // this exposes that list through the common base type.
    /**
     * {@return the reports of the instructions, in the order of the instructions}
     */
    public abstract List<NGInstructionReport> getInstructionReports();

    /**
     * {@return whether the status is {@link NGExecutionReportStatus#SUCCESS}}
     */
    public boolean isSuccessfulReport() {
        return status == NGExecutionReportStatus.SUCCESS;
    }
}
