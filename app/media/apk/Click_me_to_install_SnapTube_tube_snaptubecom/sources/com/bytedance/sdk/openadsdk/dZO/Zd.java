package com.bytedance.sdk.openadsdk.dZO;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.DF;
import java.util.Map;
/* loaded from: classes.dex */
public final class Zd extends EW {
    public static lc EW;

    public static String EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, String str) {
        if (!DF.lc()) {
            return str;
        }
        lc EW2 = NP.EW("net");
        if (EW2 == null) {
            return str;
        }
        Map map = (Map) EW2.EW(1, str);
        if (map == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                lcVar.NP(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}
