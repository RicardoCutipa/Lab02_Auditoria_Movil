package o;
/* loaded from: classes5.dex */
public abstract class xv2 {

    /* loaded from: classes5.dex */
    public static class a implements su2 {
        public final /* synthetic */ qu2 a;

        public a(qu2 qu2Var) {
            this.a = qu2Var;
        }

        @Override // o.su2
        public Object call(Object... objArr) {
            if (objArr.length == 2) {
                return this.a.a(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Func2 expecting 2 arguments.");
        }
    }

    /* loaded from: classes5.dex */
    public static class b implements su2 {
        public final /* synthetic */ ru2 a;

        public b(ru2 ru2Var) {
            this.a = ru2Var;
        }

        @Override // o.su2
        public Object call(Object... objArr) {
            if (objArr.length == 3) {
                return this.a.a(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Func3 expecting 3 arguments.");
        }
    }

    public static su2 a(qu2 qu2Var) {
        return new a(qu2Var);
    }

    public static su2 b(ru2 ru2Var) {
        return new b(ru2Var);
    }
}
