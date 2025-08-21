package o;

import java.util.concurrent.TimeUnit;
import o.ee5;
/* loaded from: classes3.dex */
public final class pa {
    public static final pa a = new pa();
    public static oa b;
    public static ee5 c;

    public final ee5 a() {
        oa oaVar = b;
        if (oaVar == null) {
            oaVar = new af1();
        }
        ee5.a aVar = new ee5.a();
        long c2 = oaVar.c();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ee5.a m0 = aVar.e(c2, timeUnit).S(oaVar.e(), timeUnit).m0(oaVar.d(), timeUnit);
        qo1 f = oaVar.f();
        if (f != null) {
            m0.h(f);
        }
        oaVar.b(m0);
        return m0.c();
    }

    public final ee5 b() {
        ee5 ee5Var = c;
        if (ee5Var == null) {
            synchronized (this) {
                ee5Var = c;
                if (ee5Var == null) {
                    ee5Var = a.a();
                    c = ee5Var;
                }
            }
        }
        return ee5Var;
    }

    public final void c(oa oaVar) {
        cr3.f(oaVar, "config");
        b = oaVar;
        c = null;
    }

    public final boolean d() {
        oa oaVar = b;
        if (oaVar != null) {
            return oaVar.a();
        }
        return true;
    }
}
