// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A version of an application of a developer, with its application key.
 *
 * @since 6.0.14
 */
public class NGDeveloperAppVersion {
    private String owner;
    private long versionId;
    private String version;
    private String applicationKey;
    private boolean delayData;
    private boolean subscriptionRequired;
    private boolean ownerManaged;
    private boolean active;
    private String vendorId;
    private String vendorSecret;

    private NGDeveloperAppVersion() {
    }

    /**
     * {@return the user who owns this version of the application}
     */
    public String getOwner() {
        return owner;
    }

    /**
     * {@return the unique id of this version}
     */
    public long getVersionId() {
        return versionId;
    }

    /**
     * {@return the version, such as {@code 1.0}, unique within the application} The delayed key
     * is the version {@code 1.0-DELAY}.
     */
    public String getVersion() {
        return version;
    }

    /**
     * {@return the application key of this version}
     */
    public String getApplicationKey() {
        return applicationKey;
    }

    /**
     * {@return whether the data seen with this application key is delayed, not real time}
     */
    public boolean isDelayData() {
        return delayData;
    }

    /**
     * {@return whether this version needs an explicit subscription}
     */
    public boolean isSubscriptionRequired() {
        return subscriptionRequired;
    }

    /**
     * {@return whether this version needs explicit management by its owner} {@code false} means a
     * version for the personal use of the developer.
     */
    public boolean isOwnerManaged() {
        return ownerManaged;
    }

    /**
     * {@return whether this version is currently active}
     */
    public boolean isActive() {
        return active;
    }

    /**
     * {@return the public id of the vendor, which identifies the vendor to Betfair}
     */
    public String getVendorId() {
        return vendorId;
    }

    /**
     * {@return the private secret of the vendor, sent with some calls to prove its identity} It is
     * linked to the application key of this version.
     */
    public String getVendorSecret() {
        return vendorSecret;
    }
}
