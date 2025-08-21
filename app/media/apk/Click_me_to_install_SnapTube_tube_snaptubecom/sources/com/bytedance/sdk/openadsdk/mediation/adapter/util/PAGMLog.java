package com.bytedance.sdk.openadsdk.mediation.adapter.util;

import com.bytedance.sdk.openadsdk.mediation.EW.lc.EW;
/* loaded from: classes.dex */
public class PAGMLog {
    public static void d(String str, String str2, Throwable th) {
        EW.NP(str, str2, th);
    }

    public static void e(String str, String str2, Throwable th) {
        EW.oA(str, str2, th);
    }

    public static void i(String str, String str2, Throwable th) {
        EW.lc(str, str2, th);
    }

    public static void v(String str, String str2, Throwable th) {
        EW.EW(str, str2, th);
    }

    public static void w(String str, String str2, Throwable th) {
        EW.Zd(str, str2, th);
    }

    public static void d(String str, Object... objArr) {
        EW.NP(str, objArr);
    }

    public static void e(String str, Object... objArr) {
        EW.oA(str, objArr);
    }

    public static void i(String str, Object... objArr) {
        EW.lc(str, objArr);
    }

    public static void v(String str, Object... objArr) {
        EW.EW(str, objArr);
    }

    public static void w(String str, Object... objArr) {
        EW.Zd(str, objArr);
    }
}
