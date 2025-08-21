package o;

import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes3.dex */
public final class dd7 {
    public static final dd7 a = new dd7();
    public static final v[] b = {new p99(), new xc2(), new un3(), new fa8(), new p28(), new v06(), new i69(), new m69(), new yq5(), new wj()};

    public static final boolean a(String str) {
        v[] vVarArr;
        if (!PhoenixApplication.N().e(str)) {
            return false;
        }
        for (v vVar : b) {
            if (vVar.c(str)) {
                return vVar.a(str);
            }
            continue;
        }
        return true;
    }

    public static final boolean b(String str) {
        v[] vVarArr;
        for (v vVar : b) {
            if (vVar.c(str)) {
                return vVar.b(str);
            }
            continue;
        }
        return false;
    }
}
