package com.bytedance.sdk.openadsdk.mediation.YB;

import android.os.Handler;
import android.os.HandlerThread;
/* loaded from: classes.dex */
public class oIF {
    private static Handler EW;
    private static HandlerThread NP;

    /* loaded from: classes.dex */
    public static class EW implements Runnable {
        private Runnable EW;

        public EW(Runnable runnable) {
            this.EW = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.EW != null) {
                long currentTimeMillis = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("IOThread task run start");
                this.EW.run();
                long currentTimeMillis2 = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("IOThread task run end");
                if (currentTimeMillis2 - currentTimeMillis >= 200) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc("IOThread task spent exceed 200 millis");
                }
            }
        }
    }

    private static void EW() {
        if (NP == null) {
            HandlerThread handlerThread = new HandlerThread("IOThread");
            NP = handlerThread;
            handlerThread.start();
        }
        if (EW == null) {
            EW = new Handler(NP.getLooper());
        }
    }

    public static void EW(Runnable runnable) {
        Handler handler = EW;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public static void EW(Runnable runnable, long j) {
        EW();
        EW.postDelayed(new EW(runnable), j);
    }
}
