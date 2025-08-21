package o;

import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import o.ss;
/* loaded from: classes5.dex */
public final class m90 extends gr7 {
    public static final Object[] h = new Object[0];
    public static final a[] i = new a[0];
    public static final a[] j = new a[0];
    public final AtomicReference a;
    public final AtomicReference b;
    public final ReadWriteLock c;
    public final Lock d;
    public final Lock e;
    public final AtomicReference f;
    public long g;

    /* loaded from: classes5.dex */
    public static final class a implements co1, ss.a {
        public final pd5 a;
        public final m90 b;
        public boolean c;
        public boolean d;
        public ss e;
        public boolean f;
        public volatile boolean g;
        public long h;

        public a(pd5 pd5Var, m90 m90Var) {
            this.a = pd5Var;
            this.b = m90Var;
        }

        public void a() {
            boolean z;
            if (this.g) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.g) {
                        return;
                    }
                    if (this.c) {
                        return;
                    }
                    m90 m90Var = this.b;
                    Lock lock = m90Var.d;
                    lock.lock();
                    this.h = m90Var.g;
                    Object obj = m90Var.a.get();
                    lock.unlock();
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.d = z;
                    this.c = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b() {
            ss ssVar;
            while (!this.g) {
                synchronized (this) {
                    try {
                        ssVar = this.e;
                        if (ssVar == null) {
                            this.d = false;
                            return;
                        }
                        this.e = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ssVar.b(this);
            }
        }

        public void c(Object obj, long j) {
            if (this.g) {
                return;
            }
            if (!this.f) {
                synchronized (this) {
                    try {
                        if (this.g) {
                            return;
                        }
                        if (this.h == j) {
                            return;
                        }
                        if (this.d) {
                            ss ssVar = this.e;
                            if (ssVar == null) {
                                ssVar = new ss(4);
                                this.e = ssVar;
                            }
                            ssVar.a(obj);
                            return;
                        }
                        this.c = true;
                        this.f = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // o.co1
        public void dispose() {
            if (!this.g) {
                this.g = true;
                this.b.H(this);
            }
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.g;
        }

        @Override // o.ss.a, o.f26
        public boolean test(Object obj) {
            if (!this.g && !NotificationLite.accept(obj, this.a)) {
                return false;
            }
            return true;
        }
    }

    public m90() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference(i);
        this.a = new AtomicReference();
        this.f = new AtomicReference();
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        a aVar = new a(pd5Var, this);
        pd5Var.onSubscribe(aVar);
        if (F(aVar)) {
            if (aVar.g) {
                H(aVar);
                return;
            } else {
                aVar.a();
                return;
            }
        }
        Throwable th = (Throwable) this.f.get();
        if (th == ExceptionHelper.a) {
            pd5Var.onComplete();
        } else {
            pd5Var.onError(th);
        }
    }

    public boolean F(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.b.get();
            if (aVarArr == j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!f24.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public Object G() {
        Object obj = this.a.get();
        if (!NotificationLite.isComplete(obj) && !NotificationLite.isError(obj)) {
            return NotificationLite.getValue(obj);
        }
        return null;
    }

    public void H(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.b.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    if (aVarArr[i2] == aVar) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = i;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i2);
                System.arraycopy(aVarArr, i2 + 1, aVarArr3, i2, (length - i2) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!f24.a(this.b, aVarArr, aVarArr2));
    }

    public void I(Object obj) {
        this.e.lock();
        this.g++;
        this.a.lazySet(obj);
        this.e.unlock();
    }

    public a[] J(Object obj) {
        AtomicReference atomicReference = this.b;
        a[] aVarArr = j;
        a[] aVarArr2 = (a[]) atomicReference.getAndSet(aVarArr);
        if (aVarArr2 != aVarArr) {
            I(obj);
        }
        return aVarArr2;
    }

    @Override // o.pd5
    public void onComplete() {
        if (!f24.a(this.f, null, ExceptionHelper.a)) {
            return;
        }
        Object complete = NotificationLite.complete();
        for (a aVar : J(complete)) {
            aVar.c(complete, this.g);
        }
    }

    @Override // o.pd5
    public void onError(Throwable th) {
        sc5.d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!f24.a(this.f, null, th)) {
            bn6.p(th);
            return;
        }
        Object error = NotificationLite.error(th);
        for (a aVar : J(error)) {
            aVar.c(error, this.g);
        }
    }

    @Override // o.pd5
    public void onNext(Object obj) {
        sc5.d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f.get() != null) {
            return;
        }
        Object next = NotificationLite.next(obj);
        I(next);
        for (a aVar : (a[]) this.b.get()) {
            aVar.c(next, this.g);
        }
    }

    @Override // o.pd5
    public void onSubscribe(co1 co1Var) {
        if (this.f.get() != null) {
            co1Var.dispose();
        }
    }
}
