// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGClearedOrderSummary;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Response of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listClearedOrders(NGListClearedOrdersRequest)}:
 * a page of settled orders.
 *
 * @since 6.0.25
 */
public class NGClearedOrderSummaryReport {
    private List<NGClearedOrderSummary> clearedOrders = new ArrayList<>();
    private boolean moreAvailable;

    private NGClearedOrderSummaryReport() {
    }

    /**
     * {@return the orders of this page}
     */
    public List<NGClearedOrderSummary> getClearedOrders() {
        return clearedOrders == null ? Collections.emptyList() : Collections.unmodifiableList(clearedOrders);
    }

    /**
     * {@return whether more orders are available after this page}
     */
    public boolean isMoreAvailable() {
        return moreAvailable;
    }
}
