package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.b;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import o.xt0;
/* loaded from: classes2.dex */
public abstract class SchedulerConfig {

    /* loaded from: classes2.dex */
    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* loaded from: classes2.dex */
    public static class a {
        public xt0 a;
        public Map b = new HashMap();

        public a a(Priority priority, b bVar) {
            this.b.put(priority, bVar);
            return this;
        }

        public SchedulerConfig b() {
            if (this.a != null) {
                if (this.b.keySet().size() >= Priority.values().length) {
                    Map map = this.b;
                    this.b = new HashMap();
                    return SchedulerConfig.c(this.a, map);
                }
                throw new IllegalStateException("Not all priorities have been configured");
            }
            throw new NullPointerException("missing required property: clock");
        }

        public a c(xt0 xt0Var) {
            this.a = xt0Var;
            return this;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class b {

        /* loaded from: classes2.dex */
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j);

            public abstract a c(Set set);

            public abstract a d(long j);
        }

        public static a a() {
            return new b.C0206b().c(Collections.emptySet());
        }

        public abstract long b();

        public abstract Set c();

        public abstract long d();
    }

    public static a b() {
        return new a();
    }

    public static SchedulerConfig c(xt0 xt0Var, Map map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(xt0Var, map);
    }

    public static SchedulerConfig e(xt0 xt0Var) {
        return b().a(Priority.DEFAULT, b.a().b(30000L).d(SignalManager.TWENTY_FOUR_HOURS_MILLIS).a()).a(Priority.HIGHEST, b.a().b(1000L).d(SignalManager.TWENTY_FOUR_HOURS_MILLIS).a()).a(Priority.VERY_LOW, b.a().b(SignalManager.TWENTY_FOUR_HOURS_MILLIS).d(SignalManager.TWENTY_FOUR_HOURS_MILLIS).c(h(Flag.DEVICE_IDLE)).a()).c(xt0Var).b();
    }

    public static Set h(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    public final long a(int i, long j) {
        long j2;
        int i2 = i - 1;
        if (j > 1) {
            j2 = j;
        } else {
            j2 = 2;
        }
        return (long) (Math.pow(3.0d, i2) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log(j2 * i2)));
    }

    public abstract xt0 d();

    public long f(Priority priority, long j, int i) {
        long a2 = j - d().a();
        b bVar = (b) g().get(priority);
        return Math.min(Math.max(a(i, bVar.b()), a2), bVar.d());
    }

    public abstract Map g();
}
