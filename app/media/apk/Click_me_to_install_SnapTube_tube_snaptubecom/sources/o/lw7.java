package o;

import android.content.SharedPreferences;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class lw7 {
    public static final lw7 a = new lw7();

    public final boolean a(qw7 qw7Var) {
        cr3.f(qw7Var, "tabFragmentDelegate");
        if (!f().getBoolean("key.enable_show_tab_badge", true)) {
            return false;
        }
        int i = d().getInt(c(qw7Var), 0);
        int e = e(qw7Var);
        if (i < e || e == -1) {
            return true;
        }
        return false;
    }

    public final int b(qw7 qw7Var) {
        if (cr3.a(c(qw7Var), "key.tab_badge_enable_show_num_Movie 🎬")) {
            return 3;
        }
        return 0;
    }

    public final String c(qw7 qw7Var) {
        String d = qw7Var.d();
        return StringsKt__StringsKt.a1("key.tab_badge_enable_show_num_" + d).toString();
    }

    public final SharedPreferences d() {
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences("sp_tab_page", 0);
        cr3.e(sharedPreferences, "getAppContext().getShare…GE, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public final int e(qw7 qw7Var) {
        return f().getInt(c(qw7Var), b(qw7Var));
    }

    public final SharedPreferences f() {
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences, "getAppContext().getShare…IG, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public final void g(qw7 qw7Var) {
        cr3.f(qw7Var, "tabFragmentDelegate");
        if (f().getBoolean("key.enable_show_tab_badge", true)) {
            d().edit().putInt(c(qw7Var), d().getInt(c(qw7Var), 0) + 1).apply();
        }
    }
}
