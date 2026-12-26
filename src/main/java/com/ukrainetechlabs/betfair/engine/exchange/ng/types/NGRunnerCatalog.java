// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The data of a runner that rarely changes. Two runners are equal if they have the same selection
 * id and handicap, as for {@link NGRunner}.
 *
 * @since 6.0.25
 */
public class NGRunnerCatalog {
    private long selectionId;
    private String runnerName;
    private double handicap;
    private int sortPriority;
    private HashMap<String, String> metadata;

    private NGRunnerCatalog() {
    }

    @Override
    public int hashCode() {
        return Objects.hash(selectionId, handicap);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final NGRunnerCatalog other = (NGRunnerCatalog) obj;
        return this.selectionId == other.selectionId && Double.compare(this.handicap, other.handicap) == 0;
    }

    /**
     * {@return the selection id} The same runner has the same id in all markets.
     */
    public long getSelectionId() {
        return selectionId;
    }

    /**
     * {@return the runner name}
     */
    public String getRunnerName() {
        return runnerName;
    }

    /**
     * {@return the handicap} 0 outside Asian handicap markets.
     */
    public double getHandicap() {
        return handicap;
    }

    /**
     * {@return the position of the runner in the Betfair website}
     */
    public int getSortPriority() {
        return sortPriority;
    }

    /**
     * Gets a metadata value. Betfair documents the horse racing keys in its Runner Metadata
     * Description.
     *
     * @param meta the key, for example {@code JOCKEY_NAME}
     * @return the value, or {@code null} if absent
     */
    public String getMetadata(String meta) {
        return getMetadata().get(meta);
    }

    /**
     * {@return all metadata, by key} Empty if not requested.
     */
    public Map<String, String> getMetadata() {
        return metadata == null ? Collections.emptyMap() : Collections.unmodifiableMap(metadata);
    }
}
