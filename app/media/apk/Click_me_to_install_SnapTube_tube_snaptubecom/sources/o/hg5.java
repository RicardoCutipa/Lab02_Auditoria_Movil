package o;

import rx.c;
/* loaded from: classes5.dex */
public final class hg5 implements c.a {
    public final rx.c a;

    /* loaded from: classes5.dex */
    public static final class a extends si1 {
        public static final Object d = new Object();

        public a(nr7 nr7Var) {
            super(nr7Var);
            this.b = d;
        }

        @Override // o.qd5
        public void onCompleted() {
            Object obj = this.b;
            if (obj == d) {
                c();
            } else {
                d(obj);
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.b = obj;
        }
    }

    public hg5(rx.c cVar) {
        this.a = cVar;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        new a(nr7Var).g(this.a);
    }
}
