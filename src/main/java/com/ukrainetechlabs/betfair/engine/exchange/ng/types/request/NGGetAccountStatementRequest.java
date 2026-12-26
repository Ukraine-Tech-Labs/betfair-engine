// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGIncludeItem;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeRange;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGWallet;
import java.time.LocalDateTime;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IAccountsAPI#getAccountStatement(NGGetAccountStatementRequest)}.
 * Betfair keeps the statement for 90 days.
 *
 * @since 6.0.2
 */
public class NGGetAccountStatementRequest {
    private static final int MAX_ITEM_TO_FETCH = 100;
    private String locale;
    private int recordCount = MAX_ITEM_TO_FETCH;
    private int fromRecord;
    private NGWallet wallet;
    private NGIncludeItem includeItem;
    private NGTimeRange itemDateRange;

    /**
     * Creates a request for the first 100 items.
     */
    public NGGetAccountStatementRequest() {
    }

    /**
     * {@return the language of the names, or {@code null} for the language of the account}
     */
    public String getLocale() {
        return locale;
    }

    /**
     * Sets the language of the names in the response.
     *
     * @param locale the language code, for example {@code en}. {@code null} or an empty string
     *               stands for the language of the account.
     */
    public void setLocale(String locale) {
        this.locale = locale != null && locale.isEmpty() ? null : locale;
    }

    /**
     * {@return the number of items to return}
     *
     * @since 6.0.26
     */
    public int getRecordCount() {
        return recordCount;
    }

    /**
     * Sets the number of items to return. Betfair returns at most 100.
     *
     * @param numberOfItemsToFetch the number of items
     * @since 6.0.26
     */
    public void setRecordCount(int numberOfItemsToFetch) {
        this.recordCount = numberOfItemsToFetch;
    }

    /**
     * {@return the index of the first item to return}
     *
     * @since 6.0.26
     */
    public int getFromRecord() {
        return fromRecord;
    }

    /**
     * Sets the index of the first item to return, for paging.
     *
     * @param startRecordToFetch the index, from 0
     * @since 6.0.26
     */
    public void setFromRecord(int startRecordToFetch) {
        this.fromRecord = startRecordToFetch;
    }

    /**
     * {@return the wallet, or {@code null} for the default}
     */
    public NGWallet getWallet() {
        return wallet;
    }

    /**
     * Sets the wallet.
     *
     * @param wallet the wallet
     */
    public void setWallet(NGWallet wallet) {
        this.wallet = wallet;
    }

    /**
     * {@return the items to include, or {@code null} for all}
     */
    public NGIncludeItem getIncludeItem() {
        return includeItem;
    }

    /**
     * Sets the items to include. Betfair applies the date range only when all items are included.
     *
     * @param includeItem the items
     */
    public void setIncludeItem(NGIncludeItem includeItem) {
        this.includeItem = includeItem;
    }

    /**
     * {@return the date range of the items, or {@code null}}
     *
     * @since 6.0.26
     */
    public NGTimeRange getItemDateRange() {
        return itemDateRange;
    }

    /**
     * Sets the date range of the items.
     *
     * @param itemDateRange the range, or {@code null} for none
     * @since 6.0.26
     */
    public void setItemDateRange(NGTimeRange itemDateRange) {
        this.itemDateRange = itemDateRange;
    }
}
