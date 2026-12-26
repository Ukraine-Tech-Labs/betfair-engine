// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGStatus;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGAccountSubscription;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGApplicationSubscription;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGAffiliateRelation;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSubscriptionHistory;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGActivateApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListApplicationSubscriptionTokensRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAffiliateRelationRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionHistoryRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionTokenRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAccountingException;

import java.io.IOException;
import java.util.List;

/**
 * Operations of the Betfair Vendor Services API: subscriptions of customers to the
 * applications of vendors. Betfair errors are thrown as {@link LAccountingException}.
 * <p>
 * Get the id that identifies the account to the vendor of the application:
 * {@snippet :
 * String vendorClientId = client.getVendorClientId();
 * System.out.println("Vendor client id: " + vendorClientId);
 * }
 *
 * @see IBetfairExchangeAPING
 * @since 6.0.48
 */
public interface IVendorServicesAPI {

    /**
     * Gets the id that identifies the account to the vendor of the application. Sent without an
     * application key.
     *
     * @return the vendor client id
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    String getVendorClientId() throws IOException, LAccountingException;

    /**
     * Creates a subscription token for an application of a vendor. Called by the vendor: the call
     * sends the application key of this client and the given vendor session token, not the session
     * token of this client.
     *
     * @param request the length of the subscription and the client reference
     * @param vendorSessionToken the session token of the vendor
     * @return the new subscription token
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    String getApplicationSubscriptionToken(NGGetApplicationSubscriptionTokenRequest request, final String vendorSessionToken) throws IOException, LAccountingException;

    /**
     * Activates a subscription token on the account. Sent without an application key.
     *
     * @param request the subscription token
     * @return the status returned by Betfair, or {@code null} if this library does not know the
     *         status
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGStatus activateApplicationSubscription(NGActivateApplicationSubscriptionRequest request) throws IOException, LAccountingException;

    /**
     * Cancels a subscription token: the subscription of the customer stops being active. Called by
     * the vendor, with an owner-managed (vendor) application key only.
     *
     * @param request the subscription token
     * @return the status returned by Betfair, or {@code null} if this library does not know the
     *         status
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGStatus cancelApplicationSubscription(NGCancelApplicationSubscriptionRequest request) throws IOException, LAccountingException;

    /**
     * Gives a customer a subscription with a new expiry date. Called by the vendor, with an
     * owner-managed (vendor) application key only.
     * <p>
     * Betfair creates a new subscription token and cancels the existing tokens of the customer.
     * The new token is already linked to the vendor client id, so it needs no
     * {@link #activateApplicationSubscription activateApplicationSubscription}.
     *
     * @param request the vendor client id of the customer and the length of the subscription
     * @return the new subscription token
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    String updateApplicationSubscription(NGUpdateApplicationSubscriptionRequest request) throws IOException, LAccountingException;

    /**
     * Lists the subscription tokens of the application, with their client references and the
     * vendor client ids of their customers. Called by the vendor, with an owner-managed (vendor)
     * application key only.
     *
     * @param request the status of the tokens to return, or none for all
     * @return the subscription tokens
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGApplicationSubscription> listApplicationSubscriptionTokens(NGListApplicationSubscriptionTokensRequest request) throws IOException, LAccountingException;

    /**
     * Lists the subscription tokens linked to the account.
     *
     * @return the subscription tokens
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGAccountSubscription> listAccountSubscriptionTokens() throws IOException, LAccountingException;

    /**
     * Lists the subscriptions of the account to an application. Sent without an application key.
     *
     * @param request the vendor client id and the application key
     * @return the subscriptions, past and current
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGSubscriptionHistory> getApplicationSubscriptionHistory(NGGetApplicationSubscriptionHistoryRequest request) throws IOException, LAccountingException;

    /**
     * Gets whether customers are affiliated to the vendor. Called by the vendor.
     *
     * @param request the vendor client ids of the customers
     * @return the affiliate relation of each customer
     * @throws LAccountingException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGAffiliateRelation> getAffiliateRelation(NGGetAffiliateRelationRequest request) throws IOException, LAccountingException;
}
