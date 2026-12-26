// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAffiliateRelationRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRunnerBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGPlaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGReplaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateOrdersRequest;

/**
 * The list getters of the requests are read-only: a request changes only through its add methods,
 * and a list given to them is copied.
 */
class RequestListsTest {

    @Test
    void listGettersAreReadOnly() {
        NGListMarketBookRequest book = new NGListMarketBookRequest();
        book.addMarketId("1.234567890");
        assertThrows(UnsupportedOperationException.class, () -> book.getMarketIds().clear());
        book.addCustomerStrategyRef("strategy");
        assertThrows(UnsupportedOperationException.class, () -> book.getCustomerStrategyRefs().clear());

        NGListRunnerBookRequest runnerBook = new NGListRunnerBookRequest();
        runnerBook.addCustomerStrategyRef("strategy");
        assertThrows(UnsupportedOperationException.class, () -> runnerBook.getCustomerStrategyRefs().clear());

        NGPriceProjection projection = new NGPriceProjection();
        projection.addPriceData(NGPriceData.EX_BEST_OFFERS);
        assertThrows(UnsupportedOperationException.class, () -> projection.getPriceData().clear());

        NGGetAffiliateRelationRequest affiliate = new NGGetAffiliateRelationRequest();
        affiliate.addVendorClientId("client");
        assertThrows(UnsupportedOperationException.class, () -> affiliate.getVendorClientIds().clear());

        NGPlaceOrdersRequest place = new NGPlaceOrdersRequest("1.234567890");
        assertThrows(UnsupportedOperationException.class, () -> place.getInstructions().add(new NGPlaceInstruction()));
        NGCancelOrdersRequest cancel = new NGCancelOrdersRequest("1.234567890");
        assertThrows(UnsupportedOperationException.class, () -> cancel.getInstructions().add(new NGCancelInstruction("1")));
        NGReplaceOrdersRequest replace = new NGReplaceOrdersRequest("1.234567890");
        assertThrows(UnsupportedOperationException.class, () -> replace.getInstructions().add(new NGReplaceInstruction("1", 2.0)));
        NGUpdateOrdersRequest update = new NGUpdateOrdersRequest("1.234567890");
        assertThrows(UnsupportedOperationException.class,
                () -> update.getInstructions().add(new NGUpdateInstruction("1", NGPersistenceType.LAPSE)));
    }

    @Test
    void addedInstructionsAreCopied() {
        List<NGCancelInstruction> part = new ArrayList<>(List.of(new NGCancelInstruction("1")));
        NGCancelOrdersRequest cancel = new NGCancelOrdersRequest("1.234567890");
        cancel.addInstructions(part);
        cancel.addInstructions(List.of(new NGCancelInstruction("2")));
        part.clear();

        assertEquals(2, cancel.getInstructions().size());
        cancel.addInstruction(new NGCancelInstruction("3"));
        assertEquals(3, cancel.getInstructions().size());
    }
}
