package o;

import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.activity.YoutubeVideoWebViewActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public final class zc0 {
    public static final zc0 a = new zc0();

    public final Class a() {
        if (b()) {
            return YoutubeVideoWebViewActivity.class;
        }
        return VideoWebViewActivity.class;
    }

    public final boolean b() {
        return !cr3.a(PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.browser_type", null), "browser_common");
    }
}
