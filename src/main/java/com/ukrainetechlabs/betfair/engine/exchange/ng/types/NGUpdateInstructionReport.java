// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Result of an update instruction.
 *
 * @since 6.0.2
 */
public class NGUpdateInstructionReport extends NGInstructionReport {
    // An empty instruction stands in when Betfair omits it
    private NGUpdateInstruction instruction = new NGUpdateInstruction();

    private NGUpdateInstructionReport() {
    }

    /**
     * {@return the instruction, as Betfair returns it} Empty if Betfair did not send it. A copy:
     * changing it does not change this report.
     */
    public NGUpdateInstruction getInstruction() {
        return instruction == null ? null : new NGUpdateInstruction(instruction);
    }
}
