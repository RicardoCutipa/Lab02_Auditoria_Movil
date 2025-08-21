package o;

import rx.c;
/* loaded from: classes5.dex */
public class pi5 implements c.b {

    /* loaded from: classes5.dex */
    public static final class b {
        public static final pi5 a = new pi5();
    }

    public static pi5 b() {
        return b.a;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        a aVar = new a(nr7Var);
        nr7Var.add(aVar);
        return aVar;
    }

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public final /* synthetic */ nr7 a;

        public a(nr7 nr7Var) {
            this.a = nr7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
        }
    }
}
