package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class rHn {
    private static final Object EW = new Object();
    private static final Map<EW, Object> NP = new ConcurrentHashMap();
    private static AtomicBoolean lc = new AtomicBoolean(false);
    private static volatile int Zd = -1;
    private static volatile long oA = 0;
    private static volatile int bTk = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
    private static Mw oIF = null;
    private static final AtomicBoolean dZO = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public interface EW {
        void EW(Context context, Intent intent, boolean z, int i);
    }

    /* loaded from: classes.dex */
    public static class NP extends BroadcastReceiver {
        private NP() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z = false;
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (rHn.NP != null && rHn.NP.size() > 0) {
                z = true;
            }
            rHn.NP(context, intent, z, booleanExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(final Context context, final Intent intent, final boolean z, final boolean z2) {
        if (!z && z2) {
            Zd = 0;
        } else if (dZO.compareAndSet(false, true)) {
            com.bytedance.sdk.component.dZO.bTk.NP(new com.bytedance.sdk.component.dZO.dZO("getNetworkType") { // from class: com.bytedance.sdk.component.utils.rHn.1
                @Override // java.lang.Runnable
                public void run() {
                    int NP2;
                    if (!z2) {
                        NP2 = rHn.NP(context);
                    } else {
                        NP2 = 0;
                    }
                    int unused = rHn.Zd = NP2;
                    rHn.dZO.set(false);
                    if (z) {
                        rHn.NP(context, intent, rHn.Zd, z2);
                    }
                }
            });
        }
    }

    private static int lc(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE);
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        Mw mw = oIF;
                        return (mw == null || !mw.EW(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !(subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000"))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(Context context, Intent intent, int i, boolean z) {
        Map<EW, Object> map = NP;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (EW ew : map.keySet()) {
            if (ew != null) {
                ew.EW(context, intent, !z, i);
            }
        }
    }

    public static int EW(Context context, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (oA + j <= elapsedRealtime) {
            return NP(context);
        }
        if (Zd == -1) {
            return NP(context);
        }
        if (elapsedRealtime - oA >= bTk) {
            NP(context, (Intent) null, false, false);
        }
        return Zd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int NP(Context context) {
        Zd = lc(context);
        oA = SystemClock.elapsedRealtime();
        return Zd;
    }

    public static void EW(EW ew, Context context) {
        if (ew == null) {
            return;
        }
        if (!lc.get()) {
            try {
                context.registerReceiver(new NP(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                lc.set(true);
            } catch (Throwable unused) {
            }
        }
        NP.put(ew, EW);
    }

    public static void EW(EW ew) {
        if (ew == null) {
            return;
        }
        NP.remove(ew);
    }
}
