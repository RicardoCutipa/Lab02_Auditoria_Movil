package o;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.Notification;
import rx.c;
import rx.d;
/* loaded from: classes5.dex */
public final class dg5 implements c.a {
    public static final pu2 f = new a();
    public final rx.c a;
    public final pu2 b;
    public final boolean c;
    public final boolean d;
    public final rx.d e;

    /* loaded from: classes5.dex */
    public static class a implements pu2 {

        /* renamed from: o.dg5$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0507a implements pu2 {
            public C0507a() {
            }

            @Override // o.pu2
            /* renamed from: a */
            public Notification call(Notification notification) {
                return Notification.c(null);
            }
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(rx.c cVar) {
            return cVar.S(new C0507a());
        }
    }

    /* loaded from: classes5.dex */
    public class b implements v3 {
        public final /* synthetic */ nr7 a;
        public final /* synthetic */ fr7 b;
        public final /* synthetic */ y46 c;
        public final /* synthetic */ AtomicLong d;
        public final /* synthetic */ q37 e;

        /* loaded from: classes5.dex */
        public class a extends nr7 {
            public boolean a;

            public a() {
            }

            public final void c() {
                long j;
                do {
                    j = b.this.d.get();
                    if (j == Long.MAX_VALUE) {
                        return;
                    }
                } while (!b.this.d.compareAndSet(j, j - 1));
            }

            @Override // o.qd5
            public void onCompleted() {
                if (!this.a) {
                    this.a = true;
                    unsubscribe();
                    b.this.b.onNext(Notification.a());
                }
            }

            @Override // o.qd5
            public void onError(Throwable th) {
                if (!this.a) {
                    this.a = true;
                    unsubscribe();
                    b.this.b.onNext(Notification.b(th));
                }
            }

            @Override // o.qd5
            public void onNext(Object obj) {
                if (!this.a) {
                    b.this.a.onNext(obj);
                    c();
                    b.this.c.b(1L);
                }
            }

            @Override // o.nr7
            public void setProducer(x46 x46Var) {
                b.this.c.c(x46Var);
            }
        }

        public b(nr7 nr7Var, fr7 fr7Var, y46 y46Var, AtomicLong atomicLong, q37 q37Var) {
            this.a = nr7Var;
            this.b = fr7Var;
            this.c = y46Var;
            this.d = atomicLong;
            this.e = q37Var;
        }

        @Override // o.v3
        public void call() {
            if (this.a.isUnsubscribed()) {
                return;
            }
            a aVar = new a();
            this.e.a(aVar);
            dg5.this.a.R0(aVar);
        }
    }

    /* loaded from: classes5.dex */
    public class c implements c.b {

        /* loaded from: classes5.dex */
        public class a extends nr7 {
            public final /* synthetic */ nr7 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(nr7 nr7Var, nr7 nr7Var2) {
                super(nr7Var);
                this.a = nr7Var2;
            }

            @Override // o.qd5
            /* renamed from: c */
            public void onNext(Notification notification) {
                if (notification.i() && dg5.this.c) {
                    this.a.onCompleted();
                } else if (notification.j() && dg5.this.d) {
                    this.a.onError(notification.e());
                } else {
                    this.a.onNext(notification);
                }
            }

            @Override // o.qd5
            public void onCompleted() {
                this.a.onCompleted();
            }

            @Override // o.qd5
            public void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // o.nr7
            public void setProducer(x46 x46Var) {
                x46Var.request(Long.MAX_VALUE);
            }
        }

        public c() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public nr7 call(nr7 nr7Var) {
            return new a(nr7Var, nr7Var);
        }
    }

    /* loaded from: classes5.dex */
    public class d implements v3 {
        public final /* synthetic */ rx.c a;
        public final /* synthetic */ nr7 b;
        public final /* synthetic */ AtomicLong c;
        public final /* synthetic */ d.a d;
        public final /* synthetic */ v3 e;
        public final /* synthetic */ AtomicBoolean f;

