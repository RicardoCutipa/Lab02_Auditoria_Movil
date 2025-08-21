package o;

import android.content.SharedPreferences;
import android.view.View;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public abstract class ee1 {
    public static final int a = jk1.b(GlobalConfig.getAppContext(), 30);
    public static final SharedPreferences b = GlobalConfig.getAppContext().getSharedPreferences("com.snaptube.premium", 0);
    public static boolean c = false;

    public static boolean a() {
        return b.getBoolean("switch_content_test", false);
    }

    public static boolean b() {
        return b.getBoolean("switch_local_play_guide", false);
    }

    public static boolean c() {
        if (c && b.getBoolean("switch_search_google_tab", true)) {
            return true;
        }
        return false;
    }

    public static void d(boolean z) {
        b.edit().putBoolean("switch_local_play_guide", z).apply();
    }

    public static void e(boolean z) {
        b.edit().putBoolean("switch_search_google_tab", z).apply();
    }

    public static void f(View view, int i) {
    }
}
