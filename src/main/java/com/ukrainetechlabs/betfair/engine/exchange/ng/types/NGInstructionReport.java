// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Result of one instruction of an order request.
 *
 * @since 6.0.2
 */
public abstract class NGInstructionReport {
    private NGInstructionReportStatus status;
    private String errorCode;

    /**
     * Creates a report with the status {@link NGInstructionReportStatus#FAILURE}.
     */
    NGInstructionReport() {
    }

    /**
     * {@return the status of the instruction, or {@code null} if absent or unknown to this library}
     */
    public NGInstructionReportStatus getStatus() {
        return status;
    }

    /**
     * {@return why the instruction failed, a Betfair {@code InstructionReportErrorCode} such as
     * {@code INVALID_BET_SIZE}, or {@code null}} A String, not an enum, so that a code Betfair adds
     * later is kept.
     */
    public String getErrorCode() {
        return errorCode;
    }

    void clearStatus() {
        status = null;
    }

    /**
     * {@return whether the status is {@link NGInstructionReportStatus#SUCCESS}}
     */
    public boolean isSuccessfulReport() {
        return status == NGInstructionReportStatus.SUCCESS;
    }
}
