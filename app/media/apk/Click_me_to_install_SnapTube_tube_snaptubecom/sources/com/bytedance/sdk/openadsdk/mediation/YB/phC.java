package com.bytedance.sdk.openadsdk.mediation.YB;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import io.intercom.android.sdk.views.holder.AttributeType;
/* loaded from: classes.dex */
public class phC {
    private static boolean EW = false;
    private static String NP = null;
    private static String Zd = null;
    private static String lc = null;
    private static boolean oA = true;

    public static String EW() {
        if (!EW) {
            Zd();
        }
        return NP;
    }

    public static String NP() {
        String str;
        String str2;
        try {
            if (!EW) {
                Zd();
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW().getResources().getConfiguration();
            int i = configuration.mcc;
            if (i != 0) {
                str = String.valueOf(i);
            } else {
                str = lc;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("MCC", "config=" + configuration.mcc + ",sMCC=" + lc);
            if (!oA) {
                StringBuilder sb = new StringBuilder("Getmcc");
                if (oA) {
                    str2 = "There is a SIM card";
                } else {
                    str2 = "No SIM card, MCC returns null";
                }
                sb.append(str2);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("MCC", sb.toString());
                return "";
            }
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void Zd() {
        String str;
        String str2;
        String str3;
        String str4;
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW() != null && !EW) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW().getSystemService(AttributeType.PHONE);
                try {
                    int simState = telephonyManager.getSimState();
                    if (simState != 0) {
                        if (simState == 1) {
                            oA = false;
                        }
                    } else {
                        oA = false;
                    }
                    if (oA) {
                        str4 = "with SIM card";
                    } else {
                        str4 = "No SIM card";
                    }
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("MCC", str4);
                } catch (Throwable unused) {
                }
                String str5 = null;
                try {
                    str = telephonyManager.getSimOperatorName();
                } catch (Throwable unused2) {
                    str = null;
                }
                try {
                    str2 = telephonyManager.getNetworkOperator();
                } catch (Throwable unused3) {
                    str2 = null;
                }
                if (str2 == null || str2.length() < 5) {
                    try {
                        str2 = telephonyManager.getSimOperator();
                    } catch (Throwable unused4) {
                    }
                }
                if (!TextUtils.isEmpty(str2) && str2.length() > 4) {
                    str5 = str2.substring(0, 3);
                    str3 = str2.substring(3);
                } else {
                    str3 = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    NP = str;
                }
                if (!TextUtils.isEmpty(str5)) {
                    lc = str5;
                }
                if (!TextUtils.isEmpty(str3)) {
                    Zd = str3;
                }
            } catch (Throwable unused5) {
            }
            EW = true;
        }
    }

    public static String lc() {
        if (!EW) {
            Zd();
        }
        return Zd;
    }
}
