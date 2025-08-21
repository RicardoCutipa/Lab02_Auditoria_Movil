package o;

import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.google.firebase.perf.util.Timer;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class k61 {
    public static final oh g = oh.e();
    public static final long h = TimeUnit.SECONDS.toMicros(1);
    public final String c;
    public final long d;
    public ScheduledFuture e = null;
    public long f = -1;
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
    public final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();

    public k61() {
        int myPid = Process.myPid();
        this.c = "/proc/" + Integer.toString(myPid) + "/stat";
        this.d = e();
    }

    public static boolean f(long j) {
        if (j <= 0) {
            return true;
        }
        return false;
    }

    public void c(Timer timer) {
        i(timer);
    }

    public final long d(long j) {
        return Math.round((j / this.d) * h);
    }

    public final long e() {
        return Os.sysconf(OsConstants._SC_CLK_TCK);
    }

    public final /* synthetic */ void g(Timer timer) {
        com.google.firebase.perf.v1.d m = m(timer);
        if (m != null) {
            this.a.add(m);
        }
    }

    public final /* synthetic */ void h(Timer timer) {
        com.google.firebase.perf.v1.d m = m(timer);
        if (m != null) {
            this.a.add(m);
        }
    }

    public final synchronized void i(final Timer timer) {
        try {
            this.b.schedule(new Runnable() { // from class: o.j61
                @Override // java.lang.Runnable
                public final void run() {
                    k61.this.g(timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            oh ohVar = g;
            ohVar.j("Unable to collect Cpu Metric: " + e.getMessage());
        }
    }

    public final synchronized void j(long j, final Timer timer) {
        this.f = j;
        try {
            this.e = this.b.scheduleAtFixedRate(new Runnable() { // from class: o.i61
                @Override // java.lang.Runnable
                public final void run() {
                    k61.this.h(timer);
                }
            }, 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            oh ohVar = g;
            ohVar.j("Unable to start collecting Cpu Metrics: " + e.getMessage());
        }
    }

    public void k(long j, Timer timer) {
        long j2 = this.d;
        if (j2 == -1 || j2 == 0 || f(j)) {
            return;
        }
        if (this.e != null) {
            if (this.f != j) {
                l();
                j(j, timer);
                return;
            }
            return;
        }
        j(j, timer);
    }

    public void l() {
        ScheduledFuture scheduledFuture = this.e;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.e = null;
        this.f = -1L;
    }

    public final com.google.firebase.perf.v1.d m(Timer timer) {
        if (timer == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.c));
            try {
                long b = timer.b();
                String[] split = bufferedReader.readLine().split(" ");
                long parseLong = Long.parseLong(split[13]);
                long parseLong2 = Long.parseLong(split[15]);
                com.google.firebase.perf.v1.d dVar = (com.google.firebase.perf.v1.d) com.google.firebase.perf.v1.d.k().h(b).i(d(Long.parseLong(split[14]) + Long.parseLong(split[16]))).j(d(parseLong + parseLong2)).build();
                bufferedReader.close();
                return dVar;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            oh ohVar = g;
            ohVar.j("Unable to read 'proc/[pid]/stat' file: " + e.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e2) {
            e = e2;
            oh ohVar2 = g;
            ohVar2.j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e3) {
            e = e3;
            oh ohVar22 = g;
            ohVar22.j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e4) {
            e = e4;
            oh ohVar222 = g;
            ohVar222.j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }
}
