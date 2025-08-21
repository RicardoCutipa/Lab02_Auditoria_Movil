package o;

import android.content.SharedPreferences;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public abstract class zg5 {
    public static SharedPreferences a(String str) {
        return GlobalConfig.getAppContext().getSharedPreferences(str, 0);
    }

    public static SharedPreferences b() {
        return a(GlobalConfig.PREF_CONTENT_CONFIG);
    }

    public static SharedPreferences c() {
        return a("pref.switches");
    }
}
