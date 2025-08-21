package com.bytedance.sdk.openadsdk.Zd;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class ypP {
    private static volatile ypP EW;
    private HandlerThread NP;
    private Map<String, Object> bTk;
    private final Handler lc;
    private final Executor Zd = Executors.newCachedThreadPool();
    private NP oA = NP.EW();

    /* loaded from: classes.dex */
    public static class EW implements Serializable, Runnable {
        public final AtomicInteger EW = new AtomicInteger(0);
        public final AtomicBoolean NP = new AtomicBoolean(false);
        public String Zd;
        public UtC lc;
        public Map<String, Object> oA;

        public EW(UtC utC, String str, Map<String, Object> map) {
            this.lc = utC;
            this.Zd = str;
            this.oA = map;
        }

        public static EW EW(UtC utC, String str, Map<String, Object> map) {
            return new EW(utC, str, map);
        }

        public void NP() {
            this.EW.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            boolean z;
            if (this.lc != null && !TextUtils.isEmpty(this.Zd)) {
                if (this.NP.get()) {
                    str = "dpl_success";
                } else {
                    str = "dpl_failed";
                }
                if (this.oA == null) {
                    this.oA = new HashMap();
                }
                UtC utC = this.lc;
                if (utC != null && utC.bv() == 0) {
                    Map<String, Object> map = this.oA;
                    UtC utC2 = this.lc;
                    if (utC2 != null && !utC2.Zd()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    map.put("auto_click", Boolean.valueOf(z));
                }
                this.oA.put("lifeCycleInit", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.Jjt.EW().lc()));
                lc.EW(this.lc, this.Zd, str, this.oA);
            }
        }

        public EW EW(boolean z) {
            this.NP.set(z);
            return this;
        }

        public int EW() {
            return this.EW.get();
        }
    }

    /* loaded from: classes.dex */
    public static class NP {
        public int EW = 300;
        public int NP = 6000;

        private NP() {
        }

        public static NP EW() {
            return new NP();
        }
    }

    private ypP() {
        if (this.NP == null) {
            HandlerThread handlerThread = new HandlerThread("OpenAppSuccEvent_HandlerThread", 10);
            this.NP = handlerThread;
            handlerThread.start();
        }
        this.lc = new Handler(this.NP.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.Zd.ypP.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                EW ew;
                if (message.what == 100) {
                    Object obj = message.obj;
                    if (obj != null && (obj instanceof EW)) {
                        ew = (EW) obj;
                    } else {
                        ew = null;
                    }
                    if (ew != null) {
                        ypP.this.NP(ew);
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(EW ew) {
        if (ew == null) {
            return;
        }
        boolean Zd = com.bytedance.sdk.openadsdk.core.Jjt.EW().Zd();
        boolean EW2 = com.bytedance.sdk.openadsdk.core.Jjt.EW().EW(true);
        if (!Zd && EW2) {
            EW(ew);
            return;
        }
        if (ew.oA == null) {
            ew.oA = new HashMap();
        }
        ew.oA.put("is_background", Boolean.valueOf(Zd));
        ew.oA.put("has_focus", Boolean.valueOf(EW2));
        lc(ew.EW(true));
    }

    private void lc(EW ew) {
        if (ew == null) {
            return;
        }
        this.Zd.execute(ew);
    }

    public static ypP EW() {
        if (EW == null) {
            synchronized (ypP.class) {
                try {
                    if (EW == null) {
                        EW = new ypP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public ypP EW(Map<String, Object> map) {
        this.bTk = map;
        return EW();
    }

    public void EW(UtC utC, String str) {
        Message obtainMessage = this.lc.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = EW.EW(utC, str, this.bTk);
        obtainMessage.sendToTarget();
    }

    private void EW(EW ew) {
        if (ew == null) {
            return;
        }
        ew.NP();
        int EW2 = ew.EW();
        NP np = this.oA;
        if (EW2 * np.EW > np.NP) {
            lc(ew.EW(false));
            return;
        }
        Message obtainMessage = this.lc.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = ew;
        this.lc.sendMessageDelayed(obtainMessage, this.oA.EW);
    }
}
