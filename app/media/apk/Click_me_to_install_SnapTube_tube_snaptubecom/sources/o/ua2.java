package o;

import android.content.Context;
/* loaded from: classes3.dex */
public class ua2 {
    public static void a(Context context) {
        if (context != null) {
            context.getSharedPreferences("plugin_extract_store", 0).edit().putBoolean("key.enable_batch_download_error_tips", false).apply();
        }
    }

    public static String b(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("plugin_extract_store", 0).getString("key.download_video_retry_url", null);
    }

    public static boolean c(Context context) {
        if (context == null) {
            return false;
        }
        return context.getSharedPreferences("plugin_extract_store", 0).getBoolean("key.enable_batch_download_error_tips", false);
    }

    public static void d(Context context) {
        if (context != null) {
            context.getSharedPreferences("plugin_extract_store", 0).edit().putString("key.download_video_retry_url", null).apply();
        }
    }

    public static boolean e(Context context) {
        if (context == null) {
            return false;
        }
        return context.getSharedPreferences("plugin_extract_store", 0).contains("key.enable_batch_download_error_tips");
    }
}
