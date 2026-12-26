// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * A subscription of the account to an application.
 *
 * @since 6.0.2
 */
public class NGSubscriptionHistory {
    private String subscriptionToken;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String expiryDateTime;
    private String expiredDateTime;
    private String createdDateTime;
    private String activationDateTime;
    private String cancellationDateTime;
    private transient LocalDateTime expiryDateTimeParsed;
    private transient LocalDateTime expiredDateTimeParsed;
    private transient LocalDateTime createdDateTimeParsed;
    private transient LocalDateTime activationDateTimeParsed;
    private transient LocalDateTime cancellationDateTimeParsed;
    private NGSubscriptionStatus subscriptionStatus;
    private String clientReference;

    private NGSubscriptionHistory() {
    }

    /**
     * {@return the subscription token}
     */
    public String getSubscriptionToken() {
        return subscriptionToken;
    }

    /**
     * {@return when the subscription expires}
     */
    public LocalDateTime getExpiryDateTime() {
        if (expiryDateTimeParsed == null) {
            expiryDateTimeParsed = DatesTools.parseISOString(expiryDateTime);
        }
        return expiryDateTimeParsed;
    }

    /**
     * {@return when the subscription expired, or {@code null}}
     */
    public LocalDateTime getExpiredDateTime() {
        if (expiredDateTimeParsed == null) {
            expiredDateTimeParsed = DatesTools.parseISOString(expiredDateTime);
        }
        return expiredDateTimeParsed;
    }

    /**
     * {@return when the subscription was created}
     */
    public LocalDateTime getCreatedDateTime() {
        if (createdDateTimeParsed == null) {
            createdDateTimeParsed = DatesTools.parseISOString(createdDateTime);
        }
        return createdDateTimeParsed;
    }

    /**
     * {@return when the subscription was activated, or {@code null}}
     */
    public LocalDateTime getActivationDateTime() {
        if (activationDateTimeParsed == null) {
            activationDateTimeParsed = DatesTools.parseISOString(activationDateTime);
        }
        return activationDateTimeParsed;
    }

    /**
     * {@return when the subscription was cancelled, or {@code null}}
     */
    public LocalDateTime getCancellationDateTime() {
        if (cancellationDateTimeParsed == null) {
            cancellationDateTimeParsed = DatesTools.parseISOString(cancellationDateTime);
        }
        return cancellationDateTimeParsed;
    }

    /**
     * {@return the status of the subscription}
     */
    public NGSubscriptionStatus getSubscriptionStatus() {
        return subscriptionStatus;
    }

    /**
     * {@return the client reference given when the token was created}
     */
    public String getClientReference() {
        return clientReference;
    }

    @Override
    public String toString() {
        String s;
        s = "======= subscriptionToken=" + subscriptionToken + " =============\n";
        s += "expiryDateTime=" + getExpiryDateTime() + "\n";
        s += "expiredDateTime=" + getExpiredDateTime() + "\n";
        s += "createdDateTime=" + getCreatedDateTime() + "\n";
        s += "activationDateTime=" + getActivationDateTime() + "\n";
        s += "cancellationDateTime=" + getCancellationDateTime() + "\n";
        s += "subscriptionStatus=" + subscriptionStatus + "\n";
        s += "clientReference=" + clientReference + "\n";
        return s;
    }
}
