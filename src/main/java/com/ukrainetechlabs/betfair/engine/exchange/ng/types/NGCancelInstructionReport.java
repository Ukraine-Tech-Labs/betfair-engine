// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * Result of a cancel instruction.
 *
 * @since 6.0.2
 */
public class NGCancelInstructionReport extends NGInstructionReport {
    // An empty instruction stands in when Betfair omits it
    private NGCancelInstruction instruction = new NGCancelInstruction();
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String cancelledDate;
    private transient LocalDateTime cancelledDateParsed;
    private double sizeCancelled;

    NGCancelInstructionReport() {
    }

    // A replace report without its cancel report shows this one: nothing set at all
    static NGCancelInstructionReport absent() {
        NGCancelInstructionReport report = new NGCancelInstructionReport();
        report.instruction = null;
        report.clearStatus();
        return report;
    }

    /**
     * {@return the instruction, as Betfair returns it} Empty if Betfair did not send it, {@code
     * null} in the report a replace report holds when Betfair sent none. A copy: changing it does
     * not change this report.
     */
    public NGCancelInstruction getInstruction() {
        return instruction == null ? null : new NGCancelInstruction(instruction);
    }

    /**
     * {@return when the bet was cancelled, or {@code null}}
     */
    public LocalDateTime getCancelledDate() {
        if (cancelledDateParsed == null) {
            cancelledDateParsed = DatesTools.parseISOString(cancelledDate);
        }
        return cancelledDateParsed;
    }

    /**
     * {@return the cancelled amount}
     */
    public double getSizeCancelled() {
        return sizeCancelled;
    }
}
