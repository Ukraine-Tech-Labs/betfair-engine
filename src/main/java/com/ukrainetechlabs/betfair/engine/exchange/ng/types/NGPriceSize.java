// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.Objects;

/**
 * A price and an amount.
 *
 * @since 6.0.2
 */
public class NGPriceSize {
    private double price;
    private double size;

    private NGPriceSize() {
    }

    /**
     * {@return the price}
     */
    public double getPrice() {
        return price;
    }

    /**
     * {@return the amount}
     */
    public double getSize() {
        return size;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NGPriceSize)) return false;

        NGPriceSize that = (NGPriceSize) o;

        if (Double.compare(that.price, price) != 0) return false;
        return Double.compare(that.size, size) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, size);
    }

    @Override
    public String toString() {
        return size + "@" + price;
    }

}
