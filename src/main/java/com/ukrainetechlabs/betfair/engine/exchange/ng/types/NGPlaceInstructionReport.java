// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * Result of a place instruction.
 *
 * @since 6.0.2
 */
public class NGPlaceInstructionReport extends NGInstructionReport {
    private NGOrderStatus orderStatus;
    // An empty instruction stands in when Betfair omits it
    private NGPlaceInstruction instruction = new NGPlaceInstruction();
    // As received; absent or empty for an instruction that failed
    private String betId;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String placedDate;
    private transient LocalDateTime placedDateParsed;
    private double averagePriceMatched;
    private double sizeMatched;

    private NGPlaceInstructionReport() {
    }

    /**
     * {@return the instruction, as Betfair returns it} Empty if Betfair did not send it. A copy:
     * changing it does not change this report.
     */
    public NGPlaceInstruction getInstruction() {
        if (instruction == null) {
            return null;
        }
        NGPlaceInstruction copy = new NGPlaceInstruction(instruction);
        // The other two orders have no setters, so they can be shared
        NGLimitOrder order = instruction.getLimitOrder();
        copy.setLimitOrder(order == null ? null : new NGLimitOrder(order));
        return copy;
    }

    /**
     * {@return the execution state of the new bet, or {@code null} if the instruction failed}
     */
    public NGOrderStatus getOrderStatus() {
        return orderStatus;
    }

    /**
     * {@return the id of the new bet, or {@code null} if the instruction failed}
     *
     * @since 6.0.39
     */
    public String getBetId() {
        return betId;
    }

    /**
     * {@return when the bet was placed, or {@code null}}
     */
    public LocalDateTime getPlacedDate() {
        if (placedDateParsed == null) {
            placedDateParsed = DatesTools.parseISOString(placedDate);
        }
        return placedDateParsed;
    }

    /**
     * {@return the average matched price}
     */
    public double getAveragePriceMatched() {
        return averagePriceMatched;
    }

    /**
     * {@return the matched amount}
     */
    public double getSizeMatched() {
        return sizeMatched;
    }
}
