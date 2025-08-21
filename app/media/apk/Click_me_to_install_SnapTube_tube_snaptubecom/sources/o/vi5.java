package o;

import java.util.NoSuchElementException;
import rx.c;
import rx.internal.producers.SingleProducer;
/* loaded from: classes5.dex */
public final class vi5 implements c.b {
    public final boolean a;
    public final Object b;

    /* loaded from: classes5.dex */
    public static final class a {
        public static final vi5 a = new vi5();
    }

    /* loaded from: classes5.dex */
    public static final class b extends nr7 {
        public final nr7 a;
        public final boolean b;
        public final Object c;
        public Object d;
        public boolean e;
        public boolean f;

        public b(nr7 nr7Var, boolean z, Object obj) {
            this.a = nr7Var;
            this.b = z;
            this.c = obj;
            request(2L);
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.f) {
                if (this.e) {
                    this.a.setProducer(new SingleProducer(this.a, this.d));
                } else if (this.b) {
                    this.a.setProducer(new SingleProducer(this.a, this.c));
                } else {
                    this.a.onError(new NoSuchElementException("Sequence contains no elements"));
                }
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.f) {
                xm6.j(th);
            } else {
                this.a.onError(th);
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!this.f) {
                if (this.e) {
                    this.f = true;
                    this.a.onError(new IllegalArgumentException("Sequence contains too many elements"));
                    unsubscribe();
                    return;
                }
                this.d = obj;
                this.e = true;
            }
        }
    }

    public vi5() {
        this(false, null);
    }

    public static vi5 b() {
        return a.a;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        b bVar = new b(nr7Var, this.a, this.b);
        nr7Var.add(bVar);
        return bVar;
    }

    public vi5(boolean z, Object obj) {
        this.a = z;
        this.b = obj;
    }
}
