// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyChild;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyEvent;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyEventType;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyGroup;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyMarket;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyRace;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyRoot;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Builds the navigation tree, picking each child's class from its {@code type}. Each node class
 * takes only certain child types: an unexpected child of the root, an event type or a group is
 * an error, one of an event or a race is logged and skipped, and a market's children are ignored.
 * <p>
 * A node's type may follow its children in the JSON, so the tree is first read as it streams in,
 * each node as its values plus its children, and then built from the root down. The menu can run
 * to many megabytes, so nodes are filled directly rather than through Gson's object mapping: every
 * node field is a string, set from the value of the same name.
 */
final class EventHierarchyAdapterFactory implements TypeAdapterFactory {
    private static final Logger log = LoggerFactory.getLogger(EventHierarchyAdapterFactory.class);
    private static final Map<Class<?>, Constructor<?>> CONSTRUCTORS = new ConcurrentHashMap<>();
    private static final Map<Class<?>, Map<String, Field>> FIELDS = new ConcurrentHashMap<>();

    /** One node as read: its string values other than {@code children}, and its children. */
    private record Node(Map<String, String> values, List<Node> children) {
        String type() {
            return values.get("type");
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        if (type.getRawType() != NGEventHierarchyRoot.class) {
            return null;
        }
        TypeAdapter<T> delegate = gson.getDelegateAdapter(this, type);
        return new TypeAdapter<T>() {
            @Override
            public void write(JsonWriter out, T value) throws IOException {
                delegate.write(out, value);
            }

            @Override
            public T read(JsonReader in) throws IOException {
                return (T) build(readNode(in), NGEventHierarchyRoot.class);
            }
        };
    }

    private static Node readNode(JsonReader in) throws IOException {
        Map<String, String> values = new HashMap<>();
        List<Node> children = null;
        in.beginObject();
        while (in.hasNext()) {
            String name = in.nextName();
            JsonToken token = in.peek();
            if (name.equals("children") && token == JsonToken.BEGIN_ARRAY) {
                children = new ArrayList<>();
                in.beginArray();
                while (in.hasNext()) {
                    children.add(readNode(in));
                }
                in.endArray();
            } else if (token == JsonToken.STRING || token == JsonToken.NUMBER) {
                values.put(name, in.nextString());
            } else {
                in.skipValue();
            }
        }
        in.endObject();
        return new Node(values, children);
    }

    private static NGEventHierarchyChild build(Node json, Class<? extends NGEventHierarchyChild> node) {
        NGEventHierarchyChild parent = newNode(node, json.values());
        if (node == NGEventHierarchyMarket.class) {
            return parent;
        }
        // The node's own list: getChildren() gives a read-only view of it
        List<NGEventHierarchyChild> children = children(parent, node);
        for (Node child : json.children()) {
            Class<? extends NGEventHierarchyChild> childNode = childNode(node, child.type());
            if (childNode != null) {
                children.add(build(child, childNode));
            } else if (node == NGEventHierarchyEvent.class) {
                log.warn("Unknown child type for the event - {}", child.type());
            } else if (node == NGEventHierarchyRace.class) {
                log.warn("Unknown child type for the race - {}", child.type());
            } else {
                throw new IllegalArgumentException("Unknown child type - " + child.type());
            }
        }
        return parent;
    }

    @SuppressWarnings("unchecked")
    private static List<NGEventHierarchyChild> children(NGEventHierarchyChild instance, Class<?> node) {
        try {
            return (List<NGEventHierarchyChild>) fields(node).get("children").get(instance);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    private static NGEventHierarchyChild newNode(Class<? extends NGEventHierarchyChild> node, Map<String, String> values) {
        try {
            NGEventHierarchyChild instance = (NGEventHierarchyChild) CONSTRUCTORS.computeIfAbsent(node, n -> {
                try {
                    Constructor<?> constructor = n.getDeclaredConstructor();
                    constructor.setAccessible(true);
                    return constructor;
                } catch (NoSuchMethodException e) {
                    throw new IllegalStateException(e);
                }
            }).newInstance();
            Map<String, Field> fields = fields(node);
            for (Map.Entry<String, String> value : values.entrySet()) {
                Field field = fields.get(value.getKey());
                if (field != null) {
                    field.set(instance, value.getValue());
                }
            }
            if (node != NGEventHierarchyMarket.class) {
                fields.get("children").set(instance, new ArrayList<NGEventHierarchyChild>());
            }
            return instance;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    private static Map<String, Field> fields(Class<?> node) {
        return FIELDS.computeIfAbsent(node, n -> {
            Map<String, Field> fields = new HashMap<>();
            for (Class<?> c = n; c != Object.class; c = c.getSuperclass()) {
                for (Field field : c.getDeclaredFields()) {
                    int modifiers = field.getModifiers();
                    if (!Modifier.isStatic(modifiers) && !Modifier.isTransient(modifiers)) {
                        field.setAccessible(true);
                        fields.putIfAbsent(field.getName(), field);
                    }
                }
            }
            return fields;
        });
    }

    private static Class<? extends NGEventHierarchyChild> childNode(Class<?> parent, String childType) {
        boolean underEventTypeGroupOrEvent = parent == NGEventHierarchyEventType.class
                || parent == NGEventHierarchyGroup.class || parent == NGEventHierarchyEvent.class;
        return switch (childType) {
            case "EVENT_TYPE" -> parent == NGEventHierarchyRoot.class ? NGEventHierarchyEventType.class : null;
            case "GROUP" -> underEventTypeGroupOrEvent ? NGEventHierarchyGroup.class : null;
            case "EVENT" -> underEventTypeGroupOrEvent ? NGEventHierarchyEvent.class : null;
            case "RACE" -> parent == NGEventHierarchyEventType.class ? NGEventHierarchyRace.class : null;
            case "MARKET" -> parent == NGEventHierarchyEvent.class || parent == NGEventHierarchyRace.class
                    ? NGEventHierarchyMarket.class : null;
            default -> null;
        };
    }
}
