// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGInstructionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGPlaceInstructionReport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Response of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#placeOrders(NGPlaceOrdersRequest)}:
 * the result of the place request and of each instruction.
 *
 * @since 6.0.2
 */
public class NGPlaceExecutionReport extends NGExecutionReport {
    private List<NGPlaceInstructionReport> instructionReports = new ArrayList<>();

    private NGPlaceExecutionReport() {
    }

    @Override
    public List<NGInstructionReport> getInstructionReports() {
        return instructionReports == null ? Collections.emptyList() : Collections.unmodifiableList(instructionReports);
    }
}
