package o;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import o.iq3;
/* loaded from: classes3.dex */
public class hy implements iq3 {
    public final a a;

    /* loaded from: classes3.dex */
    public interface a {
        void a(di6 di6Var);
    }

    public hy(a aVar) {
        this.a = aVar;
    }

    public final void a(di6 di6Var) {
        if (!TextUtils.isEmpty(di6Var.d("X_update_cache"))) {
            return;
        }
        this.a.a(di6Var.i().c(gf0.f565o).h("X_update_cache", "1").b());
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        di6 request = aVar.request();
        gk6 a2 = aVar.a(request);
        if (a2 != null && a2.w() == null && a2.c() != null) {
            List r = a2.c().r("Warning");
            if (r == null) {
                return a2;
            }
            Iterator it2 = r.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str = (String) it2.next();
                if (str != null && str.startsWith("110 ")) {
                    a(request);
                    break;
                }
            }
        }
        return a2;
    }
}
