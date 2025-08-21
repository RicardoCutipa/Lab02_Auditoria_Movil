package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlinx.serialization.json.internal.WriteMode;
import o.cr7;
import o.o37;
/* loaded from: classes5.dex */
public abstract class g69 {
    public static final j37 a(j37 j37Var, e47 e47Var) {
        j37 a;
        cr3.f(j37Var, "<this>");
        cr3.f(e47Var, "module");
        if (cr3.a(j37Var.d(), o37.a.a)) {
            j37 b = v41.b(e47Var, j37Var);
            if (b != null && (a = a(b, e47Var)) != null) {
                return a;
            }
            return j37Var;
        } else if (j37Var.isInline()) {
            return a(j37Var.h(0), e47Var);
        } else {
            return j37Var;
        }
    }

    public static final WriteMode b(nu3 nu3Var, j37 j37Var) {
        cr3.f(nu3Var, "<this>");
        cr3.f(j37Var, CampaignEx.JSON_KEY_DESC);
        o37 d = j37Var.d();
        if (d instanceof xz5) {
            return WriteMode.POLY_OBJ;
        }
        if (cr3.a(d, cr7.b.a)) {
            return WriteMode.LIST;
        }
        if (cr3.a(d, cr7.c.a)) {
            j37 a = a(j37Var.h(0), nu3Var.a());
            o37 d2 = a.d();
            if (!(d2 instanceof r36) && !cr3.a(d2, o37.b.a)) {
                if (nu3Var.e().b()) {
                    return WriteMode.LIST;
                }
                throw fv3.d(a);
            }
            return WriteMode.MAP;
        }
        return WriteMode.OBJ;
    }
}
