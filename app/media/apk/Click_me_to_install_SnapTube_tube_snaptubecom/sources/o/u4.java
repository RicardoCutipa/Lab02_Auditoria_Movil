package o;
/* loaded from: classes5.dex */
public abstract class u4 {
    public static final b a = new b();

    /* loaded from: classes5.dex */
    public static final class a implements w3 {
        public final v3 a;

        public a(v3 v3Var) {
            this.a = v3Var;
        }

        @Override // o.w3
        public void call(Object obj) {
            this.a.call();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements v3, w3, y3 {
        @Override // o.v3
        public void call() {
        }

        @Override // o.w3
        public void call(Object obj) {
        }

        @Override // o.y3
        public void a(Object obj, Object obj2) {
        }
    }

    public static b a() {
        return a;
    }

    public static w3 b(v3 v3Var) {
        return new a(v3Var);
    }
}
