package com.bytedance.sdk.openadsdk.mediation.seu;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.EW.Zd;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.dZO.bTk;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class EW {
    private static Map<String, Pair<Boolean, String>> oA = new ConcurrentHashMap();
    private com.bytedance.sdk.openadsdk.mediation.Zd.Zd.EW Zd;
    private final AtomicBoolean EW = new AtomicBoolean(false);
    private final AtomicBoolean NP = new AtomicBoolean(false);
    private final AtomicBoolean lc = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public void Zd() {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.EW.6
            @Override // java.lang.Runnable
            public void run() {
                if (EW.this.NP.get() && EW.this.EW.get() && EW.this.lc.get() && EW.this.Zd != null) {
                    EW.this.Zd.EW();
                }
            }
        });
    }

    public static void EW(String str, Pair<Boolean, String> pair) {
        oA.put(str, pair);
    }

    public static synchronized void NP() {
        synchronized (EW.class) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.lc(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("PAGMediationSDK_SDK_Init", "------------------ GroMore supports ADN initialization information start ----------------- ----");
                    for (Map.Entry entry : EW.oA.entrySet()) {
                        if (entry.getValue() != null) {
                            if (((Boolean) ((Pair) entry.getValue()).first).booleanValue()) {
                                if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().oA((String) entry.getKey())) {
                                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " The custom ADN calls the initialization method successfully, please ensure the initialization result of the custom ADN that is accessed");
                                } else {
                                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("PAGMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " initialization succeeded ;" + ((String) ((Pair) entry.getValue()).second));
                                }
                            } else {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + "Initialization failed " + ((String) ((Pair) entry.getValue()).second));
                            }
                        }
                    }
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("PAGMediationSDK_SDK_Init", "------------------ GroMore supports ADN initialization information end ----------------- ----");
                }
            });
        }
    }

    public static int EW() {
        return oA.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc(Context context) {
        List<com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> Zd = com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().Zd();
        if (Zd != null) {
            for (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW ew : Zd) {
                final com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.NP.EW.EW lc = ew.lc();
                try {
                    new com.bytedance.sdk.openadsdk.mediation.EW.lc(context).EW(lc.EW(), new Zd() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.EW.4
                        @Override // com.bytedance.sdk.openadsdk.mediation.EW.Zd
                        public void EW() {
                            EW.EW(lc.EW(), new Pair(Boolean.TRUE, ""));
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.EW.Zd
                        public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew2) {
                            String EW = lc.EW();
                            Boolean bool = Boolean.FALSE;
                            EW.EW(EW, new Pair(bool, "errorCode = " + ew2.EW + " errorMessage = " + ew2.NP));
                            bTk.EW(lc.EW(), (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, (com.bytedance.sdk.openadsdk.mediation.NP.lc) null, (Jjt) null, new com.bytedance.sdk.openadsdk.mediation.NP.EW(49013, ew2.NP));
                        }
                    });
                } catch (Exception e) {
                    EW(lc.EW(), new Pair(Boolean.FALSE, e.toString()));
                    bTk.EW(lc.EW(), (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, (com.bytedance.sdk.openadsdk.mediation.NP.lc) null, (Jjt) null, new com.bytedance.sdk.openadsdk.mediation.NP.EW(49013, e.toString()));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final Context context) {
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.EW.2
            @Override // java.lang.Runnable
            public void run() {
                new com.bytedance.sdk.openadsdk.mediation.EW.lc(context).EW("pangle", new Zd() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.EW.2.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.EW.Zd
                    public void EW() {
                        EW.this.NP.set(true);
                        EW.this.Zd();
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.EW.Zd
                    public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
                        EW.this.NP.set(true);
                        EW.this.Zd();
                    }
                });
                EW.this.EW.set(true);
                EW.this.Zd();
            }
        };
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(final Context context) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.lc(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.EW.3
            @Override // java.lang.Runnable
            public void run() {
                for (String str : com.bytedance.sdk.openadsdk.mediation.AJB.lc.EW.EW().AJB().keySet()) {
                    new com.bytedance.sdk.openadsdk.mediation.EW.lc(context).EW(str, (Zd) null);
                }
                EW.this.lc(context);
                EW.this.lc.set(true);
                EW.this.Zd();
            }
        });
    }

    public void EW(final Context context, com.bytedance.sdk.openadsdk.mediation.Zd.Zd.EW ew) {
        this.Zd = ew;
        this.EW.set(false);
        this.lc.set(false);
        this.NP.set(false);
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.EW.5
            @Override // java.lang.Runnable
            public void run() {
                EW.this.EW(context);
                EW.this.NP(context);
            }
        });
    }
}
