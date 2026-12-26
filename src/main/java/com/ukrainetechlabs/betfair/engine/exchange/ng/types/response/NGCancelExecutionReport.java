// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCancelInstructionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGInstructionReport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Response of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#cancelOrders(NGCancelOrdersRequest)}:
 * the result of the cancel request and of each instruction.
 *
 * @since 6.0.2
 */
public class NGCancelExecutionReport extends NGExecutionReport {
    private List<NGCancelInstructionReport> instructionReports = new ArrayList<>();

    private NGCancelExecutionReport() {
    }

    @Override
    public List<NGInstructionReport> getInstructionReports() {
        return instructionReports == null ? Collections.emptyList() : Collections.unmodifiableList(instructionReports);
    }
}
