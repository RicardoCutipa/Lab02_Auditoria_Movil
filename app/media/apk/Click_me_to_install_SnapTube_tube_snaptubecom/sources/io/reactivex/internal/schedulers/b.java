package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import o.bn6;
import o.co1;
import o.iu6;
import o.mu6;
import o.rz0;
import o.yo3;
/* loaded from: classes5.dex */
public final class b extends iu6 {
    public static final RxThreadFactory d;
    public static final ScheduledExecutorService e;
    public final ThreadFactory b;
    public final AtomicReference c;

    /* loaded from: classes5.dex */
    public static final class a extends iu6.c {
        public final ScheduledExecutorService a;
        public final rz0 b = new rz0();
        public volatile boolean c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.a = scheduledExecutorService;
        }

        @Override // o.iu6.c
        public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
            Future<?> schedule;
            if (this.c) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(bn6.r(runnable), this.b);
            this.b.c(scheduledRunnable);
            try {
                if (j <= 0) {
                    schedule = this.a.submit((Callable) scheduledRunnable);
                } else {
                    schedule = this.a.schedule((Callable) scheduledRunnable, j, timeUnit);
                }
                scheduledRunnable.setFuture(schedule);
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                dispose();
                bn6.p(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // o.co1
        public void dispose() {
            if (!this.c) {
                this.c = true;
                this.b.dispose();
            }
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.c;
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        e = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
        d = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public b() {
        this(d);
    }

    public static ScheduledExecutorService e(ThreadFactory threadFactory) {
        return mu6.a(threadFactory);
    }

    @Override // o.iu6
    public iu6.c a() {
        return new a((ScheduledExecutorService) this.c.get());
    }

    @Override // o.iu6
    public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> schedule;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(bn6.r(runnable));
        try {
            if (j <= 0) {
                schedule = ((ScheduledExecutorService) this.c.get()).submit(scheduledDirectTask);
            } else {
                schedule = ((ScheduledExecutorService) this.c.get()).schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(schedule);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e2) {
            bn6.p(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // o.iu6
    public co1 d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future schedule;
        Runnable r = bn6.r(runnable);
        if (j2 <= 0) {
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.c.get();
            yo3 yo3Var = new yo3(r, scheduledExecutorService);
            try {
                if (j <= 0) {
                    schedule = scheduledExecutorService.submit(yo3Var);
                } else {
                    schedule = scheduledExecutorService.schedule(yo3Var, j, timeUnit);
                }
                yo3Var.b(schedule);
                return yo3Var;
            } catch (RejectedExecutionException e2) {
                bn6.p(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(r);
        try {
            scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.c.get()).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e3) {
            bn6.p(e3);
            return EmptyDisposable.INSTANCE;
        }
    }

    public b(ThreadFactory threadFactory) {
        AtomicReference atomicReference = new AtomicReference();
        this.c = atomicReference;
        this.b = threadFactory;
        atomicReference.lazySet(e(threadFactory));
    }
}
