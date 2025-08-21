package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.rHn;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes.dex */
public class YB {
    private static final AtomicInteger EW = new AtomicInteger(0);
    private static final AtomicBoolean NP = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public static void Zd() {
        if (EW.getAndIncrement() <= 0) {
            com.bytedance.sdk.openadsdk.utils.MP.EW().schedule(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YB.2
                @Override // java.lang.Runnable
                public void run() {
                    YB.lc(ypP.EW(PS.EW()));
                }
            }, 10000L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lc(final String str) {
        com.bytedance.sdk.openadsdk.utils.MP.lc(new com.bytedance.sdk.component.dZO.dZO("ipv6") { // from class: com.bytedance.sdk.openadsdk.core.YB.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject EW2;
                final String fYV = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().fYV();
                com.bytedance.sdk.openadsdk.Wd.lc.EW(0, fYV);
                if (TextUtils.isEmpty(fYV)) {
                    com.bytedance.sdk.openadsdk.Wd.lc.EW(-1, fYV, -1, "url is null");
                    return;
                }
                com.bytedance.sdk.component.oIF.NP.Zd NP2 = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().NP();
                try {
                    NP2.NP(fYV);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("connect_type", com.bytedance.sdk.component.utils.rHn.EW(PS.EW(), 0L));
                    jSONObject.put("device_id", Long.parseLong(str));
                    jSONObject.put("header", com.bytedance.sdk.openadsdk.Zd.EW.lc.EW().NP());
                    if (com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(PangleEncryptConstant.CryptDataScene.APP_LOG)) {
                        EW2 = PangleEncryptManager.encryptType4(jSONObject, new phC(PangleEncryptConstant.CryptDataScene.DUAL_EVENT));
                        if (EW2 != null && EW2.optInt("cypher") == 4) {
                            rHn.NP(true);
                            NP2.NP("x-pgli18n", "4");
                            NP2.NP("Content-Type", "application/json; charset=utf-8");
                        } else {
                            rHn.NP(false);
                        }
                    } else {
                        EW2 = com.bytedance.sdk.component.utils.EW.EW(jSONObject);
                        if (YB.NP(EW2)) {
                            NP2.NP(HttpConnection.CONTENT_ENCODING, "union_sdk_encode");
                        }
                    }
                    if (YB.NP(EW2)) {
                        jSONObject = EW2;
                    }
                    NP2.NP("Content-Type", "application/json; charset=utf-8");
                    NP2.NP("User-Agent", com.bytedance.sdk.openadsdk.utils.WDI.lc());
                    NP2.EW(jSONObject);
                    NP2.EW(6);
                    NP2.EW("send_i_p_v6");
                    NP2.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.YB.1.1
                        @Override // com.bytedance.sdk.component.oIF.EW.EW
                        public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                            if (np.bTk()) {
                                com.bytedance.sdk.openadsdk.Wd.lc.EW(1, fYV);
                                return;
                            }
                            com.bytedance.sdk.openadsdk.Wd.lc.EW(-1, fYV, np.EW(), np.NP());
                            YB.Zd();
                        }

                        @Override // com.bytedance.sdk.component.oIF.EW.EW
                        public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                            if (iOException != null) {
                                com.bytedance.sdk.openadsdk.Wd.lc.EW(-1, fYV, 1, iOException.getMessage());
                            }
                            YB.Zd();
                        }
                    });
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.Wd.lc.EW(-1, fYV, -2, e.getMessage());
                    com.bytedance.sdk.component.utils.ypP.NP("build ipv6 request failed:" + e.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lc() {
        EW.set(0);
    }

    /* loaded from: classes.dex */
    public static class EW implements rHn.EW {
        private static final AtomicBoolean EW = new AtomicBoolean(false);
        private static volatile long NP = -1;

        private EW() {
        }

        public static void EW() {
            if (EW.compareAndSet(false, true)) {
                NP = System.currentTimeMillis();
                com.bytedance.sdk.component.utils.rHn.EW(new EW(), PS.EW());
            }
        }

        public void NP() {
            com.bytedance.sdk.component.utils.rHn.EW(this);
        }

        @Override // com.bytedance.sdk.component.utils.rHn.EW
        public void EW(Context context, Intent intent, boolean z, int i) {
            if (System.currentTimeMillis() - NP >= AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS && i != 0) {
                YB.lc();
                YB.lc(ypP.EW(PS.EW()));
                NP();
            }
        }
    }

    public static void EW(String str) {
        AtomicBoolean atomicBoolean = NP;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!com.bytedance.sdk.component.utils.Jjt.dZO(PS.EW())) {
                atomicBoolean.set(false);
                return;
            }
            EW.EW();
            lc(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean NP(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }
}
