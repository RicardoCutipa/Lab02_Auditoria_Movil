package com.bytedance.sdk.openadsdk.mediation.lc;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import io.reactivex.annotations.SchedulerSupport;
/* loaded from: classes.dex */
public final class EW {
    public static int EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.startsWith("admob")) {
            return 2;
        }
        if (str.equalsIgnoreCase("pangle")) {
            return 1;
        }
        return str.equalsIgnoreCase("unity") ? 5 : -1;
    }

    public static String EW(int i) {
        if (i == 2) {
            return "admob";
        }
        if (i == 1) {
            return "pangle";
        }
        if (i == 5) {
            return "unity";
        }
        if (i == -1) {
            return SchedulerSupport.CUSTOM;
        }
        return "";
    }

    public static String EW(int i, int i2) {
        switch (i) {
            case 1:
                return "Banner";
            case 2:
                return "Interstitial";
            case 3:
            case 4:
                return "Splash";
            case 5:
                return "Native";
            case 6:
            default:
                return null;
            case 7:
                return "RewardVideo";
            case 8:
                return "FullVideo";
            case 9:
                return "Draw";
            case 10:
                if (i2 == 1) {
                    return "Interstitial";
                }
                if (i2 == 2) {
                    return "FullVideo";
                }
                return null;
        }
    }

    public static String EW(int i, int i2, Jjt jjt, int i3) {
        switch (i) {
            case 1:
                return "Banner";
            case 2:
                return "Interstitial";
            case 3:
            case 4:
                return "Splash";
            case 5:
                if (jjt != null) {
                    int seu = jjt.seu();
                    if (seu == 1) {
                        return "native-template rendering";
                    }
                    if (seu == 2) {
                        return "native-self-rendering";
                    }
                }
                return i3 == 1 ? "native-template rendering" : "native-self-rendering";
            case 6:
            default:
                return null;
            case 7:
                return "RewardVideo";
            case 8:
                return "FullVideo";
            case 9:
                return "NativeDraw";
            case 10:
                if (i2 == 1) {
                    return "intersertialfull -interstital";
                }
                if (i2 == 2) {
                    return "Internal Full — Full Video";
                }
                return null;
        }
    }
}
