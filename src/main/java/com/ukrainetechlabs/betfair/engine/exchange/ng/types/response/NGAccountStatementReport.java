// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGStatementItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Response of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IAccountsAPI#getAccountStatement(NGGetAccountStatementRequest)}:
 * a page of the account statement.
 *
 * @since 6.0.25
 */
public class NGAccountStatementReport {
    private ArrayList<NGStatementItem> accountStatement = new ArrayList<>();
    private boolean moreAvailable;

    private NGAccountStatementReport() {
    }

    /**
     * {@return the items of this page}
     */
    public List<NGStatementItem> getAccountStatement() {
        return accountStatement == null ? Collections.emptyList() : Collections.unmodifiableList(accountStatement);
    }

    /**
     * {@return whether more items are available after this page}
     */
    public boolean isMoreAvailable() {
        return moreAvailable;
    }
}
