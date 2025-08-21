package o;

import com.google.firebase.perf.util.StorageUnit;
import com.google.firebase.perf.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class eq4 {
    public static final oh f = oh.e();
    public final ScheduledExecutorService a;
    public final ConcurrentLinkedQueue b;
    public final Runtime c;
    public ScheduledFuture d;
    public long e;

    public eq4() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    public static boolean e(long j) {
        if (j <= 0) {
            return true;
        }
        return false;
    }

    public void c(Timer timer) {
        h(timer);
    }

    public final int d() {
        return fj8.c(StorageUnit.BYTES.toKilobytes(this.c.totalMemory() - this.c.freeMemory()));
    }

    public final /* synthetic */ void f(Timer timer) {
        com.google.firebase.perf.v1.b l = l(timer);
        if (l != null) {
            this.b.add(l);
        }
    }

    public final /* synthetic */ void g(Timer timer) {
        com.google.firebase.perf.v1.b l = l(timer);
        if (l != null) {
            this.b.add(l);
        }
    }

    public final synchronized void h(final Timer timer) {
        try {
            this.a.schedule(new Runnable() { // from class: o.dq4
                @Override // java.lang.Runnable
                public final void run() {
                    eq4.this.f(timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            oh ohVar = f;
            ohVar.j("Unable to collect Memory Metric: " + e.getMessage());
        }
    }

    public final synchronized void i(long j, final Timer timer) {
        this.e = j;
        try {
            this.d = this.a.scheduleAtFixedRate(new Runnable() { // from class: o.cq4
                @Override // java.lang.Runnable
                public final void run() {
                    eq4.this.g(timer);
                }
            }, 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            oh ohVar = f;
            ohVar.j("Unable to start collecting Memory Metrics: " + e.getMessage());
        }
    }

    public void j(long j, Timer timer) {
        if (e(j)) {
            return;
        }
        if (this.d != null) {
            if (this.e != j) {
                k();
                i(j, timer);
                return;
            }
            return;
        }
        i(j, timer);
    }

    public void k() {
        ScheduledFuture scheduledFuture = this.d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.d = null;
        this.e = -1L;
    }

    public final com.google.firebase.perf.v1.b l(Timer timer) {
        if (timer == null) {
            return null;
        }
        return (com.google.firebase.perf.v1.b) com.google.firebase.perf.v1.b.j().h(timer.b()).i(d()).build();
    }

    public eq4(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.d = null;
        this.e = -1L;
        this.a = scheduledExecutorService;
        this.b = new ConcurrentLinkedQueue();
        this.c = runtime;
    }
}
