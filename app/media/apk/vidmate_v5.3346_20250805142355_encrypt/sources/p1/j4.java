package p1;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class j4 extends x4 {

    /* renamed from: l  reason: collision with root package name */
    public static final AtomicLong f3651l = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: d  reason: collision with root package name */
    public n4 f3652d;
    public n4 e;

    /* renamed from: f  reason: collision with root package name */
    public final PriorityBlockingQueue<k4<?>> f3653f;

    /* renamed from: g  reason: collision with root package name */
    public final LinkedBlockingQueue f3654g;

    /* renamed from: h  reason: collision with root package name */
    public final l4 f3655h;

    /* renamed from: i  reason: collision with root package name */
    public final l4 f3656i;

    /* renamed from: j  reason: collision with root package name */
    public final Object f3657j;

    /* renamed from: k  reason: collision with root package name */
    public final Semaphore f3658k;

    public j4(m4 m4Var) {
        super(m4Var);
        this.f3657j = new Object();
        this.f3658k = new Semaphore(2);
        this.f3653f = new PriorityBlockingQueue<>();
        this.f3654g = new LinkedBlockingQueue();
        this.f3655h = new l4(this, "Thread death: Uncaught exception on worker thread");
        this.f3656i = new l4(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // a2.c
    public final void a(Runnable runnable) {
        s();
        a1.n.g(runnable);
        x(new k4<>(this, runnable, "Task exception on worker thread"));
    }

    @Override // a2.c
    public final void n() {
        if (Thread.currentThread() == this.f3652d) {
            return;
        }
        throw new IllegalStateException("Call expected from worker thread");
    }

    @Override // p1.x4
    public final boolean u() {
        return false;
    }

    public final <T> T v(AtomicReference<T> atomicReference, long j6, String str, Runnable runnable) {
        String str2;
        String str3;
        synchronized (atomicReference) {
            i().a(runnable);
            try {
                atomicReference.wait(j6);
            } catch (InterruptedException unused) {
                o3 o3Var = k().f3770j;
                if (str.length() != 0) {
                    str2 = "Interrupted waiting for ".concat(str);
                } else {
                    str2 = new String("Interrupted waiting for ");
                }
                o3Var.b(str2);
                return null;
            }
        }
        T t6 = atomicReference.get();
        if (t6 == null) {
            o3 o3Var2 = k().f3770j;
            if (str.length() != 0) {
                str3 = "Timed out waiting for ".concat(str);
            } else {
                str3 = new String("Timed out waiting for ");
            }
            o3Var2.b(str3);
        }
        return t6;
    }

    public final k4 w(Callable callable) {
        s();
        k4<?> k4Var = new k4<>(this, callable, false);
        if (Thread.currentThread() == this.f3652d) {
            if (!this.f3653f.isEmpty()) {
                k().f3770j.b("Callable skipped the worker queue.");
            }
            k4Var.run();
        } else {
            x(k4Var);
        }
        return k4Var;
    }

    public final void x(k4<?> k4Var) {
        synchronized (this.f3657j) {
            this.f3653f.add(k4Var);
            n4 n4Var = this.f3652d;
            if (n4Var == null) {
                n4 n4Var2 = new n4(this, "Measurement Worker", this.f3653f);
                this.f3652d = n4Var2;
                n4Var2.setUncaughtExceptionHandler(this.f3655h);
                this.f3652d.start();
            } else {
                synchronized (n4Var.f3816a) {
                    n4Var.f3816a.notifyAll();
                }
            }
        }
    }

    public final void y(Runnable runnable) {
        s();
        k4 k4Var = new k4(this, runnable, "Task exception on network thread");
        synchronized (this.f3657j) {
            this.f3654g.add(k4Var);
            n4 n4Var = this.e;
            if (n4Var == null) {
                n4 n4Var2 = new n4(this, "Measurement Network", this.f3654g);
                this.e = n4Var2;
                n4Var2.setUncaughtExceptionHandler(this.f3656i);
                this.e.start();
            } else {
                synchronized (n4Var.f3816a) {
                    n4Var.f3816a.notifyAll();
                }
            }
        }
    }

    public final void z() {
        if (Thread.currentThread() == this.e) {
            return;
        }
        throw new IllegalStateException("Call expected from network thread");
    }
}
