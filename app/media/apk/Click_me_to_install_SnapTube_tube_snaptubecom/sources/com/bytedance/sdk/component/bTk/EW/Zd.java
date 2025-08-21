package com.bytedance.sdk.component.bTk.EW;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.PS;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class Zd {
    public static final Zd EW = new Zd();

    private boolean Zd() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    public void lc() {
        dZO.oIF().ypP();
    }

    private void NP(EW ew, Context context) {
        lc.EW(context, "context == null");
        lc.EW(ew, "AdLogConfig == null");
        lc.EW(ew.Zd(), "AdLogDepend ==null");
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
        dZO.oIF().EW(ew.EW() == null ? com.bytedance.sdk.component.bTk.EW.EW.EW.oA.EW : ew.EW());
        dZO.oIF().NP(ew.YB());
        dZO.oIF().EW(ew.Zd());
        dZO.oIF().EW(ew.lc());
        dZO.oIF().EW(ew.oA());
        com.bytedance.sdk.component.bTk.EW.NP.lc.lc.EW(ew.dms());
        com.bytedance.sdk.component.bTk.EW.NP.lc.lc.NP(ew.ypP());
        EW(ew);
    }

    public void NP() {
        final oA PS = dZO.oIF().PS();
        if (PS == null || dZO.oIF().bTk() == null || PS.Zd() == null) {
            return;
        }
        if (dZO.oIF().NP()) {
            if (EW(dZO.oIF().bTk(), PS)) {
                dZO.oIF().YB();
                return;
            } else if (Zd()) {
                PS.Zd().execute(new com.bytedance.sdk.component.bTk.EW.oA.oA("stop") { // from class: com.bytedance.sdk.component.bTk.EW.Zd.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Zd.this.NP(PS.bTk());
                    }
                });
                return;
            } else {
                NP(PS.bTk());
                return;
            }
        }
        dZO.oIF().YB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(int i) {
        if (i == 0) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.EW.NP();
        } else if (i == 1) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.NP.NP();
        }
    }

    private void NP(final com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        final oA PS = dZO.oIF().PS();
        if (ew == null || PS == null || dZO.oIF().bTk() == null || PS.Zd() == null) {
            return;
        }
        if (dZO.oIF().NP()) {
            if (EW(dZO.oIF().bTk(), PS)) {
                dZO.oIF().EW(ew);
                return;
            }
            Zd();
            if (Zd()) {
                PS.Zd().execute(new com.bytedance.sdk.component.bTk.EW.oA.oA("dispatchEvent") { // from class: com.bytedance.sdk.component.bTk.EW.Zd.4
                    @Override // java.lang.Runnable
                    public void run() {
                        Zd.this.EW(ew, PS.bTk());
                    }
                });
                return;
            } else {
                EW(ew, PS.bTk());
                return;
            }
        }
        dZO.oIF().EW(ew);
    }

    private void EW(EW ew) {
        Executor oA;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.bTk.EW.lc.EW.NP()) {
            com.bytedance.sdk.component.bTk.EW.lc.EW.EW();
            return;
        }
        oA Zd = ew.Zd();
        if (Zd == null || !com.bytedance.sdk.component.bTk.EW.lc.EW.NP() || (oA = Zd.oA()) == null) {
            return;
        }
        oA.execute(new Runnable() { // from class: com.bytedance.sdk.component.bTk.EW.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.bTk.EW.lc.EW.EW();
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
            return oAVar.Wd();
        }
        try {
            return PS.EW(context);
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    public void EW() {
        final oA PS = dZO.oIF().PS();
        if (PS == null || dZO.oIF().bTk() == null || PS.Zd() == null) {
            return;
        }
        if (dZO.oIF().NP()) {
            if (EW(dZO.oIF().bTk(), PS)) {
                dZO.oIF().seu();
                return;
            } else if (Zd()) {
                PS.Zd().execute(new com.bytedance.sdk.component.bTk.EW.oA.oA("start") { // from class: com.bytedance.sdk.component.bTk.EW.Zd.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Zd.this.EW(PS.bTk());
                    }
                });
                return;
            } else {
                EW(PS.bTk());
                return;
            }
        }
        dZO.oIF().seu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(int i) {
        if (i == 0) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.EW.EW();
        } else if (i == 1) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.NP.EW();
        }
    }

    public void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        NP(ew);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew, int i) {
        if (i == 0) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.EW.EW(ew);
        } else if (i == 1) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.NP.EW(ew);
        }
    }

    public void EW(final String str, final List<String> list, final boolean z, Map<String, String> map, final int i, final String str2) {
        final oA PS = dZO.oIF().PS();
        if (PS == null || dZO.oIF().bTk() == null || PS.Zd() == null) {
            return;
        }
        if (PS.dZO()) {
            if (PS.bTk() == 1) {
                if (list == null || list.isEmpty()) {
                    return;
                }
            } else if (PS.bTk() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
                return;
            }
            if (dZO.oIF().NP() && !EW(dZO.oIF().bTk(), PS)) {
                if (Zd()) {
                    PS.Zd().execute(new com.bytedance.sdk.component.bTk.EW.oA.oA("trackFailed") { // from class: com.bytedance.sdk.component.bTk.EW.Zd.5
                        @Override // java.lang.Runnable
                        public void run() {
                            Zd.this.EW(str, list, z, PS.bTk(), i, str2);
                        }
                    });
                    return;
                } else {
                    EW(str, list, z, PS.bTk(), i, str2);
                    return;
                }
            }
            dZO.oIF().EW(str, list, z, map, i, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, List<String> list, boolean z, int i, int i2, String str2) {
        if (i == 0) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.EW.EW(str, list, z);
        } else if (i == 1) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.NP.EW(str, list, z, i2, str2);
        }
    }

    public void EW(final String str, final boolean z) {
        final oA PS = dZO.oIF().PS();
        if (PS == null || dZO.oIF().bTk() == null || PS.Zd() == null || !PS.dZO()) {
            return;
        }
        if (PS.bTk() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (dZO.oIF().NP() && !EW(dZO.oIF().bTk(), PS)) {
            if (Zd()) {
                PS.Zd().execute(new com.bytedance.sdk.component.bTk.EW.oA.oA("trackFailed") { // from class: com.bytedance.sdk.component.bTk.EW.Zd.6
                    @Override // java.lang.Runnable
                    public void run() {
                        Zd.this.EW(str, PS.bTk(), z);
                    }
                });
                return;
            } else {
                EW(str, PS.bTk(), z);
                return;
            }
        }
        dZO.oIF().EW(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, int i, boolean z) {
        if (i == 0) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.EW.EW(str);
        } else if (i == 1) {
            com.bytedance.sdk.component.bTk.EW.NP.NP.NP.EW(str, z);
        }
    }
}
