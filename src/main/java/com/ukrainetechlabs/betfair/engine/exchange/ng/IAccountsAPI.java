// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGDeveloperApp;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCurrencyRate;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCreateDeveloperAppKeysRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrencyRatesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountFundsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountStatementRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountDetailsResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountFundsResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountStatementReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAccountingException;

import java.io.IOException;
import java.util.List;

/**
 * Operations of the Betfair Accounts API for the account itself: funds, details, statement,
 * currency rates and application keys. Betfair errors are thrown as
 * {@link LAccountingException}.
 * <p>
 * Get the funds of the account and the exchange rates from GBP:
 * {@snippet :
 * NGAccountFundsResponse funds = client.getAccountFunds(new NGGetAccountFundsRequest());
 * System.out.println("Available: " + funds.getAvailableToBetBalance()
 *         + ", exposure: " + funds.getExposure());
 *
 * NGListCurrencyRatesRequest ratesRequest = new NGListCurrencyRatesRequest();
 * ratesRequest.setFromCurrency("GBP");
 * for (NGCurrencyRate rate : client.listCurrencyRates(ratesRequest)) {
 *     System.out.println("GBP/" + rate.getCurrencyCode() + ": " + rate.getRate());
 * }
 * }
 *
 * @see IBetfairExchangeAPING
 * @since 6.0.48
 */
public interface IAccountsAPI {

    /**
     * Gets the funds of the account: the amount available to bet, the exposure and the commission.
     *
     * @param request the wallet
     * @return the funds of the account
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGAccountFundsResponse getAccountFunds(NGGetAccountFundsRequest request) throws IOException, LAccountingException;

    /**
     * Gets the details of the account: name, currency, country, discount rate and points balance.
     *
     * @param request the request, which has no parameters
     * @return the details of the account
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGAccountDetailsResponse getAccountDetails(NGGetAccountDetailsRequest request) throws IOException, LAccountingException;

    /**
     * Gets the account statement: the entries that changed the balance of the account.
     *
     * @param request the period, the type of entries and the page to return
     * @return a page of the statement
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGAccountStatementReport getAccountStatement(NGGetAccountStatementRequest request) throws IOException, LAccountingException;

    /**
     * Lists the exchange rates from the currency of the request to the other currencies. Betfair
     * updates the rates once an hour, a few seconds after the hour.
     *
     * @param request the currency the rates are computed from
     * @return the exchange rates
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGCurrencyRate> listCurrencyRates(NGListCurrencyRatesRequest request) throws IOException, LAccountingException;

    /**
     * Creates the two application keys of the account, a live one and a delayed one. Sent without
     * an application key. The live key works only after you apply to Betfair to activate it.
     * <p>
     * An account can have only one set of keys. The name of the application must be unique and
     * must not contain the username. The Betfair pages differ on the error code for such a name:
     * {@code UNEXPECTED_ERROR}, {@code APP_KEY_CREATION_FAILED} or {@code DUPLICATE_APP_NAME}.
     *
     * @param request the name of the application
     * @return the new application, with the two keys as its versions
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGDeveloperApp createDeveloperAppKeys(NGCreateDeveloperAppKeysRequest request) throws IOException, LAccountingException;

    /**
     * Gets the application keys of the account, as applications with their versions. Sent without
     * an application key.
     *
     * @return the applications of the account
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGDeveloperApp> getDeveloperAppKeys() throws IOException, LAccountingException;
}
