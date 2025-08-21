package o;

import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public class ah5 {
    public static long a() {
        return TimeUnit.MINUTES.toMillis(GlobalConfig.getPrefContent().getInt("key.plugin_pref_timeout_in_minutes", (int) TimeUnit.DAYS.toMinutes(1L)));
    }

    public static boolean b() {
        if (!hb9.p(GlobalConfig.getAppContext())) {
            return false;
        }
        if (nb6.a() >= GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.download_in_holder_percent", 100)) {
            return false;
        }
        return true;
    }
}
