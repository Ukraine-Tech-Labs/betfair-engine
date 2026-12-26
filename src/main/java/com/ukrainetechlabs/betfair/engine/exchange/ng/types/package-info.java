// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

/**
 * Data types of the Betfair Exchange API-NG.
 * <p>
 * The names follow the Betfair API-NG reference, with an {@code NG} prefix. Ids have the types of
 * the reference: market, bet, event, event type, competition and match ids are strings, as
 * Betfair sends them, a market id with its exchange prefix ({@code 1.234567890}); selection ids
 * are {@code long}. Dates are
 * {@link java.time.LocalDateTime} values in the default time zone the JVM had when this library
 * was loaded. A missing date is {@code null}.
 * <p>
 * Reading an object from several threads is safe once it is safely published. Changes to an
 * object are not synchronized.
 *
 * @see com.ukrainetechlabs.betfair.engine.exchange.ng.IBetfairExchangeAPING
 * @since 6.0.2
 */
package com.ukrainetechlabs.betfair.engine.exchange.ng.types;
