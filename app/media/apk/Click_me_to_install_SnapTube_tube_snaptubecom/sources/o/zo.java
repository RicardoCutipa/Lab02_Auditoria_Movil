package o;

import android.text.TextUtils;
/* loaded from: classes5.dex */
public class zo {
    public static final fp4 f = fp4.h("application/json; charset=utf-8");
    public static zo g;
    public gh3 c;
    public String a = "https://api.snapcleanerapp.com/em-rosario-ops/cleanRule/all";
    public String b = "https://api.snapcleanerapp.com/em-rosario-ops/cleanRule/all";
    public boolean d = true;
    public ee5 e = new ee5();

    public static zo a() {
        if (g == null) {
            g = new zo();
        }
        return g;
    }

    public void b(String str, String str2, ee5 ee5Var, Boolean bool) {
        if (!TextUtils.isEmpty(str)) {
            this.a = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            this.b = str2;
        }
        if (ee5Var != null) {
            this.e = ee5Var;
        }
        this.d = bool.booleanValue();
    }
}
