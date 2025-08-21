package com.bytedance.sdk.component.bTk.NP.EW.oIF;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
/* loaded from: classes.dex */
public class EW {
    private static volatile HandlerThread EW = null;
    private static volatile Handler NP = null;
    private static int lc = 3000;

    static {
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        EW = handlerThread;
        handlerThread.start();
    }

    public static Handler EW() {
        if (EW != null && EW.isAlive()) {
            if (NP == null) {
                synchronized (EW.class) {
                    try {
                        if (NP == null) {
                            NP = new Handler(EW.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } else {
            synchronized (EW.class) {
                try {
                    if (EW != null) {
                        if (!EW.isAlive()) {
                        }
                    }
                    HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                    EW = handlerThread;
                    handlerThread.start();
                    NP = new Handler(EW.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    public static int NP() {
        if (lc <= 0) {
            lc = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        }
        return lc;
    }
}
