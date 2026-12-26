// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import static com.ukrainetechlabs.betfair.engine.exchange.ng.types.EngineJson.read;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGPlaceExecutionReport;

import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * Responses hold what Betfair sent: the lists and maps they return cannot be modified, so that no
 * caller changes them for the others.
 */
class ReadOnlyResponsesTest {

    @Test
    void marketBookListsCannotBeModified() {
        NGMarketBook book = read("{'marketId':'1.234567890','status':'OPEN','runners':[{'selectionId':47972,"
                + "'status':'ACTIVE','orders':[{'betId':'1','side':'BACK','status':'EXECUTABLE'}],"
                + "'matches':[{'side':'BACK','price':2.5,'size':10.0}],"
                + "'matchesByStrategy':{'strat1':{'matches':[{'side':'LAY','price':3.0,'size':4.0}]}},"
                + "'ex':{'availableToBack':[{'price':2.5,'size':10.0},{'price':2.4,'size':5.0}]}}]}",
                NGMarketBook.class);
        NGRunner runner = book.getRunners().get(0);

        assertThrows(UnsupportedOperationException.class, () -> book.getRunners().clear());
        assertThrows(UnsupportedOperationException.class, () -> runner.getOrders().clear());
        assertThrows(UnsupportedOperationException.class, () -> runner.getMatches().clear());
        assertThrows(UnsupportedOperationException.class, () -> runner.getMatchesByStrategy().clear());
        assertThrows(UnsupportedOperationException.class,
                () -> runner.getMatchesByStrategy().get("strat1").getMatches().clear());
    }

    @Test
    void pricesCannotBeModified() {
        NGExchangePrices prices = read("{'availableToBack':[{'price':2.4,'size':5.0},{'price':2.5,'size':10.0}]}",
                NGExchangePrices.class);
        List<NGPriceSize> back = prices.getAvailableToBack();

        assertThrows(UnsupportedOperationException.class, () -> back.remove(0));
        assertEquals(2, prices.getAvailableToBack().size());
    }

    @Test
    void instructionReportsCannotBeModified() {
        NGPlaceExecutionReport report = read("{'status':'SUCCESS','marketId':'1.234567890',"
                + "'instructionReports':[{'status':'SUCCESS','betId':'1'}]}", NGPlaceExecutionReport.class);

        assertThrows(UnsupportedOperationException.class, () -> report.getInstructionReports().clear());
    }

    @Test
    void timeRangeOfResultCannotBeModified() {
        NGTimeRangeResult result = read("{'timeRange':{'from':'2026-08-14T15:00:00.000Z',"
                + "'to':'2026-08-14T16:00:00.000Z'},'marketCount':12}", NGTimeRangeResult.class);
        NGTimeRange range = result.getTimeRange();
        range.setFrom(null);
        range.setTo(null);

        assertNull(range.getFrom());
        assertEquals(result.getTimeRange().getFrom(), read("{'from':'2026-08-14T15:00:00.000Z'}", NGTimeRange.class).getFrom());
        assertEquals(result.getTimeRange().getTo(), read("{'to':'2026-08-14T16:00:00.000Z'}", NGTimeRange.class).getTo());
    }

    @Test
    void stringMapsCannotBeModified() {
        NGRunnerCatalog runner = read("{'selectionId':1,'metadata':{'CLOTH_NUMBER':'7'}}", NGRunnerCatalog.class);
        NGStatementItem item = read("{'itemClassData':{'unknownStatementItem':'{}'}}", NGStatementItem.class);

        assertThrows(UnsupportedOperationException.class, () -> runner.getMetadata().clear());
        assertThrows(UnsupportedOperationException.class, () -> item.getItemClassData().clear());
        assertEquals("7", runner.getMetadata("CLOTH_NUMBER"));

        NGRunnerCatalog bare = read("{'selectionId':1}", NGRunnerCatalog.class);
        assertEquals(0, bare.getMetadata().size());
        assertNull(bare.getMetadata("CLOTH_NUMBER"));
        assertEquals(0, read("{}", NGStatementItem.class).getItemClassData().size());
    }

    @Test
    void instructionOfReportCannotBeModified() {
        NGPlaceInstructionReport place = read("{'status':'SUCCESS','instruction':{'orderType':'LIMIT',"
                + "'selectionId':47972,'side':'BACK','limitOrder':{'size':2.0,'price':3.5}}}",
                NGPlaceInstructionReport.class);
        place.getInstruction().setSide(NGSide.LAY);
        place.getInstruction().getLimitOrder().setPrice(5.0);
        assertEquals(NGSide.BACK, place.getInstruction().getSide());
        assertEquals(3.5, place.getInstruction().getLimitOrder().getPrice());

        NGCancelInstructionReport cancel = read("{'status':'SUCCESS','instruction':{'betId':'7',"
                + "'sizeReduction':1.5}}", NGCancelInstructionReport.class);
        cancel.getInstruction().setBetId("8");
        cancel.getInstruction().setSizeReduction(0.5);
        assertEquals("7", cancel.getInstruction().getBetId());
        assertEquals(1.5, cancel.getInstruction().getSizeReduction());

        NGUpdateInstructionReport update = read("{'status':'SUCCESS','instruction':{'betId':'7',"
                + "'newPersistenceType':'PERSIST'}}", NGUpdateInstructionReport.class);
        update.getInstruction().setBetId("8");
        assertEquals("7", update.getInstruction().getBetId());
        assertEquals(NGPersistenceType.PERSIST, update.getInstruction().getNewPersistenceType());
    }
}
