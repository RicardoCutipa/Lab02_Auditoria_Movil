package i4;

import b4.a;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: ScheduledDirectTask.java */
/* loaded from: classes.dex */
public final class f extends AtomicReference<Future<?>> implements Callable<Void>, x3.b {

    /* renamed from: c  reason: collision with root package name */
    public static final FutureTask<Void> f1948c;

    /* renamed from: d  reason: collision with root package name */
    public static final FutureTask<Void> f1949d;

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f1950a;

    /* renamed from: b  reason: collision with root package name */
    public Thread f1951b;

    static {
        a.c cVar = b4.a.f328a;
        f1948c = new FutureTask<>(cVar, null);
        f1949d = new FutureTask<>(cVar, null);
    }

    public f(Runnable runnable) {
        this.f1950a = runnable;
    }

    public final void a(Future<?> future) {
        Future<?> future2;
        boolean z5;
        do {
            future2 = get();
            if (future2 != f1948c) {
                if (future2 == f1949d) {
                    if (this.f1951b != Thread.currentThread()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    future.cancel(z5);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        this.f1951b = Thread.currentThread();
        try {
            this.f1950a.run();
            return null;
        } finally {
            lazySet(f1948c);
            this.f1951b = null;
        }
    }

    @Override // x3.b
    public final void g() {
        FutureTask<Void> futureTask;
        boolean z5;
        Future<?> future = get();
        if (future != f1948c && future != (futureTask = f1949d) && compareAndSet(future, futureTask) && future != null) {
            if (this.f1951b != Thread.currentThread()) {
                z5 = true;
            } else {
                z5 = false;
            }
            future.cancel(z5);
        }
    }
}
