// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Result of a replace instruction: the result of the cancel and the result of the new bet.
 *
 * @since 6.0.2
 */
public class NGReplaceInstructionReport extends NGInstructionReport {
    private NGPlaceInstructionReport placeInstructionReport;
    private NGCancelInstructionReport cancelInstructionReport = NGCancelInstructionReport.absent();

    private NGReplaceInstructionReport() {
    }

    /**
     * {@return the result of the cancel} If Betfair did not send it, a report with a {@code null}
     * status and a {@code null} instruction.
     */
    public NGCancelInstructionReport getCancelInstructionReport() {
        return cancelInstructionReport;
    }

    /**
     * {@return the result of the new bet, or {@code null}}
     */
    public NGPlaceInstructionReport getPlaceInstructionReport() {
        return placeInstructionReport;
    }
}
