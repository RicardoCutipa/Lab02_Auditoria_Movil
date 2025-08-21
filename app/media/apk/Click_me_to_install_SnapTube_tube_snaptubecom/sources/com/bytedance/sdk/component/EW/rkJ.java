package com.bytedance.sdk.component.EW;

import android.text.TextUtils;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
class rkJ {
    private static boolean EW;

    public static String EW(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof UtC ? ((UtC) th).EW : 0);
        sb.append("}");
        return sb.toString();
    }

    public static String EW(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        if (EW) {
            str2 = str.substring(1, str.length() - 1);
        } else {
            str2 = "";
        }
        String concat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (!str2.isEmpty()) {
            return concat + RequestTimeModel.DELIMITER + str2 + "}";
        }
        return concat + "}";
    }

    public static String EW() {
        return "";
    }

    public static void EW(boolean z) {
        EW = z;
    }
}
