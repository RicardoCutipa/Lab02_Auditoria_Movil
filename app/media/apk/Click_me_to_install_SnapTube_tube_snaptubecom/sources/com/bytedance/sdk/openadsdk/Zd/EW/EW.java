package com.bytedance.sdk.openadsdk.Zd.EW;
/* loaded from: classes.dex */
public class EW {
    public static final NP EW = new NP(0);
    public static final NP NP = new NP(1);
    public static final NP lc = new NP(2);
    public static final NP Zd = new NP(0);
    public static final NP oA = new NP(1);
    public static final NP bTk = new NP(2);

    public static void EW(NP np, boolean z, int i, long j) {
        try {
            np.oIF.getAndSet(true);
            if (z) {
                np.EW.incrementAndGet();
                np.lc.addAndGet(j);
                return;
            }
            np.NP.incrementAndGet();
            Integer num = np.bTk.get(Integer.valueOf(i));
            if (num != null) {
                np.bTk.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
            } else {
                np.bTk.put(Integer.valueOf(i), 1);
            }
        } catch (Throwable unused) {
        }
    }

    public static void NP() {
        try {
            com.bytedance.sdk.openadsdk.Wd.lc.NP("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_net_ad");
            com.bytedance.sdk.openadsdk.Wd.lc.NP("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_net_state");
            com.bytedance.sdk.openadsdk.Wd.lc.NP("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_net_trail");
            com.bytedance.sdk.openadsdk.Wd.lc.NP("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_db_ad");
            com.bytedance.sdk.openadsdk.Wd.lc.NP("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_db_state");
            com.bytedance.sdk.openadsdk.Wd.lc.NP("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_db_trail");
        } catch (Throwable unused) {
        }
    }

    public static void EW(NP np, boolean z) {
        try {
            np.oIF.getAndSet(true);
            if (z) {
                np.EW.incrementAndGet();
            } else {
                np.NP.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void EW(NP np) {
        try {
            np.oIF.getAndSet(true);
            np.oA.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    public static void EW() {
        try {
            NP np = EW;
            if (np.oIF.get()) {
                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", np.EW().toString());
            }
            NP np2 = NP;
            if (np2.oIF.get()) {
                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_net_state", "tt_sdk_event_net_state", np2.EW().toString());
            }
            NP np3 = lc;
            if (np3.oIF.get()) {
                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", np3.EW().toString());
            }
            NP np4 = Zd;
            if (np4.oIF.get()) {
                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", np4.NP().toString());
            }
            NP np5 = oA;
            if (np5.oIF.get()) {
                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_db_state", "tt_sdk_event_db_state", np5.NP().toString());
            }
            NP np6 = bTk;
            if (np6.oIF.get()) {
                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", np6.NP().toString());
            }
        } catch (Throwable unused) {
        }
    }
}
