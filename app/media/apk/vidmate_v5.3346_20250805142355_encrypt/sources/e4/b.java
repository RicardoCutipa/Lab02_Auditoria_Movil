package e4;

import b4.a;
import java.util.concurrent.atomic.AtomicInteger;
import z3.e;
/* compiled from: FlowableRetryPredicate.java */
/* loaded from: classes.dex */
public final class b<T> extends e4.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final e<? super Throwable> f1210c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1211d;

    /* compiled from: FlowableRetryPredicate.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends AtomicInteger implements v3.b<T> {

        /* renamed from: a  reason: collision with root package name */
        public final t5.b<? super T> f1212a;

        /* renamed from: b  reason: collision with root package name */
        public final j4.b f1213b;

        /* renamed from: c  reason: collision with root package name */
        public final t5.a<? extends T> f1214c;

        /* renamed from: d  reason: collision with root package name */
        public final e<? super Throwable> f1215d;
        public long e;

        /* renamed from: f  reason: collision with root package name */
        public long f1216f;

        public a(t5.b bVar, long j6, e eVar, j4.b bVar2, v3.a aVar) {
            this.f1212a = bVar;
            this.f1213b = bVar2;
            this.f1214c = aVar;
            this.f1215d = eVar;
            this.e = j6;
        }

        @Override // t5.b
        public final void a(Throwable th) {
            long j6 = this.e;
            if (j6 != Long.MAX_VALUE) {
                this.e = j6 - 1;
            }
            if (j6 == 0) {
                this.f1212a.a(th);
                return;
            }
            try {
                if (!this.f1215d.test(th)) {
                    this.f1212a.a(th);
                } else {
                    c();
                }
            } catch (Throwable th2) {
                c1.a.o(th2);
                this.f1212a.a(new y3.a(th, th2));
            }
        }

        @Override // t5.b
        public final void b() {
            this.f1212a.b();
        }

        public final void c() {
            if (getAndIncrement() == 0) {
                int i6 = 1;
                while (!this.f1213b.f2095g) {
                    long j6 = this.f1216f;
                    long j7 = 0;
                    if (j6 != 0) {
                        this.f1216f = 0L;
                        j4.b bVar = this.f1213b;
                        if (!bVar.f2096h) {
                            if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                                long j8 = bVar.f2091b;
                                if (j8 != Long.MAX_VALUE) {
                                    long j9 = j8 - j6;
                                    if (j9 < 0) {
                                        m4.a.b(new y3.c(k3.e.d("More produced than requested: ", j9)));
                                    } else {
                                        j7 = j9;
                                    }
                                    bVar.f2091b = j7;
                                }
                                if (bVar.decrementAndGet() != 0) {
                                    bVar.b();
                                }
                            } else {
                                c1.a.f(bVar.e, j6);
                                bVar.a();
                            }
                        }
                    }
                    v3.a aVar = (v3.a) this.f1214c;
                    aVar.getClass();
                    aVar.a(this);
                    i6 = addAndGet(-i6);
                    if (i6 == 0) {
                        return;
                    }
                }
            }
        }

        @Override // t5.b
        public final void e(T t6) {
            this.f1216f++;
            this.f1212a.e(t6);
        }

        @Override // t5.b
        public final void f(t5.c cVar) {
            j4.b bVar = this.f1213b;
            if (bVar.f2095g) {
                cVar.cancel();
            } else if (cVar != null) {
                if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                    t5.c cVar2 = bVar.f2090a;
                    if (cVar2 != null && bVar.f2094f) {
                        cVar2.cancel();
                    }
                    bVar.f2090a = cVar;
                    long j6 = bVar.f2091b;
                    if (bVar.decrementAndGet() != 0) {
                        bVar.b();
                    }
                    if (j6 != 0) {
                        cVar.g(j6);
                        return;
                    }
                    return;
                }
                t5.c andSet = bVar.f2092c.getAndSet(cVar);
                if (andSet != null && bVar.f2094f) {
                    andSet.cancel();
                }
                bVar.a();
            } else {
                throw new NullPointerException("s is null");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(v3.a aVar) {
        super(aVar);
        a.e eVar = b4.a.e;
        this.f1210c = eVar;
        this.f1211d = 3L;
    }

    @Override // v3.a
    public final void b(t5.b<? super T> bVar) {
        j4.b bVar2 = new j4.b();
        bVar.f(bVar2);
        new a(bVar, this.f1211d, this.f1210c, bVar2, this.f1209b).c();
    }
}
