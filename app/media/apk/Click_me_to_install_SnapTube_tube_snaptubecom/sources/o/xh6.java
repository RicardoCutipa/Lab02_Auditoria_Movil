package o;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public final class xh6 {
    public final double a;
    public final double b;
    public final long c;
    public final int d;
    public final BlockingQueue e;
    public final ThreadPoolExecutor f;
    public final n88 g;
    public final hf5 h;
    public int i;
    public long j;

    /* loaded from: classes2.dex */
    public final class b implements Runnable {
        public final n71 a;
        public final TaskCompletionSource b;

        @Override // java.lang.Runnable
        public void run() {
            xh6.this.m(this.a, this.b);
            xh6.this.h.c();
            double f = xh6.this.f();
            jb4 f2 = jb4.f();
            f2.b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(f / 1000.0d)) + " s for report: " + this.a.d());
            xh6.n(f);
        }

        public b(n71 n71Var, TaskCompletionSource taskCompletionSource) {
            this.a = n71Var;
            this.b = taskCompletionSource;
        }
    }

    public xh6(n88 n88Var, o57 o57Var, hf5 hf5Var) {
        this(o57Var.f, o57Var.g, o57Var.h * 1000, n88Var, hf5Var);
    }

    public static /* synthetic */ void k(TaskCompletionSource taskCompletionSource, n71 n71Var, Exception exc) {
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
        } else {
            taskCompletionSource.trySetResult(n71Var);
        }
    }

    public static void n(double d) {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    public final double f() {
        return Math.min(3600000.0d, (60000.0d / this.a) * Math.pow(this.b, g()));
    }

    public final int g() {
        int max;
        if (this.j == 0) {
            this.j = l();
        }
        int l = (int) ((l() - this.j) / this.c);
        if (j()) {
            max = Math.min(100, this.i + l);
        } else {
            max = Math.max(0, this.i - l);
        }
        if (this.i != max) {
            this.i = max;
            this.j = l();
        }
        return max;
    }

    public TaskCompletionSource h(n71 n71Var, boolean z) {
        synchronized (this.e) {
            try {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                if (z) {
                    this.h.b();
                    if (i()) {
                        jb4 f = jb4.f();
                        f.b("Enqueueing report: " + n71Var.d());
                        jb4 f2 = jb4.f();
                        f2.b("Queue size: " + this.e.size());
                        this.f.execute(new b(n71Var, taskCompletionSource));
                        jb4 f3 = jb4.f();
                        f3.b("Closing task for report: " + n71Var.d());
                        taskCompletionSource.trySetResult(n71Var);
                        return taskCompletionSource;
                    }
                    g();
                    jb4 f4 = jb4.f();
                    f4.b("Dropping report due to queue being full: " + n71Var.d());
                    this.h.a();
                    taskCompletionSource.trySetResult(n71Var);
                    return taskCompletionSource;
                }
                m(n71Var, taskCompletionSource);
                return taskCompletionSource;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean i() {
        if (this.e.size() < this.d) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (this.e.size() == this.d) {
            return true;
        }
        return false;
    }

    public final long l() {
        return System.currentTimeMillis();
    }

    public final void m(final n71 n71Var, final TaskCompletionSource taskCompletionSource) {
        jb4 f = jb4.f();
        f.b("Sending report through Google DataTransport: " + n71Var.d());
        this.g.b(o42.e(n71Var.b()), new g98() { // from class: o.wh6
            @Override // o.g98
            public final void a(Exception exc) {
                xh6.k(TaskCompletionSource.this, n71Var, exc);
            }
        });
    }

    public xh6(double d, double d2, long j, n88 n88Var, hf5 hf5Var) {
        this.a = d;
        this.b = d2;
        this.c = j;
        this.g = n88Var;
        this.h = hf5Var;
        int i = (int) d;
        this.d = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.e = arrayBlockingQueue;
        this.f = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.i = 0;
        this.j = 0L;
    }
}
