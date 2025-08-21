package o;

import android.content.res.Resources;
/* loaded from: classes4.dex */
public class e78 {
    public static String a() {
        if (Resources.getSystem().getConfiguration().orientation == 2) {
            return "horizontal";
        }
        return "vertical";
    }
}
