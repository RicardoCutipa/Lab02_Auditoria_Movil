package o;

import android.content.SharedPreferences;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes2.dex */
public abstract class kq6 {
    public static final SharedPreferences a() {
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences("safe_box_content_sp", 0);
        cr3.e(sharedPreferences, "getAppContext().getShare…ME, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public static final void b() {
        a().edit().putBoolean("key_need_red_dot_safebox", false).apply();
    }
}
