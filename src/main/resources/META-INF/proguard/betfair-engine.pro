# SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
# SPDX-License-Identifier: LGPL-3.0-only

# R8 and ProGuard rules for apps that shrink this library. Android builds pick them up from the jar.
# Gson reads and writes the NG* classes by field name through reflection, so class members keep their names.
-keepclassmembers class com.ukrainetechlabs.betfair.engine.* { *; }
-keepclassmembers class com.ukrainetechlabs.betfair.engine.exchange.** { *; }
-keepclassmembers class com.ukrainetechlabs.betfair.engine.games.** { *; }
