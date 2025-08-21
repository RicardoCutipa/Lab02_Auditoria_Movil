package com.bytedance.sdk.component.bTk.NP.EW.EW.EW;

import android.text.TextUtils;
import android.util.Base64;
/* loaded from: classes.dex */
public class bTk {
    public static String EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return Base64.encodeToString(str.getBytes(), 10);
    }
}
