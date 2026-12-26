// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * Fields of a statement item kept from the old Betfair API.
 *
 * @since 6.0.2
 */
public class NGStatementLegacyData {
    double avgPrice;       // The average matched price of the bet (null if no part has been matched)
    double betSize;        // The amount of the stake of your bet. (0 for commission payments or deposit/withdrawals)
    double grossBetAmount;
    Double deadHeatPriceDivisor; // In the instance of a dead heat, this field indicates the price divisor (null otherwise)
    double avgPriceRaw;    // Currently returns same value as avgPrice. Once released will display the average matched price of the bet with no rounding applied
    String betType;        // "B" for back, "L" for lay
    String betCategoryType;// Exchange, Market on Close SP bet, or Limit on Close SP bet.
    String commissionRate; // Commission rate on market
    String fullMarketName; // Full Market Name. For card payment items, this field contains the card name
    String selectionName;  // Name of the selection
    String marketName;     // Market Name. For card transactions, this field indicates the type of card transaction (deposit, deposit fee, or withdrawal).
    NGMarketType marketType; // Market type: A, L, O, R, or NOT_APPLICABLE. For account deposits and withdrawals, marketType is set to NOT_APPLICABLE.
    String transactionType;// Debit or credit
    NGWinLose winLose;     // Win or loss
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String placedDate;       // Date and time of bet placement
    private String startDate;        // Date and time at the bet portion was settled
    private transient LocalDateTime placedDateParsed;
    private transient LocalDateTime startDateParsed;
    long selectionId;      // Id of the selection (this will be the same for the same selection across markets)
    long eventId;          // Please note: this is the Id of the market without the associated exchangeId
    long eventTypeId;      // Event Type
    long transactionId;

    private NGStatementLegacyData() {
    }

    /**
     * {@return the average matched price of the bet}
     */
    public double getAvgPrice() {
        return avgPrice;
    }

    /**
     * {@return the stake of the bet} 0 for commission, deposits and withdrawals.
     */
    public double getBetSize() {
        return betSize;
    }

    /**
     * {@return the winnings that commission applies to}
     */
    public double getGrossBetAmount() {
        return grossBetAmount;
    }

    /**
     * {@return the side of the bet, or {@code null} if the item is not a bet}
     */
    public NGSide getBetType() {
        if ("B".equals(betType)) {
            return NGSide.BACK;
        } else if ("L".equals(betType)) {
            return NGSide.LAY;
        }
        return null;
    }

    /**
     * {@return the bet category: exchange, market-on-close or limit-on-close}
     */
    public String getBetCategoryType() {
        return betCategoryType;
    }

    /**
     * {@return the commission rate of the market, or {@code null}}
     */
    public String getCommissionRate() {
        return commissionRate;
    }

    /**
     * {@return the full market name} For card payments, the card name.
     */
    public String getFullMarketName() {
        return fullMarketName;
    }

    /**
     * {@return the runner name}
     */
    public String getSelectionName() {
        return selectionName;
    }

    /**
     * {@return the market name} For card transactions, the type of transaction.
     */
    public String getMarketName() {
        return marketName;
    }

    /**
     * {@return the type of the market} {@link NGMarketType#NOT_APPLICABLE} for deposits and
     * withdrawals.
     */
    public NGMarketType getMarketType() {
        return marketType;
    }

    /**
     * {@return whether the item is a debit or a credit}
     */
    public String getTransactionType() {
        return transactionType;
    }

    /**
     * {@return the result of the item}
     */
    public NGWinLose getWinLose() {
        return winLose;
    }

    /**
     * {@return when the bet was placed}
     */
    public LocalDateTime getPlacedDate() {
        if (placedDateParsed == null) {
            placedDateParsed = DatesTools.parseISOString(placedDate);
        }
        return placedDateParsed;
    }

    /**
     * {@return when the bet was settled}
     */
    public LocalDateTime getStartDate() {
        if (startDateParsed == null) {
            startDateParsed = DatesTools.parseISOString(startDate);
        }
        return startDateParsed;
    }

    /**
     * {@return the selection id}
     */
    public long getSelectionId() {
        return selectionId;
    }

    /**
     * {@return the market id without the exchange prefix} Betfair names it event id.
     */
    public long getEventId() {
        return eventId;
    }

    /**
     * {@return the event type id}
     */
    public long getEventTypeId() {
        return eventTypeId;
    }

    /**
     * {@return the reference of a deposit or a withdrawal}
     */
    public long getTransactionId() {
        return transactionId;
    }

    /**
     * {@return the number of winners in a dead heat, or {@code null}}
     */
    public Double getDeadHeatPriceDivisor() {
        return deadHeatPriceDivisor;
    }

    /**
     * {@return the average matched price without rounding} Betfair returns the same value as {@link
     * #getAvgPrice()} for now.
     */
    public double getAvgPriceRaw() {
        return avgPriceRaw;
    }
}
