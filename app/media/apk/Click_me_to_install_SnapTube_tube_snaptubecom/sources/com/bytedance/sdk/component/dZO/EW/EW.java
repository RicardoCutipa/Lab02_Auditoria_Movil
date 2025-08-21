package com.bytedance.sdk.component.dZO.EW;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.MessageQueue;
import com.bytedance.sdk.component.utils.rkJ;
/* loaded from: classes.dex */
public class EW {
    private final Zd<NP> EW;
    private Handler NP;

    /* renamed from: com.bytedance.sdk.component.dZO.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0119EW {
        private static final EW EW = new EW();
    }

    public Handler NP() {
        if (this.NP == null) {
            synchronized (EW.class) {
                try {
                    if (this.NP == null) {
                        this.NP = EW("csj_io_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.NP;
    }

    private EW() {
        this.EW = Zd.EW(2);
    }

    public static EW EW() {
        return C0119EW.EW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final Handler handler, final Handler handler2) {
        MessageQueue queue;
        boolean isIdle;
        if (Build.VERSION.SDK_INT >= 23) {
            queue = handler.getLooper().getQueue();
            isIdle = queue.isIdle();
            if (isIdle) {
                handler.removeCallbacksAndMessages(null);
                handler.getLooper().quit();
                return;
            }
            handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.dZO.EW.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    EW.this.EW(handler, handler2);
                }
            }, 1000L);
        }
    }

    private NP NP(rkJ.EW ew, String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new NP(handlerThread, ew);
    }

    public rkJ EW(rkJ.EW ew, final String str) {
        NP EW = this.EW.EW();
        if (EW != null) {
            EW.EW(ew);
            EW.post(new Runnable() { // from class: com.bytedance.sdk.component.dZO.EW.EW.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return EW;
        }
        return NP(ew, str);
    }

    public rkJ EW(String str) {
        return EW((rkJ.EW) null, str);
    }

    public boolean EW(rkJ rkj) {
        if (rkj instanceof NP) {
            NP np = (NP) rkj;
            if (this.EW.EW((Zd<NP>) np)) {
                return true;
            }
            np.NP();
            return true;
        }
        return false;
    }
}
