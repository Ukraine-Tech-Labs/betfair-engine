// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Exchange prices of a runner. The lists are in the order Betfair sends them.
 * <p>
 * The Betfair documentation does not state that order. In practice Betfair sends
 * {@code availableToBack} from the best (highest) price down, {@code availableToLay} from the best
 * (lowest) price up, and {@code tradedVolume} by price, lowest first. Sort the lists yourself if
 * the order matters.
 *
 * @since 6.0.2
 */
public class NGExchangePrices {
    private List<NGPriceSize> availableToBack;
    private List<NGPriceSize> availableToLay;
    private List<NGPriceSize> tradedVolume;

    private NGExchangePrices() {
    }

    /**
     * {@return the prices and amounts available to back, empty if Betfair sent none}
     */
    public List<NGPriceSize> getAvailableToBack() {
        return readOnly(availableToBack);
    }

    /**
     * {@return the prices and amounts available to lay, empty if Betfair sent none}
     */
    public List<NGPriceSize> getAvailableToLay() {
        return readOnly(availableToLay);
    }

    /**
     * {@return the amounts traded at each price, empty if Betfair sent none}
     */
    public List<NGPriceSize> getTradedVolume() {
        return readOnly(tradedVolume);
    }

    private static List<NGPriceSize> readOnly(List<NGPriceSize> received) {
        return received != null ? Collections.unmodifiableList(received) : Collections.emptyList();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NGExchangePrices that = (NGExchangePrices) o;
        return Objects.equals(getAvailableToBack(), that.getAvailableToBack())
               && Objects.equals(getAvailableToLay(), that.getAvailableToLay())
               && Objects.equals(getTradedVolume(), that.getTradedVolume());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getAvailableToBack(), getAvailableToLay(), getTradedVolume());
    }
}
