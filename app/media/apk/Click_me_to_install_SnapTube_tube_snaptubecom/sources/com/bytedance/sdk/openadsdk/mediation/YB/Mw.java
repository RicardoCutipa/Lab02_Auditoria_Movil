package com.bytedance.sdk.openadsdk.mediation.YB;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
@SuppressLint({"MissingPermission"})
/* loaded from: classes.dex */
public class Mw {
    private static volatile String EW;
    private static volatile String NP;
    private static volatile String Zd;
    private static volatile String lc;

    public static String EW(Context context) {
        if (TextUtils.isEmpty(EW)) {
            synchronized (Mw.class) {
                try {
                    if (TextUtils.isEmpty(EW)) {
                        dZO(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (TextUtils.isEmpty(EW)) {
            return "1111111111111111";
        }
        return EW;
    }

    public static String NP(Context context) {
        if (TextUtils.isEmpty(lc)) {
            synchronized (Mw.class) {
                try {
                    if (TextUtils.isEmpty(lc)) {
                        NP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lc;
    }

    public static String Zd(Context context) {
        return null;
    }

    public static synchronized void bTk(Context context) {
        synchronized (Mw.class) {
            if (oIF(context) == null) {
                return;
            }
            dZO(context);
            EW();
            NP();
            seu(context);
        }
    }

    private static synchronized void dZO(Context context) {
        synchronized (Mw.class) {
            if (context == null) {
                return;
            }
            if (TextUtils.isEmpty(EW)) {
                EW = fg.EW("tt_device_info", context).NP("did", (String) null);
            } else {
                EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), EW);
            }
        }
    }

    public static String lc(Context context) {
        if (TextUtils.isEmpty(Zd)) {
            synchronized (Mw.class) {
                try {
                    if (TextUtils.isEmpty(Zd)) {
                        seu(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Zd;
    }

    public static String oA(Context context) {
        return null;
    }

    private static Context oIF(Context context) {
        if (context == null) {
            return com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        }
        return context;
    }

    private static synchronized void seu(Context context) {
        synchronized (Mw.class) {
            if (context == null) {
                return;
            }
            Zd = fg.EW("tt_device_info", context).NP("uuid", (String) null);
        }
    }

    private static synchronized void NP() {
        synchronized (Mw.class) {
            lc = String.valueOf(Build.TIME);
        }
    }

    private static String lc() {
        StringBuilder sb = new StringBuilder();
        try {
            if (du.oA()) {
                sb.append("MIUI-");
            } else if (du.NP()) {
                sb.append("FLYME-");
            } else {
                String Wd = du.Wd();
                if (du.EW(Wd)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(Wd)) {
                    sb.append(Wd);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    public static synchronized void EW(Context context, String str) {
        synchronized (Mw.class) {
            if (!TextUtils.isEmpty(str) && !str.equals(EW)) {
                fg.EW("tt_device_info", context).EW("did", str);
                EW = str;
            }
        }
    }

    private static synchronized void EW() {
        synchronized (Mw.class) {
            NP = lc();
        }
    }
}
