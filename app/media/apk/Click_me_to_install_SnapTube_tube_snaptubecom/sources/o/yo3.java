package o;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes5.dex */
public final class yo3 implements Callable, co1 {
    public static final FutureTask f = new FutureTask(yv2.b, null);
    public final Runnable a;
    public final ExecutorService d;
    public Thread e;
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference b = new AtomicReference();

    public yo3(Runnable runnable, ExecutorService executorService) {
        this.a = runnable;
        this.d = executorService;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a */
    public Void call() {
        this.e = Thread.currentThread();
        try {
            this.a.run();
            c(this.d.submit(this));
            this.e = null;
        } catch (Throwable th) {
            this.e = null;
            bn6.p(th);
        }
        return null;
    }

    public void b(Future future) {
        Future future2;
        boolean z;
        do {
            future2 = (Future) this.c.get();
            if (future2 == f) {
                if (this.e != Thread.currentThread()) {
                    z = true;
                } else {
                    z = false;
                }
                future.cancel(z);
                return;
            }
        } while (!f24.a(this.c, future2, future));
    }

    public void c(Future future) {
        Future future2;
        boolean z;
        do {
            future2 = (Future) this.b.get();
            if (future2 == f) {
                if (this.e != Thread.currentThread()) {
                    z = true;
                } else {
                    z = false;
                }
                future.cancel(z);
                return;
            }
        } while (!f24.a(this.b, future2, future));
    }

    @Override // o.co1
    public void dispose() {
        boolean z;
        AtomicReference atomicReference = this.c;
        FutureTask futureTask = f;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        boolean z2 = false;
        if (future != null && future != futureTask) {
            if (this.e != Thread.currentThread()) {
                z = true;
            } else {
                z = false;
            }
            future.cancel(z);
        }
        Future future2 = (Future) this.b.getAndSet(futureTask);
        if (future2 != null && future2 != futureTask) {
            if (this.e != Thread.currentThread()) {
                z2 = true;
            }
            future2.cancel(z2);
        }
    }

    @Override // o.co1
    public boolean isDisposed() {
        if (this.c.get() == f) {
            return true;
        }
        return false;
    }
}
