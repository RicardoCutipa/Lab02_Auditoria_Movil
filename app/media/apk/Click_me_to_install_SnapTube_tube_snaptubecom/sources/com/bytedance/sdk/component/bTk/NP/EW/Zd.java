package com.bytedance.sdk.component.bTk.NP.EW;

import android.content.Context;
import android.os.Looper;
import com.bytedance.sdk.component.utils.PS;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class Zd {
    public static final Zd EW = new Zd();

    private void NP(EW ew, Context context) {
        lc.EW(context, "context == null");
        lc.EW(ew, "AdLogConfig == null");
        lc.EW(ew.Zd(), "AdLogDepend ==null");
    }

    private boolean lc() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    public void EW(EW ew, Context context) {
        NP(ew, context);
        dZO.oIF().EW(context);
        dZO.oIF().EW(ew.AJB());
        dZO.oIF().NP(ew.oIF());
        dZO.oIF().lc(ew.dZO());
        dZO.oIF().EW(ew.NP());
        dZO.oIF().Zd(ew.seu());
        dZO.oIF().oA(ew.bTk());
        dZO.oIF().EW(ew.EW() == null ? com.bytedance.sdk.component.bTk.NP.EW.EW.EW.oA.EW : ew.EW());
        dZO.oIF().NP(ew.YB());
        dZO.oIF().EW(ew.Zd());
        dZO.oIF().EW(ew.lc());
        dZO.oIF().EW(ew.oA());
        com.bytedance.sdk.component.bTk.NP.EW.NP.lc.lc.EW(ew.dms());
        com.bytedance.sdk.component.bTk.NP.EW.NP.lc.lc.NP(ew.ypP());
        EW(ew);
    }

    private void NP(final com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew) {
        final oA Mw = dZO.oIF().Mw();
        if (ew == null || Mw == null || dZO.oIF().bTk() == null || Mw.Zd() == null) {
            return;
        }
        if (dZO.oIF().NP()) {
            boolean EW2 = EW(dZO.oIF().bTk(), Mw);
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("dispatchEvent mainProcess:".concat(String.valueOf(EW2)));
            if (EW2) {
                dZO.oIF().EW(ew);
                return;
            }
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("sub thread dispatch:" + lc());
            if (lc()) {
                Mw.Zd().execute(new com.bytedance.sdk.component.bTk.NP.EW.oA.lc("dispatchEvent") { // from class: com.bytedance.sdk.component.bTk.NP.EW.Zd.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Zd.this.EW(ew, Mw.bTk());
                    }
                });
                return;
            } else {
                EW(ew, Mw.bTk());
                return;
            }
        }
        dZO.oIF().EW(ew);
    }

    public void NP() {
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("flushMemoryAndDB");
        dZO.oIF().YB();
    }

    private void EW(EW ew) {
        Executor oA;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.bTk.NP.EW.lc.EW.NP()) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW();
            return;
        }
        oA Zd = ew.Zd();
        if (Zd == null || !com.bytedance.sdk.component.bTk.NP.EW.lc.EW.NP() || (oA = Zd.oA()) == null) {
            return;
        }
        oA.execute(new Runnable() { // from class: com.bytedance.sdk.component.bTk.NP.EW.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW();
            }
        });
    }

    public void EW(boolean z) {
        dZO.oIF().EW(z);
    }

    private boolean EW(Context context, oA oAVar) {
        if (context == null || oAVar == null) {
            return false;
        }
        if (oAVar.bTk() == 2) {
            return true;
        }
        if (oAVar.bTk() == 1) {
            return oAVar.AJB();
        }
        try {
            return PS.EW(context);
        } catch (Throwable th) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd(th.getMessage());
            return true;
        }
    }

    public void EW() {
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("EventMultiUtils start");
        final oA Mw = dZO.oIF().Mw();
        if (Mw == null || dZO.oIF().bTk() == null || Mw.Zd() == null) {
            return;
        }
        if (dZO.oIF().NP()) {
            if (EW(dZO.oIF().bTk(), Mw)) {
                dZO.oIF().seu();
                return;
            } else if (lc()) {
                Mw.Zd().execute(new com.bytedance.sdk.component.bTk.NP.EW.oA.lc("start") { // from class: com.bytedance.sdk.component.bTk.NP.EW.Zd.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("TTExecutor start");
                        Zd.this.EW(Mw.bTk());
                    }
                });
                return;
            } else {
                EW(Mw.bTk());
                return;
            }
        }
        dZO.oIF().seu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(int i) {
        if (i == 0) {
            com.bytedance.sdk.component.bTk.NP.EW.NP.NP.EW.EW();
        } else if (i == 1) {
            com.bytedance.sdk.component.bTk.NP.EW.NP.NP.NP.EW();
        }
    }

    public void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew) {
        NP(ew);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew, int i) {
        if (i == 0) {
            com.bytedance.sdk.component.bTk.NP.EW.NP.NP.EW.EW(ew);
        } else if (i == 1) {
            com.bytedance.sdk.component.bTk.NP.EW.NP.NP.NP.EW(ew);
        }
    }
}
