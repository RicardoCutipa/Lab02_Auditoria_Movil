package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import o.bn6;
import o.co1;
import o.eo1;
import o.iu6;
import o.mu6;
import o.yo3;
/* loaded from: classes5.dex */
public class a extends iu6.c implements co1 {
    public final ScheduledExecutorService a;
    public volatile boolean b;

    public a(ThreadFactory threadFactory) {
        this.a = mu6.a(threadFactory);
    }

    @Override // o.iu6.c
    public co1 b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // o.iu6.c
    public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.b) {
            return EmptyDisposable.INSTANCE;
        }
        return e(runnable, j, timeUnit, null);
    }

    @Override // o.co1
    public void dispose() {
        if (!this.b) {
            this.b = true;
            this.a.shutdownNow();
        }
    }

    public ScheduledRunnable e(Runnable runnable, long j, TimeUnit timeUnit, eo1 eo1Var) {
        Future<?> schedule;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(bn6.r(runnable), eo1Var);
        if (eo1Var != null && !eo1Var.c(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j <= 0) {
                schedule = this.a.submit((Callable) scheduledRunnable);
            } else {
                schedule = this.a.schedule((Callable) scheduledRunnable, j, timeUnit);
            }
            scheduledRunnable.setFuture(schedule);
        } catch (RejectedExecutionException e) {
            if (eo1Var != null) {
                eo1Var.b(scheduledRunnable);
            }
            bn6.p(e);
        }
        return scheduledRunnable;
    }

    public co1 f(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> schedule;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(bn6.r(runnable));
        try {
            if (j <= 0) {
                schedule = this.a.submit(scheduledDirectTask);
            } else {
                schedule = this.a.schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(schedule);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            bn6.p(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    public co1 g(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future schedule;
        Runnable r = bn6.r(runnable);
        if (j2 <= 0) {
            yo3 yo3Var = new yo3(r, this.a);
            try {
                if (j <= 0) {
                    schedule = this.a.submit(yo3Var);
                } else {
                    schedule = this.a.schedule(yo3Var, j, timeUnit);
                }
                yo3Var.b(schedule);
                return yo3Var;
            } catch (RejectedExecutionException e) {
                bn6.p(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(r);
        try {
            scheduledDirectPeriodicTask.setFuture(this.a.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            bn6.p(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    public void h() {
        if (!this.b) {
            this.b = true;
            this.a.shutdown();
        }
    }

    @Override // o.co1
    public boolean isDisposed() {
        return this.b;
    }
}
