package com.bytedance.sdk.openadsdk.mediation.NP;

import android.content.Context;
import android.util.DisplayMetrics;
/* loaded from: classes.dex */
public class oIF {
    private static int EW = -1;
    private static int NP = -1;
    private static int lc = -1;

    static {
        EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
    }

    public static void EW(Context context) {
        Context EW2 = context == null ? com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW() : context;
        if (EW2 == null) {
            return;
        }
        DisplayMetrics displayMetrics = EW2.getResources().getDisplayMetrics();
        EW = displayMetrics.densityDpi;
        NP = displayMetrics.widthPixels;
        lc = displayMetrics.heightPixels;
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = NP;
            int i2 = lc;
            if (i > i2) {
                NP = i2;
                lc = i;
                return;
            }
            return;
        }
        int i3 = NP;
        int i4 = lc;
        if (i3 < i4) {
            NP = i4;
            lc = i3;
        }
    }

    public static int NP(Context context) {
        EW(context);
        return NP;
    }

    public static int Zd(Context context) {
        EW(context);
        return EW;
    }

    public static int lc(Context context) {
        EW(context);
        return lc;
    }

    public static float oA(Context context) {
        float f = context.getResources().getDisplayMetrics().density;
        float f2 = context.getResources().getDisplayMetrics().widthPixels;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        return (f2 / f) + 0.5f;
    }

    public static int EW(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
