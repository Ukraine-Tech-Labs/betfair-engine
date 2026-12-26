// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.golden;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Renders an object graph as indented text through its public no-arg getters,
 * so the same graph built by different internals renders identically.
 */
final class Snapshot {
    private static final String OWN = "com.ukrainetechlabs.";

    private Snapshot() {
    }

    static String of(Object value) {
        StringBuilder sb = new StringBuilder();
        write(sb, "", value, new IdentityHashMap<>());
        return sb.toString();
    }

    private static void write(StringBuilder sb, String indent, Object v, Map<Object, Boolean> path) {
        if (v == null) {
            sb.append("null\n");
            return;
        }
        if (v instanceof String s) {
            sb.append('"').append(s).append("\"\n");
            return;
        }
        if (v instanceof Enum<?> e) {
            sb.append(e.name()).append('\n');
            return;
        }
        if (v instanceof Number || v instanceof Boolean || v instanceof Character || v instanceof TemporalAccessor) {
            sb.append(v).append('\n');
            return;
        }
        if (path.containsKey(v)) {
            sb.append("<cycle>\n");
            return;
        }
        path.put(v, Boolean.TRUE);
        try {
            if (v instanceof Map<?, ?> map) {
                sb.append("{").append(map.size()).append("}\n");
                Map<String, Object> sorted = new TreeMap<>();
                map.forEach((k, val) -> sorted.put(String.valueOf(k), val));
                for (Map.Entry<String, Object> e : sorted.entrySet()) {
                    sb.append(indent).append("  ").append(e.getKey()).append(" = ");
                    write(sb, indent + "  ", e.getValue(), path);
                }
            } else if (v instanceof Collection<?> || v.getClass().isArray()) {
                List<Object> items = v instanceof Collection<?> c ? new ArrayList<>(c) : arrayToList(v);
                List<String> rendered = new ArrayList<>();
                for (Object item : items) {
                    StringBuilder isb = new StringBuilder();
                    write(isb, indent + "  ", item, path);
                    rendered.add(isb.toString());
                }
                if (v instanceof Set<?>) {
                    rendered.sort(Comparator.naturalOrder());
                }
                sb.append("[").append(items.size()).append("]\n");
                for (int i = 0; i < rendered.size(); i++) {
                    sb.append(indent).append("  [").append(i).append("] = ").append(rendered.get(i));
                }
            } else if (v.getClass().getName().startsWith(OWN)) {
                sb.append(v.getClass().getSimpleName()).append('\n');
                if (v instanceof Throwable t) {
                    sb.append(indent).append("  message = ");
                    write(sb, indent + "  ", t.getMessage(), path);
                }
                for (Method m : getters(v.getClass())) {
                    sb.append(indent).append("  ").append(m.getName()).append(" = ");
                    Object r;
                    try {
                        r = m.invoke(v);
                    } catch (InvocationTargetException e) {
                        sb.append('!').append(e.getCause().getClass().getSimpleName()).append('\n');
                        continue;
                    } catch (IllegalAccessException e) {
                        throw new IllegalStateException(e);
                    }
                    write(sb, indent + "  ", r, path);
                }
            } else {
                sb.append(v.getClass().getSimpleName()).append(": ").append(v).append('\n');
            }
        } finally {
            path.remove(v);
        }
    }

    private static List<Object> arrayToList(Object array) {
        int n = java.lang.reflect.Array.getLength(array);
        List<Object> list = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            list.add(java.lang.reflect.Array.get(array, i));
        }
        return list;
    }

    private static List<Method> getters(Class<?> type) {
        return Arrays.stream(type.getMethods())
                .filter(m -> m.getDeclaringClass().getName().startsWith(OWN))
                .filter(m -> !Modifier.isStatic(m.getModifiers()) && !m.isBridge())
                .filter(m -> m.getParameterCount() == 0 && m.getReturnType() != void.class)
                .filter(m -> m.getName().matches("(get|is)[A-Z].*"))
                .sorted(Comparator.comparing(Method::getName))
                .toList();
    }
}
