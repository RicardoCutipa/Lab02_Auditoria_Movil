package com.bytedance.sdk.component.bTk.EW.EW.EW;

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

    public static String NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return new String(Base64.decode(str, 10));
    }
}
