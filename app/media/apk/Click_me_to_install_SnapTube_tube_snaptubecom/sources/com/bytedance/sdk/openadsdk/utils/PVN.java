package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes2.dex */
public class PVN {
    private static String EW = null;
    private static String NP = null;
    private static volatile boolean Zd = true;
    private static String lc;

    /* loaded from: classes2.dex */
    public static class EW extends com.bytedance.sdk.component.dZO.dZO {
        public static AtomicBoolean EW = new AtomicBoolean(false);
        private static final AtomicLong NP = new AtomicLong(0);

        public EW(String str, int i) {
            super(str, i);
        }

        public static void EW() {
            if (!EW.get()) {
                long currentTimeMillis = System.currentTimeMillis();
                AtomicLong atomicLong = NP;
                if (currentTimeMillis - atomicLong.get() < TTAdConstant.AD_MAX_EVENT_TIME) {
                    return;
                }
                atomicLong.set(currentTimeMillis);
                MP.NP((com.bytedance.sdk.component.dZO.dZO) new EW("UpdateSimStatusTask", 5));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            EW.set(true);
            PVN.oA();
            EW.set(false);
        }
    }

    public static String EW() {
        EW.EW();
        return EW;
    }

    public static String NP() {
        String str;
        String str2;
        try {
            EW.EW();
            if (!Zd) {
                StringBuilder sb = new StringBuilder("getMCC");
                if (Zd) {
                    str2 = "Have SIM card";
                } else {
                    str2 = "No SIM card, MCC returns null";
                }
                sb.append(str2);
                com.bytedance.sdk.component.utils.ypP.EW("MCC", sb.toString());
                return null;
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.core.PS.EW().getResources().getConfiguration();
            int i = configuration.mcc;
            if (i != 0) {
                str = String.valueOf(i);
            } else {
                str = NP;
            }
            com.bytedance.sdk.component.utils.ypP.EW("MCC", "config=" + configuration.mcc + ",sMCC=" + NP);
            return str;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("SimUtils", th.getMessage());
            return null;
        }
    }

    public static String lc() {
        EW.EW();
        return lc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oA() {
        String str;
        String str2;
        String str3;
        String str4;
        if (com.bytedance.sdk.openadsdk.core.PS.EW() == null) {
            return;
        }
        Zd = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.core.PS.EW().getSystemService(AttributeType.PHONE);
            int simState = telephonyManager.getSimState();
            if (simState != 0) {
                if (simState == 1) {
                    Zd = false;
                }
            } else {
                Zd = false;
            }
            if (Zd) {
                str = "Have SIM card";
            } else {
                str = "No SIM card";
            }
            com.bytedance.sdk.component.utils.ypP.EW("MCC", str);
            String str5 = null;
            try {
                str2 = telephonyManager.getSimOperatorName();
            } catch (Throwable unused) {
                str2 = null;
            }
            try {
                str3 = telephonyManager.getNetworkOperator();
            } catch (Throwable unused2) {
                str3 = null;
            }
            if (str3 == null || str3.length() < 5) {
                try {
                    str3 = telephonyManager.getSimOperator();
                } catch (Throwable unused3) {
                }
            }
            if (!TextUtils.isEmpty(str3) && str3.length() > 4) {
                String substring = str3.substring(0, 3);
                str4 = str3.substring(3);
                str5 = substring;
            } else {
                str4 = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                EW = str2;
            }
            if (!TextUtils.isEmpty(str5)) {
                NP = str5;
            }
            if (!TextUtils.isEmpty(str4)) {
                lc = str4;
            }
        } catch (Throwable unused4) {
        }
    }
}
