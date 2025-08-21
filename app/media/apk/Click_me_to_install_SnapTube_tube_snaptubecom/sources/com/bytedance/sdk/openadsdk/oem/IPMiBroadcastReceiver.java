package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.phC;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
/* loaded from: classes.dex */
public class IPMiBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPMiBroadcastReceiver EW;
    private final LruCache<String, UtC> NP;
    private int Zd = 0;
    private EW lc;

    private IPMiBroadcastReceiver() {
        int i = 10;
        int EW2 = com.bytedance.sdk.openadsdk.fg.EW.EW("ip_data_config", "ip_ad_cache_count", 10);
        if (EW2 > 0 && EW2 <= 200) {
            i = EW2;
        }
        this.NP = new LruCache<>(i);
    }

    public static /* synthetic */ int EW(IPMiBroadcastReceiver iPMiBroadcastReceiver, int i) {
        iPMiBroadcastReceiver.Zd = i;
        return i;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            MP.lc(new dZO("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1
                /* JADX WARN: Removed duplicated region for block: B:32:0x009c A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #2 {all -> 0x0022, blocks: (B:3:0x0007, B:5:0x0011, B:15:0x0028, B:26:0x004b, B:29:0x005d, B:30:0x0060, B:32:0x009c, B:18:0x0033), top: B:36:0x0007 }] */
                /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        r17 = this;
                        r7 = r17
                        r0 = 1
                        r1 = 5
                        r2 = 0
                        java.lang.String r8 = "IPMiBroadcastReceiver"
                        android.content.Intent r3 = r3     // Catch: java.lang.Throwable -> L22
                        java.lang.String r4 = "errorCode"
                        int r3 = r3.getIntExtra(r4, r2)     // Catch: java.lang.Throwable -> L22
                        if (r3 >= 0) goto L25
                        android.content.Intent r4 = r3     // Catch: java.lang.Throwable -> L22
                        java.lang.String r5 = "reason"
                        int r4 = r4.getIntExtra(r5, r2)     // Catch: java.lang.Throwable -> L22
                        r5 = -4
                        if (r3 != r5) goto L20
                        r5 = -1
                        if (r4 != r5) goto L20
                        return
                    L20:
                        r6 = r4
                        goto L26
                    L22:
                        r0 = move-exception
                        goto Lb3
                    L25:
                        r6 = 0
                    L26:
                        if (r3 != r1) goto L49
                        android.content.Intent r4 = r3     // Catch: java.lang.Throwable -> L22
                        java.lang.String r5 = "status"
                        int r4 = r4.getIntExtra(r5, r2)     // Catch: java.lang.Throwable -> L22
                        r5 = -2
                        if (r4 != r5) goto L47
                        android.content.Intent r5 = r3     // Catch: java.lang.Throwable -> L3c
                        java.lang.String r9 = "progress"
                        int r5 = r5.getIntExtra(r9, r2)     // Catch: java.lang.Throwable -> L3c
                        goto L42
                    L3c:
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver r5 = com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.this     // Catch: java.lang.Throwable -> L22
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.EW(r5, r0)     // Catch: java.lang.Throwable -> L22
                        r5 = 0
                    L42:
                        r9 = 100
                        if (r5 >= r9) goto L4b
                        return
                    L47:
                        r5 = 0
                        goto L4b
                    L49:
                        r4 = 0
                        goto L47
                    L4b:
                        android.content.Intent r9 = r3     // Catch: java.lang.Throwable -> L22
                        java.lang.String r10 = "packageName"
                        java.lang.String r9 = r9.getStringExtra(r10)     // Catch: java.lang.Throwable -> L22
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver r10 = com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.this     // Catch: java.lang.Throwable -> L22
                        com.bytedance.sdk.openadsdk.oem.EW r10 = com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.EW(r10)     // Catch: java.lang.Throwable -> L22
                        if (r3 <= 0) goto L60
                        if (r10 == 0) goto L60
                        r10.EW(r9, r3)     // Catch: java.lang.Throwable -> L22
                    L60:
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver r10 = com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.this     // Catch: java.lang.Throwable -> L22
                        com.bytedance.sdk.openadsdk.core.model.UtC r13 = r10.EW(r9)     // Catch: java.lang.Throwable -> L22
                        java.lang.Integer r9 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L22
                        java.lang.Integer r10 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L22
                        java.lang.Integer r11 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L22
                        java.lang.Integer r12 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L22
                        r14 = 8
                        java.lang.Object[] r14 = new java.lang.Object[r14]     // Catch: java.lang.Throwable -> L22
                        java.lang.String r15 = "err_code="
                        r14[r2] = r15     // Catch: java.lang.Throwable -> L22
                        r14[r0] = r9     // Catch: java.lang.Throwable -> L22
                        java.lang.String r0 = " reason="
                        r2 = 2
                        r14[r2] = r0     // Catch: java.lang.Throwable -> L22
                        r0 = 3
                        r14[r0] = r10     // Catch: java.lang.Throwable -> L22
                        java.lang.String r0 = " status="
                        r2 = 4
                        r14[r2] = r0     // Catch: java.lang.Throwable -> L22
                        r14[r1] = r11     // Catch: java.lang.Throwable -> L22
                        java.lang.String r0 = " progress="
                        r1 = 6
                        r14[r1] = r0     // Catch: java.lang.Throwable -> L22
                        r0 = 7
                        r14[r0] = r12     // Catch: java.lang.Throwable -> L22
                        com.bytedance.sdk.component.utils.ypP.EW(r8, r14)     // Catch: java.lang.Throwable -> L22
                        if (r13 == 0) goto Lb2
                        long r11 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L22
                        java.lang.String r14 = com.bytedance.sdk.openadsdk.utils.WDI.EW(r13)     // Catch: java.lang.Throwable -> L22
                        java.lang.String r15 = "ip_listener_log"
                        com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver$1$1 r16 = new com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver$1$1     // Catch: java.lang.Throwable -> L22
                        r1 = r16
                        r2 = r17
                        r1.<init>()     // Catch: java.lang.Throwable -> L22
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(r11, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L22
                    Lb2:
                        return
                    Lb3:
                        java.lang.String r0 = r0.getMessage()
                        com.bytedance.sdk.component.utils.ypP.EW(r8, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.AnonymousClass1.run():void");
                }
            });
        }
    }

    public void EW(String str, UtC utC) {
        if (TextUtils.isEmpty(str) || utC == null || this.NP.get(str) != null) {
            return;
        }
        this.NP.put(str, utC);
    }

    public UtC EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.NP.get(str);
    }

    public void EW(EW ew) {
        this.lc = ew;
    }

    public void EW() {
        this.lc = null;
    }

    public static IPMiBroadcastReceiver EW(Context context) {
        int EW2 = com.bytedance.sdk.openadsdk.fg.EW.EW("ip_data_config", "ip_link_listener", 0);
        ypP.EW("IPMiBroadcastReceiver", "open =", Integer.valueOf(EW2));
        if (EW2 == 0) {
            return null;
        }
        if (EW == null) {
            synchronized (IPMiBroadcastReceiver.class) {
                try {
                    if (EW == null) {
                        EW = new IPMiBroadcastReceiver();
                        IntentFilter intentFilter = new IntentFilter("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                        if (Build.VERSION.SDK_INT >= 34 && WDI.AJB(context) >= 34) {
                            context.registerReceiver(EW, intentFilter, 2);
                        } else {
                            context.registerReceiver(EW, intentFilter);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public static void EW(final Context context, UtC utC) {
        phC drW;
        if (EW == null && utC != null && (drW = utC.drW()) != null && drW.EW()) {
            Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPMiBroadcastReceiver.EW(PS.EW(context));
                    } catch (Throwable th) {
                        ypP.EW("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }
}
