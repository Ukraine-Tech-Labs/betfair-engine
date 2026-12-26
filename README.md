# betfair-engine

A Java client engine that implements the [Betfair Exchange API](https://docs.developer.betfair.com/):
the Betting API, the Accounts API, the Vendor API, the Login API (interactive login with a username
and a password, interactive login through the Betfair login page for desktop applications,
non-interactive login with a client certificate for bots), the Keep-Alive methods, the Navigation
menu and the Race Status API.

- Product page: https://www.betondroid.com/betengine
- API documentation (Javadoc): https://www.betondroid.com/betfair-engine/javadoc/
- License: [LGPL-3.0-only](COPYING.LESSER)

> [!CAUTION]
> **This library is not made, endorsed or supported by Betfair. Betfair is a trademark of its owner.**

## Requirements

- Java 21 or later.
- A Betfair account and an application key from the
  [Betfair Developer Program](https://docs.developer.betfair.com/).

The library itself depends on Retrofit 3, OkHttp 5, Gson and the SLF4J API. It is a Java
[JPMS](https://www.geeksforgeeks.org/java/jpms-java-platform-module-system/) module,
[`com.ukrainetechlabs.betfair.engine`][module].

## Installation

The library is not on Maven Central yet. Build it and install it into your local Maven repository
(JDK 21 and Maven are required):

```bash
git clone https://github.com/Ukraine-Tech-Labs/betfair-engine.git
cd betfair-engine
mvn install
```

For Gradle, also add `mavenLocal()` to `repositories`.

Gradle:

```groovy
dependencies {
    implementation 'com.ukrainetechlabs.betfair:betfair-engine:6.1.0'
}
```

Maven:

```xml
<dependency>
    <groupId>com.ukrainetechlabs.betfair</groupId>
    <artifactId>betfair-engine</artifactId>
    <version>6.1.0</version>
</dependency>
```

## Quick start

Log in, list the event types, log out:

```java
BetfairAPINGClient client = BetfairAPINGClient.loginInteractive(
        ExchangeJurisdiction.INTERNATIONAL, appKey, username, password);
if (client.getLoginResponse() instanceof NGLoginInteractiveResponse login
        && login.getStatus() == NGLoginStatus.LIMITED_ACCESS) {
    System.out.println("The account has limited access: " + login.getError());
}

List<NGEventTypeResult> results = client.listEventTypes(new NGListEventTypesRequest());
for (NGEventTypeResult result : results) {
    NGEventType eventType = result.getEventType();
    System.out.println(eventType.getName() + ": " + result.getMarketCount() + " markets");
}

client.logout();
```

The example above logs in with a username and a password ([`loginInteractive`][loginInteractive]). All available
operations are listed by API in the Javadoc of [`BetfairAPINGClient`][BetfairAPINGClient].

## Logging

The library logs through the [SLF4J](https://www.slf4j.org/) facade: it depends on `slf4j-api`
only and ships no logging backend. The application chooses the backend at build time by adding an
SLF4J 2 provider to its own dependencies, for example Logback (`ch.qos.logback:logback-classic`),
and can switch it the same way.

Without a provider SLF4J prints one warning to the standard error output at startup and drops the library's log messages.

### Turning the library log on

Add an SLF4J provider. Gradle:

```groovy
dependencies {
    runtimeOnly 'ch.qos.logback:logback-classic:1.5.21'
}
```

Maven:

```xml
<dependency>
    <groupId>ch.qos.logback</groupId>
    <artifactId>logback-classic</artifactId>
    <version>1.5.21</version>
    <scope>runtime</scope>
</dependency>
```

### What the library logs

The library's loggers are named after its classes, under `com.ukrainetechlabs.betfair.engine`:

- ERROR: a failure of the library or of its setup that the application should fix;
- WARN: something Betfair sent that the library cannot read or does not know;
- INFO: rare events of the library's life, such as its version at start;
- DEBUG: details for debugging.

Set their level in the configuration of the SLF4J backend, for example `com.ukrainetechlabs.betfair.engine`
at INFO.

### Logging the HTTP traffic

The library does not log the HTTP traffic: it is a setting of the OkHttp client, like the
timeouts (see "Your own OkHttpClient"). An application that wants every request and response in
full adds `com.squareup.okhttp3:logging-interceptor`, of the OkHttp version the library uses
(5.5.1), and gives the library a client with its interceptor:

```java
HttpLoggingInterceptor log = new HttpLoggingInterceptor();
log.redactHeader("X-Authentication");   // the session token
log.redactHeader("X-Application");      // the application key
log.setLevel(HttpLoggingInterceptor.Level.BODY);
BetfairAPINGClient.configure(new EngineConfig()
        .okHttpClient(new OkHttpClient.Builder().addInterceptor(log).build()));
```

Without the two `redactHeader` lines the log shows the session token and the application key. The
body of a keep-alive answer holds the session token whatever the headers: log the traffic for
debugging only.

## Ids

Ids have the types of the Betfair reference. Market, bet, event, event type, competition and match
ids are strings, as Betfair sends and expects them; a market id keeps its exchange prefix:
`"1.234567890"`. Selection ids are `long`, handicaps `double`. The legacy data of an account
statement item keeps its numbers, as the reference has them.

## Errors

The library does not swallow errors. Every operation throws `IOException` or a subclass of it,
so one `catch (IOException e)` covers them all. When Betfair answers with an HTTP error, the library
reads the body and throws:

- [`LAPINGException`][LAPINGException] for an [`APINGException`][APINGException], the error of the Betting API: the code is in
  `e.getDetail().getAPINGException().getErrorCode()`, for example `INVALID_SESSION_INFORMATION`;
- [`LAccountingException`][LAccountingException] for an [`AccountAPINGException`][AccountAPINGException], the error of the Accounts API: the code
  is in `e.getDetail().getAccountAPINGException().getErrorCode()`;
- [`BetfairHTMLEncodedException`][BetfairHTMLEncodedException] for an HTML page instead of JSON, for example a 503 page of a
  proxy: [`getFaultCode()`][getFaultCode()] is the HTTP status, [`getHtmlDetails()`][getHtmlDetails()] the page;
- a plain `IOException` for any other body, with the HTTP status and the body in the message:
  `Error code 400 was returned: {"code":"UAG-001","message":"Invalid Input"}`.

[`getJson()`][getJson()] of both Betfair exceptions gives the error as Betfair sent it. A network failure is a
plain `IOException` from OkHttp. A refused login throws [`LoginException`][LoginException], which carries the login
answer.

## Configuration

The settings of the library hold for all clients of the process (JVM). They go in an
[`EngineConfig`][EngineConfig], applied once at start, before the first call:

```java
BetfairAPINGClient.configure(new EngineConfig()
        .maxConcurrentRequestsInFlight(3)       // see "Optional limiters"
        .maxPlaceInstructionsPerSecond(1000));
```

A setting left out keeps its default: no limits and the library's own HTTP client. Each
[`configure`][configure] replaces the whole configuration, and the library keeps a copy of it. To change one
setting later, start from the settings in force:

```java
BetfairAPINGClient.configure(BetfairAPINGClient.getConfig().maxPlaceInstructionsPerSecond(500));
```

## Your own OkHttpClient

The library makes its HTTP calls with OkHttp. By default it makes an `OkHttpClient` of its own. An
application that has its own client gives it to the library in the configuration:

```java
OkHttpClient http = new OkHttpClient.Builder()
        .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("proxy.example.com", 8080)))
        .addInterceptor(myInterceptor)
        .build();
BetfairAPINGClient.configure(new EngineConfig().okHttpClient(http));   // null = the library's own
```

The library builds its calls with `http.newBuilder()`, so they share with the rest of the
application the connection pool and the threads, the proxy, the DNS, the TLS settings and the
certificate pinning, the interceptors and the event listener, the timeouts and gzip. Over that the
library adds, for its calls only, the `Accept` and `Connection` headers; they run after the
interceptors of the application. The client of the application
does not change.

The library's own client keeps OkHttp's defaults, gzip included, with a connect, read and write
timeout of 15 seconds each, longer than the longest in-play bet delay. Other timeouts, or any other
setting, come with your own client; so does turning gzip off, with an interceptor:

```java
BetfairAPINGClient.configure(new EngineConfig().okHttpClient(new OkHttpClient.Builder()
        .readTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(chain -> chain.proceed(chain.request().newBuilder()
                .header("Accept-Encoding", "identity").build()))   // no gzip
        .build()));
```

## TLS

The library uses the TLS of its HTTP client: by default, the platform's default TLS. To use other
TLS settings, set them in your own `OkHttpClient` (see above). For example, a TLS 1.3 only client:

```java
ConnectionSpec tls13 = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS)
        .tlsVersions(TlsVersion.TLS_1_3)
        .build();
BetfairAPINGClient.configure(new EngineConfig().okHttpClient(new OkHttpClient.Builder()
        .connectionSpecs(List.of(tls13))
        .build()));
```

A new client replaces the previous one for the calls that follow, without a new login: the library
closes the idle connections of the previous client, and calls in flight finish on theirs. The
certificate login keeps its own TLS settings.

## Request limits

Betfair rejects requests with [`TOO_MANY_REQUESTS`][TOO_MANY_REQUESTS] over two limits, both per account:

- **Requests in flight:** at most 3 requests sent and not yet answered, for [`listMarketBook`][listMarketBook] with
  an `orderProjection` or a `matchProjection`, [`listCurrentOrders`][listCurrentOrders] and [`listMarketProfitAndLoss`][listMarketProfitAndLoss]
  together, and 3 more for [`listClearedOrders`][listClearedOrders].
- **Instructions per second:** more than 1000 instructions submitted in one second by
  [`placeOrders`][placeOrders], [`cancelOrders`][cancelOrders], [`replaceOrders`][replaceOrders] and [`updateOrders`][updateOrders].

See [Betting Exceptions](https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687450/Betting+Exceptions)
and [Why am I receiving the TOO_MANY_REQUESTS error?](https://support.developer.betfair.com/hc/en-us/articles/360000406111-Why-am-I-receiving-the-TOO-MANY-REQUESTS-error).

### Optional limiters

The library can hold calls back so that they wait instead of failing. Both limiters are off by
default and are set in the configuration, for the whole process (JVM), for all clients:

```java
BetfairAPINGClient.configure(new EngineConfig()
        .maxConcurrentRequestsInFlight(3)        // recommended: 3; 0 = no limit
        .maxPlaceInstructionsPerSecond(1000));   // recommended: 1000; 0 = no limit
```

- [`maxConcurrentRequestsInFlight`][maxConcurrentRequestsInFlight] counts [`listMarketBook`][listMarketBook] (only with an order or match
  projection), [`listCurrentOrders`][listCurrentOrders], [`listMarketProfitAndLoss`][listMarketProfitAndLoss] and [`listClearedOrders`][listClearedOrders] in one pool.
  Betfair gives [`listClearedOrders`][listClearedOrders] a pool of its own, so one pool is stricter, never looser. A call
  over the limit waits until an earlier one finishes.
- [`maxPlaceInstructionsPerSecond`][maxPlaceInstructionsPerSecond] counts [`placeOrders`][placeOrders] instructions only: cancel, replace and
  update instructions also count toward the 1000 of Betfair, but are not held back.

Both limits are kept per process. Several accounts in one process share them and slow each other
down. Several processes using one account each get the full limits; keeping their sum within the
Betfair limits is up to the application.

### Not handled by the library

- **Market Data Request Limits.** The application must keep the weight of its [`listMarketBook`][listMarketBook],
  [`listRunnerBook`][listRunnerBook], [`listMarketCatalogue`][listMarketCatalogue] and [`listMarketProfitAndLoss`][listMarketProfitAndLoss] requests within Betfair's
  limits; a request over them fails with [`TOO_MUCH_DATA`][TOO_MUCH_DATA].
- **Instructions per call.** The library does not check how many instructions a [`placeOrders`][placeOrders],
  [`cancelOrders`][cancelOrders], [`updateOrders`][updateOrders] or [`replaceOrders`][replaceOrders] call carries.

## Known issues

- [`maxOrdersToPlace()`][maxOrdersToPlace()], [`maxOrdersToCancel()`][maxOrdersToCancel()], [`maxOrdersToUpdate()`][maxOrdersToUpdate()] and [`maxOrdersToReplace()`][maxOrdersToReplace()]
  always return the Global Exchange (international) values: 200, 60, 60 and 60. Other
  jurisdictions can have other limits.
- [`listRaceDetails`][listRaceDetails] returns an empty list when the Race Status API answers with an error. That API
  is JSON-RPC: it sends its errors with HTTP 200 in the `error` member, which the library does not
  read yet.
- **Place rate limit is not fair.** The place rate limit keeps [`placeOrders`][placeOrders] under the Betfair
  limit of 1000 instructions a second, so Betfair does not reject calls with [`TOO_MANY_REQUESTS`][TOO_MANY_REQUESTS].
  It keeps the rate, but not the order of waiting calls. A call larger than a fifth of the rate
  waits for a free fifth. A steady flow of small calls near the rate can keep it waiting without
  end. **The limit is off by default.**

## Not implemented

- **Heartbeat API.** Not implemented.
- **Exchange Stream API.** [`exchange.stream.BetfairAPIStreamClient`][exchange.stream.BetfairAPIStreamClient] is only a placeholder; its constructor throws `UnsupportedOperationException`.
- **Games API.** [`games.BetfairAPIGamesClient`][games.BetfairAPIGamesClient] is only a placeholder; its constructor throws `UnsupportedOperationException`.
- **Vendor Web API (OAuth 2) and all web related API calls.** Not implemented.

## Used by

betfair-engine is used by:

| | |
|---|---|
| <img src="apps/betondroid.png" width="48" height="48" alt="BetOnDroid"> | [BetOnDroid](https://www.betondroid.com): trading on the Betfair exchange from Android |

## License

Copyright © 2012–2027 [Ukraine Tech Labs LLC](https://www.ukrainetechlabs.com).

The library is free software under the GNU Lesser General Public License, version 3 only
(LGPL-3.0-only): see [COPYING.LESSER](COPYING.LESSER) and [COPYING](COPYING).

[module]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/module-summary.html
[loginInteractive]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/BetfairAPINGClient.html#loginInteractive%28com.ukrainetechlabs.betfair.engine.exchange.ng.ExchangeJurisdiction,java.lang.String,java.lang.String,java.lang.String%29
[BetfairAPINGClient]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/BetfairAPINGClient.html
[LAPINGException]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/LAPINGException.html
[APINGException]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/APINGException.html
[LAccountingException]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/LAccountingException.html
[AccountAPINGException]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/AccountAPINGException.html
[BetfairHTMLEncodedException]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/BetfairHTMLEncodedException.html
[getFaultCode()]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/BetfairHTMLEncodedException.html#getFaultCode%28%29
[getHtmlDetails()]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/BetfairHTMLEncodedException.html#getHtmlDetails%28%29
[getJson()]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/LAPINGException.html#getJson%28%29
[LoginException]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/exceptions/LoginException.html
[EngineConfig]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/EngineConfig.html
[configure]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/BetfairAPINGClient.html#configure%28com.ukrainetechlabs.betfair.engine.exchange.ng.EngineConfig%29
[listMarketBook]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#listMarketBook%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketBookRequest%29
[listCurrentOrders]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#listCurrentOrders%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrentOrdersRequest%29
[listMarketProfitAndLoss]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#listMarketProfitAndLoss%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketProfitAndLossRequest%29
[listClearedOrders]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#listClearedOrders%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListClearedOrdersRequest%29
[placeOrders]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#placeOrders%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGPlaceOrdersRequest%29
[cancelOrders]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#cancelOrders%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelOrdersRequest%29
[replaceOrders]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#replaceOrders%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGReplaceOrdersRequest%29
[updateOrders]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#updateOrders%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateOrdersRequest%29
[maxConcurrentRequestsInFlight]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/EngineConfig.html#maxConcurrentRequestsInFlight%28int%29
[maxPlaceInstructionsPerSecond]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/EngineConfig.html#maxPlaceInstructionsPerSecond%28int%29
[listRunnerBook]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#listRunnerBook%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRunnerBookRequest%29
[listMarketCatalogue]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#listMarketCatalogue%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketCatalogueRequest%29
[maxOrdersToPlace()]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#maxOrdersToPlace%28%29
[maxOrdersToCancel()]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#maxOrdersToCancel%28%29
[maxOrdersToUpdate()]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#maxOrdersToUpdate%28%29
[maxOrdersToReplace()]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#maxOrdersToReplace%28%29
[listRaceDetails]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/ng/IBettingAPI.html#listRaceDetails%28com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRaceDetailsRequest%29
[exchange.stream.BetfairAPIStreamClient]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/exchange/stream/BetfairAPIStreamClient.html
[games.BetfairAPIGamesClient]: https://www.betondroid.com/betfair-engine/javadoc/com.ukrainetechlabs.betfair.engine/com/ukrainetechlabs/betfair/engine/games/BetfairAPIGamesClient.html
[TOO_MANY_REQUESTS]: https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687450/Betting+Exceptions
[TOO_MUCH_DATA]: https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687450/Betting+Exceptions
