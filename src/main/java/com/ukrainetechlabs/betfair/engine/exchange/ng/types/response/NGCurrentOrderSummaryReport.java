// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCurrentOrderSummary;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Response of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listCurrentOrders(NGListCurrentOrdersRequest)}:
 * a page of current orders.
 *
 * @since 6.0.25
 */
public class NGCurrentOrderSummaryReport {
    private List<NGCurrentOrderSummary> currentOrders = new ArrayList<>();
    private boolean moreAvailable;

    private NGCurrentOrderSummaryReport() {
    }

    /**
     * {@return the orders of this page}
     */
    public List<NGCurrentOrderSummary> getCurrentOrders() {
        return currentOrders == null ? Collections.emptyList() : Collections.unmodifiableList(currentOrders);
    }

    /**
     * {@return whether more orders are available after this page}
     */
    public boolean isMoreAvailable() {
        return moreAvailable;
    }

}
