package com.bytedance.sdk.component.bTk.EW.NP;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.bTk.EW.dZO;
import com.bytedance.sdk.component.bTk.EW.oA;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class Zd {
    private volatile Handler AJB;
    private final Comparator<com.bytedance.sdk.component.bTk.EW.Zd.EW> YB;
    private volatile com.bytedance.sdk.component.bTk.EW.NP.lc.lc seu;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.bTk.EW.Zd.EW> ypP;
    public static final Zd EW = new Zd();
    public static final com.bytedance.sdk.component.bTk.EW.NP.EW.EW Zd = new com.bytedance.sdk.component.bTk.EW.NP.EW.EW();
    public static final AtomicLong oA = new AtomicLong(0);
    public static final AtomicLong bTk = new AtomicLong(0);
    public static final long oIF = System.currentTimeMillis();
    public static long dZO = 0;
    public volatile boolean NP = false;
    public volatile boolean lc = false;

    private Zd() {
        Comparator<com.bytedance.sdk.component.bTk.EW.Zd.EW> comparator = new Comparator<com.bytedance.sdk.component.bTk.EW.Zd.EW>() { // from class: com.bytedance.sdk.component.bTk.EW.NP.Zd.1
            @Override // java.util.Comparator
            /* renamed from: EW */
            public int compare(com.bytedance.sdk.component.bTk.EW.Zd.EW ew, com.bytedance.sdk.component.bTk.EW.Zd.EW ew2) {
                return Zd.this.EW(ew, ew2);
            }
        };
        this.YB = comparator;
        this.ypP = new PriorityBlockingQueue<>(8, comparator);
    }

    public void NP() {
        Zd();
        oA();
    }

    public boolean Zd() {
        try {
            if (this.seu == null && !com.bytedance.sdk.component.bTk.EW.NP.NP()) {
                synchronized (this) {
                    if (this.seu == null) {
                        this.seu = new com.bytedance.sdk.component.bTk.EW.NP.lc.lc(this.ypP);
                        this.seu.start();
                        return true;
                    }
                    return false;
                }
            }
            return false;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void lc() {
        if (this.seu != null && this.seu.isAlive()) {
            synchronized (this) {
                try {
                    if (this.seu != null && this.seu.isAlive()) {
                        if (this.AJB != null) {
                            this.AJB.removeCallbacksAndMessages(null);
                        }
                        this.seu.EW(false);
                        this.seu.quitSafely();
                        this.seu = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void oA() {
        com.bytedance.sdk.component.bTk.EW.lc.NP.EW(Zd.WDI(), 1);
        final com.bytedance.sdk.component.bTk.EW.NP.lc.lc lcVar = this.seu;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            oA PS = dZO.oIF().PS();
            if (PS != null) {
                Executor Zd2 = PS.Zd();
                if (Zd2 == null) {
                    Zd2 = PS.oA();
                }
                if (Zd2 != null) {
                    Zd2.execute(new com.bytedance.sdk.component.bTk.EW.oA.oA("flush") { // from class: com.bytedance.sdk.component.bTk.EW.NP.Zd.3
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.bTk.EW.NP.lc.lc lcVar2 = lcVar;
                            if (lcVar2 != null) {
                                lcVar2.lc(2);
                            }
                        }
                    });
                }
            }
        } else if (lcVar != null) {
            lcVar.lc(2);
        }
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.bTk.EW.Zd.EW> EW() {
        return this.ypP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew, com.bytedance.sdk.component.bTk.EW.Zd.EW ew2) {
        long j;
        long j2;
        long j3;
        long j4;
        if (ew == null) {
            return ew2 == null ? 0 : -1;
        } else if (ew2 == null) {
            return 1;
        } else {
            if (ew.oA() == ew2.oA()) {
                if (ew.EW() != null) {
                    j = ew.EW().EW();
                    j2 = ew.EW().NP();
                } else {
                    j = 0;
                    j2 = 0;
                }
                if (ew2.EW() != null) {
                    j4 = ew2.EW().EW();
                    j3 = ew2.EW().NP();
                } else {
                    j3 = 0;
                    j4 = 0;
                }
                if (j == 0 || j4 == 0) {
                    return 0;
                }
                long j5 = j - j4;
                if (Math.abs(j5) > 2147483647L) {
                    return 0;
                }
                if (j5 == 0) {
                    if (j2 == 0 || j3 == 0) {
                        return 0;
                    }
                    return (int) (j2 - j3);
                }
                return (int) j5;
            }
            return ew.oA() - ew2.oA();
        }
    }

    public void EW(Handler handler) {
        this.AJB = handler;
    }

    public void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew, int i) {
        Zd();
        oA PS = dZO.oIF().PS();
        com.bytedance.sdk.component.bTk.EW.NP.lc.lc lcVar = this.seu;
        if (lcVar != null) {
            EW(PS, ew);
            lcVar.EW(ew, ew.oA() == 4);
        }
    }

    private void EW(final oA oAVar, com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        if (oAVar != null) {
            try {
                if (oAVar.oIF()) {
                    final long NP = (ew == null || ew.EW() == null) ? 0L : ew.EW().NP();
                    if (NP == 1) {
                        dZO = System.currentTimeMillis();
                    }
                    AtomicLong eUA = Zd.eUA();
                    com.bytedance.sdk.component.bTk.EW.lc.NP.EW(eUA, 1);
                    if (eUA.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor Zd2 = oAVar.Zd();
                            if (Zd2 == null) {
                                Zd2 = oAVar.oA();
                            }
                            if (Zd2 != null) {
                                Zd2.execute(new com.bytedance.sdk.component.bTk.EW.oA.oA("report") { // from class: com.bytedance.sdk.component.bTk.EW.NP.Zd.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Zd.this.EW(oAVar, NP);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        EW(oAVar, NP);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(oA oAVar, long j) {
        com.bytedance.sdk.component.bTk.EW.NP.lc.lc lcVar = this.seu;
        if (oAVar == null || lcVar == null) {
            return;
        }
        com.bytedance.sdk.component.bTk.EW.NP.EW.EW ew = Zd;
        lcVar.EW(oAVar.EW(ew.NP(j)), true);
        ew.ktR();
    }
}
