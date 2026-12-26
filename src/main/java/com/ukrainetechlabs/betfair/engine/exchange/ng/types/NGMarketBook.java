// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.DatesTools;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The data of a market that changes: prices, traded volume, statuses and the orders of the account.
 *
 * @since 6.0.2
 */
public class NGMarketBook {
    // As received, e.g. "1.234567890"
    private String marketId;
    private boolean isMarketDataDelayed;
    private NGMarketStatus status;
    private int betDelay;
    private boolean bspReconciled;
    private boolean complete;
    private boolean inplay;
    private int numberOfWinners;
    private int numberOfRunners;
    private int numberOfActiveRunners;
    // As received, parsed on first read. Unsynchronised: two threads may both parse, to the same
    // immutable value.
    private String lastMatchTime;
    private transient LocalDateTime lastMatchTimeParsed;
    private double totalMatched;
    private double totalAvailable;
    private boolean crossMatching;
    private boolean runnersVoidable;
    private long version;
    private List<NGRunner> runners = new ArrayList<>();
    private String suspendReason;
    // Null when Betfair omits them
    private NGKeyLineDescription keyLineDescription;
    // An element unknown to this library reads as null and is left out by the getter
    private List<NGBetDelayModel> betDelayModels;

    private NGMarketBook() {
    }

    /**
     * {@return why the market is suspended, for example {@code Goal}, or {@code null}} Betfair
     * returns it only for soccer markets.
     */
    public String getSuspendReason() {
        return suspendReason;
    }

    /**
     * {@return the market id, for example {@code 1.234567890}}
     *
     * @since 6.0.39
     */
    public String getMarketId() {
        return marketId;
    }

    /**
     * {@return whether the data is delayed} It is when the account is not funded or the application
     * key does not give live data.
     */
    public boolean isMarketDataDelayed() {
        return isMarketDataDelayed;
    }

    /**
     * {@return the status of the market}
     */
    public NGMarketStatus getStatus() {
        return status;
    }

    /**
     * {@return how many seconds an order is held before it reaches the market} Usually above zero
     * only in-play.
     */
    public int getBetDelay() {
        return betDelay;
    }

    /**
     * {@return whether the Betfair Starting Price of the market is reconciled}
     */
    public boolean isBspReconciled() {
        return bspReconciled;
    }

    /**
     * {@return whether the market is complete} Runners can be added to a market that is not.
     */
    public boolean isComplete() {
        return complete;
    }

    /**
     * {@return whether the market is in-play}
     */
    public boolean isInplay() {
        return inplay;
    }

    /**
     * {@return the number of runners that can be settled as winners}
     */
    public int getNumberOfWinners() {
        return numberOfWinners;
    }

    /**
     * {@return the number of runners}
     */
    public int getNumberOfRunners() {
        return numberOfRunners;
    }

    /**
     * {@return the number of runners available for betting}
     */
    public int getNumberOfActiveRunners() {
        return numberOfActiveRunners;
    }

    /**
     * {@return the time of the last match, or {@code null} if Betfair did not send it}
     */
    public LocalDateTime getLastMatchTime() {
        if (lastMatchTimeParsed == null) {
            lastMatchTimeParsed = DatesTools.parseISOString(lastMatchTime);
        }
        return lastMatchTimeParsed;
    }

    /**
     * {@return the total amount matched}
     */
    public double getTotalMatched() {
        return totalMatched;
    }

    /**
     * {@return the total amount of unmatched orders}
     */
    public double getTotalAvailable() {
        return totalAvailable;
    }

    /**
     * {@return whether cross matching is enabled}
     */
    public boolean isCrossMatching() {
        return crossMatching;
    }

    /**
     * {@return whether runners can be voided} Horse racing markets, where bets on non-runners are
     * voided with a reduction factor, are not counted.
     */
    public boolean isRunnersVoidable() {
        return runnersVoidable;
    }

    /**
     * {@return the version of the market} It increases when the status changes, for example when
     * the market turns in-play or is suspended.
     */
    public long getVersion() {
        return version;
    }

    /**
     * {@return the runners}
     */
    public List<NGRunner> getRunners() {
        return runners == null ? Collections.emptyList() : Collections.unmodifiableList(runners);
    }

    /**
     * {@return the key line of the market, or {@code null}} Betfair returns it only for market
     * types that have one.
     *
     * @since 6.0.3
     */
    public NGKeyLineDescription getKeyLineDescription() {
        return keyLineDescription;
    }

    /**
     * {@return the bet delay models of the market} Empty if it has none. A model unknown to this
     * library is left out.
     *
     * @since 6.0.3
     */
    public List<NGBetDelayModel> getBetDelayModels() {
        if (betDelayModels == null) {
            return Collections.emptyList();
        }
        List<NGBetDelayModel> known = new ArrayList<>(betDelayModels.size());
        for (NGBetDelayModel model : betDelayModels) {
            if (model != null) {
                known.add(model);
            }
        }
        return Collections.unmodifiableList(known);
    }
}
