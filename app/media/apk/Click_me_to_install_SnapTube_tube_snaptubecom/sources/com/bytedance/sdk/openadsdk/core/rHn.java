package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.snaptube.ad.guardian.GuardianManager;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class rHn {
    private static final AtomicInteger EW;
    private static final AtomicInteger NP;
    private static final AtomicInteger Zd;
    private static final AtomicInteger lc;

    static {
        AtomicInteger atomicInteger = new AtomicInteger();
        EW = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger();
        NP = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger();
        lc = atomicInteger3;
        AtomicInteger atomicInteger4 = new AtomicInteger();
        Zd = atomicInteger4;
        atomicInteger.addAndGet(com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "encrypt_success_count", 0));
        atomicInteger2.addAndGet(com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "encrypt_fail_count", 0));
        atomicInteger3.addAndGet(com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "decrypt_success_count", 0));
        atomicInteger4.addAndGet(com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public static void EW() {
        try {
            long EW2 = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "upload_time_key", 0L);
            int i = (EW2 > 0L ? 1 : (EW2 == 0L ? 0 : -1));
            if (i > 0 && System.currentTimeMillis() - EW2 >= SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                NP();
                synchronized (rHn.class) {
                    EW.set(0);
                    NP.set(0);
                    lc.set(0);
                    Zd.set(0);
                    com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file");
                    com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
                }
            } else if (i <= 0 || EW2 > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable unused) {
        }
    }

    private static void NP() {
        final int i = EW.get();
        final int i2 = NP.get();
        final int i3 = lc.get();
        final int i4 = Zd.get();
        com.bytedance.sdk.openadsdk.Wd.lc.EW("crypt_v4_statistics", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.rHn.1
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("encrypt_success_count", i);
                    jSONObject.put("encrypt_fail_count", i2);
                    jSONObject.put("decrypt_success_count", i3);
                    jSONObject.put("decrypt_fail_count", i4);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("crypt_v4_statistics").NP(jSONObject.toString());
            }
        });
    }

    public static synchronized void NP(boolean z) {
        synchronized (rHn.class) {
            if (z) {
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(EW.incrementAndGet()));
            } else {
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(NP.incrementAndGet()));
            }
        }
    }

    public static void EW(final int i, final PangleEncryptConstant.CryptDataScene cryptDataScene, final int i2) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW("crypt_v4_fail", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.rHn.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crypt", i);
                    jSONObject.put("scene", cryptDataScene.value());
                    jSONObject.put("reason", i2);
                    if (i2 == 6) {
                        jSONObject.put(GuardianManager.MODEL, Build.MODEL);
                        jSONObject.put("vendor", Build.MANUFACTURER);
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("crypt_v4_fail").NP(jSONObject.toString());
            }
        });
    }

    public static synchronized void EW(boolean z) {
        synchronized (rHn.class) {
            if (z) {
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(lc.incrementAndGet()));
            } else {
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(lc.incrementAndGet()));
            }
        }
    }

    public static void EW(JSONObject jSONObject) {
        NP(jSONObject != null && jSONObject.optInt("cypher") == 4);
    }
}
