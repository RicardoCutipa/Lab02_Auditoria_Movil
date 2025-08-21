package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
/* loaded from: classes2.dex */
public class DF {
    private static String EW;

    public static boolean EW() {
        return com.bytedance.sdk.component.utils.ypP.Zd() && com.bytedance.sdk.openadsdk.core.seu.NP().PS() && com.bytedance.sdk.openadsdk.core.seu.NP().UtC();
    }

    public static String NP() {
        if (TextUtils.isEmpty(EW)) {
            EW = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return EW;
    }

    public static boolean lc() {
        return false;
    }

    public static String EW(String str) {
        try {
            if (EW()) {
                String du = com.bytedance.sdk.openadsdk.core.seu.NP().du();
                if (TextUtils.isEmpty(du)) {
                    return str;
                }
                Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(du)));
                return Uri.parse(str).buildUpon().appendQueryParameter(NP(), du).appendQueryParameter("aid", "5001121").toString();
            }
            return str;
        } catch (Throwable unused) {
            return str;
        }
    }
}
