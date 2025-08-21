package com.bytedance.sdk.component.adexpress.Zd;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class oIF {
    public static boolean EW(String str) {
        if (!TextUtils.equals(str, "fullscreen_interstitial_ad") && !TextUtils.equals(str, "rewarded_video")) {
            return false;
        }
        return true;
    }

    public static boolean NP(String str) {
        if (com.bytedance.sdk.component.adexpress.Zd.NP() && EW(str)) {
            return true;
        }
        return false;
    }
}
