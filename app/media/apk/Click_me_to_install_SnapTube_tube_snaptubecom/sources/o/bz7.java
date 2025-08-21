package o;

import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public abstract class bz7 {
    public static final long a;
    public static final int b;
    public static final int c;
    public static final long d;
    public static nu6 e;
    public static final nx7 f;
    public static final nx7 g;

    static {
        long e2;
        int d2;
        int d3;
        long e3;
        e2 = tv7.e("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        a = e2;
        d2 = tv7.d("kotlinx.coroutines.scheduler.core.pool.size", tb6.c(rv7.a(), 2), 1, 0, 8, null);
        b = d2;
        d3 = tv7.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        c = d3;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e3 = tv7.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        d = timeUnit.toNanos(e3);
        e = o05.a;
        f = new ox7(0);
        g = new ox7(1);
    }
}
