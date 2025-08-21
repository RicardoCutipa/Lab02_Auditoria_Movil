package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
/* loaded from: classes2.dex */
public class Zd {
    public static String EW(String str) {
        if (!com.bytedance.sdk.component.utils.ypP.Zd()) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.oIF oif = new com.bytedance.sdk.openadsdk.core.model.oIF(com.bytedance.sdk.openadsdk.core.seu.NP().dms());
        StringBuilder sb = new StringBuilder(str);
        for (String str2 : oif.NP()) {
            if (sb.toString().contains(str2)) {
                if (sb.toString().contains("?")) {
                    sb.append("&");
                    sb.append(oif.EW());
                } else {
                    sb.append("?");
                    sb.append(oif.EW());
                }
            }
        }
        return sb.toString();
    }
}
