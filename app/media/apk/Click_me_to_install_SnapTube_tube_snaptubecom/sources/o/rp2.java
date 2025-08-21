package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public class rp2 {
    public static int a() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.video_buffer_for_playback_offset", 500);
    }

    public static int b() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.prebuffer_size", 128) * 1024;
    }

    public static int c(String str) {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt(str, 0) * 1024;
    }

    public static int d(Format format, long j, long j2) {
        long size = format.getSize();
        if (e() && size > 0 && j > 0) {
            return (int) Math.ceil((((float) size) / ((float) j)) * (((float) j2) / 1000.0f));
        }
        String alias = format.getAlias();
        if (TextUtils.isEmpty(alias)) {
            return b();
        }
        int c = c("key.prebuffer_size_" + alias.toLowerCase());
        if (c <= 0) {
            return b();
        }
        return c;
    }

    public static boolean e() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.compute_buffer_size_dynamically_enabled", true);
    }
}
