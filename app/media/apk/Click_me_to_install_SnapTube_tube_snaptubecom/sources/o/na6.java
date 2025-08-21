package o;

import com.snaptube.premium.configs.Config;
/* loaded from: classes4.dex */
public final class na6 {
    public static final na6 a = new na6();

    public static final boolean a() {
        return Config.m1().getBoolean("key.enable_fetch_recommend_details", false);
    }

    public static final boolean b() {
        return Config.m1().getBoolean("key.enable_fetch_recommend_details_on_download", false);
    }

    public static final int c() {
        return Config.i1().getInt("key.batch_fetch_recommend_details_count", 1);
    }
}
