package o;

import java.util.concurrent.atomic.AtomicLong;
import rx.c;
/* loaded from: classes5.dex */
public class si5 implements c.b {
    public final w3 a;

    /* loaded from: classes5.dex */
    public class a implements x46 {
        public final /* synthetic */ AtomicLong a;

        public a(AtomicLong atomicLong) {
            this.a = atomicLong;
        }

        @Override // o.x46
        public void request(long j) {
            zz.b(this.a, j);
        }
    }

    /* loaded from: classes5.dex */
    public class b extends nr7 {
        public boolean a;
        public final /* synthetic */ nr7 b;
        public final /* synthetic */ AtomicLong c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(nr7 nr7Var, nr7 nr7Var2, AtomicLong atomicLong) {
            super(nr7Var);
            this.b = nr7Var2;
            this.c = atomicLong;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.a) {
                this.a = true;
                this.b.onCompleted();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!this.a) {
                this.a = true;
                this.b.onError(th);
                return;
            }
            xm6.j(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (this.a) {
                return;
            }
            if (this.c.get() > 0) {
                this.b.onNext(obj);
                this.c.decrementAndGet();
                return;
            }
            w3 w3Var = si5.this.a;
            if (w3Var != null) {
                try {
                    w3Var.call(obj);
                } catch (Throwable th) {
                    b62.g(th, this, obj);
                }
            }
        }

        @Override // o.nr7
        public void onStart() {
            request(Long.MAX_VALUE);
        }
    }

    /* loaded from: classes5.dex */
    public static final class c {
        public static final si5 a = new si5();
    }

    public si5() {
        this(null);
    }

    public static si5 b() {
        return c.a;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        AtomicLong atomicLong = new AtomicLong();
        nr7Var.setProducer(new a(atomicLong));
        return new b(nr7Var, nr7Var, atomicLong);
    }

    public si5(w3 w3Var) {
        this.a = w3Var;
    }
}