        /* loaded from: classes5.dex */
        public class a extends nr7 {
            public a(nr7 nr7Var) {
                super(nr7Var);
            }

            @Override // o.qd5
            public void onCompleted() {
                d.this.b.onCompleted();
            }

            @Override // o.qd5
            public void onError(Throwable th) {
                d.this.b.onError(th);
            }

            @Override // o.qd5
            public void onNext(Object obj) {
                if (!d.this.b.isUnsubscribed()) {
                    if (d.this.c.get() > 0) {
                        d dVar = d.this;
                        dVar.d.b(dVar.e);
                        return;
                    }
                    d.this.f.compareAndSet(false, true);
                }
            }

            @Override // o.nr7
            public void setProducer(x46 x46Var) {
                x46Var.request(Long.MAX_VALUE);
            }
        }

        public d(rx.c cVar, nr7 nr7Var, AtomicLong atomicLong, d.a aVar, v3 v3Var, AtomicBoolean atomicBoolean) {
            this.a = cVar;
            this.b = nr7Var;
            this.c = atomicLong;
            this.d = aVar;
            this.e = v3Var;
            this.f = atomicBoolean;
        }

        @Override // o.v3
        public void call() {
            this.a.R0(new a(this.b));
        }
    }

    /* loaded from: classes5.dex */
    public class e implements x46 {
        public final /* synthetic */ AtomicLong a;
        public final /* synthetic */ y46 b;
        public final /* synthetic */ AtomicBoolean c;
        public final /* synthetic */ d.a d;
        public final /* synthetic */ v3 e;

        public e(AtomicLong atomicLong, y46 y46Var, AtomicBoolean atomicBoolean, d.a aVar, v3 v3Var) {
            this.a = atomicLong;
            this.b = y46Var;
            this.c = atomicBoolean;
            this.d = aVar;
            this.e = v3Var;
        }

        @Override // o.x46
        public void request(long j) {
            if (j > 0) {
                zz.b(this.a, j);
                this.b.request(j);
                if (this.c.compareAndSet(true, false)) {
                    this.d.b(this.e);
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class f implements pu2 {
        public final long a;

        /* loaded from: classes5.dex */
        public class a implements pu2 {
            public int a;

            public a() {
            }

            @Override // o.pu2
            /* renamed from: a */
            public Notification call(Notification notification) {
                long j = f.this.a;
                if (j == 0) {
                    return notification;
                }
                int i = this.a + 1;
                this.a = i;
                if (i <= j) {
                    return Notification.c(Integer.valueOf(i));
                }
                return notification;
            }
        }

        public f(long j) {
            this.a = j;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(rx.c cVar) {
            return cVar.S(new a()).s();
        }
    }

    public dg5(rx.c cVar, pu2 pu2Var, boolean z, boolean z2, rx.d dVar) {
        this.a = cVar;
        this.b = pu2Var;
        this.c = z;
        this.d = z2;
        this.e = dVar;
    }

    public static rx.c b(rx.c cVar, long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                return cVar;
            }
            return c(cVar, new f(j));
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    public static rx.c c(rx.c cVar, pu2 pu2Var) {
        return rx.c.Q0(new dg5(cVar, pu2Var, true, false, pu6.f()));
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        AtomicLong atomicLong = new AtomicLong();
        d.a a2 = this.e.a();
        nr7Var.add(a2);
        q37 q37Var = new q37();
        nr7Var.add(q37Var);
        w37 V0 = rx.subjects.a.W0().V0();
        V0.v0(pr7.a());
        y46 y46Var = new y46();
        b bVar = new b(nr7Var, V0, y46Var, atomicLong, q37Var);
        a2.b(new d((rx.c) this.b.call(V0.R(new c())), nr7Var, atomicLong, a2, bVar, atomicBoolean));
        nr7Var.setProducer(new e(atomicLong, y46Var, atomicBoolean, a2, bVar));
    }
}
