package r0;

import com.google.auto.value.AutoValue;
import java.util.Map;
import java.util.Set;
/* compiled from: SchedulerConfig.java */
@AutoValue
/* loaded from: classes.dex */
public abstract class f {

    /* compiled from: SchedulerConfig.java */
    @AutoValue
    /* loaded from: classes.dex */
    public static abstract class a {

        /* compiled from: SchedulerConfig.java */
        @AutoValue.Builder
        /* renamed from: r0.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static abstract class AbstractC0051a {
        }

        public abstract long a();

        public abstract Set<b> b();

        public abstract long c();
    }

    /* compiled from: SchedulerConfig.java */
    /* loaded from: classes.dex */
    public enum b {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public abstract u0.a a();

    public final long b(l0.d dVar, long j6, int i6) {
        long j7;
        long a6 = j6 - a().a();
        a aVar = c().get(dVar);
        long a7 = aVar.a();
        int i7 = i6 - 1;
        if (a7 > 1) {
            j7 = a7;
        } else {
            j7 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i7) * a7 * Math.max(1.0d, Math.log(10000.0d) / Math.log(j7 * i7))), a6), aVar.c());
    }

    public abstract Map<l0.d, a> c();
}
