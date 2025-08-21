package o;

import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public abstract class k11 {
    public static long a() {
        return GlobalConfig.getGenericSharedPrefs().getLong("plugin_pref_last_update_time_in_millis", 0L);
    }

    public static void b() {
        GlobalConfig.getGenericSharedPrefs().edit().putLong("plugin_pref_last_update_time_in_millis", System.currentTimeMillis()).apply();
    }
}
