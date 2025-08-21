package com.google.firebase.perf.config;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import o.f21;
import o.vd0;
/* loaded from: classes2.dex */
public final class ConfigurationConstants$LogSourceName extends f21 {
    public static ConfigurationConstants$LogSourceName a;
    public static final Map b = Collections.unmodifiableMap(new HashMap<Long, String>() { // from class: com.google.firebase.perf.config.ConfigurationConstants$LogSourceName.1
        {
            put(461L, "FIREPERF_AUTOPUSH");
            put(462L, "FIREPERF");
            put(675L, "FIREPERF_INTERNAL_LOW");
            put(676L, "FIREPERF_INTERNAL_HIGH");
        }
    });

    public static synchronized ConfigurationConstants$LogSourceName e() {
        ConfigurationConstants$LogSourceName configurationConstants$LogSourceName;
        synchronized (ConfigurationConstants$LogSourceName.class) {
            try {
                if (a == null) {
                    a = new ConfigurationConstants$LogSourceName();
                }
                configurationConstants$LogSourceName = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return configurationConstants$LogSourceName;
    }

    public static String f(long j) {
        return (String) b.get(Long.valueOf(j));
    }

    public static boolean g(long j) {
        return b.containsKey(Long.valueOf(j));
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.LogSourceName";
    }

    @Override // o.f21
    public String c() {
        return "fpr_log_source";
    }

    public String d() {
        return vd0.c;
    }
}
