// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;

/**
 * A subscription token of the account.
 *
 * @since 6.0.2
 */
public class NGSubscriptionTokenInfo {
    private String subscriptionToken;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String activatedDateTime;
    private String expiryDateTime;
    private String expiredDateTime;
    private String cancellationDateTime;
    private transient LocalDateTime activatedDateTimeParsed;
    private transient LocalDateTime expiryDateTimeParsed;
    private transient LocalDateTime expiredDateTimeParsed;
    private transient LocalDateTime cancellationDateTimeParsed;
    private NGSubscriptionStatus subscriptionStatus;

    private NGSubscriptionTokenInfo() {
    }

    @Override
    public String toString() {
        String s;
        s = "======= subscriptionToken=" + subscriptionToken + " =============\n";
        s += "activatedDateTime=" + getActivatedDateTime() + "\n";
        s += "expiryDateTime=" + getExpiryDateTime() + "\n";
        s += "expiredDateTime=" + getExpiredDateTime() + "\n";
        s += "cancellationDateTime=" + getCancellationDateTime() + "\n";
        s += "subscriptionStatus=" + subscriptionStatus + "\n";
        return s;
    }

    /**
     * {@return the subscription token}
     */
    public String getSubscriptionToken() {
        return subscriptionToken;
    }

    /**
     * {@return when the subscription was activated, or {@code null}}
     */
    public LocalDateTime getActivatedDateTime() {
        if (activatedDateTimeParsed == null) {
            activatedDateTimeParsed = DatesTools.parseISOString(activatedDateTime);
        }
        return activatedDateTimeParsed;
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

}
