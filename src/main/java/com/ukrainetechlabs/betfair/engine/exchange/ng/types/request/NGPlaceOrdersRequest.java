// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketVersion;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGPlaceInstruction;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#placeOrders(NGPlaceOrdersRequest)}:
 * place instructions for one market.
 *
 * @since 6.0.2
 */
public class NGPlaceOrdersRequest {
    private List<NGPlaceInstruction> instructions;
    // As sent, e.g. "1.234567890": the exchange id, a dot, then the market id
    private String marketId;
    private String customerRef;
    private String customerStrategyRef;
    // Null until set, so a request without them sends neither
    private NGMarketVersion marketVersion;
    private Boolean async;

    {
        instructions = new ArrayList<>(1);
    }

    /**
     * Creates a request for a market. Betfair requires {@code marketId}.
     *
     * @param marketId the market id, for example {@code 1.234567890}
     * @since 6.0.39
     */
    public NGPlaceOrdersRequest(String marketId) {
        this.marketId = marketId;
    }

    /**
     * Adds an instruction. Betfair requires {@code instructions}.
     *
     * @param instruction the instruction
     * @since 6.0.26
     */
    public void addInstruction(NGPlaceInstruction instruction) {
        instructions.add(instruction);
    }

    /**
     * Adds instructions. Betfair requires {@code instructions}.
     *
     * @param instructionList the instructions
     * @since 6.0.40
     */
    public void addInstructions(Collection<NGPlaceInstruction> instructionList) {
        instructions.addAll(instructionList);
    }

    /**
     * {@return the instructions}
     *
     * @since 6.0.26
     */
    public List<NGPlaceInstruction> getInstructions() {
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
     * {@return the strategy reference, or {@code null}}
     */
    public String getCustomerStrategyRef() {
        return customerStrategyRef;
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
    /**
     * Sets a reference of the strategy that places the bets. Betfair limits it to 15 characters.
     *
     * @param customerStrategyRef the reference. An empty string stands for none, and {@code null}
     *                            keeps the current one.
     */
    public void setCustomerStrategyRef(String customerStrategyRef) {
        if (customerStrategyRef != null) {
            this.customerStrategyRef = customerStrategyRef.isEmpty() ? null : customerStrategyRef;
        }
    }

    /**
     * {@return the market version, or {@code null} if not set}
     *
     * @since 6.0.3
     */
    public Long getMarketVersion() {
        return marketVersion == null ? null : marketVersion.getVersion();
    }

    /**
     * Sets the market version the orders are meant for. If the market has a higher version when
     * Betfair processes the orders, it lapses them.
     *
     * @param version the version, for example from
     *                {@link com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketBook#getVersion()}
     *
     * @since 6.0.3
     */
    public void setMarketVersion(long version) {
        this.marketVersion = new NGMarketVersion(version);
    }

    /**
     * {@return whether the orders are placed asynchronously}
     *
     * @since 6.0.3
     */
    public boolean isAsync() {
        return async != null && async;
    }

    /**
     * Sets whether the orders are placed asynchronously. Betfair then answers at once: the
     * orders have the status {@link com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderStatus#PENDING PENDING}
     * and no bet ids. Give each instruction a customer order reference to find its order later. All order types support it.
     *
     * @param async {@code true} for asynchronous orders
     * @since 6.0.3
     */
    public void setAsync(boolean async) {
        this.async = async;
    }
}
