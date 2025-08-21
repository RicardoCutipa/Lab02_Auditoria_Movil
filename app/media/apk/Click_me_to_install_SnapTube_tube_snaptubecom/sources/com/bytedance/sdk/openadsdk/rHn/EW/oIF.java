package com.bytedance.sdk.openadsdk.rHn.EW;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.ypP;
/* loaded from: classes.dex */
public class oIF {
    private static EW EW;
    private static HandlerThread NP;

    /* loaded from: classes.dex */
    public static class EW extends Handler {
        public EW(Looper looper) {
            super(looper);
        }

        public void EW(NP np) {
            if (np == null) {
                return;
            }
            int intValue = np.YB().intValue();
            if (!hasMessages(intValue)) {
                Message obtain = Message.obtain();
                obtain.what = intValue;
                obtain.obj = np;
                sendMessageDelayed(obtain, np.bTk());
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NP np = (NP) message.obj;
            if (np == null) {
                return;
            }
            int NP = np.NP();
            if (NP == 1) {
                np.oIF();
            } else if (NP == 2) {
                np.dZO();
            } else {
                oA.NP(np.YB());
                return;
            }
            if (np.seu()) {
                oA.NP(np.YB());
            } else if (np.ypP()) {
                EW(np);
            }
        }
    }

    public static void EW() {
    }

    public static void NP(NP np) {
        if (np == null || EW == null) {
            return;
        }
        try {
            int intValue = np.YB().intValue();
            if (EW.hasMessages(intValue)) {
                EW.removeMessages(intValue);
            }
        } catch (Exception unused) {
        }
    }

    public static void EW(NP np) {
        if (np == null) {
            return;
        }
        NP();
        EW ew = EW;
        if (ew != null) {
            ew.EW(np);
        }
    }

    public static void NP() {
        if (EW != null) {
            return;
        }
        try {
            HandlerThread handlerThread = NP;
            if (handlerThread != null && handlerThread.isAlive()) {
                return;
            }
            synchronized (oIF.class) {
                HandlerThread handlerThread2 = NP;
                if (handlerThread2 != null) {
                    if (!handlerThread2.isAlive()) {
                    }
                }
                HandlerThread handlerThread3 = new HandlerThread("csj_MRC");
                NP = handlerThread3;
                handlerThread3.start();
                EW = new EW(NP.getLooper());
            }
        } catch (Throwable th) {
            ypP.EW("MRC", th.getMessage());
        }
    }
}
