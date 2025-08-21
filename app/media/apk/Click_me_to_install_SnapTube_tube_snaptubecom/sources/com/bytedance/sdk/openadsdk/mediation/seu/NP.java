package com.bytedance.sdk.openadsdk.mediation.seu;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.Mw;
import com.bytedance.sdk.openadsdk.mediation.YB.Wd;
import com.bytedance.sdk.openadsdk.mediation.YB.bTk;
import com.bytedance.sdk.openadsdk.mediation.YB.rkJ;
import com.bytedance.sdk.openadsdk.mediation.Zd.EW;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class NP {
    public static volatile boolean EW = false;
    private static long NP = 0;
    private static boolean Zd = false;
    private static bTk bTk;
    private static long lc;
    private static long oA;

    private static void AJB() {
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc()).EW(0);
    }

    public static boolean NP() {
        return Zd;
    }

    private static void YB() {
        final StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().xW()) {
            NP(stackTrace);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.NP.2
                @Override // java.lang.Runnable
                public void run() {
                    NP.NP(stackTrace);
                }
            }, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        }
    }

    private static void Zd(Context context) {
        if (!lc.NP()) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-------------delayed report sdk_init");
            lc.EW();
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "------------ normal report to sdk_init");
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(-1L);
    }

    private static void bTk() {
        try {
            Map<String, PAGMAdapter> NP2 = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().NP();
            if (NP2 != null && NP2.size() > 0) {
                for (Map.Entry<String, PAGMAdapter> entry : NP2.entrySet()) {
                    if (entry != null) {
                        entry.getValue();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void dZO() {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW() == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().EW().lc();
            com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().NP().lc();
            com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().lc().lc();
        } catch (Exception unused) {
        }
    }

    public static long lc() {
        return lc;
    }

    private static void oIF() {
        Application EW2 = EW.C0177EW.EW();
        if (EW2 == null) {
            return;
        }
        bTk btk = bTk;
        if (btk != null) {
            btk.EW(EW2);
        }
        bTk btk2 = new bTk();
        bTk = btk2;
        btk2.EW(EW2, new bTk.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.NP.1
            @Override // com.bytedance.sdk.openadsdk.mediation.YB.bTk.EW
            public void EW() {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- AppStateListener on foreground");
                long unused = NP.oA = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.YB.bTk.EW
            public void NP() {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- AppStateListener on background");
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(SystemClock.elapsedRealtime() - NP.oA);
                com.bytedance.sdk.openadsdk.mediation.dZO.NP.NP.NP();
            }
        });
    }

    private static void seu() {
        try {
            com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(true);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "InitHelper-->initSetting->loadData Exception=" + th.toString());
        }
    }

    private static void NP(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW ew, Context context) {
        EW(context);
        if (ew != null) {
            EW(ew);
        }
        NP(context);
    }

    private static void lc(Context context) {
        com.bytedance.sdk.openadsdk.mediation.dZO.NP.NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().nY(), com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().DF());
        com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().Zd().EW();
        com.bytedance.sdk.openadsdk.mediation.dZO.NP.EW();
        com.bytedance.sdk.openadsdk.mediation.dZO.NP.NP.NP();
        if (com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().Wd()) {
            com.bytedance.sdk.openadsdk.mediation.oA.EW.EW.EW();
        }
    }

    public static long EW() {
        return NP;
    }

    public static void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW ew, Context context) {
        NP(ew, context);
    }

    private static void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW(ew.EW());
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().lc(ew.NP());
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().NP(ew.Zd());
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW(ew.oA());
        bTk();
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW(ew.bTk(), true);
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW(ew.oIF());
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().NP(ew.dZO());
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW(ew.seu());
        if (ew.AJB() != null) {
            try {
                com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW((List) ew.AJB().get("primeRitList"));
            } catch (Throwable unused) {
            }
        }
    }

    private static void NP(Context context) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationSDK_SDK_Init", "msdk_init v1.............");
        Zd = true;
        NP = SystemClock.elapsedRealtime();
        rkJ.EW();
        lc.EW(context.getApplicationContext());
        dZO();
        Mw.bTk(context);
        com.bytedance.sdk.openadsdk.mediation.YB.lc.EW().lc();
        lc = SystemClock.elapsedRealtime();
        seu();
        lc(context);
        com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().NP(true);
        AJB();
        oIF();
        Zd(context);
        YB();
    }

    public static void Zd() {
        EW = true;
    }

    public static void EW(Context context) {
        if (context != null) {
            com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(StackTraceElement[] stackTraceElementArr) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Uo()) {
            Map<String, String> vWG = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().vWG();
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW((com.bytedance.sdk.openadsdk.mediation.lc.lc) null, (com.bytedance.sdk.openadsdk.mediation.NP.lc) null, Wd.EW(stackTraceElementArr), 1);
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(Wd.EW(vWG));
        }
    }
}
