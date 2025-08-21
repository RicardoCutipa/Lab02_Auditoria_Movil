package com.bytedance.sdk.component.bTk.NP.EW.NP;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.NP.EW.EW.oA;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
/* loaded from: classes.dex */
public class EW {
    public static long EW(int i, Context context) {
        long NP = NP(i, context);
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("ad limit by memory:".concat(String.valueOf(NP)));
        return NP;
    }

    private static long NP(int i, Context context) {
        if (context == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        long maxMemory = (runtime.maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) - (runtime.totalMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        if (maxMemory <= 0) {
            if (freeMemory <= 2) {
                return 1L;
            }
            if (freeMemory <= 10) {
                return Math.min(i, 10);
            }
            return Math.min((freeMemory / 2) * 10, i);
        }
        long j = ((freeMemory + maxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        if (j <= 10) {
            return Math.min(i, 10);
        }
        return Math.min(j * 10, i);
    }

    public static boolean Zd() {
        oA Zd = dZO.oIF().Zd();
        if (Zd != null && !TextUtils.isEmpty(Zd.oA())) {
            return true;
        }
        return false;
    }

    public static boolean bTk() {
        oA Zd = dZO.oIF().Zd();
        if (Zd != null && !TextUtils.isEmpty(Zd.bTk())) {
            return true;
        }
        return false;
    }

    public static boolean lc() {
        oA Zd = dZO.oIF().Zd();
        if (Zd != null && !TextUtils.isEmpty(Zd.Zd())) {
            return true;
        }
        return false;
    }

    public static boolean oA() {
        oA Zd = dZO.oIF().Zd();
        if (Zd != null && !TextUtils.isEmpty(Zd.lc())) {
            return true;
        }
        return false;
    }

    public static boolean EW() {
        oA Zd = dZO.oIF().Zd();
        return (Zd == null || TextUtils.isEmpty(Zd.EW())) ? false : true;
    }

    public static boolean NP() {
        oA Zd = dZO.oIF().Zd();
        return (Zd == null || TextUtils.isEmpty(Zd.NP())) ? false : true;
    }
}
