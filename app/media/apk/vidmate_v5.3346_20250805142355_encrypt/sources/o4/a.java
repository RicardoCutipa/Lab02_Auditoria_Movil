package o4;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k4.a;
import k4.c;
import k4.d;
import v3.h;
/* compiled from: BehaviorSubject.java */
/* loaded from: classes.dex */
public final class a<T> extends b<T> {

    /* renamed from: g  reason: collision with root package name */
    public static final Object[] f3317g = new Object[0];

    /* renamed from: h  reason: collision with root package name */
    public static final C0049a[] f3318h = new C0049a[0];

    /* renamed from: i  reason: collision with root package name */
    public static final C0049a[] f3319i = new C0049a[0];

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference<Object> f3320a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference<C0049a<T>[]> f3321b;

    /* renamed from: c  reason: collision with root package name */
    public final Lock f3322c;

    /* renamed from: d  reason: collision with root package name */
    public final Lock f3323d;
    public final AtomicReference<Throwable> e;

    /* renamed from: f  reason: collision with root package name */
    public long f3324f;

    /* compiled from: BehaviorSubject.java */
    /* renamed from: o4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0049a<T> implements x3.b, a.InterfaceC0034a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final h<? super T> f3325a;

        /* renamed from: b  reason: collision with root package name */
        public final a<T> f3326b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f3327c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3328d;
        public k4.a<Object> e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f3329f;

        /* renamed from: g  reason: collision with root package name */
        public volatile boolean f3330g;

        /* renamed from: h  reason: collision with root package name */
        public long f3331h;

        public C0049a(h<? super T> hVar, a<T> aVar) {
            this.f3325a = hVar;
            this.f3326b = aVar;
        }

        public final void a(Object obj, long j6) {
            if (this.f3330g) {
                return;
            }
            if (!this.f3329f) {
                synchronized (this) {
                    if (this.f3330g) {
                        return;
                    }
                    if (this.f3331h == j6) {
                        return;
                    }
                    if (this.f3328d) {
                        k4.a<Object> aVar = this.e;
                        if (aVar == null) {
                            aVar = new k4.a<>();
                            this.e = aVar;
                        }
                        aVar.a(obj);
                        return;
                    }
                    this.f3327c = true;
                    this.f3329f = true;
                }
            }
            test(obj);
        }

