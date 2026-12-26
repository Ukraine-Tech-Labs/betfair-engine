// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

class EnumSafeValueOfTest {

    @Test
    void everyEnumReadsUnknownAsNull() throws Exception {
        Path dir = Paths.get(NGSide.class.getProtectionDomain().getCodeSource().getLocation().toURI())
                .resolve(NGSide.class.getPackageName().replace('.', '/'));
        int enums = 0;
        try (Stream<Path> files = Files.list(dir)) {
            for (Path file : (Iterable<Path>) files::iterator) {
                String name = file.getFileName().toString();
                if (!name.endsWith(".class") || name.contains("$")) {
                    continue;
                }
                Class<?> type = Class.forName(NGSide.class.getPackageName() + "." + name.replace(".class", ""));
                if (!type.isEnum()) {
                    continue;
                }
                Method safeValueOf = type.getMethod("safeValueOf", String.class);
                assertNull(safeValueOf.invoke(null, "NO_SUCH_VALUE"), type.getSimpleName());
                assertNull(safeValueOf.invoke(null, ""), type.getSimpleName());
                assertNull(safeValueOf.invoke(null, (Object) null), type.getSimpleName());
                Object first = type.getEnumConstants()[0];
                assertEquals(first, safeValueOf.invoke(null, ((Enum<?>) first).name()), type.getSimpleName());
                enums++;
            }
        }
        assertEquals(38, enums);
    }
}
