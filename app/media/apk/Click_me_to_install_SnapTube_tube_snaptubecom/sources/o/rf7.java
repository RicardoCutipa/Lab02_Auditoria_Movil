package o;

import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes3.dex */
public class rf7 {
    public static boolean a() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.enable_play_preload", true);
    }
}
