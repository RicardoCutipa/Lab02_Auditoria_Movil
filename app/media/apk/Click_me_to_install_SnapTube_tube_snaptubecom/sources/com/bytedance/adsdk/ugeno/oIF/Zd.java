package com.bytedance.adsdk.ugeno.oIF;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
/* loaded from: classes.dex */
public final class Zd {
    private static String EW;
    private static Resources NP;
    @SuppressLint({"StaticFieldLeak"})
    private static Context lc;

    public static void EW(String str) {
        EW = str;
    }

    private static String EW(Context context) {
        if (EW == null) {
            EW = context.getPackageName();
        }
        return EW;
    }

    private static int EW(Context context, String str, String str2) {
        if (NP == null) {
            NP = context.getResources();
        }
        return NP.getIdentifier(str, str2, EW(context));
    }

    public static int EW(Context context, String str) {
        return EW(context, str, "drawable");
    }
}
