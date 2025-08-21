package o;

import android.content.SharedPreferences;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public final class b07 {
    public static final b07 a = new b07();

    public final boolean a() {
        return c().getBoolean("key.enable_movie_tab", cr3.a(vv7.w(GlobalConfig.getAppContext()), "IN"));
    }

    public final int b() {
        if (a()) {
            return c().getInt("key.index_movie_tab", 1);
        }
        return -1;
    }

    public final SharedPreferences c() {
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences, "getAppContext().getShare…IG, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public final boolean d() {
        return c().getBoolean("key.use_youtube_style_tab", false);
    }
}
