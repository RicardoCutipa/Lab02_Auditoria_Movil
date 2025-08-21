package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
/* loaded from: classes.dex */
public class phC {
    private static volatile String EW;

    public static String EW() {
        if (!TextUtils.isEmpty(EW)) {
            return EW;
        }
        String str = Build.MODEL;
        EW = str;
        return str;
    }
}
