package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import java.text.SimpleDateFormat;
import java.util.Date;
/* loaded from: classes.dex */
public class bTk {
    public static long EW(long j) {
        Date date;
        Date date2 = new Date();
        int minutes = date2.getMinutes();
        if (j >= 3600000) {
            date = new Date(date2.getYear(), date2.getMonth(), date2.getDate(), date2.getHours(), 0, 0);
        } else if (minutes <= 30) {
            date = new Date(date2.getYear(), date2.getMonth(), date2.getDate(), date2.getHours(), 0, 0);
        } else {
            date = new Date(date2.getYear(), date2.getMonth(), date2.getDate(), date2.getHours(), 30, 0);
        }
        return EW(date.getTime(), j);
    }

    public static String NP(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j));
    }

    private static long EW(long j, long j2) {
        Date date = new Date(j2 + j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        long time = date.getTime();
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalEffectiveTime", "Old Time" + j + "New Time =" + simpleDateFormat.format(date) + "millisecond =" + time);
        return time;
    }
}
