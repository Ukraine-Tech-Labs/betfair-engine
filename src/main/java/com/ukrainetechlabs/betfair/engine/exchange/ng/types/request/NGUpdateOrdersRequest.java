// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGUpdateInstruction;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#updateOrders(NGUpdateOrdersRequest)}:
 * update instructions for one market.
 *
 * @since 6.0.2
 */
public class NGUpdateOrdersRequest {
    private List<NGUpdateInstruction> instructions;
    // As sent, e.g. "1.234567890": the exchange id, a dot, then the market id
    private String marketId;
    private String customerRef;

    {
        instructions = new ArrayList<>(1);
    }

    /**
     * Creates a request for a market. Betfair requires {@code marketId}.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @since 6.0.39
     */
    public NGUpdateOrdersRequest(String marketId) {
        this.marketId = marketId;
    }

    /**
     * Adds an instruction. Betfair requires {@code instructions}.
     *
     * @param instruction the instruction
     * @since 6.0.26
     */
    public void addInstruction(NGUpdateInstruction instruction) {
        instructions.add(instruction);
    }
    /**
     * Adds instructions. Betfair requires {@code instructions}.
     *
     * @param instructionList the instructions
     * @since 6.0.40
     */
    public void addInstructions(Collection<NGUpdateInstruction> instructionList) {
        instructions.addAll(instructionList);
    }

    /**
     * {@return the instructions}
     *
     * @since 6.0.26
     */
    public List<NGUpdateInstruction> getInstructions() {
        return Collections.unmodifiableList(instructions);
    }

    /**
     * {@return the market id, for example {@code 1.234567890}}
     */
    public String getMarketId() {
        return marketId;
    }

    /**
     * Sets the market id. Betfair requires it.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @since 6.0.39
     */
    public void setMarketId(String marketId) {
        this.marketId = marketId;
    }

    /**
     * {@return the customer reference, or {@code null}}
     */
    public String getCustomerRef() {
        return customerRef;
    }

    /**
     * Sets a reference that makes Betfair reject the same request sent again within 60 seconds.
     * Betfair limits it to 32 characters.
     *
     * @param customerRef the reference. An empty string stands for none.
     */
    public void setCustomerRef(String customerRef) {
        this.customerRef = customerRef != null && customerRef.isEmpty() ? null : customerRef;
    }
}