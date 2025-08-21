package o;

import java.util.Arrays;
import rx.c;
import rx.exceptions.CompositeException;
/* loaded from: classes5.dex */
public class yf5 implements c.a {
    public final qd5 a;
    public final rx.c b;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 {
        public final nr7 a;
        public final qd5 b;
        public boolean c;

        public a(nr7 nr7Var, qd5 qd5Var) {
            super(nr7Var);
            this.a = nr7Var;
            this.b = qd5Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (this.c) {
                return;
            }
            try {
                this.b.onCompleted();
                this.c = true;
                this.a.onCompleted();
            } catch (Throwable th) {
                b62.f(th, this);
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.c) {
                xm6.j(th);
                return;
            }
            this.c = true;
            try {
                this.b.onError(th);
                this.a.onError(th);
            } catch (Throwable th2) {
                b62.e(th2);
                this.a.onError(new CompositeException(Arrays.asList(th, th2)));
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (this.c) {
                return;
            }
            try {
                this.b.onNext(obj);
                this.a.onNext(obj);
            } catch (Throwable th) {
                b62.g(th, this, obj);
            }
        }
    }

    public yf5(rx.c cVar, qd5 qd5Var) {
        this.b = cVar;
        this.a = qd5Var;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        this.b.R0(new a(nr7Var, this.a));
    }
}
