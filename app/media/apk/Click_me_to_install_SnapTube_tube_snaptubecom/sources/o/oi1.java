package o;

import java.util.Iterator;
import java.util.Set;
/* loaded from: classes2.dex */
public class oi1 implements qg8 {
    public final String a;
    public final jy2 b;

    public oi1(Set set, jy2 jy2Var) {
        this.a = d(set);
        this.b = jy2Var;
    }

    public static gy0 b() {
        return gy0.c(qg8.class).b(mk1.l(y14.class)).f(new sy0() { // from class: o.ni1
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                qg8 c;
                c = oi1.c(my0Var);
                return c;
            }
        }).d();
    }

    public static /* synthetic */ qg8 c(my0 my0Var) {
        return new oi1(my0Var.c(y14.class), jy2.a());
    }

    public static String d(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            y14 y14Var = (y14) it2.next();
            sb.append(y14Var.b());
            sb.append('/');
            sb.append(y14Var.c());
            if (it2.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // o.qg8
    public String getUserAgent() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + d(this.b.b());
    }
}
