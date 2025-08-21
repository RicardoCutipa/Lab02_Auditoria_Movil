package f4;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import k4.d;
/* compiled from: BlockingObservableLatest.java */
/* loaded from: classes.dex */
public final class b<T> extends l4.a<v3.c<T>> implements Iterator<T> {

    /* renamed from: b  reason: collision with root package name */
    public v3.c<T> f1334b;

    /* renamed from: c  reason: collision with root package name */
    public final Semaphore f1335c = new Semaphore(0);

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference<v3.c<T>> f1336d = new AtomicReference<>();

    @Override // v3.h
    public final void a(Throwable th) {
        m4.a.b(th);
    }

    @Override // v3.h
    public final void b() {
    }

    @Override // v3.h
    public final void e(Object obj) {
        boolean z5;
        if (this.f1336d.getAndSet((v3.c) obj) == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            this.f1335c.release();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        v3.c<T> cVar = this.f1334b;
        Throwable th = null;
        if (cVar != null) {
            Object obj = cVar.f4550a;
            if (obj instanceof d.a) {
                if (obj instanceof d.a) {
                    th = ((d.a) obj).f2174a;
                }
                throw k4.c.a(th);
            }
        }
        if (cVar == null) {
            try {
                this.f1335c.acquire();
                v3.c<T> andSet = this.f1336d.getAndSet(null);
                this.f1334b = andSet;
                Object obj2 = andSet.f4550a;
                if (obj2 instanceof d.a) {
                    if (obj2 instanceof d.a) {
                        th = ((d.a) obj2).f2174a;
                    }
                    throw k4.c.a(th);
                }
            } catch (InterruptedException e) {
                g();
                this.f1334b = new v3.c<>(new d.a(e));
                throw k4.c.a(e);
            }
        }
        Object obj3 = this.f1334b.f4550a;
        if (obj3 != null && !(obj3 instanceof d.a)) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            T t6 = (T) this.f1334b.f4550a;
            if (t6 == null || (t6 instanceof d.a)) {
                t6 = null;
            }
            this.f1334b = null;
            return t6;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Read-only iterator.");
    }
}
