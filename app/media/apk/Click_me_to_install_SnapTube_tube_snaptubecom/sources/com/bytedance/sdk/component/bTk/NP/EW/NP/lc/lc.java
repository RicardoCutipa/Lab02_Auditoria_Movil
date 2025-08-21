package com.bytedance.sdk.component.bTk.NP.EW.NP.lc;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.bTk.NP.EW.EW.Zd;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import com.bytedance.sdk.component.bTk.NP.EW.oA;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc extends HandlerThread implements Handler.Callback {
    private static int PS = 10;
    private static int du = 200;
    private final long AJB;
    protected Zd EW;
    private final AtomicInteger Jjt;
    private final AtomicInteger Mw;
    private volatile boolean NP;
    private final int Ps;
    private long UtC;
    private final List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> Wd;
    private final long YB;
    private com.bytedance.sdk.component.bTk.NP.EW.NP.lc Zd;
    private volatile int bTk;
    private volatile long dZO;
    private volatile Handler dms;
    private final int fg;
    private final Object lc;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> oA;
    private volatile long oIF;
    private final int phC;
    private final AtomicInteger seu;
    private final AtomicInteger ypP;

    public lc(PriorityBlockingQueue<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> priorityBlockingQueue) {
        super("csj_log");
        this.NP = true;
        this.lc = new Object();
        this.oIF = 0L;
        this.dZO = 0L;
        this.seu = new AtomicInteger(0);
        this.AJB = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.YB = 5000000000L;
        this.ypP = new AtomicInteger(0);
        this.Wd = new ArrayList();
        this.Jjt = new AtomicInteger(0);
        this.Mw = new AtomicInteger(0);
        this.UtC = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        this.fg = 1;
        this.phC = 2;
        this.Ps = 3;
        this.oA = priorityBlockingQueue;
        this.EW = new com.bytedance.sdk.component.bTk.NP.EW.EW.NP();
        if (!com.bytedance.sdk.component.bTk.NP.EW.NP.NP()) {
            long YB = dZO.oIF().Mw().YB();
            if (YB > 0) {
                this.UtC = YB;
            }
        }
    }

    private void AJB() {
        long nanoTime;
        StringBuilder sb;
        com.bytedance.sdk.component.bTk.NP.EW.NP.Zd zd;
        boolean z;
        if (this.dms.hasMessages(11)) {
            seu();
        } else {
            oA(1);
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("afterUpload message:" + this.bTk);
        com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW ew = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd;
        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.NP(), 1);
        if (this.bTk == 2) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.oIF(), 1);
            synchronized (this.lc) {
                try {
                    try {
                        long nanoTime2 = System.nanoTime();
                        this.lc.wait(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        nanoTime = System.nanoTime() - nanoTime2;
                        sb = new StringBuilder("afterUpload delta:");
                        sb.append(nanoTime);
                        sb.append(" start:");
                        sb.append(nanoTime2);
                        sb.append("condition:");
                        zd = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW;
                    } catch (InterruptedException e) {
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("wait exception:" + e.getMessage());
                    }
                    if (!zd.NP && !zd.lc) {
                        z = false;
                        sb.append(z);
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW(sb.toString());
                        if (nanoTime < 5000000000L && 5000000000L - nanoTime >= 50000000) {
                            if (!zd.NP && !zd.lc) {
                                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc("afterUpload meet notifyRunOnce again");
                                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.Uo(), 1);
                                lc(2);
                                return;
                            }
                            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.YB(), 1);
                            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("afterUpload wait serverBusy");
                            return;
                        }
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("afterUpload wait timeout");
                        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.AJB(), 1);
                    }
                    z = true;
                    sb.append(z);
                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW(sb.toString());
                    if (nanoTime < 5000000000L) {
                        if (!zd.NP) {
                            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc("afterUpload meet notifyRunOnce again");
                            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.Uo(), 1);
                            lc(2);
                            return;
                        }
                        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.YB(), 1);
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("afterUpload wait serverBusy");
                        return;
                    }
                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("afterUpload wait timeout");
                    com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.AJB(), 1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void Zd() {
        if (!isAlive()) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("th dead");
            com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW.Zd();
        } else if (EW()) {
        } else {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("monitor  mLogThread ");
            lc(6);
        }
    }

    private void bTk() {
        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.Ps(), 1);
        EW(false);
        com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW.lc();
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc("exit log thread");
    }

    private boolean dZO() {
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW.NP) {
            if (this.bTk == 4 || this.bTk == 7 || this.bTk == 6 || this.bTk == 5 || this.bTk == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void lc() {
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("sendServerBusyOrRoutineErrorRetryMessage");
        Zd();
        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.jio(), 1);
        lc(1);
    }

    private void oA() {
        while (EW()) {
            try {
                com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW ew = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd;
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.dZO(), 1);
                com.bytedance.sdk.component.bTk.NP.EW.Zd.EW poll = this.oA.poll(this.UtC, TimeUnit.MILLISECONDS);
                int size = this.oA.size();
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("poll size:".concat(String.valueOf(size)));
                if (poll instanceof com.bytedance.sdk.component.bTk.NP.EW.Zd.NP) {
                    EW(poll, size);
                } else if (poll == null) {
                    int incrementAndGet = this.seu.incrementAndGet();
                    com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.pi(), 1);
                    if (Zd(incrementAndGet)) {
                        bTk();
                        return;
                    } else if (incrementAndGet < 4) {
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("timeoutCount:".concat(String.valueOf(incrementAndGet)));
                        this.bTk = 1;
                        NP((com.bytedance.sdk.component.bTk.NP.EW.Zd.EW) null);
                    }
                } else {
                    EW(poll);
                    NP(poll);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("run exception:" + th.getMessage());
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.vWG(), 1);
            }
        }
    }

    private void oIF() {
        if (this.oA.size() >= 100) {
            for (int i = 0; i < 100; i++) {
                com.bytedance.sdk.component.bTk.NP.EW.Zd.EW poll = this.oA.poll();
                if (poll instanceof com.bytedance.sdk.component.bTk.NP.EW.Zd.NP) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("ignore tm");
                } else if (poll != null) {
                    EW(poll);
                } else {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("event == null");
                }
            }
        }
    }

    private void seu() {
        try {
            if (this.oA.size() == 0 && this.dms.hasMessages(11) && EW()) {
                EW(false);
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", "on handler block");
                return;
            }
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", "on eventLoop block");
        } catch (Exception e) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd(e.getMessage());
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
        } catch (Throwable th) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("error:" + th.getMessage());
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 11) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", "do upload");
                    ArrayList arrayList = new ArrayList(this.Wd);
                    this.Wd.clear();
                    EW((List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW>) arrayList, false, "timeout_dispatch");
                    AJB();
                }
                return true;
            }
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("-----------------server busy handleMessage---------------- ");
            lc();
        } else {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("HANDLER_MESSAGE_INIT");
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.seu(), 1);
            NP();
            EW(true);
            oA();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.dms = new Handler(getLooper(), this);
        com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW.EW(this.dms);
        this.dms.sendEmptyMessage(1);
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("onLooperPrepared");
    }

    public static void NP(int i) {
        du = i;
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "applog_interval=".concat(String.valueOf(i)));
    }

    public static void EW(int i) {
        PS = i;
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "config size=".concat(String.valueOf(i)));
    }

    private void NP() {
        long PS2 = dZO.oIF().PS();
        if (PS2 <= 0) {
            return;
        }
        this.EW.EW(Integer.MAX_VALUE, PS2);
    }

    public void lc(int i) {
        try {
            boolean EW = EW(i, com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW.NP);
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc("notify flush : " + EW + " " + i);
            if (i == 6 || EW) {
                com.bytedance.sdk.component.bTk.NP.EW.Zd.NP np = new com.bytedance.sdk.component.bTk.NP.EW.Zd.NP();
                np.EW(i);
                this.oA.add(np);
                oA(3);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd(th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void NP(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW r9) {
        /*
            r8 = this;
            boolean r0 = com.bytedance.sdk.component.bTk.NP.EW.lc.EW.NP()
            if (r0 == 0) goto L16
            com.bytedance.sdk.component.bTk.NP.EW.dZO r0 = com.bytedance.sdk.component.bTk.NP.EW.dZO.oIF()
            boolean r0 = r0.EW()
            if (r0 == 0) goto L16
            java.lang.String r9 = "upload cancel meet delay"
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc(r9)
            return
        L16:
            boolean r0 = r8.dZO()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L68
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "upload cancel:"
            r0.<init>(r3)
            int r3 = r8.bTk
            java.lang.String r3 = com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW(r3)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc(r0)
            com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW r0 = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd
            java.util.concurrent.atomic.AtomicLong r0 = r0.ypP()
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(r0, r1)
            java.util.concurrent.PriorityBlockingQueue<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> r0 = r8.oA
            int r0 = r0.size()
            if (r0 != 0) goto L67
            android.os.Handler r0 = r8.dms
            r3 = 2
            boolean r0 = r0.hasMessages(r3)
            if (r0 != 0) goto L64
            com.bytedance.sdk.component.bTk.NP.EW.NP.Zd r0 = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW
            r0.NP = r2
            r3 = 0
            r8.dZO = r3
            r8.oIF = r3
            java.util.concurrent.atomic.AtomicInteger r0 = r8.Jjt
            r0.set(r2)
            java.util.concurrent.atomic.AtomicInteger r0 = r8.Mw
            r0.set(r2)
            goto L68
        L64:
            r8.EW(r2)
        L67:
            return
        L68:
            int r0 = r8.bTk
            com.bytedance.sdk.component.bTk.NP.EW.NP.Zd r3 = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW
            boolean r3 = r3.NP
            boolean r0 = r8.EW(r0, r3)
            int r3 = r8.bTk
            com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW(r0, r3, r9)
            com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW r3 = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd
            java.util.concurrent.atomic.AtomicLong r3 = r3.dms()
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(r3, r1)
            java.lang.String r3 = "_opt"
            if (r0 == 0) goto Lb6
            com.bytedance.sdk.component.bTk.NP.EW.EW.Zd r4 = r8.EW
            int r5 = r8.bTk
            r6 = -1
            r7 = 0
            java.util.List r4 = r4.EW(r5, r6, r7)
            if (r4 == 0) goto Lb1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "prepare upload size="
            r5.<init>(r6)
            int r6 = r4.size()
            r5.append(r6)
            java.lang.String r6 = "  times="
            r5.append(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP(r3, r5)
            r8.EW(r4)
            goto Lb9
        Lb1:
            java.lang.String r4 = " no event need upload"
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP(r3, r4)
        Lb6:
            r8.seu()
        Lb9:
            int r2 = r2 + 1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "loop times="
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r5 = " needupload:"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP(r3, r4)
            if (r0 == 0) goto Ld9
            r0 = 6
            if (r2 <= r0) goto L68
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTk.NP.EW.NP.lc.lc.NP(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW):void");
    }

    public void EW(boolean z) {
        this.NP = z;
    }

    private boolean Zd(int i) {
        if (i < 4 || this.ypP.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.bTk.NP.EW.NP.Zd zd = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW;
        return (zd.NP || zd.lc) ? false : true;
    }

    public boolean EW() {
        return this.NP;
    }

    public boolean EW(int i, boolean z) {
        oA Mw = dZO.oIF().Mw();
        if (Mw != null && Mw.EW(dZO.oIF().bTk())) {
            return this.EW.EW(i, z);
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("AdThread NET IS NOT AVAILABLE!!!");
        return false;
    }

    public void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew, boolean z) {
        if (ew == null) {
            return;
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("ignore result : " + z + ":" + this.NP + " adType: " + ((int) ew.Zd()));
        if (z) {
            if (this.dms != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ew);
                EW((List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("handler is null，ignore is true");
            return;
        }
        this.oA.add(ew);
        oA(2);
    }

    private void oA(int i) {
        if (!EW()) {
            if (this.dms == null) {
                return;
            }
            com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW ew = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd;
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.lc(), 1);
            if (this.dms.hasMessages(1)) {
                return;
            }
            if (i == 1) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.bTk(), 1);
            } else if (i == 2) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.Zd(), 1);
            } else if (i == 3) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew.oA(), 1);
            }
            this.dms.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.EW(), 1);
    }

    private void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew, int i) {
        this.seu.set(0);
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("handleThreadMessage()");
        if (i == 0) {
            this.bTk = ((com.bytedance.sdk.component.bTk.NP.EW.Zd.NP) ew).YB();
            if (this.bTk != 6) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.kso(), 1);
                NP(ew);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP np = (com.bytedance.sdk.component.bTk.NP.EW.Zd.NP) ew;
        if (np.YB() == 1) {
            this.bTk = 1;
            NP(ew);
        } else if (np.YB() == 2) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("before size:".concat(String.valueOf(i)));
            oIF();
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("after size :".concat(String.valueOf(i)));
            this.bTk = 2;
            NP(ew);
        }
    }

    private void NP(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        this.Wd.addAll(list);
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "a batch applog generation cur=" + this.Wd.size());
        oA Mw = dZO.oIF().Mw();
        if (Mw != null && Mw.seu() != null) {
            PS = Mw.seu().NP();
        }
        if (this.Wd.size() >= PS) {
            if (this.dms.hasMessages(11)) {
                this.dms.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.Wd);
            this.Wd.clear();
            EW((List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW>) arrayList, false, "max_size_dispatch");
            AJB();
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "batch applog report ( size ) " + PS);
        } else if (this.oA.size() == 0) {
            EW(false);
            if (this.dms.hasMessages(11)) {
                this.dms.removeMessages(11);
            }
            if (this.dms.hasMessages(1)) {
                this.dms.removeMessages(1);
            }
            long j = du;
            if (Mw != null && Mw.seu() != null) {
                j = Mw.seu().EW();
            }
            this.dms.sendEmptyMessageDelayed(11, j);
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "batch applog report delay ( time )".concat(String.valueOf(j)));
        } else {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", "continue save event until size >= 10 ：" + this.NP + " " + this.Wd.size());
        }
    }

    private void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew) {
        this.seu.set(0);
        com.bytedance.sdk.component.bTk.NP.EW.NP.Zd zd = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.EW;
        if (zd.NP) {
            this.bTk = 5;
        } else if (zd.lc) {
            this.bTk = 7;
        } else {
            this.bTk = 4;
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.Zw(), 1);
        this.EW.EW(ew, this.bTk);
        com.bytedance.sdk.component.bTk.NP.EW.lc.EW.oIF(ew);
    }

    private void EW(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list, String str) {
        EW(str);
        EW(list, false, str);
        AJB();
    }

    private void EW(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW(list, this.oA.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.bTk.NP.EW.lc.EW.lc()) {
                com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew = list.get(0);
                if (ew != null) {
                    if (ew.oA() == 1) {
                        EW(list, "highPriority");
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "Single high priority （ applog ）");
                        return;
                    } else if (ew.Zd() == 0 && ew.oA() == 2) {
                        if (ew.NP() == 3) {
                            EW(list, "version_v3");
                            return;
                        } else {
                            NP(list);
                            return;
                        }
                    } else if (ew.Zd() == 1) {
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "Stats batch report （ stats ）");
                        EW(list, "stats");
                        return;
                    } else if (ew.Zd() == 3) {
                        EW(list, "adType_v3");
                        return;
                    } else if (ew.Zd() == 2) {
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "Single high priority （ stats ）");
                        EW(list, "other");
                        return;
                    } else {
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", "adLogEvent adType error");
                        return;
                    }
                }
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", "adLogEvent is null");
                return;
            }
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("PADLT", "Batch report（ local or stats )");
            EW(list, "batchRead");
            return;
        }
        seu();
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", "list is empty");
    }

    private void NP(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list, final boolean z, final long j) {
        this.ypP.incrementAndGet();
        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.sq(), 1);
        try {
            HashMap hashMap = new HashMap();
            Iterator<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> it2 = list.iterator();
            while (it2.hasNext()) {
                com.bytedance.sdk.component.bTk.NP.EW.Zd.EW next = it2.next();
                int AJB = next == null ? 0 : next.AJB();
                if (hashMap.get(Integer.valueOf(AJB)) == null) {
                    hashMap.put(Integer.valueOf(AJB), new ArrayList());
                }
                ((List) hashMap.get(Integer.valueOf(AJB))).add(next);
            }
            for (Integer num : hashMap.keySet()) {
                if (num.intValue() != 0 && dZO.oIF().lc() != null && dZO.oIF().lc().get(num) != null) {
                    dZO.oIF().lc().get(num).EW(list, new com.bytedance.sdk.component.bTk.NP.EW.NP.NP() { // from class: com.bytedance.sdk.component.bTk.NP.EW.NP.lc.lc.3
                        @Override // com.bytedance.sdk.component.bTk.NP.EW.NP.NP
                        public void EW(List<EW> list2) {
                            try {
                                lc.this.ypP.decrementAndGet();
                                if (list2 != null && list2.size() != 0) {
                                    int size = list2.size();
                                    for (int i = 0; i < size; i++) {
                                        EW ew = list2.get(i);
                                        if (ew != null) {
                                            lc.this.EW(z, ew.EW(), ew.NP(), j);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
                this.Zd.EW(list, new com.bytedance.sdk.component.bTk.NP.EW.NP.NP() { // from class: com.bytedance.sdk.component.bTk.NP.EW.NP.lc.lc.2
                    @Override // com.bytedance.sdk.component.bTk.NP.EW.NP.NP
                    public void EW(List<EW> list2) {
                        try {
                            lc.this.ypP.decrementAndGet();
                            if (list2 != null && list2.size() != 0) {
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    EW ew = list2.get(i);
                                    if (ew != null) {
                                        lc.this.EW(z, ew.EW(), ew.NP(), j);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("outer exception：" + e.getMessage());
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.vWG(), 1);
            this.ypP.decrementAndGet();
        }
    }

    private void EW(String str) {
        if (this.dms.hasMessages(11)) {
            this.dms.removeMessages(11);
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", "handler remove delay opt message");
        }
        if (this.Wd.size() != 0) {
            ArrayList arrayList = new ArrayList(this.Wd);
            this.Wd.clear();
            EW((List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW>) arrayList, false, "before_".concat(String.valueOf(str)));
            AJB();
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc("PADLT", "applog batch reporting size = " + arrayList.size());
            return;
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("_opt", " delayList is empty ：".concat(String.valueOf(str)));
    }

    private void EW(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list, boolean z, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW(list, this.bTk, str);
        com.bytedance.sdk.component.bTk.NP.EW.NP.lc dZO = dZO.oIF().dZO();
        this.Zd = dZO;
        if (dZO != null) {
            NP(list, z, currentTimeMillis);
        } else {
            EW(list, z, currentTimeMillis);
        }
    }

    private void EW(final List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list, final boolean z, final long j) {
        oA Mw = dZO.oIF().Mw();
        if (Mw != null) {
            Executor oA = Mw.oA();
            if (list.get(0).oA() == 1) {
                oA = Mw.Zd();
            }
            if (oA == null) {
                return;
            }
            this.ypP.incrementAndGet();
            oA.execute(new com.bytedance.sdk.component.bTk.NP.EW.oA.lc("csj_log_upload") { // from class: com.bytedance.sdk.component.bTk.NP.EW.NP.lc.lc.1
                @Override // java.lang.Runnable
                public void run() {
                    lc lcVar = lc.this;
                    lcVar.EW(list, z, j, lcVar.bTk);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list, boolean z, long j, int i) {
        NP EW;
        try {
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.sq(), 1);
            if (list.get(0).Zd() == 0) {
                EW = dZO.oA().EW(list);
                EW(EW, list);
                if (EW != null) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW(list, EW.Zd);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew : list) {
                        jSONArray.put(ew.oIF());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("json exception:" + e.getMessage());
                }
                EW = dZO.oA().EW(jSONObject);
            }
            NP np = EW;
            this.ypP.decrementAndGet();
            EW(z, np, list, j);
        } catch (Throwable th) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("inner exception:" + th.getMessage());
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.vWG(), 1);
            this.ypP.decrementAndGet();
        }
    }

    private void EW(NP np, List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        if (np == null || !np.EW) {
            return;
        }
        List<Object> EW = com.bytedance.sdk.component.bTk.NP.EW.NP.EW();
        if (list == null || EW == null || EW.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew : list) {
            if (ew.oA() == 1) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW(ew);
                com.bytedance.sdk.component.bTk.NP.EW.lc.EW.oA(ew);
                Iterator<Object> it2 = EW.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(boolean z, NP np, List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list, long j) {
        if (z || np == null) {
            return;
        }
        int i = np.NP;
        int i2 = -2;
        if (np.oA) {
            i = -1;
        } else if (i < 0) {
            i = -2;
        }
        i = (i == 510 || i == 511) ? -2 : -2;
        if (np.EW || ((i < 500 || i >= 509) && i <= 513)) {
            i2 = i;
        }
        if (list != null) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("preprocessResult code is " + i2 + " sz:" + list.size() + "  count:" + this.ypP.get());
        }
        EW(i2, list, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x010b A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:5:0x0005, B:8:0x000b, B:59:0x0107, B:61:0x010b, B:62:0x0115, B:18:0x0030, B:20:0x0043, B:21:0x0048, B:25:0x004d, B:27:0x005a, B:28:0x005f, B:30:0x0061, B:32:0x0074, B:33:0x0079, B:34:0x007e, B:36:0x0084, B:38:0x0088, B:40:0x0094, B:41:0x0099, B:43:0x00a1, B:44:0x00a6, B:45:0x00c8, B:47:0x00d6, B:48:0x00db, B:50:0x00dd, B:52:0x00ea, B:53:0x00ef, B:55:0x00f1, B:57:0x00ff, B:58:0x0104, B:65:0x0142), top: B:69:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(int r6, java.util.List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> r7, long r8) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTk.NP.EW.NP.lc.lc.EW(int, java.util.List, long):void");
    }

    public void EW(int i, long j) {
        if (this.dms == null) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("mHandler == null");
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = i;
        if (i == 2) {
            int incrementAndGet = this.Jjt.incrementAndGet();
            long j2 = (((incrementAndGet - 1) % 4) + 1) * j;
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("sendMonitorMessage:" + i + "  busy:" + incrementAndGet + "  l:" + j2);
            this.dms.sendMessageDelayed(obtain, j2);
        } else if (i == 3) {
            int incrementAndGet2 = this.Mw.incrementAndGet();
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("sendMonitorMessage:" + i + "  error:" + incrementAndGet2);
            this.dms.sendMessageDelayed(obtain, ((long) (((incrementAndGet2 + (-1)) % 4) + 1)) * j);
        } else {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd("sendMonitorMessage error state");
        }
    }
}
