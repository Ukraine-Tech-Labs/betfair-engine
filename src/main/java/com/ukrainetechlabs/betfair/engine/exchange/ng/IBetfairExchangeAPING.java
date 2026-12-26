// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import com.ukrainetechlabs.betfair.engine.IBetfairAPI;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAccountingException;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAPINGException;

import java.io.IOException;

/**
 * Betfair Exchange API-NG operations, grouped by the Betfair API they belong to:
 * <ul>
 * <li>{@link ISessionAPI}: the credentials of the client, keep-alive and logout;</li>
 * <li>{@link IBettingAPI}: the Betting API, the navigation menu and the Race Status API;</li>
 * <li>{@link IAccountsAPI}: the Accounts API for the account itself;</li>
 * <li>{@link IVendorServicesAPI}: the Vendor Services API.</li>
 * </ul>
 * <p>
 * Operations block the calling thread until Betfair answers. Calls send the application key and
 * the session token of the client. The {@code NG*} request and response types follow the names of
 * the Betfair API-NG reference.
 * <p>
 * Betfair errors are thrown as {@link LAPINGException} for the Betting API and as
 * {@link LAccountingException} for the Accounts API. Both extend {@link IOException}, which is also
 * thrown for network errors and responses that cannot be read.
 * <p>
 * Some operations wait while Betfair limits are reached; see each operation. A thread interrupted
 * while it waits gets an {@link IOException} whose cause is the {@link InterruptedException}, and
 * keeps its interrupt status.
 *
 * @see BetfairAPINGClient
 * @see <a href="https://docs.developer.betfair.com/">Betfair Developer Program</a>
 * @since 6.0.2
 */
public interface IBetfairExchangeAPING
        extends IBetfairAPI, ISessionAPI, IBettingAPI, IAccountsAPI, IVendorServicesAPI {
}
