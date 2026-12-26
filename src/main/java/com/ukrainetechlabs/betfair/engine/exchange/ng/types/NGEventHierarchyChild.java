// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A node of the Betfair navigation tree.
 * <p>
 * The root has event types. An event type has groups, events and, for horse racing and greyhounds,
 * races. A group has groups and events. An event has groups, events and markets. A race has
 * markets. A market has no children.
 *
 * @since 6.0.2
 */
public abstract class NGEventHierarchyChild {
    /**
     * The children of the node, or {@code null} for none.
     */
    protected ArrayList<NGEventHierarchyChild> children;
    /**
     * The id of the node. Its meaning depends on the type: an event id, a market id such as {@code
     * 1.234567890}, a race id such as {@code 27247020.1115}. Group ids are not Betfair ids.
     */
    protected String id;
    /**
     * The name of the node.
     */
    protected String name;
    /**
     * The type of the node: {@code EVENT_TYPE}, {@code GROUP}, {@code EVENT}, {@code RACE} or
     * {@code MARKET}.
     */
    protected String type;

    /**
     * Creates an empty node.
     */
    NGEventHierarchyChild() {

    }

    /**
     * {@return the id of the node} See {@link #id}.
     */
    public String getId() {
        return id;
    }

    /**
     * {@return the name of the node}
     */
    public String getName() {
        return name;
    }

    /**
     * {@return the type of the node} See {@link #type}.
     */
    public String getType() {
        return type;
    }

    /**
     * {@return the children of the node} Empty for a node without children.
     *
     * @since 6.0.13
     */
    public List<NGEventHierarchyChild> getChildren() {
        if (children == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(children);
    }
}
