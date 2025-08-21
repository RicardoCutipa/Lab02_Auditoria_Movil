package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.plugin.HostConfigType;
/* loaded from: classes4.dex */
public class zy6 {
    public static boolean a(Context context) {
        if (context == null) {
            return true;
        }
        return context.getSharedPreferences("pref.switches", 0).getBoolean("key.enable_search_limited_in_forbidden_country", true);
    }

    public static boolean b(Context context) {
        if (context == null) {
            return true;
        }
        return context.getSharedPreferences("pref.switches", 0).getBoolean("key.enable_use_server_search_engine", true);
    }

    public static boolean c(Context context) {
        if (context == null) {
            return true;
        }
        return context.getSharedPreferences("pref.switches", 0).getBoolean("key.enable_youtube_web_remix_engine", true);
    }

    public static boolean d(Context context) {
        if (context != null) {
            return TextUtils.equals(context.getSharedPreferences("pref.switches", 0).getString("key.default_search_solution", HostConfigType.CLIENT), HostConfigType.CLIENT);
        }
        return true;
    }

    public static boolean e(Context context) {
        if (context == null) {
            return false;
        }
        return context.getSharedPreferences("pref.switches", 0).getBoolean("key.youtube_api_enable", true);
    }

    public static boolean f(Context context) {
        if (context == null) {
            return true;
        }
        return context.getSharedPreferences("pref.switches", 0).getBoolean("key.enable_youtube_web_api_engine", true);
    }
}
