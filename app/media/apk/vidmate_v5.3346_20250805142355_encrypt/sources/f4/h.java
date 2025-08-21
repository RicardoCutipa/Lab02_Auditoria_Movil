package f4;

import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: ObservableFlatMap.java */
/* loaded from: classes.dex */
public final class h<T, U> extends f4.a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    public final z3.d<? super T, ? extends v3.g<? extends U>> f1358b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1359c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1360d;
    public final int e;

    /* compiled from: ObservableFlatMap.java */
    /* loaded from: classes.dex */
    public static final class a<T, U> extends AtomicReference<x3.b> implements v3.h<U> {

        /* renamed from: a  reason: collision with root package name */
        public final long f1361a;

        /* renamed from: b  reason: collision with root package name */
        public final b<T, U> f1362b;

        /* renamed from: c  reason: collision with root package name */
        public volatile boolean f1363c;

        /* renamed from: d  reason: collision with root package name */
        public volatile c4.f<U> f1364d;
        public int e;

        public a(b<T, U> bVar, long j6) {
            this.f1361a = j6;
            this.f1362b = bVar;
        }

        @Override // v3.h
        public final void a(Throwable th) {
            if (this.f1362b.f1373h.a(th)) {
                b<T, U> bVar = this.f1362b;
                if (!bVar.f1369c) {
                    bVar.f();
                }
                this.f1363c = true;
                this.f1362b.h();
                return;
            }
            m4.a.b(th);
        }

        @Override // v3.h
        public final void b() {
            this.f1363c = true;
            this.f1362b.h();
        }

        @Override // v3.h
        public final void c(x3.b bVar) {
            if (a4.b.h(this, bVar) && (bVar instanceof c4.b)) {
                c4.b bVar2 = (c4.b) bVar;
                int h6 = bVar2.h();
                if (h6 == 1) {
                    this.e = h6;
                    this.f1364d = bVar2;
                    this.f1363c = true;
                    this.f1362b.h();
                } else if (h6 == 2) {
                    this.e = h6;
                    this.f1364d = bVar2;
                }
            }
        }

        @Override // v3.h
        public final void e(U u5) {
            if (this.e == 0) {
                b<T, U> bVar = this.f1362b;
                if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                    bVar.f1367a.e(u5);
                    if (bVar.decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    c4.f fVar = this.f1364d;
                    if (fVar == null) {
                        fVar = new h4.b(bVar.e);
                        this.f1364d = fVar;
                    }
                    fVar.offer(u5);
                    if (bVar.getAndIncrement() != 0) {
                        return;
                    }
                }
                bVar.i();
                return;
            }
            this.f1362b.h();
        }
    }

    /* compiled from: ObservableFlatMap.java */
    /* loaded from: classes.dex */
    public static final class b<T, U> extends AtomicInteger implements x3.b, v3.h<T> {

        /* renamed from: q  reason: collision with root package name */
        public static final a<?, ?>[] f1365q = new a[0];

        /* renamed from: r  reason: collision with root package name */
        public static final a<?, ?>[] f1366r = new a[0];

        /* renamed from: a  reason: collision with root package name */
        public final v3.h<? super U> f1367a;

        /* renamed from: b  reason: collision with root package name */
        public final z3.d<? super T, ? extends v3.g<? extends U>> f1368b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f1369c;

        /* renamed from: d  reason: collision with root package name */
        public final int f1370d;
        public final int e;

        /* renamed from: f  reason: collision with root package name */
        public volatile c4.e<U> f1371f;

        /* renamed from: g  reason: collision with root package name */
        public volatile boolean f1372g;

        /* renamed from: h  reason: collision with root package name */
        public final k4.b f1373h = new k4.b();

        /* renamed from: i  reason: collision with root package name */
        public volatile boolean f1374i;

        /* renamed from: j  reason: collision with root package name */
        public final AtomicReference<a<?, ?>[]> f1375j;

        /* renamed from: k  reason: collision with root package name */
        public x3.b f1376k;

        /* renamed from: l  reason: collision with root package name */
        public long f1377l;

        /* renamed from: m  reason: collision with root package name */
        public long f1378m;

        /* renamed from: n  reason: collision with root package name */
        public int f1379n;

        /* renamed from: o  reason: collision with root package name */
        public ArrayDeque f1380o;

        /* renamed from: p  reason: collision with root package name */
        public int f1381p;

        public b(v3.h<? super U> hVar, z3.d<? super T, ? extends v3.g<? extends U>> dVar, boolean z5, int i6, int i7) {
            this.f1367a = hVar;
            this.f1368b = dVar;
            this.f1369c = z5;
            this.f1370d = i6;
            this.e = i7;
            if (i6 != Integer.MAX_VALUE) {
                this.f1380o = new ArrayDeque(i6);
            }
            this.f1375j = new AtomicReference<>(f1365q);
        }

        @Override // v3.h
        public final void a(Throwable th) {
            if (this.f1372g) {
                m4.a.b(th);
            } else if (this.f1373h.a(th)) {
                this.f1372g = true;
                h();
            } else {
                m4.a.b(th);
            }
        }

        @Override // v3.h
        public final void b() {
            if (this.f1372g) {
                return;
            }
            this.f1372g = true;
            h();
        }

        @Override // v3.h
        public final void c(x3.b bVar) {
            if (a4.b.i(this.f1376k, bVar)) {
                this.f1376k = bVar;
                this.f1367a.c(this);
            }
        }

        public final boolean d() {
            if (this.f1374i) {
                return true;
            }
            Throwable th = this.f1373h.get();
            if (!this.f1369c && th != null) {
                f();
                Throwable b6 = this.f1373h.b();
                if (b6 != k4.c.f2171a) {
                    this.f1367a.a(b6);
                }
                return true;
            }
            return false;
        }

        @Override // v3.h
        public final void e(T t6) {
            if (this.f1372g) {
                return;
            }
            try {
                v3.g<? extends U> apply = this.f1368b.apply(t6);
                b4.b.b(apply, "The mapper returned a null ObservableSource");
                v3.g<? extends U> gVar = apply;
                if (this.f1370d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        int i6 = this.f1381p;
                        if (i6 == this.f1370d) {
                            this.f1380o.offer(gVar);
                            return;
                        }
                        this.f1381p = i6 + 1;
                    }
                }
                k(gVar);
            } catch (Throwable th) {
                c1.a.o(th);
                this.f1376k.g();
                a(th);
            }
        }

        public final boolean f() {
            a<?, ?>[] andSet;
            this.f1376k.g();
            a<?, ?>[] aVarArr = this.f1375j.get();
            a<?, ?>[] aVarArr2 = f1366r;
            if (aVarArr == aVarArr2 || (andSet = this.f1375j.getAndSet(aVarArr2)) == aVarArr2) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.getClass();
                a4.b.f(aVar);
            }
            return true;
        }

        @Override // x3.b
        public final void g() {
            Throwable b6;
            if (!this.f1374i) {
                this.f1374i = true;
                if (f() && (b6 = this.f1373h.b()) != null && b6 != k4.c.f2171a) {
                    m4.a.b(b6);
                }
            }
        }

        public final void h() {
            if (getAndIncrement() == 0) {
                i();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:128:0x0004, code lost:
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void i() {
            /*
                Method dump skipped, instructions count: 299
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.h.b.i():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0041, code lost:
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void j(f4.h.a<T, U> r8) {
            /*
                r7 = this;
            L0:
                java.util.concurrent.atomic.AtomicReference<f4.h$a<?, ?>[]> r0 = r7.f1375j
                java.lang.Object r0 = r0.get()
                f4.h$a[] r0 = (f4.h.a[]) r0
                int r1 = r0.length
                if (r1 != 0) goto Lc
                return
            Lc:
                r2 = 0
                r3 = 0
            Le:
                if (r3 >= r1) goto L18
                r4 = r0[r3]
                if (r4 != r8) goto L15
                goto L19
            L15:
                int r3 = r3 + 1
                goto Le
            L18:
                r3 = -1
            L19:
                if (r3 >= 0) goto L1c
                return
            L1c:
                r4 = 1
                if (r1 != r4) goto L22
                f4.h$a<?, ?>[] r1 = f4.h.b.f1365q
                goto L31
            L22:
                int r5 = r1 + (-1)
                f4.h$a[] r5 = new f4.h.a[r5]
                java.lang.System.arraycopy(r0, r2, r5, r2, r3)
                int r6 = r3 + 1
                int r1 = r1 - r3
                int r1 = r1 - r4
                java.lang.System.arraycopy(r0, r6, r5, r3, r1)
                r1 = r5
            L31:
                java.util.concurrent.atomic.AtomicReference<f4.h$a<?, ?>[]> r3 = r7.f1375j
            L33:
                boolean r5 = r3.compareAndSet(r0, r1)
                if (r5 == 0) goto L3b
                r2 = 1
                goto L41
            L3b:
                java.lang.Object r5 = r3.get()
                if (r5 == r0) goto L33
            L41:
                if (r2 == 0) goto L0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.h.b.j(f4.h$a):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
            if (decrementAndGet() == 0) goto L49;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v10, types: [c4.f] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void k(v3.g<? extends U> r8) {
            /*
                r7 = this;
            L0:
                boolean r0 = r8 instanceof java.util.concurrent.Callable
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L8e
                java.util.concurrent.Callable r8 = (java.util.concurrent.Callable) r8
                r0 = 2147483647(0x7fffffff, float:NaN)
                java.lang.Object r8 = r8.call()     // Catch: java.lang.Throwable -> L60
                if (r8 != 0) goto L12
                goto L6c
            L12:
                int r3 = r7.get()
                if (r3 != 0) goto L2a
                boolean r3 = r7.compareAndSet(r1, r2)
                if (r3 == 0) goto L2a
                v3.h<? super U> r3 = r7.f1367a
                r3.e(r8)
                int r8 = r7.decrementAndGet()
                if (r8 != 0) goto L5c
                goto L6c
            L2a:
                c4.e<U> r3 = r7.f1371f
                if (r3 != 0) goto L43
                int r3 = r7.f1370d
                if (r3 != r0) goto L3a
                h4.b r3 = new h4.b
                int r4 = r7.e
                r3.<init>(r4)
                goto L41
            L3a:
                h4.a r3 = new h4.a
                int r4 = r7.f1370d
                r3.<init>(r4)
            L41:
                r7.f1371f = r3
            L43:
                boolean r8 = r3.offer(r8)
                if (r8 != 0) goto L54
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r3 = "Scalar queue full?!"
                r8.<init>(r3)
                r7.a(r8)
                goto L6c
            L54:
                int r8 = r7.getAndIncrement()
                if (r8 == 0) goto L5c
                r8 = 0
                goto L6d
            L5c:
                r7.i()
                goto L6c
            L60:
                r8 = move-exception
                c1.a.o(r8)
                k4.b r3 = r7.f1373h
                r3.a(r8)
                r7.h()
            L6c:
                r8 = 1
            L6d:
                if (r8 == 0) goto Lcd
                int r8 = r7.f1370d
                if (r8 == r0) goto Lcd
                monitor-enter(r7)
                java.util.ArrayDeque r8 = r7.f1380o     // Catch: java.lang.Throwable -> L8b
                java.lang.Object r8 = r8.poll()     // Catch: java.lang.Throwable -> L8b
                v3.g r8 = (v3.g) r8     // Catch: java.lang.Throwable -> L8b
                if (r8 != 0) goto L84
                int r0 = r7.f1381p     // Catch: java.lang.Throwable -> L8b
                int r0 = r0 - r2
                r7.f1381p = r0     // Catch: java.lang.Throwable -> L8b
                r1 = 1
            L84:
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L8b
                if (r1 == 0) goto L0
                r7.h()
                goto Lcd
            L8b:
                r8 = move-exception
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L8b
                throw r8
            L8e:
                f4.h$a r0 = new f4.h$a
                long r3 = r7.f1377l
                r5 = 1
                long r5 = r5 + r3
                r7.f1377l = r5
                r0.<init>(r7, r3)
            L9a:
                java.util.concurrent.atomic.AtomicReference<f4.h$a<?, ?>[]> r3 = r7.f1375j
                java.lang.Object r3 = r3.get()
                f4.h$a[] r3 = (f4.h.a[]) r3
                f4.h$a<?, ?>[] r4 = f4.h.b.f1366r
                if (r3 != r4) goto Laa
                a4.b.f(r0)
                goto Lc8
            Laa:
                int r4 = r3.length
                int r5 = r4 + 1
                f4.h$a[] r5 = new f4.h.a[r5]
                java.lang.System.arraycopy(r3, r1, r5, r1, r4)
                r5[r4] = r0
                java.util.concurrent.atomic.AtomicReference<f4.h$a<?, ?>[]> r4 = r7.f1375j
            Lb6:
                boolean r6 = r4.compareAndSet(r3, r5)
                if (r6 == 0) goto Lbe
                r3 = 1
                goto Lc5
            Lbe:
                java.lang.Object r6 = r4.get()
                if (r6 == r3) goto Lb6
                r3 = 0
            Lc5:
                if (r3 == 0) goto L9a
                r1 = 1
            Lc8:
                if (r1 == 0) goto Lcd
                r8.d(r0)
            Lcd:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.h.b.k(v3.g):void");
        }
    }

    public h(e eVar, k3.b bVar, int i6) {
        super(eVar);
        this.f1358b = bVar;
        this.f1359c = false;
        this.f1360d = Integer.MAX_VALUE;
        this.e = i6;
    }

    @Override // v3.d
    public final void h(v3.h<? super U> hVar) {
        boolean z5;
        v3.g<T> gVar = this.f1333a;
        z3.d<? super T, ? extends v3.g<? extends U>> dVar = this.f1358b;
        a4.c cVar = a4.c.INSTANCE;
        if (gVar instanceof Callable) {
            z5 = true;
            try {
                Object obj = (Object) ((Callable) gVar).call();
                if (obj == 0) {
                    hVar.c(cVar);
                    hVar.b();
                } else {
                    try {
                        v3.g<? extends U> apply = dVar.apply(obj);
                        b4.b.b(apply, "The mapper returned a null ObservableSource");
                        v3.g<? extends U> gVar2 = apply;
                        if (gVar2 instanceof Callable) {
                            try {
                                Object call = ((Callable) gVar2).call();
                                if (call == null) {
                                    hVar.c(cVar);
                                    hVar.b();
                                } else {
                                    p pVar = new p(hVar, call);
                                    hVar.c(pVar);
                                    pVar.run();
                                }
                            } catch (Throwable th) {
                                c1.a.o(th);
                                hVar.c(cVar);
                                hVar.a(th);
                            }
                        } else {
                            gVar2.d(hVar);
                        }
                    } catch (Throwable th2) {
                        c1.a.o(th2);
                        hVar.c(cVar);
                        hVar.a(th2);
                    }
                }
            } catch (Throwable th3) {
                c1.a.o(th3);
                hVar.c(cVar);
                hVar.a(th3);
            }
        } else {
            z5 = false;
        }
        if (z5) {
            return;
        }
        this.f1333a.d(new b(hVar, this.f1358b, this.f1359c, this.f1360d, this.e));
    }
}
