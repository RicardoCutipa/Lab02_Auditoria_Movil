package com.bytedance.sdk.openadsdk.du;
/* loaded from: classes.dex */
public class oIF {
    private static EW EW;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(String str, String str2, Throwable th);
    }

    public static void EW(EW ew) {
        EW = ew;
    }

    public static boolean EW() {
        return EW != null;
    }

    public static void EW(String str, String str2, Throwable th) {
        if (EW == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        EW.EW(str, str2, th);
    }
}
