package o;

import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner;
import com.tencent.matrix.lifecycle.owners.TimerChecker;
import o.ag3;
/* loaded from: classes4.dex */
public final class g46 extends com.tencent.matrix.lifecycle.a implements z83 {
    public static long d;
    public static int e;
    public static final b f;
    public static final g46 g;

    /* loaded from: classes4.dex */
    public static final class a implements ag3 {
        @Override // o.ag3
        public boolean c() {
            return ag3.a.a(this);
        }

        @Override // o.ng3
        public void d() {
            g46 g46Var = g46.g;
            g46.r(g46Var).n();
            g46Var.n();
        }

        @Override // o.ng3
        public void e() {
            g46.r(g46.g).m();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends TimerChecker {
        public b(String str, long j, int i) {
            super(str, j, i);
        }

        @Override // com.tencent.matrix.lifecycle.owners.TimerChecker
        public boolean h() {
            if (ProcessExplicitBackgroundOwner.f.f()) {
                boolean n = ProcessUILifecycleOwner.n();
                hj4.c("Matrix.background.Staged", "hasRunningAppTask? " + n, new Object[0]);
                if (n || h46.b.f()) {
                    hj4.c("Matrix.background.Staged", "turn ON", new Object[0]);
                    g46.g.o();
                    return true;
                }
            }
            hj4.c("Matrix.background.Staged", "turn off", new Object[0]);
            g46.g.n();
            return false;
        }
    }

    static {
        long j;
        g46 g46Var = new g46();
        g = g46Var;
        j = c46.a;
        d = j;
        e = 20;
        f = new b("Matrix.background.Staged", j, 20);
        ProcessExplicitBackgroundOwner.f.a(new a());
    }

    public g46() {
        super(false, 1, null);
    }

    public static final /* synthetic */ b r(g46 g46Var) {
        return f;
    }

    @Override // com.tencent.matrix.lifecycle.a, o.og3
    public boolean f() {
        if (!ProcessExplicitBackgroundOwner.f.f()) {
            n();
            return false;
        }
        f.i();
        return super.f();
    }
}
