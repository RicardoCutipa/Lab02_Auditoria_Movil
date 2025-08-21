package com.bytedance.sdk.openadsdk.mediation.YB;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
/* loaded from: classes.dex */
public class PVN {
    private static String EW;

    public static boolean EW() {
        return com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP() && com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().AJB() && com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().YB();
    }

    public static String NP() {
        if (TextUtils.isEmpty(EW)) {
            EW = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return EW;
    }

    public static String EW(String str) {
        try {
            if (EW()) {
                String seu = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().seu();
                if (TextUtils.isEmpty(seu)) {
                    return str;
                }
                Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(seu)));
                return Uri.parse(str).buildUpon().appendQueryParameter(NP(), seu).appendQueryParameter("aid", "5001121").toString();
            }
            return str;
        } catch (Throwable unused) {
            return str;
        }
    }
}
