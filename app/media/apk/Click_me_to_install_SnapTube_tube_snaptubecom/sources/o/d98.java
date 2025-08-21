package o;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
/* loaded from: classes2.dex */
public class d98 implements u88 {
    public static volatile e98 e;
    public final xt0 a;
    public final xt0 b;
    public final gu6 c;
    public final ze8 d;

    public d98(xt0 xt0Var, xt0 xt0Var2, gu6 gu6Var, ze8 ze8Var, y49 y49Var) {
        this.a = xt0Var;
        this.b = xt0Var2;
        this.c = gu6Var;
        this.d = ze8Var;
        y49Var.c();
    }

    public static d98 c() {
        e98 e98Var = e;
        if (e98Var != null) {
            return e98Var.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static Set d(zk1 zk1Var) {
        if (zk1Var instanceof d32) {
            return Collections.unmodifiableSet(((d32) zk1Var).a());
        }
        return Collections.singleton(k32.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (d98.class) {
                try {
                    if (e == null) {
                        e = gb1.c().a(context).build();
                    }
                } finally {
                }
            }
        }
    }

    @Override // o.u88
    public void a(q27 q27Var, g98 g98Var) {
        this.c.a(q27Var.f().f(q27Var.c().c()), b(q27Var), g98Var);
    }

    public final x42 b(q27 q27Var) {
        return x42.a().i(this.a.a()).k(this.b.a()).j(q27Var.g()).h(new e32(q27Var.b(), q27Var.d())).g(q27Var.c().a()).d();
    }

    public ze8 e() {
        return this.d;
    }

    public q88 g(zk1 zk1Var) {
        return new r88(d(zk1Var), p88.a().b(zk1Var.getName()).c(zk1Var.getExtras()).a(), this);
    }
}
