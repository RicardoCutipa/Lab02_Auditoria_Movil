package o;

import android.content.Context;
/* loaded from: classes2.dex */
public abstract class a24 {

    /* loaded from: classes2.dex */
    public interface a {
        String a(Object obj);
    }

    public static gy0 b(String str, String str2) {
        return gy0.j(y14.a(str, str2), y14.class);
    }

    public static gy0 c(final String str, final a aVar) {
        return gy0.k(y14.class).b(mk1.j(Context.class)).f(new sy0() { // from class: o.z14
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                y14 d;
                d = a24.d(str, aVar, my0Var);
                return d;
            }
        }).d();
    }

    public static /* synthetic */ y14 d(String str, a aVar, my0 my0Var) {
        return y14.a(str, aVar.a((Context) my0Var.a(Context.class)));
    }
}
