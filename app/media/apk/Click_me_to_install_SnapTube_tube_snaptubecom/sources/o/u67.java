package o;

import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes3.dex */
public final class u67 {
    public static final u67 a = new u67();

    public final boolean a() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.use_share_with_apk", false);
    }
}
