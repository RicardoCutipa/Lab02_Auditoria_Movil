package f4;

import v3.i;
/* compiled from: ObservableObserveOn.java */
/* loaded from: classes.dex */
public final class n<T> extends f4.a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    public final v3.i f1395b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1396c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1397d;

    /* compiled from: ObservableObserveOn.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends d4.b<T> implements v3.h<T>, Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final v3.h<? super T> f1398a;

        /* renamed from: b  reason: collision with root package name */
        public final i.b f1399b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f1400c;

        /* renamed from: d  reason: collision with root package name */
        public final int f1401d;
        public c4.f<T> e;

        /* renamed from: f  reason: collision with root package name */
        public x3.b f1402f;

        /* renamed from: g  reason: collision with root package name */
        public Throwable f1403g;

        /* renamed from: h  reason: collision with root package name */
        public volatile boolean f1404h;

        /* renamed from: i  reason: collision with root package name */
        public volatile boolean f1405i;

        /* renamed from: j  reason: collision with root package name */
        public int f1406j;

        /* renamed from: k  reason: collision with root package name */
        public boolean f1407k;

        public a(v3.h<? super T> hVar, i.b bVar, boolean z5, int i6) {
            this.f1398a = hVar;
            this.f1399b = bVar;
            this.f1400c = z5;
            this.f1401d = i6;
        }

        @Override // v3.h
        public final void a(Throwable th) {
            if (this.f1404h) {
                m4.a.b(th);
                return;
            }
            this.f1403g = th;
            this.f1404h = true;
            if (getAndIncrement() == 0) {
                this.f1399b.b(this);
            }
        }

        @Override // v3.h
        public final void b() {
            if (this.f1404h) {
                return;
            }
            this.f1404h = true;
            if (getAndIncrement() == 0) {
                this.f1399b.b(this);
            }
        }

        @Override // v3.h
        public final void c(x3.b bVar) {
            if (a4.b.i(this.f1402f, bVar)) {
                this.f1402f = bVar;
                if (bVar instanceof c4.b) {
                    c4.b bVar2 = (c4.b) bVar;
                    int h6 = bVar2.h();
                    if (h6 == 1) {
                        this.f1406j = h6;
                        this.e = bVar2;
                        this.f1404h = true;
                        this.f1398a.c(this);
                        if (getAndIncrement() == 0) {
                            this.f1399b.b(this);
                            return;
                        }
                        return;
                    } else if (h6 == 2) {
                        this.f1406j = h6;
                        this.e = bVar2;
                        this.f1398a.c(this);
                        return;
                    }
                }
                this.e = new h4.b(this.f1401d);
                this.f1398a.c(this);
            }
        }

        @Override // c4.f
        public final void clear() {
            this.e.clear();
        }

        public final boolean d(boolean z5, boolean z6, v3.h<? super T> hVar) {
            if (this.f1405i) {
                this.e.clear();
                return true;
            } else if (z5) {
                Throwable th = this.f1403g;
                if (this.f1400c) {
                    if (z6) {
                        this.f1405i = true;
                        if (th != null) {
                            hVar.a(th);
                        } else {
                            hVar.b();
                        }
                        this.f1399b.g();
                        return true;
                    }
                    return false;
                } else if (th != null) {
                    this.f1405i = true;
                    this.e.clear();
                    hVar.a(th);
                    this.f1399b.g();
                    return true;
                } else if (z6) {
                    this.f1405i = true;
                    hVar.b();
                    this.f1399b.g();
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }

        @Override // v3.h
        public final void e(T t6) {
            if (this.f1404h) {
                return;
            }
            if (this.f1406j != 2) {
                this.e.offer(t6);
            }
            if (getAndIncrement() == 0) {
                this.f1399b.b(this);
            }
        }

        @Override // x3.b
        public final void g() {
            if (!this.f1405i) {
                this.f1405i = true;
                this.f1402f.g();
                this.f1399b.g();
                if (!this.f1407k && getAndIncrement() == 0) {
                    this.e.clear();
                }
            }
        }

        @Override // c4.c
        public final int h() {
            this.f1407k = true;
            return 2;
        }

        @Override // c4.f
        public final boolean isEmpty() {
            return this.e.isEmpty();
        }

        @Override // c4.f
        public final T poll() {
            return this.e.poll();
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z5;
            if (this.f1407k) {
                int i6 = 1;
                while (!this.f1405i) {
                    boolean z6 = this.f1404h;
                    Throwable th = this.f1403g;
                    if (!this.f1400c && z6 && th != null) {
                        this.f1405i = true;
                        this.f1398a.a(this.f1403g);
                        this.f1399b.g();
                        return;
                    }
                    this.f1398a.e(null);
                    if (z6) {
                        this.f1405i = true;
                        Throwable th2 = this.f1403g;
                        if (th2 != null) {
                            this.f1398a.a(th2);
                        } else {
                            this.f1398a.b();
                        }
                        this.f1399b.g();
                        return;
                    }
                    i6 = addAndGet(-i6);
                    if (i6 == 0) {
                        return;
                    }
                }
                return;
            }
            c4.f<T> fVar = this.e;
            v3.h<? super T> hVar = this.f1398a;
            int i7 = 1;
            while (!d(this.f1404h, fVar.isEmpty(), hVar)) {
                while (true) {
                    boolean z7 = this.f1404h;
                    try {
                        Object obj = (T) fVar.poll();
                        if (obj == null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!d(z7, z5, hVar)) {
                            if (z5) {
                                i7 = addAndGet(-i7);
                                if (i7 == 0) {
                                    return;
                                }
                            } else {
                                hVar.e(obj);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th3) {
                        c1.a.o(th3);
                        this.f1405i = true;
                        this.f1402f.g();
                        fVar.clear();
                        hVar.a(th3);
                        this.f1399b.g();
                        return;
                    }
                }
            }
        }
    }

    public n(v3.g gVar, v3.i iVar, int i6) {
        super(gVar);
        this.f1395b = iVar;
        this.f1396c = false;
        this.f1397d = i6;
    }

    @Override // v3.d
    public final void h(v3.h<? super T> hVar) {
        v3.i iVar = this.f1395b;
        if (iVar instanceof i4.j) {
            this.f1333a.d(hVar);
            return;
        }
        this.f1333a.d(new a(hVar, iVar.a(), this.f1396c, this.f1397d));
    }
}
