// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Status of a horse or greyhound race.
 *
 * @since 6.0.21
 */
public enum NGRaceStatus {
    /**
     * There is no data available for this race.
     */
    DORMANT,
    /**
     * The start of the race has been delayed.
     */
    DELAYED,
    /**
     * The horses or greyhounds are in the parade ring.
     */
    PARADING,
    /**
     * The horses are going down to the starting post.
     */
    GOINGDOWN,
    /**
     * The horses are going behind the stalls.
     */
    GOINGBEHIND,
    /**
     * The greyhounds are approaching the traps.
     */
    APPROACHING,
    /**
     * The greyhounds are being put in the traps.
     */
    GOINGINTRAPS,
    /**
     * The hare has been started.
     */
    HARERUNNING,
    /**
     * The horses are at the post.
     */
    ATTHEPOST,
    /**
     * The race has started.
     */
    OFF,
    /**
     * The race has finished.
     */
    FINISHED,
    /**
     * The result has been declared. Greyhounds only.
     */
    FINALRESULT,
    /**
     * There has been a false start.
     */
    FALSESTART,
    /**
     * The result of the race is subject to a photo finish.
     */
    PHOTOGRAPH,
    /**
     * The result of the race has been announced.
     */
    RESULT,
    /**
     * The jockeys have weighed in.
     */
    WEIGHEDIN,
    /**
     * The race has been declared void.
     */
    RACEVOID,
    /**
     * The race has been declared a no race.
     */
    NORACE,
    /**
     * The meeting has been abandoned.
     */
    MEETINGABANDONED,
    /**
     * The race will be rerun.
     */
    RERUN,
    /**
     * The race has been abandoned.
     */
    ABANDONED;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGRaceStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGRaceStatus.class, s);
    }
}
