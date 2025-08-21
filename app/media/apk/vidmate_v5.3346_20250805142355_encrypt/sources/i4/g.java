package i4;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* compiled from: ScheduledRunnable.java */
/* loaded from: classes.dex */
public final class g extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, x3.b {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f1952b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final Object f1953c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final Object f1954d = new Object();
    public static final Object e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f1955a;

    public g(Runnable runnable, a4.a aVar) {
        super(3);
        this.f1955a = runnable;
        lazySet(0, aVar);
    }

    public final void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == e) {
                return;
            }
            if (obj == f1953c) {
                future.cancel(false);
                return;
            } else if (obj == f1954d) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // x3.b
    public final void g() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        boolean z5;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == e || obj5 == (obj3 = f1953c) || obj5 == (obj4 = f1954d)) {
                break;
            }
            if (get(2) != Thread.currentThread()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 != null) {
                    ((Future) obj5).cancel(z5);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == e || obj == (obj2 = f1952b) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((a4.a) obj).b(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        boolean compareAndSet;
        Object obj4;
        Object obj5;
        lazySet(2, Thread.currentThread());
        try {
            this.f1955a.run();
        } finally {
            try {
                lazySet(2, null);
                obj4 = get(0);
                if (obj4 != f1952b) {
                    ((a4.a) obj4).b(this);
                }
                do {
                    obj5 = get(1);
                    if (obj5 != f1953c) {
                        return;
                    }
                    return;
                } while (!compareAndSet(1, obj5, e));
            } catch (Throwable th) {
                do {
                    if (obj == obj2) {
                        break;
                    } else if (obj == obj3) {
                        break;
                    }
                } while (!compareAndSet);
            }
        }
        lazySet(2, null);
        obj4 = get(0);
        if (obj4 != f1952b && compareAndSet(0, obj4, e) && obj4 != null) {
            ((a4.a) obj4).b(this);
        }
        do {
            obj5 = get(1);
            if (obj5 != f1953c || obj5 == f1954d) {
                return;
            }
        } while (!compareAndSet(1, obj5, e));
    }
}
