package o;

import android.content.Context;
import android.content.SharedPreferences;
import com.snaptube.premium.configs.Config;
import o.ih3;
/* loaded from: classes4.dex */
public final class ea7 {
    public static final ea7 a = new ea7();

    public static final void a() {
        SharedPreferences.Editor edit = Config.c0().edit();
        edit.putBoolean("key.need_report_sign_up", false);
        edit.apply();
    }

    public static final void b(Context context, ih3 ih3Var) {
        String str;
        cr3.f(context, "context");
        cr3.f(ih3Var, "userManager");
        ih3.b c = ih3Var.c();
        String str2 = null;
        if (c != null) {
            str = c.getUserId();
        } else {
            str = null;
        }
        if (str == null || wq7.A(str) || !Config.c0().getBoolean("key.need_report_sign_up", true)) {
            return;
        }
        vy1 h = vy1.h();
        h.logout();
        ih3.b c2 = ih3Var.c();
        if (c2 != null) {
            str2 = c2.getUserId();
        }
        h.login(str2);
        h.flush();
        a();
    }
}
