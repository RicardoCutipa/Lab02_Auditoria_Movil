package o;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.d;
import rx.internal.util.RxThreadFactory;
/* loaded from: classes5.dex */
public final class g52 extends rx.d implements lu6 {
    public static final int c;
    public static final c d;
    public static final b e;
    public final ThreadFactory a;
    public final AtomicReference b = new AtomicReference(e);

    /* loaded from: classes5.dex */
    public static final class a extends d.a {
        public final bs7 a;
        public final xz0 b;
        public final bs7 c;
        public final c d;

        /* renamed from: o.g52$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0522a implements v3 {
            public final /* synthetic */ v3 a;

            public C0522a(v3 v3Var) {
                this.a = v3Var;
            }

            @Override // o.v3
            public void call() {
                if (a.this.isUnsubscribed()) {
                    return;
                }
                this.a.call();
            }
        }

        /* loaded from: classes5.dex */
        public class b implements v3 {
            public final /* synthetic */ v3 a;

            public b(v3 v3Var) {
                this.a = v3Var;
            }

            @Override // o.v3
            public void call() {
                if (a.this.isUnsubscribed()) {
                    return;
                }
                this.a.call();
            }
        }

        public a(c cVar) {
            bs7 bs7Var = new bs7();
            this.a = bs7Var;
            xz0 xz0Var = new xz0();
            this.b = xz0Var;
            this.c = new bs7(bs7Var, xz0Var);
            this.d = cVar;
        }

        @Override // rx.d.a
        public qr7 b(v3 v3Var) {
            if (isUnsubscribed()) {
                return ds7.c();
            }
            return this.d.k(new C0522a(v3Var), 0L, null, this.a);
        }

        @Override // rx.d.a
        public qr7 c(v3 v3Var, long j, TimeUnit timeUnit) {
            if (isUnsubscribed()) {
                return ds7.c();
            }
            return this.d.j(new b(v3Var), j, timeUnit, this.b);
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.c.isUnsubscribed();
        }

        @Override // o.qr7
        public void unsubscribe() {
            this.c.unsubscribe();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public final int a;
        public final c[] b;
        public long c;

        public b(ThreadFactory threadFactory, int i) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.a;
            if (i == 0) {
                return g52.d;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % i)];
        }

        public void b() {
            for (c cVar : this.b) {
                cVar.unsubscribe();
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends p45 {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int intValue = Integer.getInteger("rx.scheduler.max-computation-threads", 0).intValue();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        if (intValue <= 0 || intValue > availableProcessors) {
            intValue = availableProcessors;
        }
        c = intValue;
        c cVar = new c(RxThreadFactory.NONE);
        d = cVar;
        cVar.unsubscribe();
        e = new b(null, 0);
    }

    public g52(ThreadFactory threadFactory) {
        this.a = threadFactory;
        d();
    }

    @Override // rx.d
    public d.a a() {
        return new a(((b) this.b.get()).a());
    }

    public qr7 c(v3 v3Var) {
        return ((b) this.b.get()).a().i(v3Var, -1L, TimeUnit.NANOSECONDS);
    }

    public void d() {
        b bVar = new b(this.a, c);
        if (!f24.a(this.b, e, bVar)) {
            bVar.b();
        }
    }

    @Override // o.lu6
    public void shutdown() {
        b bVar;
        b bVar2;
        do {
            bVar = (b) this.b.get();
            bVar2 = e;
            if (bVar == bVar2) {
                return;
            }
        } while (!f24.a(this.b, bVar, bVar2));
        bVar.b();
    }
}
