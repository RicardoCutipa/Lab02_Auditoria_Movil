package com.bytedance.sdk.component.bTk.EW.NP.lc;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.bTk.EW.EW.Zd;
import com.bytedance.sdk.component.bTk.EW.dZO;
import com.bytedance.sdk.component.bTk.EW.oA;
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
    private final List<com.bytedance.sdk.component.bTk.EW.Zd.EW> Wd;
    private final long YB;
    private com.bytedance.sdk.component.bTk.EW.NP.lc Zd;
    private volatile int bTk;
    private volatile long dZO;
    private volatile Handler dms;
    private final int fg;
    private final Object lc;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.bTk.EW.Zd.EW> oA;
    private volatile long oIF;
    private final int phC;
    private final AtomicInteger seu;
    private final AtomicInteger ypP;

    public lc(PriorityBlockingQueue<com.bytedance.sdk.component.bTk.EW.Zd.EW> priorityBlockingQueue) {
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
        this.EW = new com.bytedance.sdk.component.bTk.EW.EW.NP();
        if (!com.bytedance.sdk.component.bTk.EW.NP.NP()) {
            long Jjt = dZO.oIF().PS().Jjt();
            if (Jjt > 0) {
                this.UtC = Jjt;
            }
        }
    }

    private void AJB() {
        long nanoTime;
        com.bytedance.sdk.component.bTk.EW.NP.Zd zd;
        if (this.dms.hasMessages(11)) {
            seu();
        } else {
            oA(1);
        }
        com.bytedance.sdk.component.bTk.EW.NP.EW.EW ew = com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd;
        com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.NP(), 1);
        if (this.bTk == 2) {
            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.oIF(), 1);
            synchronized (this.lc) {
                try {
                    try {
                        long nanoTime2 = System.nanoTime();
                        this.lc.wait(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        nanoTime = System.nanoTime() - nanoTime2;
                        zd = com.bytedance.sdk.component.bTk.EW.NP.Zd.EW;
                        if (!zd.NP) {
                            boolean z = zd.lc;
                        }
                    } catch (InterruptedException e) {
                        e.getMessage();
                    }
                    if (nanoTime < 5000000000L && 5000000000L - nanoTime >= 50000000) {
                        if (!zd.NP && !zd.lc) {
                            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.Uo(), 1);
                            lc(2);
                            return;
                        }
                        com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.YB(), 1);
                        return;
                    }
                    com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.AJB(), 1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void Zd() {
        if (!isAlive()) {
            com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.Zd();
        } else if (EW()) {
        } else {
            lc(6);
        }
    }

    private void bTk() {
        com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.Ps(), 1);
        EW(false);
        com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.lc();
    }

    private boolean dZO() {
        if (com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.NP) {
            if (this.bTk == 4 || this.bTk == 7 || this.bTk == 6 || this.bTk == 5 || this.bTk == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void lc() {
        Zd();
        com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.jio(), 1);
        lc(1);
    }

    private void oA() {
        while (EW()) {
            try {
                com.bytedance.sdk.component.bTk.EW.NP.EW.EW ew = com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd;
                com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.dZO(), 1);
                com.bytedance.sdk.component.bTk.EW.Zd.EW poll = this.oA.poll(this.UtC, TimeUnit.MILLISECONDS);
                int size = this.oA.size();
                if (poll instanceof com.bytedance.sdk.component.bTk.EW.Zd.NP) {
                    EW(poll, size);
                } else if (poll == null) {
                    int incrementAndGet = this.seu.incrementAndGet();
                    com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.pi(), 1);
                    if (Zd(incrementAndGet)) {
                        bTk();
                        return;
                    } else if (incrementAndGet < 4) {
                        this.bTk = 1;
                        NP((com.bytedance.sdk.component.bTk.EW.Zd.EW) null);
                    }
                } else {
                    EW(poll);
                    NP(poll);
                }
            } catch (Throwable th) {
                th.getMessage();
                com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.vWG(), 1);
            }
        }
    }

    private void oIF() {
        if (this.oA.size() >= 100) {
            for (int i = 0; i < 100; i++) {
                com.bytedance.sdk.component.bTk.EW.Zd.EW poll = this.oA.poll();
                if (!(poll instanceof com.bytedance.sdk.component.bTk.EW.Zd.NP) && poll != null) {
                    EW(poll);
                }
            }
        }
    }

    private void seu() {
        try {
            if (this.oA.size() == 0 && this.dms.hasMessages(11) && EW()) {
                EW(false);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 11) {
                    ArrayList arrayList = new ArrayList(this.Wd);
                    this.Wd.clear();
                    EW((List<com.bytedance.sdk.component.bTk.EW.Zd.EW>) arrayList, false, "timeout_dispatch");
                    AJB();
                }
                return true;
            }
            lc();
        } else {
            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.seu(), 1);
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
        com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.EW(this.dms);
        this.dms.sendEmptyMessage(1);
    }

    public static void NP(int i) {
        du = i;
    }

    private void NP() {
        long UtC = dZO.oIF().UtC();
        if (UtC <= 0) {
            return;
        }
        this.EW.EW(Integer.MAX_VALUE, UtC);
    }

    public static void EW(int i) {
        PS = i;
    }

    public void lc(int i) {
        try {
            boolean EW = EW(i, com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.NP);
            if (i == 6 || EW) {
                com.bytedance.sdk.component.bTk.EW.Zd.NP np = new com.bytedance.sdk.component.bTk.EW.Zd.NP();
                np.NP(i);
                this.oA.add(np);
                oA(3);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void NP(com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        if (com.bytedance.sdk.component.bTk.EW.lc.EW.NP() && dZO.oIF().EW()) {
            return;
        }
        int i = 0;
        if (dZO()) {
            com.bytedance.sdk.component.bTk.EW.lc.EW.EW(this.bTk);
            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.ypP(), 1);
            if (this.oA.size() != 0) {
                return;
            }
            if (!this.dms.hasMessages(2)) {
                com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.NP = false;
                this.dZO = 0L;
                this.oIF = 0L;
                this.Jjt.set(0);
                this.Mw.set(0);
            } else {
                EW(false);
                return;
            }
        }
        do {
            boolean EW = EW(this.bTk, com.bytedance.sdk.component.bTk.EW.NP.Zd.EW.NP);
            com.bytedance.sdk.component.bTk.EW.lc.EW.EW(EW, this.bTk, ew);
            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.dms(), 1);
            if (EW) {
                List<com.bytedance.sdk.component.bTk.EW.Zd.EW> EW2 = this.EW.EW(this.bTk, -1, null);
                if (EW2 != null) {
                    EW2.size();
                    EW(EW2);
                } else {
                    seu();
                }
            } else {
                seu();
            }
            i++;
            if (!EW) {
                return;
            }
        } while (i <= 6);
    }

    private boolean Zd(int i) {
        if (i < 4 || this.ypP.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.bTk.EW.NP.Zd zd = com.bytedance.sdk.component.bTk.EW.NP.Zd.EW;
        return (zd.NP || zd.lc) ? false : true;
    }

    public void EW(boolean z) {
        this.NP = z;
    }

    public boolean EW() {
        return this.NP;
    }

    public boolean EW(int i, boolean z) {
        oA PS2 = dZO.oIF().PS();
        if (PS2 == null || !PS2.EW(dZO.oIF().bTk())) {
            return false;
        }
        return this.EW.EW(i, z);
    }

    public void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew, boolean z) {
        if (ew == null) {
            return;
        }
        ew.Zd();
        if (z) {
            if (this.dms != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ew);
                EW((List<com.bytedance.sdk.component.bTk.EW.Zd.EW>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            return;
        }
        this.oA.add(ew);
        oA(2);
    }

    private void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew, int i) {
        this.seu.set(0);
        if (i == 0) {
            this.bTk = ((com.bytedance.sdk.component.bTk.EW.Zd.NP) ew).YB();
            if (this.bTk != 6) {
                com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.kso(), 1);
                NP(ew);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.bTk.EW.Zd.NP np = (com.bytedance.sdk.component.bTk.EW.Zd.NP) ew;
        if (np.YB() == 1) {
            this.bTk = 1;
            NP(ew);
        } else if (np.YB() == 2) {
            oIF();
            this.bTk = 2;
            NP(ew);
        }
    }

    private void oA(int i) {
        if (!EW()) {
            if (this.dms == null) {
                return;
            }
            com.bytedance.sdk.component.bTk.EW.NP.EW.EW ew = com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd;
            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.lc(), 1);
            if (this.dms.hasMessages(1)) {
                return;
            }
            if (i == 1) {
                com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.bTk(), 1);
            } else if (i == 2) {
                com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.Zd(), 1);
            } else if (i == 3) {
                com.bytedance.sdk.component.bTk.EW.lc.NP.EW(ew.oA(), 1);
            }
            this.dms.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.EW(), 1);
    }

    private void NP(List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list) {
        this.Wd.addAll(list);
        this.Wd.size();
        oA PS2 = dZO.oIF().PS();
        if (PS2 != null && PS2.ypP() != null) {
            PS = PS2.ypP().NP();
        }
        if (this.Wd.size() >= PS) {
            if (this.dms.hasMessages(11)) {
                this.dms.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.Wd);
            this.Wd.clear();
            EW((List<com.bytedance.sdk.component.bTk.EW.Zd.EW>) arrayList, false, "max_size_dispatch");
            AJB();
        } else if (this.oA.size() == 0) {
            EW(false);
            if (this.dms.hasMessages(11)) {
                this.dms.removeMessages(11);
            }
            if (this.dms.hasMessages(1)) {
                this.dms.removeMessages(1);
            }
            long j = du;
            if (PS2 != null && PS2.ypP() != null) {
                j = PS2.ypP().EW();
            }
            this.dms.sendEmptyMessageDelayed(11, j);
        } else {
            this.Wd.size();
        }
    }

    private void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        this.seu.set(0);
        com.bytedance.sdk.component.bTk.EW.NP.Zd zd = com.bytedance.sdk.component.bTk.EW.NP.Zd.EW;
        if (zd.NP) {
            this.bTk = 5;
        } else if (zd.lc) {
            this.bTk = 7;
        } else {
            this.bTk = 4;
        }
        com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.Zw(), 1);
        this.EW.EW(ew, this.bTk);
        com.bytedance.sdk.component.bTk.EW.lc.EW.oIF(ew);
    }

    private void EW(List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list, String str) {
        EW(str);
        EW(list, false, str);
        AJB();
    }

    private void EW(List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.bTk.EW.lc.EW.EW(list, this.oA.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.bTk.EW.lc.EW.lc()) {
                com.bytedance.sdk.component.bTk.EW.Zd.EW ew = list.get(0);
                if (ew != null) {
                    if (ew.oA() == 1) {
                        EW(list, "highPriority");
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
                        EW(list, "stats");
                        return;
                    } else if (ew.Zd() == 3) {
                        EW(list, "adType_v3");
                        return;
                    } else if (ew.Zd() == 2) {
                        EW(list, "other");
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            EW(list, "batchRead");
            return;
        }
        seu();
    }

    private void NP(List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list, final boolean z, final long j) {
        this.ypP.incrementAndGet();
        com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.sq(), 1);
        try {
            HashMap hashMap = new HashMap();
            Iterator<com.bytedance.sdk.component.bTk.EW.Zd.EW> it2 = list.iterator();
            while (it2.hasNext()) {
                com.bytedance.sdk.component.bTk.EW.Zd.EW next = it2.next();
                int AJB = next == null ? 0 : next.AJB();
                if (hashMap.get(Integer.valueOf(AJB)) == null) {
                    hashMap.put(Integer.valueOf(AJB), new ArrayList());
                }
                ((List) hashMap.get(Integer.valueOf(AJB))).add(next);
            }
            for (Integer num : hashMap.keySet()) {
                if (num.intValue() != 0 && dZO.oIF().lc() != null && dZO.oIF().lc().get(num) != null) {
                    dZO.oIF().lc().get(num).EW(list, new com.bytedance.sdk.component.bTk.EW.NP.NP() { // from class: com.bytedance.sdk.component.bTk.EW.NP.lc.lc.3
                        @Override // com.bytedance.sdk.component.bTk.EW.NP.NP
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
                this.Zd.EW(list, new com.bytedance.sdk.component.bTk.EW.NP.NP() { // from class: com.bytedance.sdk.component.bTk.EW.NP.lc.lc.2
                    @Override // com.bytedance.sdk.component.bTk.EW.NP.NP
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
            e.getMessage();
            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.vWG(), 1);
            this.ypP.decrementAndGet();
        }
    }

    private void EW(String str) {
        if (this.dms.hasMessages(11)) {
            this.dms.removeMessages(11);
        }
        if (this.Wd.size() != 0) {
            ArrayList arrayList = new ArrayList(this.Wd);
            this.Wd.clear();
            EW((List<com.bytedance.sdk.component.bTk.EW.Zd.EW>) arrayList, false, "before_".concat(String.valueOf(str)));
            AJB();
            arrayList.size();
        }
    }

    private void EW(List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list, boolean z, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.bTk.EW.lc.EW.EW(list, this.bTk, str);
        com.bytedance.sdk.component.bTk.EW.NP.lc dZO = dZO.oIF().dZO();
        this.Zd = dZO;
        if (dZO != null) {
            NP(list, z, currentTimeMillis);
        } else {
            EW(list, z, currentTimeMillis);
        }
    }

    private void EW(final List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list, final boolean z, final long j) {
        oA PS2 = dZO.oIF().PS();
        if (PS2 != null) {
            Executor oA = PS2.oA();
            if (list.get(0).oA() == 1) {
                oA = PS2.Zd();
            }
            if (oA == null) {
                return;
            }
            this.ypP.incrementAndGet();
            oA.execute(new com.bytedance.sdk.component.bTk.EW.oA.oA("csj_log_upload") { // from class: com.bytedance.sdk.component.bTk.EW.NP.lc.lc.1
                @Override // java.lang.Runnable
                public void run() {
                    lc lcVar = lc.this;
                    lcVar.EW(list, z, j, lcVar.bTk);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list, boolean z, long j, int i) {
        NP EW;
        try {
            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.sq(), 1);
            if (list.get(0).Zd() == 0) {
                EW = dZO.oA().EW(list);
                EW(EW, list);
                if (EW != null) {
                    com.bytedance.sdk.component.bTk.EW.lc.EW.EW(list, EW.Zd);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (com.bytedance.sdk.component.bTk.EW.Zd.EW ew : list) {
                        jSONArray.put(ew.oIF());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e) {
                    e.getMessage();
                }
                EW = dZO.oA().EW(jSONObject);
            }
            NP np = EW;
            this.ypP.decrementAndGet();
            EW(z, np, list, j);
        } catch (Throwable th) {
            th.getMessage();
            com.bytedance.sdk.component.bTk.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.EW.NP.Zd.Zd.vWG(), 1);
            this.ypP.decrementAndGet();
        }
    }

    private void EW(NP np, List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list) {
        if (np == null || !np.EW) {
            return;
        }
        List<Object> EW = com.bytedance.sdk.component.bTk.EW.NP.EW();
        if (list == null || EW == null || EW.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.bTk.EW.Zd.EW ew : list) {
            if (ew.oA() == 1) {
                com.bytedance.sdk.component.bTk.EW.lc.EW.EW(ew);
                com.bytedance.sdk.component.bTk.EW.lc.EW.oA(ew);
                Iterator<Object> it2 = EW.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(boolean z, NP np, List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list, long j) {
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
            list.size();
            this.ypP.get();
        }
        EW(i2, list, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e8 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x0005, B:8:0x000b, B:55:0x00e4, B:57:0x00e8, B:58:0x00ed, B:18:0x0030, B:20:0x003e, B:24:0x0043, B:26:0x0050, B:28:0x0052, B:30:0x0060, B:31:0x0065, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x0080, B:39:0x0085, B:41:0x008d, B:42:0x0092, B:43:0x00af, B:45:0x00bd, B:47:0x00bf, B:49:0x00cc, B:51:0x00ce, B:53:0x00dc, B:54:0x00e1, B:61:0x00f4), top: B:65:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(int r6, java.util.List<com.bytedance.sdk.component.bTk.EW.Zd.EW> r7, long r8) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTk.EW.NP.lc.lc.EW(int, java.util.List, long):void");
    }

    public void EW(int i, long j) {
        if (this.dms == null) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = i;
        if (i == 2) {
            this.dms.sendMessageDelayed(obtain, (((this.Jjt.incrementAndGet() - 1) % 4) + 1) * j);
        } else if (i == 3) {
            this.dms.sendMessageDelayed(obtain, (((this.Mw.incrementAndGet() - 1) % 4) + 1) * j);
        }
    }
}
