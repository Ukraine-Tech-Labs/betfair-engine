// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * An item of the account statement: a change of the balance.
 *
 * @since 6.0.25
 */
public class NGStatementItem {
    private String refId;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String itemDate;
    private transient LocalDateTime itemDateParsed;
    private double amount;
    private double balance;
    private NGItemClass itemClass;
    private HashMap<String, String> itemClassData;
    private NGStatementLegacyData legacyData;

    private NGStatementItem() {
    }

    /**
     * {@return an external reference, for example the bet id for an exchange bet}
     */
    public String getRefId() {
        return refId;
    }

    /**
     * {@return when the item happened, for example when the bet was settled}
     */
    public LocalDateTime getItemDate() {
        if (itemDateParsed == null) {
            itemDateParsed = DatesTools.parseISOString(itemDate);
        }
        return itemDateParsed;
    }

    /**
     * {@return how much the item changed the balance}
     */
    public double getAmount() {
        return amount;
    }

    /**
     * {@return the balance after the item}
     */
    public double getBalance() {
        return balance;
    }

    /**
     * {@return the class of the item, which sets the keys of the item class data}
     */
    public NGItemClass getItemClass() {
        return itemClass;
    }

    /**
     * {@return the fields kept from the old Betfair API}
     */
    public NGStatementLegacyData getLegacyData() {
        return legacyData;
    }

    /**
     * Gets a value of the item class data.
     *
     * @param meta the key
     * @return the value, or {@code null} if absent
     */
    public String getItemClassData(String meta) {
        return getItemClassData().get(meta);
    }
    
    /**
     * {@return the item class data, by key} Empty if Betfair did not send it.
     */
    public Map<String, String> getItemClassData() {
        return itemClassData == null ? Collections.emptyMap() : Collections.unmodifiableMap(itemClassData);
    }
}
