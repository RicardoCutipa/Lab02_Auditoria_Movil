package o;
/* loaded from: classes5.dex */
public abstract class pr7 {

    /* loaded from: classes5.dex */
    public static class a extends nr7 {
        public final /* synthetic */ qd5 a;

        public a(qd5 qd5Var) {
            this.a = qd5Var;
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
            this.a.onNext(obj);
        }
    }

    /* loaded from: classes5.dex */
    public static class b extends nr7 {
        public final /* synthetic */ nr7 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(nr7 nr7Var, nr7 nr7Var2) {
            super(nr7Var);
            this.a = nr7Var2;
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
            this.a.onNext(obj);
        }
    }

    public static nr7 a() {
        return b(vd5.a());
    }

    public static nr7 b(qd5 qd5Var) {
        return new a(qd5Var);
    }

    public static nr7 c(nr7 nr7Var) {
        return new b(nr7Var, nr7Var);
    }
}
