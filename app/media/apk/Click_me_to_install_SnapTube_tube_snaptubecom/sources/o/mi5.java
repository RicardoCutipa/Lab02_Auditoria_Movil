package o;

import rx.c;
/* loaded from: classes5.dex */
public final class mi5 implements c.b {
    public final v3 a;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public final /* synthetic */ nr7 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nr7 nr7Var, nr7 nr7Var2) {
            super(nr7Var);
            this.a = nr7Var2;
        }

        public void c() {
            try {
                mi5.this.a.call();
            } catch (Throwable th) {
                b62.e(th);
                xm6.j(th);
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            try {
                this.a.onCompleted();
            } finally {
                c();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            try {
                this.a.onError(th);
            } finally {
                c();
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.onNext(obj);
        }
    }

    public mi5(v3 v3Var) {
        if (v3Var != null) {
            this.a = v3Var;
            return;
        }
        throw new NullPointerException("Action can not be null");
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        return new a(nr7Var, nr7Var);
    }
}
