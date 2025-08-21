package o;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class vy0 implements xy0 {
    public static /* synthetic */ Object c(String str, gy0 gy0Var, my0 my0Var) {
        try {
            em2.b(str);
            return gy0Var.f().a(my0Var);
        } finally {
            em2.a();
        }
    }

    @Override // o.xy0
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final gy0 gy0Var : componentRegistrar.getComponents()) {
            final String g = gy0Var.g();
            if (g != null) {
                gy0Var = gy0Var.r(new sy0() { // from class: o.uy0
                    @Override // o.sy0
                    public final Object a(my0 my0Var) {
                        Object c;
                        c = vy0.c(g, gy0Var, my0Var);
                        return c;
                    }
                });
            }
            arrayList.add(gy0Var);
        }
        return arrayList;
    }
}
