// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/**
 * Betfair jurisdictions, each with its own login, keep-alive and logout endpoints.
 * <p>
 * Pick the jurisdiction of the account. The Betting and Accounts APIs are on the Global Exchange
 * endpoint, except for {@link #NEW_ZEALAND}.
 *
 * @see BetfairAPINGClient#loginInteractive(ExchangeJurisdiction, String, String, String)
 * @since 6.0.2
 */
public enum ExchangeJurisdiction {
        /**
         * Accounts registered on betfair.com.
         */
        INTERNATIONAL("https://identitysso.betfair.com", "https://identitysso.betfair.com/view/login", "https://www.betfair.com", "https://identitysso-cert.betfair.com", "https://identitysso.betfair.com", "https://identitysso.betfair.com", "https://api.betfair.com/", "https://api.betfair.com/"),
        /**
         * Accounts registered on betfair.ro.
         */
        ROMANIAN("https://identitysso.betfair.ro", "https://identitysso.betfair.ro/view/login",       "https://www.betfair.ro", "https://identitysso-cert.betfair.ro",  "https://identitysso.betfair.ro", "https://identitysso.betfair.ro", "https://api.betfair.com/", "https://api.betfair.com/"),
        /**
         * Accounts registered on betfair.com.au, except New Zealand ones: see {@link #NEW_ZEALAND}.
         */
        AUSTRALIAN("https://identitysso.betfair.com.au", "https://identitysso.betfair.com.au/view/login", "https://www.betfair.com.au","https://identitysso-cert.betfair.com.au", "https://identitysso.betfair.com.au", "https://identitysso.betfair.com.au", "https://api.betfair.com/", "https://api.betfair.com/"),
        /**
         * Accounts registered on betfair.es. The navigation menu comes from api.betfair.es, the
         * other APIs are on the Global Exchange endpoint.
         */
        SPANISH("https://identitysso.betfair.es", "https://identitysso.betfair.es/view/login",        "https://www.betfair.es","https://identitysso-cert.betfair.es",  "https://identitysso.betfair.es", "https://identitysso.betfair.es", "https://api.betfair.com/", "https://api.betfair.es/"),
        /**
         * Accounts based in New Zealand. They log in on the same hosts as {@link #AUSTRALIAN}, but
         * Betfair requires them to use the Betting and Accounts APIs on api.betfair.com.au.
         *
         * @since 6.0.18
         */
        NEW_ZEALAND("https://identitysso.betfair.com.au", "https://identitysso.betfair.com.au/view/login", "https://www.betfair.com.au","https://identitysso-cert.betfair.com.au", "https://identitysso.betfair.com.au", "https://identitysso.betfair.com.au", "https://api.betfair.com.au/", "https://api.betfair.com/");
        
        ExchangeJurisdiction(String interactiveNonDesktopLoginEndPoint, String interactiveDesktopLoginEndPoint , String interactiveDesktopLoginRedirectEndPoint, String nonInteractiveLoginEndpoint, String keepAliveEndPoint, String logoutEndPoint, String exchangeAPIEndpoint, String navigationEndPoint) {
            mInteractiveNonDesktopLoginEndPoint      = interactiveNonDesktopLoginEndPoint;
            mInteractiveDesktopLoginEndPoint         = interactiveDesktopLoginEndPoint;
            mInteractiveDesktopLoginRedirectEndPoint = interactiveDesktopLoginRedirectEndPoint;
            mNonInteractiveEndPoint = nonInteractiveLoginEndpoint;
            mExchangeAPIEndPoint    = exchangeAPIEndpoint;
            mKeepAliveEndPoint      = keepAliveEndPoint;
            mLogoutEndPoint         = logoutEndPoint;
            mNavigationEndPoint     = navigationEndPoint;
        }

        /**
         * {@return the endpoint of the interactive login API, which takes a username and a password}
         */
        public String getInteractiveNonDesktopLoginEndPoint() {
            return mInteractiveNonDesktopLoginEndPoint;
        }

        /**
         * {@return the Betfair login page, for an interactive login in a browser or a web view}
         */
        public String getInteractiveDesktopLoginEndPoint() {
            return mInteractiveDesktopLoginEndPoint;
        }

        /**
         * {@return the address of the Betfair login page for an application} Open it in a browser
         * or a web view; after the login the page posts its answer to {@code redirectUrl}, see
         * {@link BetfairAPINGClient#loginInteractiveDesktop loginInteractiveDesktop}.
         *
         * @param appKey the application key, sent as the {@code product} parameter
         * @param redirectUrl where the page posts its answer, sent as the {@code url} parameter. By
         *                    default Betfair allows only
         *                    {@link #getInteractiveDesktopLoginRedirectEndPoint()}.
         *
         * @since 6.0.9
         */
        public String getInteractiveDesktopLoginUrl(String appKey, String redirectUrl) {
            return mInteractiveDesktopLoginEndPoint + "?product=" + encode(appKey) + "&url=" + encode(redirectUrl);
        }

        // The overload with a Charset needs Android API 33
        private static String encode(String s) {
            try {
                return URLEncoder.encode(s, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                throw new IllegalStateException(e);
            }
        }

        /**
         * {@return the URL to pass to the Betfair login page as the redirect after the login}
         */
        public String getInteractiveDesktopLoginRedirectEndPoint() {
            return mInteractiveDesktopLoginRedirectEndPoint;
        }

        /**
         * {@return the endpoint of the non-interactive login, which takes a client certificate}
         */
        public String getNonInteractiveLoginEndPoint() {
            return mNonInteractiveEndPoint;
        }

        /**
         * {@return the endpoint of the Betting and Accounts APIs}
         */
        public String getExchangeAPIEndPoint() {
            return mExchangeAPIEndPoint;
        }

        /**
         * {@return the endpoint of the keep-alive call}
         */
        public String getKeepAliveEndPoint() {
            return mKeepAliveEndPoint;
        }

        /**
         * {@return the endpoint of the logout call}
         */
        public String getLogoutEndPoint() {
            return mLogoutEndPoint;
        }

        // The host of the navigation menu. Only the client needs it.
        String getNavigationEndPoint() {
            return mNavigationEndPoint;
        }

        private final String mInteractiveNonDesktopLoginEndPoint;
        private final String mInteractiveDesktopLoginEndPoint;
        private final String mInteractiveDesktopLoginRedirectEndPoint;
        private final String mNonInteractiveEndPoint;
        private final String mExchangeAPIEndPoint;
        private final String mKeepAliveEndPoint;
        private final String mLogoutEndPoint;
        private final String mNavigationEndPoint;
    }