        @Override // x3.b
        public final void g() {
            if (!this.f3330g) {
                this.f3330g = true;
                this.f3326b.j(this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
        @Override // k4.a.InterfaceC0034a, z3.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean test(java.lang.Object r5) {
            /*
                r4 = this;
                boolean r0 = r4.f3330g
                r1 = 0
                r2 = 1
                if (r0 != 0) goto L23
                v3.h<? super T> r0 = r4.f3325a
                k4.d r3 = k4.d.f2172a
                if (r5 != r3) goto L11
                r0.b()
            Lf:
                r5 = 1
                goto L21
            L11:
                boolean r3 = r5 instanceof k4.d.a
                if (r3 == 0) goto L1d
                k4.d$a r5 = (k4.d.a) r5
                java.lang.Throwable r5 = r5.f2174a
                r0.a(r5)
                goto Lf
            L1d:
                r0.e(r5)
                r5 = 0
            L21:
                if (r5 == 0) goto L24
            L23:
                r1 = 1
            L24:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: o4.a.C0049a.test(java.lang.Object):boolean");
        }
    }

    public a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f3322c = reentrantReadWriteLock.readLock();
        this.f3323d = reentrantReadWriteLock.writeLock();
        this.f3321b = new AtomicReference<>(f3318h);
        this.f3320a = new AtomicReference<>();
        this.e = new AtomicReference<>();
    }

    @Override // v3.h
    public final void a(Throwable th) {
        int i6;
        boolean z5;
        if (th != null) {
            AtomicReference<Throwable> atomicReference = this.e;
            while (true) {
                if (atomicReference.compareAndSet(null, th)) {
                    z5 = true;
                    break;
                } else if (atomicReference.get() != null) {
                    z5 = false;
                    break;
                }
            }
            if (!z5) {
                m4.a.b(th);
                return;
            }
            d.a aVar = new d.a(th);
            AtomicReference<C0049a<T>[]> atomicReference2 = this.f3321b;
            C0049a<T>[] c0049aArr = f3319i;
            C0049a<T>[] andSet = atomicReference2.getAndSet(c0049aArr);
            if (andSet != c0049aArr) {
                this.f3323d.lock();
                this.f3324f++;
                this.f3320a.lazySet(aVar);
                this.f3323d.unlock();
            }
            for (C0049a<T> c0049a : andSet) {
                c0049a.a(aVar, this.f3324f);
            }
            return;
        }
        throw new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
    }

    @Override // v3.h
    public final void b() {
        int i6;
        boolean z5;
        AtomicReference<Throwable> atomicReference = this.e;
        c.a aVar = c.f2171a;
        while (true) {
            if (atomicReference.compareAndSet(null, aVar)) {
                z5 = true;
                break;
            } else if (atomicReference.get() != null) {
                z5 = false;
                break;
            }
        }
        if (!z5) {
            return;
        }
        d dVar = d.f2172a;
        AtomicReference<C0049a<T>[]> atomicReference2 = this.f3321b;
        C0049a<T>[] c0049aArr = f3319i;
        C0049a<T>[] andSet = atomicReference2.getAndSet(c0049aArr);
        if (andSet != c0049aArr) {
            this.f3323d.lock();
            this.f3324f++;
            this.f3320a.lazySet(dVar);
            this.f3323d.unlock();
        }
        for (C0049a<T> c0049a : andSet) {
            c0049a.a(dVar, this.f3324f);
        }
    }

    @Override // v3.h
    public final void c(x3.b bVar) {
        if (this.e.get() != null) {
            bVar.g();
        }
    }

    @Override // v3.h
    public final void e(T t6) {
        if (t6 != null) {
            if (this.e.get() != null) {
                return;
            }
            this.f3323d.lock();
            this.f3324f++;
            this.f3320a.lazySet(t6);
            this.f3323d.unlock();
            for (C0049a<T> c0049a : this.f3321b.get()) {
                c0049a.a(t6, this.f3324f);
            }
            return;
        }
        throw new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008c, code lost:
        r8.b(r0);
     */
    @Override // v3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(v3.h<? super T> r8) {
        /*
            r7 = this;
            o4.a$a r0 = new o4.a$a
            r0.<init>(r8, r7)
            r8.c(r0)
        L8:
            java.util.concurrent.atomic.AtomicReference<o4.a$a<T>[]> r1 = r7.f3321b
            java.lang.Object r1 = r1.get()
            o4.a$a[] r1 = (o4.a.C0049a[]) r1
            o4.a$a[] r2 = o4.a.f3319i
            r3 = 0
            r4 = 1
            if (r1 != r2) goto L18
            r1 = 0
            goto L36
        L18:
            int r2 = r1.length
            int r5 = r2 + 1
            o4.a$a[] r5 = new o4.a.C0049a[r5]
            java.lang.System.arraycopy(r1, r3, r5, r3, r2)
            r5[r2] = r0
            java.util.concurrent.atomic.AtomicReference<o4.a$a<T>[]> r2 = r7.f3321b
        L24:
            boolean r6 = r2.compareAndSet(r1, r5)
            if (r6 == 0) goto L2c
            r1 = 1
            goto L33
        L2c:
            java.lang.Object r6 = r2.get()
            if (r6 == r1) goto L24
            r1 = 0
        L33:
            if (r1 == 0) goto L8
            r1 = 1
        L36:
            if (r1 == 0) goto L96
            boolean r8 = r0.f3330g
            if (r8 == 0) goto L41
            r7.j(r0)
            goto La9
        L41:
            boolean r8 = r0.f3330g
            if (r8 == 0) goto L46
            goto La9
        L46:
            monitor-enter(r0)
            boolean r8 = r0.f3330g     // Catch: java.lang.Throwable -> L93
            if (r8 == 0) goto L4d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L93
            goto La9
        L4d:
            boolean r8 = r0.f3327c     // Catch: java.lang.Throwable -> L93
            if (r8 == 0) goto L53
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L93
            goto La9
        L53:
            o4.a<T> r8 = r0.f3326b     // Catch: java.lang.Throwable -> L93
            java.util.concurrent.locks.Lock r1 = r8.f3322c     // Catch: java.lang.Throwable -> L93
            r1.lock()     // Catch: java.lang.Throwable -> L93
            long r5 = r8.f3324f     // Catch: java.lang.Throwable -> L93
            r0.f3331h = r5     // Catch: java.lang.Throwable -> L93
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r8 = r8.f3320a     // Catch: java.lang.Throwable -> L93
            java.lang.Object r8 = r8.get()     // Catch: java.lang.Throwable -> L93
            r1.unlock()     // Catch: java.lang.Throwable -> L93
            if (r8 == 0) goto L6b
            r1 = 1
            goto L6c
        L6b:
            r1 = 0
        L6c:
            r0.f3328d = r1     // Catch: java.lang.Throwable -> L93
            r0.f3327c = r4     // Catch: java.lang.Throwable -> L93
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L93
            if (r8 == 0) goto La9
            boolean r8 = r0.test(r8)
            if (r8 == 0) goto L7a
            goto La9
        L7a:
            boolean r8 = r0.f3330g
            if (r8 == 0) goto L7f
            goto La9
        L7f:
            monitor-enter(r0)
            k4.a<java.lang.Object> r8 = r0.e     // Catch: java.lang.Throwable -> L90
            if (r8 != 0) goto L88
            r0.f3328d = r3     // Catch: java.lang.Throwable -> L90
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L90
            goto La9
        L88:
            r1 = 0
            r0.e = r1     // Catch: java.lang.Throwable -> L90
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L90
            r8.b(r0)
            goto L7a
        L90:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L90
            throw r8
        L93:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L93
            throw r8
        L96:
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r7.e
            java.lang.Object r0 = r0.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            k4.c$a r1 = k4.c.f2171a
            if (r0 != r1) goto La6
            r8.b()
            goto La9
        La6:
            r8.a(r0)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.a.h(v3.h):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0042, code lost:
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(o4.a.C0049a<T> r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<o4.a$a<T>[]> r0 = r7.f3321b
            java.lang.Object r0 = r0.get()
            o4.a$a[] r0 = (o4.a.C0049a[]) r0
            int r1 = r0.length
            if (r1 != 0) goto Lc
            return
        Lc:
            r2 = -1
            r3 = 0
            r4 = 0
        Lf:
            if (r4 >= r1) goto L1a
            r5 = r0[r4]
            if (r5 != r8) goto L17
            r2 = r4
            goto L1a
        L17:
            int r4 = r4 + 1
            goto Lf
        L1a:
            if (r2 >= 0) goto L1d
            return
        L1d:
            r4 = 1
            if (r1 != r4) goto L23
            o4.a$a[] r1 = o4.a.f3318h
            goto L32
        L23:
            int r5 = r1 + (-1)
            o4.a$a[] r5 = new o4.a.C0049a[r5]
            java.lang.System.arraycopy(r0, r3, r5, r3, r2)
            int r6 = r2 + 1
            int r1 = r1 - r2
            int r1 = r1 - r4
            java.lang.System.arraycopy(r0, r6, r5, r2, r1)
            r1 = r5
        L32:
            java.util.concurrent.atomic.AtomicReference<o4.a$a<T>[]> r2 = r7.f3321b
        L34:
            boolean r5 = r2.compareAndSet(r0, r1)
            if (r5 == 0) goto L3c
            r3 = 1
            goto L42
        L3c:
            java.lang.Object r5 = r2.get()
            if (r5 == r0) goto L34
        L42:
            if (r3 == 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.a.j(o4.a$a):void");
    }
}
