package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.c;
import o.c52;
import o.dd8;
import o.go1;
import o.q1;
import o.r1;
import o.tb6;
import o.z08;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public final class b extends c implements Runnable {
    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final b h;
    public static final long i;

    static {
        Long l;
        b bVar = new b();
        h = bVar;
        c52.A0(bVar, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        i = timeUnit.toNanos(l.longValue());
    }

    @Override // o.d52
    public Thread G0() {
        Thread thread = _thread;
        if (thread == null) {
            return X0();
        }
        return thread;
    }

    @Override // o.d52
    public void H0(long j, c.AbstractRunnableC0497c abstractRunnableC0497c) {
        b1();
    }

    @Override // kotlinx.coroutines.c
    public void M0(Runnable runnable) {
        if (Y0()) {
            b1();
        }
        super.M0(runnable);
    }

    public final synchronized void W0() {
        if (!Z0()) {
            return;
        }
        debugStatus = 3;
        Q0();
        notifyAll();
    }

    public final synchronized Thread X0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.start();
        }
        return thread;
    }

    public final boolean Y0() {
        if (debugStatus == 4) {
            return true;
        }
        return false;
    }

    public final boolean Z0() {
        int i2 = debugStatus;
        if (i2 != 2 && i2 != 3) {
            return false;
        }
        return true;
    }

    public final synchronized boolean a1() {
        if (Z0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    public final void b1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.c, o.wi1
    public go1 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return T0(j, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        dd8 dd8Var;
        long nanoTime;
        z08.a.d(this);
        q1 a = r1.a();
        if (a != null) {
            a.c();
        }
        try {
            if (!a1()) {
                _thread = null;
                W0();
                q1 a2 = r1.a();
                if (a2 != null) {
                    a2.g();
                }
                if (!O0()) {
                    G0();
                    return;
                }
                return;
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long D0 = D0();
                if (D0 == Long.MAX_VALUE) {
                    q1 a3 = r1.a();
                    if (a3 != null) {
                        nanoTime = a3.a();
                    } else {
                        nanoTime = System.nanoTime();
                    }
                    if (j == Long.MAX_VALUE) {
                        j = i + nanoTime;
                    }
                    long j2 = j - nanoTime;
                    if (j2 <= 0) {
                        _thread = null;
                        W0();
                        q1 a4 = r1.a();
                        if (a4 != null) {
                            a4.g();
                        }
                        if (!O0()) {
                            G0();
                            return;
                        }
                        return;
                    }
                    D0 = tb6.h(D0, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (D0 > 0) {
                    if (Z0()) {
                        _thread = null;
                        W0();
                        q1 a5 = r1.a();
                        if (a5 != null) {
                            a5.g();
                        }
                        if (!O0()) {
                            G0();
                            return;
                        }
                        return;
                    }
                    q1 a6 = r1.a();
                    if (a6 != null) {
                        a6.b(this, D0);
                        dd8Var = dd8.a;
                    } else {
                        dd8Var = null;
                    }
                    if (dd8Var == null) {
                        LockSupport.parkNanos(this, D0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            W0();
            q1 a7 = r1.a();
            if (a7 != null) {
                a7.g();
            }
            if (!O0()) {
                G0();
            }
            throw th;
        }
    }

    @Override // kotlinx.coroutines.c, o.c52
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
