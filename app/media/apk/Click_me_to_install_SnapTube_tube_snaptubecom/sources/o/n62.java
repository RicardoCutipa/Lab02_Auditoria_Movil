package o;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
/* loaded from: classes5.dex */
public final class n62 extends ExecutorCoroutineDispatcher implements wi1 {
    public final Executor d;

    public n62(Executor executor) {
        this.d = executor;
        j01.a(r0());
    }

    @Override // o.wi1
    public void Z(long j, jh0 jh0Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor r0 = r0();
        ScheduledFuture scheduledFuture = null;
        if (r0 instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) r0;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFuture = w0(scheduledExecutorService, new zk6(this, jh0Var), jh0Var.getContext(), j);
        }
        if (scheduledFuture != null) {
            tt3.e(jh0Var, scheduledFuture);
        } else {
            kotlinx.coroutines.b.h.Z(j, jh0Var);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ExecutorService executorService;
        Executor r0 = r0();
        if (r0 instanceof ExecutorService) {
            executorService = (ExecutorService) r0;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void e0(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnable2;
        try {
            Executor r0 = r0();
            q1 a = r1.a();
            if (a != null) {
                runnable2 = a.h(runnable);
                if (runnable2 == null) {
                }
                r0.execute(runnable2);
            }
            runnable2 = runnable;
            r0.execute(runnable2);
        } catch (RejectedExecutionException e) {
            q1 a2 = r1.a();
            if (a2 != null) {
                a2.e();
            }
            q0(coroutineContext, e);
            nn1.b().e0(coroutineContext, runnable);
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof n62) && ((n62) obj).r0() == r0()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(r0());
    }

    @Override // o.wi1
    public go1 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        ScheduledExecutorService scheduledExecutorService;
        Executor r0 = r0();
        ScheduledFuture scheduledFuture = null;
        if (r0 instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) r0;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFuture = w0(scheduledExecutorService, runnable, coroutineContext, j);
        }
        if (scheduledFuture != null) {
            return new fo1(scheduledFuture);
        }
        return kotlinx.coroutines.b.h.m(j, runnable, coroutineContext);
    }

    public final void q0(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        tt3.c(coroutineContext, d62.a("The task was rejected", rejectedExecutionException));
    }

    public Executor r0() {
        return this.d;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return r0().toString();
    }

    public final ScheduledFuture w0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            q0(coroutineContext, e);
            return null;
        }
    }
}
