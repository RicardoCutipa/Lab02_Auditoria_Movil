package com.bytedance.sdk.component.adexpress.Zd;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class oA {
    public static boolean EW(String str) {
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            if (TextUtils.equals(str, "embeded_ad") || TextUtils.equals(str, "banner_ad")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
