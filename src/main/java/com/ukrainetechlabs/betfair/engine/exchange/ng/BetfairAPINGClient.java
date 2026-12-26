// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import com.ukrainetechlabs.betfair.engine.IBetfairAPI;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyRoot;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGStatus;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGDeveloperApp;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCurrencyRate;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGActivateApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListApplicationSubscriptionTokensRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAffiliateRelationRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCreateDeveloperAppKeysRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrencyRatesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountFundsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionHistoryRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionTokenRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountStatementRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListClearedOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCompetitionsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCountriesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrentOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListEventTypesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListEventsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketCatalogueRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketProfitAndLossRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketTypesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRaceDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRunnerBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListTimeRangesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListVenuesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGPlaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGReplaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGCancelExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountDetailsResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountFundsResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGAccountStatementReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGKeepAliveResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGClearedOrderSummaryReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGCurrentOrderSummaryReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginInteractiveDesktopResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginInteractiveResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginNonInteractiveResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLoginResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLogoutResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGPlaceExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGReplaceExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGUpdateExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.ActivateApplicationSubscriptionService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.CancelApplicationSubscriptionService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.UpdateApplicationSubscriptionService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.ListApplicationSubscriptionTokensService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.GetAffiliateRelationService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.CancelOrdersService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.account.CreateDeveloperAppKeysService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.account.ListCurrencyRatesService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.account.GetAccountDetailsService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.account.GetAccountFundsService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.account.GetAccountStatementService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.GetApplicationSubscriptionHistoryService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.GetApplicationSubscriptionTokenService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.navigation.GetBetfairEventsHierarchyService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.account.GetDeveloperAppKeysService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.GetVendorClientIdService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.login.KeepAliveService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor.ListAccountSubscriptionTokensService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListClearedOrdersService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListCompetitionsService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListCountriesService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListCurrentOrdersService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListEventTypesService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListEventsService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListMarketBookService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListRunnerBookService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListTimeRangesService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListVenuesService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListMarketCatalogueService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListMarketProfitAndLossService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ListMarketTypesService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.scores.ListRaceDetailsService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.login.LoginInteractiveDesktopService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.login.LoginInteractiveService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.login.LoginNonInteractiveService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.login.LogoutService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.PlaceOrdersService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.BetfairGlobalRequestsManager;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.PlaceRateLimiter;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.ReplaceOrdersService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting.UpdateOrdersService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LoginException;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAPINGException;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGAccountSubscription;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGApplicationSubscription;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGAffiliateRelation;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSubscriptionHistory;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGLoginStatus;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketCatalogue;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketBook;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventTypeResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketTypeResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCompetitionResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCountryCodeResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketProfitAndLoss;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGRaceDetails;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeRangeResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGVenueResult;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Betfair Exchange API-NG client.
 * <p>
 * Get a logged-in client from {@link #loginInteractive loginInteractive} or
 * {@link #loginNonInteractive loginNonInteractive}, or create one with a session token got
 * elsewhere. A client is thread-safe and cheap to create: the HTTP machinery of each operation is
 * built on its first call.
 *
 * <h2>Operations</h2>
 * <dl>
 * <dt>Login and session ({@link ISessionAPI})</dt>
 * <dd>{@link #loginInteractive loginInteractive}, {@link #loginNonInteractive loginNonInteractive},
 * {@link #loginInteractiveDesktop loginInteractiveDesktop},
 * {@link #getLoginResponse() getLoginResponse}, {@link #keepAlive() keepAlive},
 * {@link #logout() logout}, {@link #getSessionToken() getSessionToken},
 * {@link #setSessionToken(String) setSessionToken}, {@link #getAppKey()
 * getAppKey}, {@link #getJurisdiction() getJurisdiction}</dd>
 * <dt>Library settings</dt>
 * <dd>{@link #configure(EngineConfig) configure}, {@link #getConfig() getConfig}</dd>
 * <dt>Betting API, market data ({@link IBettingAPI})</dt>
 * <dd>{@link #listEventTypes listEventTypes}, {@link #listCompetitions listCompetitions},
 * {@link #listTimeRanges listTimeRanges}, {@link #listEvents listEvents},
 * {@link #listMarketTypes listMarketTypes}, {@link #listCountries listCountries},
 * {@link #listVenues listVenues}, {@link #listMarketCatalogue listMarketCatalogue},
 * {@link #listMarketBook listMarketBook}, {@link #listRunnerBook listRunnerBook},
 * {@link #listMarketProfitAndLoss listMarketProfitAndLoss}</dd>
 * <dt>Betting API, orders ({@link IBettingAPI})</dt>
 * <dd>{@link #placeOrders placeOrders}, {@link #cancelOrders cancelOrders},
 * {@link #replaceOrders replaceOrders}, {@link #updateOrders updateOrders},
 * {@link #listCurrentOrders listCurrentOrders}, {@link #listClearedOrders listClearedOrders},
 * {@link #maxOrdersToPlace() maxOrdersToPlace}, {@link #maxOrdersToCancel() maxOrdersToCancel},
 * {@link #maxOrdersToReplace() maxOrdersToReplace}, {@link #maxOrdersToUpdate()
 * maxOrdersToUpdate}</dd>
 * <dt>Navigation menu and Race Status API ({@link IBettingAPI})</dt>
 * <dd>{@link #getBetfairEventsHierarchy getBetfairEventsHierarchy},
 * {@link #listRaceDetails listRaceDetails}</dd>
 * <dt>Accounts API ({@link IAccountsAPI})</dt>
 * <dd>{@link #getAccountFunds getAccountFunds}, {@link #getAccountDetails getAccountDetails},
 * {@link #getAccountStatement getAccountStatement}, {@link #listCurrencyRates listCurrencyRates},
 * {@link #createDeveloperAppKeys createDeveloperAppKeys},
 * {@link #getDeveloperAppKeys() getDeveloperAppKeys}</dd>
 * <dt>Vendor Services API ({@link IVendorServicesAPI})</dt>
 * <dd>{@link #getVendorClientId() getVendorClientId},
 * {@link #getApplicationSubscriptionToken getApplicationSubscriptionToken},
 * {@link #activateApplicationSubscription activateApplicationSubscription},
 * {@link #cancelApplicationSubscription cancelApplicationSubscription},
 * {@link #updateApplicationSubscription updateApplicationSubscription},
 * {@link #listApplicationSubscriptionTokens listApplicationSubscriptionTokens},
 * {@link #listAccountSubscriptionTokens() listAccountSubscriptionTokens},
 * {@link #getApplicationSubscriptionHistory getApplicationSubscriptionHistory},
 * {@link #getAffiliateRelation getAffiliateRelation}</dd>
 * </dl>
 *
 * @see IBetfairExchangeAPING
 * @since 6.0.2
 */
public class BetfairAPINGClient implements IBetfairExchangeAPING {

    /**
     * Services (lazy, thread-safe). Each service is created only on its first
     * use, so {@code new BetfairAPINGClient(...)} stays cheap.
     */
    private final Lazy<LogoutService>                             mLogout                                   = new Lazy<>(LogoutService::new);
    private final Lazy<KeepAliveService>                          mKeepAlive                                = new Lazy<>(KeepAliveService::new);
    private final Lazy<GetAccountFundsService>                    mGetAccountFunds                          = new Lazy<>(GetAccountFundsService::new);
    private final Lazy<GetAccountDetailsService>                  mGetAccountDetails                        = new Lazy<>(GetAccountDetailsService::new);
    private final Lazy<GetAccountStatementService>                mGetAccountStatementService               = new Lazy<>(GetAccountStatementService::new);
    private final Lazy<GetDeveloperAppKeysService>                mGetDeveloperAppKeys                      = new Lazy<>(GetDeveloperAppKeysService::new);
    private final Lazy<CreateDeveloperAppKeysService>             mCreateDeveloperAppKeys                   = new Lazy<>(CreateDeveloperAppKeysService::new);
    private final Lazy<ListCurrencyRatesService>                  mListCurrencyRates                        = new Lazy<>(ListCurrencyRatesService::new);
    private final Lazy<ListCurrentOrdersService>                  mListCurrentOrders                        = new Lazy<>(ListCurrentOrdersService::new);
    private final Lazy<ListMarketCatalogueService>                mListMarketCatalogue                      = new Lazy<>(ListMarketCatalogueService::new);
    private final Lazy<ListClearedOrdersService>                  mListClearedOrdersService                 = new Lazy<>(ListClearedOrdersService::new);
    private final Lazy<ListMarketBookService>                     mListMarketBookService                    = new Lazy<>(ListMarketBookService::new);
    private final Lazy<ListRunnerBookService>                     mListRunnerBookService                    = new Lazy<>(ListRunnerBookService::new);
    private final Lazy<ListEventsService>                         mListEventsService                        = new Lazy<>(ListEventsService::new);
    private final Lazy<ListEventTypesService>                     mListEventTypesService                    = new Lazy<>(ListEventTypesService::new);
    private final Lazy<ListMarketTypesService>                    mListMarketTypesService                   = new Lazy<>(ListMarketTypesService::new);
    private final Lazy<ListCompetitionsService>                   mListCompetitionService                   = new Lazy<>(ListCompetitionsService::new);
    private final Lazy<PlaceOrdersService>                        mPlaceOrdersService                       = new Lazy<>(PlaceOrdersService::new);
    private final Lazy<CancelOrdersService>                       mCancelOrdersService                      = new Lazy<>(CancelOrdersService::new);
    private final Lazy<ReplaceOrdersService>                      mReplaceOrdersService                     = new Lazy<>(ReplaceOrdersService::new);
    private final Lazy<UpdateOrdersService>                       mUpdateOrdersService                      = new Lazy<>(UpdateOrdersService::new);
    private final Lazy<ListCountriesService>                      mListCountriesService                     = new Lazy<>(ListCountriesService::new);
    private final Lazy<ListTimeRangesService>                     mListTimeRangesService                    = new Lazy<>(ListTimeRangesService::new);
    private final Lazy<ListVenuesService>                         mListVenuesService                        = new Lazy<>(ListVenuesService::new);
    private final Lazy<ListRaceDetailsService>               mListRaceDetailsService              = new Lazy<>(ListRaceDetailsService::new);
    private final Lazy<GetBetfairEventsHierarchyService>          mGetBetfairEventsHierarchyService         = new Lazy<>(GetBetfairEventsHierarchyService::new);
    private final Lazy<GetApplicationSubscriptionTokenService>    mGetApplicationSubscriptionToken          = new Lazy<>(GetApplicationSubscriptionTokenService::new);
    private final Lazy<ActivateApplicationSubscriptionService>    mActivateApplicationSubscriptionService   = new Lazy<>(ActivateApplicationSubscriptionService::new);
    private final Lazy<CancelApplicationSubscriptionService>      mCancelApplicationSubscriptionService     = new Lazy<>(CancelApplicationSubscriptionService::new);
    private final Lazy<UpdateApplicationSubscriptionService>      mUpdateApplicationSubscriptionService     = new Lazy<>(UpdateApplicationSubscriptionService::new);
    private final Lazy<ListApplicationSubscriptionTokensService>  mListApplicationSubscriptionTokens         = new Lazy<>(ListApplicationSubscriptionTokensService::new);
    private final Lazy<GetAffiliateRelationService>               mGetAffiliateRelation                     = new Lazy<>(GetAffiliateRelationService::new);
    private final Lazy<GetVendorClientIdService>                  mGetVendorClientIdService                 = new Lazy<>(GetVendorClientIdService::new);
    private final Lazy<GetApplicationSubscriptionHistoryService>  mGetApplicationSubscriptionHistoryService = new Lazy<>(GetApplicationSubscriptionHistoryService::new);
    private final Lazy<ListAccountSubscriptionTokensService>      mListAccountSubscriptionTokens            = new Lazy<>(ListAccountSubscriptionTokensService::new);
    private final Lazy<ListMarketProfitAndLossService>            mListMarketProfitAndLoss                  = new Lazy<>(ListMarketProfitAndLossService::new);

    private final ExchangeJurisdiction mJurisdiction;
    // One instance of ApplicationKey must be shared among the all services
    // It will be set first time using login service
    private final String mAppKey;
    // One instance of session token must be shared among the all services
    // It will be set first time using login service
    // It could be updated using keepALive service
    private volatile String mSessionToken;
    // The answer of the login that made this client; null for a client built from a token
    private final NGLoginResponse mLoginResponse;
    // Process-wide, like the pool of requests in flight: see EngineConfig
    private static final PlaceRateLimiter PLACE_RATE_LIMITER = new PlaceRateLimiter(PlaceRateLimiter.SYSTEM_CLOCK);
    // The settings in force, as configure applied them
    private static EngineConfig sConfig = new EngineConfig();

    private static final Logger log = LoggerFactory.getLogger(BetfairAPINGClient.class);
    // The engine version is logged once per process, with the first client, as libraries do at start
    private static final AtomicBoolean sVersionLogged = new AtomicBoolean();
    // Betfair documents race status on the Global Exchange host only, for every jurisdiction,
    // while NEW_ZEALAND uses its own host for the Betting and Accounts APIs
    private static final String GLOBAL_API_ENDPOINT = "https://api.betfair.com/";

    /**
     * Creates a client with an empty application key and an empty session token, for the
     * {@link ExchangeJurisdiction#INTERNATIONAL INTERNATIONAL} jurisdiction.
     */
    public BetfairAPINGClient() {
        this(ExchangeJurisdiction.INTERNATIONAL, "", "");
    }

    /**
     * Creates a client for a session got elsewhere, for example from a login in a web view. Its
     * {@link #getLoginResponse()} is {@code null}.
     *
     * @param jurisdiction the jurisdiction of the account
     * @param appKey the application key
     * @param sessionToken the session token
     * @since 6.0.41
     */
    public BetfairAPINGClient(ExchangeJurisdiction jurisdiction, String appKey, String sessionToken) {
        this(jurisdiction, appKey, sessionToken, null);
    }

    private BetfairAPINGClient(ExchangeJurisdiction jurisdiction, String appKey, String sessionToken,
                               NGLoginResponse loginResponse) {
        mLoginResponse        = loginResponse;
        mJurisdiction         = jurisdiction;
        mSessionToken         = sessionToken;
        mAppKey               = appKey;
        if (sVersionLogged.compareAndSet(false, true)) {
            log.info("betfair-engine {}", IBetfairAPI.getLibraryVersion());
        }
        log.debug("Betfair API client created: jurisdiction={}, appKeySet={}, sessionTokenSet={}",
                mJurisdiction,
                mAppKey != null && !mAppKey.isEmpty(),
                mSessionToken != null && !mSessionToken.isEmpty());
    }

    /**
     * Snapshot of credentials and transport settings for this call.
     * Default endpoint is the exchange API; keepAlive/logout, navigation and race status override
     * it via {@link RequestContext#withEndpoint(String)}.
     */
    private RequestContext ctx() {
        return new RequestContext(
                mAppKey,
                mSessionToken,
                mJurisdiction.getExchangeAPIEndPoint());
    }

    private static RequestContext loginCtx(String appKey, String endpoint) {
        return new RequestContext(
                appKey,
                "",
                endpoint);
    }

    /**
     * Applies the settings of the library for all clients of this process (JVM): the limits on the
     * Betfair requests and the HTTP client. Each call replaces the whole configuration: a setting the
     * config does not set goes back to its default. Apply it at the start of the application,
     * before the first call; the calls made after it follow the new settings.
     * <p>
     * The library keeps a copy: changing {@code config} afterwards changes nothing. To change one
     * setting, start from the current ones:
     * {@snippet :
     * BetfairAPINGClient.configure(BetfairAPINGClient.getConfig().maxPlaceInstructionsPerSecond(500));
     * }
     *
     * @param config the settings
     * @since 6.0.42
     */
    public static synchronized void configure(EngineConfig config) {
        BetfairGlobalRequestsManager.setMaxInFlight(config.getMaxConcurrentRequestsInFlight());
        PLACE_RATE_LIMITER.setPerSecond(config.getMaxPlaceInstructionsPerSecond());
        SuperService.setOkHttpClient(config.getOkHttpClient());
        sConfig = copyOf(config);
    }

    /**
     * {@return a copy of the settings in force} The defaults until {@link #configure} is called.
     *
     * @since 6.0.42
     */
    public static synchronized EngineConfig getConfig() {
        return copyOf(sConfig);
    }

    private static EngineConfig copyOf(EngineConfig config) {
        return new EngineConfig()
                .maxConcurrentRequestsInFlight(config.getMaxConcurrentRequestsInFlight())
                .maxPlaceInstructionsPerSecond(config.getMaxPlaceInstructionsPerSecond())
                .okHttpClient(config.getOkHttpClient());
    }

    @Override
    public final String getSessionToken() {
        return mSessionToken;
    }

    @Override
    public final void setSessionToken(String token) {
        mSessionToken = token;
    }

    @Override
    public String getAppKey() {
        return mAppKey;
    }

    @Override
    public ExchangeJurisdiction getJurisdiction() {
        return mJurisdiction;
    }

    @Override
    public int maxOrdersToPlace() {
        return 200;
    }

    @Override
    public int maxOrdersToCancel() {
        return 60;
    }

    @Override
    public int maxOrdersToUpdate() {
        return 60;
    }

    @Override
    public int maxOrdersToReplace() {
        return 60;
    }

    /**
     * Logs in to Betfair with a username and a password through the interactive login API.
     * <p>
     * The login succeeds with the status {@link NGLoginStatus#SUCCESS} or
     * {@link NGLoginStatus#LIMITED_ACCESS}. To see which of the two, read the status of
     * {@link #getLoginResponse()} of the returned client, an {@link NGLoginInteractiveResponse}.
     * Betfair refuses the login with the status {@link NGLoginStatus#LOGIN_RESTRICTED} or
     * {@link NGLoginStatus#FAIL}. Both statuses come with an error that tells why:
     * {@snippet :
     * try {
     *     BetfairAPINGClient client = BetfairAPINGClient.loginInteractive(
     *             ExchangeJurisdiction.INTERNATIONAL, appKey, username, password);
     *     NGLoginInteractiveResponse login = (NGLoginInteractiveResponse) client.getLoginResponse();
     *     if (login.getStatus() == NGLoginStatus.LIMITED_ACCESS) {
     *         // A session, but the account cannot bet, for example while it is suspended
     *         System.out.println("Limited access: " + login.getError());
     *     }
     * } catch (LoginException e) {
     *     NGLoginInteractiveResponse login = (NGLoginInteractiveResponse) e.getResponse();
     *     if (login.getStatus() == NGLoginStatus.LOGIN_RESTRICTED) {
     *         // For example STRONG_AUTH_CODE_REQUIRED: append the code to the password
     *         System.out.println("Login restricted: " + login.getError());
     *     } else {
     *         System.out.println("Login failed: " + login.getError());
     *     }
     * }
     * }
     *
     * @param jurisdiction the jurisdiction of the account
     * @param appKey the application key
     * @param login the username
     * @param pass the password
     * @return a client bound to the new session
     * @throws LoginException if Betfair refuses the login. {@link LoginException#getResponse()} is an
     *                        {@link NGLoginInteractiveResponse} with the status and the error.
     * @throws IOException if the call fails for another reason, such as a network error
     * @since 6.0.48
     */
    public static BetfairAPINGClient loginInteractive(ExchangeJurisdiction jurisdiction, String appKey, String login, String pass) throws LoginException, IOException {
        NGLoginInteractiveResponse lloginResponse = new LoginInteractiveService().makeLogin(
                loginCtx(appKey, jurisdiction.getInteractiveNonDesktopLoginEndPoint()), login, pass);

        // Betfair creates a session only with these two statuses
        NGLoginStatus status = lloginResponse.getStatus();
        String token = status == NGLoginStatus.SUCCESS || status == NGLoginStatus.LIMITED_ACCESS
                ? lloginResponse.getToken() : null;
        if (token != null) {
            return new BetfairAPINGClient(jurisdiction, appKey, token, lloginResponse);
        } else {
            throw new LoginException("Interactive login has failed", lloginResponse);
        }
    }

    /**
     * Logs in to Betfair with a username, a password and a client certificate, the login meant
     * for bots.
     * <p>
     * The login succeeds when Betfair answers {@code SUCCESS} with a session token.
     *
     * @param jurisdiction the jurisdiction of the account
     * @param appKey the application key
     * @param login the username
     * @param pass the password
     * @param keyStoreFile a PKCS #12 key store with the private key and the certificate
     * @param keyStorePassword the password of the key store
     * @return a client bound to the new session
     * @throws LoginException if Betfair refuses the login. {@link LoginException#getResponse()} is an
     *                        {@link NGLoginNonInteractiveResponse} with the reason as its login status.
     * @throws IOException if the call fails for another reason, such as a network error, or
     *                     the key store cannot be read
     * @since 6.0.48
     */
    public static BetfairAPINGClient loginNonInteractive(ExchangeJurisdiction jurisdiction, String appKey, String login, String pass, InputStream keyStoreFile, String keyStorePassword) throws LoginException, IOException {
        NGLoginNonInteractiveResponse lloginResponse = new LoginNonInteractiveService().makeLogin(
                loginCtx(appKey, jurisdiction.getNonInteractiveLoginEndPoint()), login, pass, keyStoreFile, keyStorePassword);

        // The response gives a token only for a status that creates a session
        // Betfair creates a session only with the login status SUCCESS
        String token = "SUCCESS".equals(lloginResponse.getLoginStatus()) ? lloginResponse.getSessionToken() : null;
        if (token != null) {
            return new BetfairAPINGClient(jurisdiction, appKey, token, lloginResponse);
        } else {
            throw new LoginException("Noninteractive login has failed", lloginResponse);
        }
    }

    /**
     * Logs in to Betfair with the answer of the Betfair login page, the interactive login for a
     * browser or a web view.
     * <p>
     * Open the page at {@link ExchangeJurisdiction#getInteractiveDesktopLoginUrl}. After the user
     * logs in, the page posts a form to the redirect URL: pass its body here. The form has the
     * session token {@code ssoid}, or {@code errorCode} if the login failed. This method makes no
     * network call.
     *
     * @param jurisdiction the jurisdiction of the account
     * @param appKey the application key the login page was opened with
     * @param postBody the body of the form, URL-encoded as the page posted it
     * @return a client bound to the new session
     * @throws LoginException if the form has no session token. {@link LoginException#getResponse()}
     *                        is an {@link NGLoginInteractiveDesktopResponse} with the error code.
     * @throws IllegalArgumentException if the body is not valid URL-encoded data
     * @since 6.0.50
     */
    public static BetfairAPINGClient loginInteractiveDesktop(ExchangeJurisdiction jurisdiction, String appKey, String postBody) throws LoginException {
        NGLoginInteractiveDesktopResponse lloginResponse = new LoginInteractiveDesktopService().readLogin(postBody);

        // The login page posts a session token only when the login succeeds
        String token = lloginResponse.getSsoid();
        if (token != null && !token.isEmpty()) {
            return new BetfairAPINGClient(jurisdiction, appKey, token, lloginResponse);
        } else {
            throw new LoginException("Interactive desktop login has failed", lloginResponse);
        }
    }

    /**
     * {@return the answer of the login that made this client, or {@code null} for a client built
     * from a session token} After {@link #loginInteractive loginInteractive} it is an
     * {@link NGLoginInteractiveResponse}, whose status tells {@link NGLoginStatus#SUCCESS} from
     * {@link NGLoginStatus#LIMITED_ACCESS}; after {@link #loginNonInteractive loginNonInteractive}
     * an {@link NGLoginNonInteractiveResponse}; after
     * {@link #loginInteractiveDesktop loginInteractiveDesktop} an
     * {@link NGLoginInteractiveDesktopResponse}.
     *
     * @since 6.0.8
     */
    public NGLoginResponse getLoginResponse() {
        return mLoginResponse;
    }

    @Override
    public NGLogoutResponse logout() throws IOException {
        NGLogoutResponse llogoutResponse = mLogout.get().makeLogout(ctx().withEndpoint(mJurisdiction.getLogoutEndPoint()));

        setSessionToken("");

        return llogoutResponse;
    }

    @Override
    public NGKeepAliveResponse keepAlive() throws IOException {
        NGKeepAliveResponse lKeepAliveResponse = mKeepAlive.get().keepAlive(ctx().withEndpoint(mJurisdiction.getKeepAliveEndPoint()));

        // Only a successful keep-alive hands out a token
        if (lKeepAliveResponse.isSuccessfulKeepAlive() && lKeepAliveResponse.getToken() != null) {
            setSessionToken(lKeepAliveResponse.getToken());
        }

        return lKeepAliveResponse;
    }

    @Override
    public NGAccountFundsResponse getAccountFunds(NGGetAccountFundsRequest request) throws IOException {
        return mGetAccountFunds.get().getAccountFunds(ctx(), request);
    }

    @Override
    public NGAccountDetailsResponse getAccountDetails(NGGetAccountDetailsRequest request) throws IOException {
        return mGetAccountDetails.get().getAccountDetails(ctx(), request);
    }

    @Override
    public NGCurrentOrderSummaryReport listCurrentOrders(NGListCurrentOrdersRequest request) throws IOException {
        return mListCurrentOrders.get().getCurrentOrders(ctx(), request);
    }

    @Override
    public List<NGMarketCatalogue> listMarketCatalogue(NGListMarketCatalogueRequest request) throws IOException {
        return orEmpty(mListMarketCatalogue.get().getMarketCatalogue(ctx(), request));
    }

    @Override
    public NGClearedOrderSummaryReport listClearedOrders(NGListClearedOrdersRequest request) throws IOException {
        return mListClearedOrdersService.get().listClearedOrders(ctx(), request);
    }

    @Override
    public List<NGMarketBook> listMarketBook(NGListMarketBookRequest request) throws IOException {
        return orEmpty(mListMarketBookService.get().listMarketBook(ctx(), request));
    }

    @Override
    public List<NGMarketBook> listRunnerBook(NGListRunnerBookRequest request) throws IOException {
        return orEmpty(mListRunnerBookService.get().listRunnerBook(ctx(), request));
    }

    @Override
    public List<NGEventResult> listEvents(NGListEventsRequest request) throws IOException {
        return orEmpty(mListEventsService.get().getEventList(ctx(), request));
    }

    @Override
    public List<NGEventTypeResult> listEventTypes(NGListEventTypesRequest request) throws IOException {
        return orEmpty(mListEventTypesService.get().getEventTypesList(ctx(), request));
    }

    @Override
    public List<NGMarketTypeResult> listMarketTypes(NGListMarketTypesRequest request) throws IOException {
        return orEmpty(mListMarketTypesService.get().getMarketTypesList(ctx(), request));
    }

    @Override
    public List<NGCompetitionResult> listCompetitions(NGListCompetitionsRequest request) throws IOException {
        return orEmpty(mListCompetitionService.get().getCompetitions(ctx(), request));
    }

    @Override
    public NGPlaceExecutionReport placeOrders(NGPlaceOrdersRequest request) throws IOException {
        try {
            PLACE_RATE_LIMITER.acquire(request.getInstructions().size());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for the place rate limit", e);
        }
        return mPlaceOrdersService.get().placeOrders(ctx(), request);
    }

    @Override
    public NGCancelExecutionReport cancelOrders(NGCancelOrdersRequest request) throws IOException {
        return mCancelOrdersService.get().cancelOrders(ctx(), request);
    }

    @Override
    public NGReplaceExecutionReport replaceOrders(NGReplaceOrdersRequest request) throws IOException {
        return mReplaceOrdersService.get().replaceOrders(ctx(), request);
    }

    @Override
    public NGUpdateExecutionReport updateOrders(NGUpdateOrdersRequest request) throws IOException {
        return mUpdateOrdersService.get().updateOrders(ctx(), request);
    }

    @Override
    public List<NGCountryCodeResult> listCountries(NGListCountriesRequest request) throws IOException {
        return orEmpty(mListCountriesService.get().getCountries(ctx(), request));
    }

    @Override
    public List<NGTimeRangeResult> listTimeRanges(NGListTimeRangesRequest request) throws IOException {
        return orEmpty(mListTimeRangesService.get().listTimeRanges(ctx(), request));
    }

    @Override
    public List<NGVenueResult> listVenues(NGListVenuesRequest request) throws IOException {
        return orEmpty(mListVenuesService.get().listVenues(ctx(), request));
    }

    @Override
    public NGAccountStatementReport getAccountStatement(NGGetAccountStatementRequest request) throws IOException {
        return mGetAccountStatementService.get().getAccountStatement(ctx(), request);
    }

    @Override
    public List<NGDeveloperApp> getDeveloperAppKeys() throws IOException {
        return orEmpty(mGetDeveloperAppKeys.get().getDeveloperAppKeys(ctx()));
    }

    @Override
    public NGDeveloperApp createDeveloperAppKeys(NGCreateDeveloperAppKeysRequest request) throws IOException {
        return mCreateDeveloperAppKeys.get().createDeveloperAppKeys(ctx(), request);
    }

    @Override
    public List<NGCurrencyRate> listCurrencyRates(NGListCurrencyRatesRequest request) throws IOException {
        return orEmpty(mListCurrencyRates.get().listCurrencyRates(ctx(), request));
    }

    @Override
    public List<NGRaceDetails> listRaceDetails(NGListRaceDetailsRequest request) throws IOException {
        return orEmpty(mListRaceDetailsService.get().getRaceDetails(ctx().withEndpoint(GLOBAL_API_ENDPOINT), request));
    }

    @Override
    public NGEventHierarchyRoot getBetfairEventsHierarchy(String locale) throws LAPINGException, IOException {
        return mGetBetfairEventsHierarchyService.get().getEventsHierarchy(ctx().withEndpoint(mJurisdiction.getNavigationEndPoint()), locale);
    }

    ////////////////////// Vendor operations /////////////////////

    @Override
    public String getApplicationSubscriptionToken(NGGetApplicationSubscriptionTokenRequest request, final String vendorSessionToken) throws IOException {
        String subscriptionToken = mGetApplicationSubscriptionToken.get().getToken(ctx(), vendorSessionToken, request);

        return subscriptionToken;
    }

    @Override
    public NGStatus activateApplicationSubscription(NGActivateApplicationSubscriptionRequest request) throws IOException {
        String response = mActivateApplicationSubscriptionService.get().activate(ctx(), request);

        return NGStatus.safeValueOf(response);
    }

    @Override
    public NGStatus cancelApplicationSubscription(NGCancelApplicationSubscriptionRequest request) throws IOException {
        String response = mCancelApplicationSubscriptionService.get().cancel(ctx(), request);

        return NGStatus.safeValueOf(response);
    }

    @Override
    public String updateApplicationSubscription(NGUpdateApplicationSubscriptionRequest request) throws IOException {
        return mUpdateApplicationSubscriptionService.get().update(ctx(), request);
    }

    @Override
    public List<NGApplicationSubscription> listApplicationSubscriptionTokens(NGListApplicationSubscriptionTokensRequest request) throws IOException {
        return orEmpty(mListApplicationSubscriptionTokens.get().listApplicationSubscriptionTokens(ctx(), request));
    }

    @Override
    public List<NGAffiliateRelation> getAffiliateRelation(NGGetAffiliateRelationRequest request) throws IOException {
        return orEmpty(mGetAffiliateRelation.get().getAffiliateRelation(ctx(), request));
    }

    @Override
    public String getVendorClientId() throws IOException {
        String vendorId = mGetVendorClientIdService.get().getVendorClientId(ctx());

        return vendorId;
    }

    @Override
    public List<NGSubscriptionHistory> getApplicationSubscriptionHistory(NGGetApplicationSubscriptionHistoryRequest request) throws IOException {
        return orEmpty(mGetApplicationSubscriptionHistoryService.get().getSubscriptionHistory(ctx(), request));
    }

    @Override
    public List<NGAccountSubscription> listAccountSubscriptionTokens() throws IOException {
        return orEmpty(mListAccountSubscriptionTokens.get().listAccountSubscriptionTokens(ctx()));
    }

    @Override
    public List<NGMarketProfitAndLoss> listMarketProfitAndLoss(NGListMarketProfitAndLossRequest request) throws IOException {
        return orEmpty(mListMarketProfitAndLoss.get().listMarketProfitAndLoss(ctx(), request));
    }

    // A response without a body reads as an empty list
    private static <T> List<T> orEmpty(List<T> list) {
        return list != null ? list : new ArrayList<>();
    }

    /**
     * Thread-safe lazy holder. On the first call to {@link #get()}, invokes
     * the supplied factory to create the value; subsequent calls return the
     * cached instance. Uses the double-checked locking idiom with a volatile
     * field, so the factory runs at most once even under concurrent first use.
     */
    static final class Lazy<T> implements Supplier<T> {
        private volatile T value;
        private final Supplier<T> factory;

        Lazy(Supplier<T> factory) {
            this.factory = factory;
        }

        @Override
        public T get() {
            T v = value;
            if (v == null) {
                synchronized (this) {
                    v = value;
                    if (v == null) {
                        value = v = factory.get();
                    }
                }
            }
            return v;
        }
    }
}
