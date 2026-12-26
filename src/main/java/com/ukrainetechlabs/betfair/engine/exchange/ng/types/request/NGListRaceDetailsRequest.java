// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Request of {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listRaceDetails(NGListRaceDetailsRequest)}.
 * Without meetings or races, it asks for all races.
 *
 * @since 6.0.2
 */
public class NGListRaceDetailsRequest {
    // The scores endpoint takes a JSON-RPC call; meetings and races go in its params
    private final String jsonrpc = "2.0";
    private final String method = "ScoresAPING/v1.0/listRaceDetails";
    private final int id = 1;
    private final Params params = new Params();

    private static final class Params {
        // Meeting ids as sent: strings
        private final Set<String> meetingIds = new LinkedHashSet<>();
        private final Set<String> raceIds = new LinkedHashSet<>();
    }

    /**
     * Creates a request for all races.
     */
    public NGListRaceDetailsRequest() {
    }

    /**
     * {@return the meeting ids}
     *
     * @since 6.0.39
     */
    public Set<String> getMeetingIds() {
        return Collections.unmodifiableSet(params.meetingIds);
    }

    /**
     * {@return the race ids}
     */
    public Set<String> getRaceIds() {
        return Collections.unmodifiableSet(params.raceIds);
    }

    /**
     * Adds a meeting, the event id of a race meeting.
     *
     * @param meetingId the meeting id
     * @since 6.0.39
     */
    public void addMeetingId(String meetingId) {
        params.meetingIds.add(meetingId);
    }

    /**
     * Adds a race.
     *
     * @param raceId the race id, for example {@code 27247020.1115}
     * @since 6.0.26
     */
    public void addRaceId(String raceId) {
        params.raceIds.add(raceId);
    }
}
