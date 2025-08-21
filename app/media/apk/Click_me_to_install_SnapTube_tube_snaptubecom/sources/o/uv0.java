package o;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
/* loaded from: classes4.dex */
public final class uv0 extends gt8 {
    public static final a c = new a(null);
    public final hc7 a;
    public final LiveData b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final uv0 a(Fragment fragment) {
            cr3.f(fragment, "fragment");
            Fragment a = on8.a.a(fragment);
            cr3.c(a);
            return (uv0) new androidx.lifecycle.n(a).a(uv0.class);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public uv0() {
        hc7 hc7Var = new hc7();
        this.a = hc7Var;
        this.b = hc7Var;
    }

    public static final uv0 s(Fragment fragment) {
        return c.a(fragment);
    }

    public final LiveData t() {
        return this.b;
    }

    public final void y(tv0 tv0Var) {
        cr3.f(tv0Var, "commentEvent");
        this.a.p(tv0Var);
    }
}
