package o;

import android.content.Context;
import com.snaptube.titan.TitanConsts;
/* loaded from: classes4.dex */
public class tj8 {
    public static String a(Context context) {
        int r;
        if (b(context)) {
            r = 5;
        } else {
            r = cj0.r(context);
        }
        if (r == 5) {
            return "valid";
        }
        if (r == 1) {
            return "vip apk not install";
        }
        if (r == 2) {
            return "vip apk signature error";
        }
        if (r == 3) {
            return "vip apk not from Google Play";
        }
        if (r == 4) {
            return "vip apk service check fail";
        }
        return "unknown";
    }

    public static boolean b(Context context) {
        return cj0.k(context).h(TitanConsts.Component.PAID_LICENSE);
    }
}
