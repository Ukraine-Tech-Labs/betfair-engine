// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The subscriptions of the account to an application.
 *
 * @since 6.0.2
 */
public class NGAccountSubscription {
    private String applicationName;
    private String applicationVersionId;
    private List<NGSubscriptionTokenInfo> subscriptionTokens = new ArrayList<>();

    private NGAccountSubscription() {
    }

    /**
     * {@return the application name}
     */
    public String getApplicationName() {
        return applicationName;
    }

    /**
     * {@return the application version id}
     */
    public String getApplicationVersionId() {
        return applicationVersionId;
    }

    /**
     * {@return the subscription tokens}
     */
    public List<NGSubscriptionTokenInfo> getSubscriptionTokens() {
        return subscriptionTokens == null ? Collections.emptyList() : Collections.unmodifiableList(subscriptionTokens);
    }
}
