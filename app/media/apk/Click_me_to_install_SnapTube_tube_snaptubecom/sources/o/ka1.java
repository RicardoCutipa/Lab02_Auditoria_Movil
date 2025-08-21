package o;

import android.content.Context;
import android.content.SharedPreferences;
/* loaded from: classes3.dex */
public final class ka1 {
    public static final ka1 a = new ka1();

    public final void a(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "prefix");
        String str2 = str + "_window_show_count";
        SharedPreferences sharedPreferences = context.getSharedPreferences("downloader_guide_pref", 0);
        s77.a(sharedPreferences.edit().putInt(str2, sharedPreferences.getInt(str2, 0) + 1));
    }

    public final long b(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "prefix");
        return context.getSharedPreferences("downloader_guide_pref", 0).getLong(str + "_last_show_time", 0L);
    }

    public final int c(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "prefix");
        return context.getSharedPreferences("downloader_guide_pref", 0).getInt(str + "_window_show_count", 0);
    }

    public final boolean d(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "packageName");
        SharedPreferences sharedPreferences = context.getSharedPreferences("downloader_guide_pref", 0);
        long j = sharedPreferences.getLong(str, 0L);
        boolean k = ho3.k(context, str);
        if (j > 0) {
            return !k;
        }
        if (k) {
            s77.a(sharedPreferences.edit().putLong(str, System.currentTimeMillis()));
        }
        return false;
    }

    public final void e(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "prefix");
        s77.a(context.getSharedPreferences("downloader_guide_pref", 0).edit().putLong(str + "_last_show_time", System.currentTimeMillis()));
    }
}
