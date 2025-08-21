package o;

import o.cv4;
import o.ee5;
import o.ig0;
/* loaded from: classes.dex */
public class ne5 implements cv4 {
    public final ig0.a a;

    /* loaded from: classes.dex */
    public static class a implements dv4 {
        public static volatile ig0.a b;
        public ig0.a a;

        public a() {
            this(b());
        }

        public static ig0.a b() {
            if (b == null) {
                synchronized (a.class) {
                    try {
                        if (b == null) {
                            ee5.a aVar = new ee5.a();
                            dj8.a(aVar);
                            b = aVar.c();
                        }
                    } finally {
                    }
                }
            }
            return b;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new ne5(this.a);
        }

        public a(ig0.a aVar) {
            this.a = aVar;
        }

        @Override // o.dv4
        public void a() {
        }
    }

    public ne5(ig0.a aVar) {
        this.a = aVar;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(ey2 ey2Var, int i, int i2, pj5 pj5Var) {
        return new cv4.a(ey2Var, new me5(this.a, ey2Var));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(ey2 ey2Var) {
        return true;
    }
}
