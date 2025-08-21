package o;

import com.snaptube.premium.activity.BaseDragonActivity;
/* loaded from: classes4.dex */
public final class bk {
    public static final String a = a() + "/v1/video/details/rules";

    public static String a() {
        if (BaseDragonActivity.F1()) {
            return "https://api.thejeu.com";
        }
        return "http://staging.api.thejeu.com";
    }

    public static String b() {
        if (BaseDragonActivity.F1()) {
            return "https://push.thejeu.com";
        }
        return "http://staging.push.snaptube.app";
    }

    public static String c() {
        if (BaseDragonActivity.F1()) {
            return "https://upgrade.thejeu.com";
        }
        return "http://staging.api.thejeu.com";
    }

    public static String d() {
        return "http://clients1.google.com/complete/search?nolabels=t&client=youtube&ds=yt";
    }

    public static String e() {
        return b() + "/push/token/v1/upsert";
    }

    public static String f() {
        return "https://api.thejeu.com/v2/video/bookmark/detail";
    }
}
