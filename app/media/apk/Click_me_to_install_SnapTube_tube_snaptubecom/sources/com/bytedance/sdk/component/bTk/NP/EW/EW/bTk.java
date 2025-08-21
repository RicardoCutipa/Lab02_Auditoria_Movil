package com.bytedance.sdk.component.bTk.NP.EW.EW;

import com.bytedance.sdk.component.bTk.NP.EW.EW.NP.oIF;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import java.util.List;
import java.util.Queue;
/* loaded from: classes.dex */
public class bTk implements Zd {
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW AJB;
    oA EW = dZO.oIF().Zd();
    private com.bytedance.sdk.component.bTk.NP.EW.EW.NP.oA NP;
    private Queue<String> Wd;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW YB;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.NP.NP Zd;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.NP.lc bTk;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW dZO;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW dms;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.NP.EW lc;
    private oIF oA;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.NP.bTk oIF;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW seu;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ypP;

    public bTk(Queue<String> queue) {
        this.Wd = queue;
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ypP = dZO.oIF().ypP();
            this.dZO = ypP;
            this.NP = new com.bytedance.sdk.component.bTk.NP.EW.EW.NP.oA(ypP, queue);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA()) {
            if (dZO.oIF().AJB() != null) {
                this.AJB = dZO.oIF().AJB();
            } else {
                this.AJB = dZO.oIF().dms();
            }
            this.Zd = new com.bytedance.sdk.component.bTk.NP.EW.EW.NP.NP(this.AJB, queue);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW dms = dZO.oIF().dms();
            this.seu = dms;
            this.lc = new com.bytedance.sdk.component.bTk.NP.EW.EW.NP.EW(dms, queue);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW dms2 = dZO.oIF().dms();
            this.YB = dms2;
            this.oA = new oIF(dms2, queue);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW Wd = dZO.oIF().Wd();
            this.ypP = Wd;
            this.bTk = new com.bytedance.sdk.component.bTk.NP.EW.EW.NP.lc(Wd, queue);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW Jjt = dZO.oIF().Jjt();
            this.dms = Jjt;
            this.oIF = new com.bytedance.sdk.component.bTk.NP.EW.EW.NP.bTk(Jjt, queue);
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public void EW(int i, long j) {
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew, int i) {
        try {
            byte Zd = ew.Zd();
            byte oA = ew.oA();
            if (Zd == 0 && oA == 1 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW()) {
                this.NP.EW(ew);
            } else if (Zd == 3 && oA == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA()) {
                this.Zd.EW(ew);
            } else if (Zd == 0 && oA == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP()) {
                this.lc.EW(ew);
            } else if (Zd == 1 && oA == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc()) {
                this.oA.EW(ew);
            } else if (Zd == 1 && oA == 3 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd()) {
                this.bTk.EW(ew);
            } else if (Zd == 2 && oA == 3 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk()) {
                this.oIF.EW(ew);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public void EW(int i, List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew = list.get(0);
        byte oA = ew.oA();
        byte Zd = ew.Zd();
        if (Zd == 0 && oA == 1 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW()) {
            this.NP.EW(i, list);
        } else if (Zd == 3 && oA == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA()) {
            this.Zd.EW(i, list);
        } else if (Zd == 0 && oA == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP()) {
            this.lc.EW(i, list);
        } else if (Zd == 1 && oA == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc()) {
            this.oA.EW(i, list);
        } else if (Zd == 1 && oA == 3 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd()) {
            this.bTk.EW(i, list);
        } else if (Zd == 2 && oA == 3 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk()) {
            this.oIF.EW(i, list);
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW(int i, int i2, List<String> list) {
        List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW;
        List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW2;
        List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW3;
        List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW4;
        List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW5;
        List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW6;
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW() && this.NP.NP(i, i2) && (EW6 = this.NP.EW(i, i2)) != null && EW6.size() != 0) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.UtC(), 1);
            return EW6;
        } else if (!com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA() || !this.Zd.NP(i, i2) || (EW5 = this.Zd.EW(i, i2)) == null || EW5.size() == 0) {
            if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP() && this.lc.NP(i, i2) && (EW4 = this.lc.EW(i, i2)) != null && EW4.size() != 0) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.du(), 1);
                return EW4;
            } else if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc() && this.oA.NP(i, i2) && (EW3 = this.oA.EW(i, i2)) != null && EW3.size() != 0) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.fg(), 1);
                return EW3;
            } else if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd() && this.bTk.NP(i, i2) && (EW2 = this.bTk.EW(i, i2)) != null && EW2.size() != 0) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.phC(), 1);
                return EW2;
            } else if (!com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk() || !this.oIF.NP(i, i2) || (EW = this.oIF.EW(i, i2)) == null || EW.size() == 0) {
                return null;
            } else {
                return EW;
            }
        } else {
            return EW5;
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public boolean EW(int i, boolean z) {
        com.bytedance.sdk.component.bTk.NP.EW.EW.NP.bTk btk;
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew;
        com.bytedance.sdk.component.bTk.NP.EW.EW.NP.lc lcVar;
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew2;
        oIF oif;
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew3;
        com.bytedance.sdk.component.bTk.NP.EW.EW.NP.EW ew4;
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew5;
        com.bytedance.sdk.component.bTk.NP.EW.EW.NP.NP np;
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew6;
        com.bytedance.sdk.component.bTk.NP.EW.EW.NP.oA oAVar;
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew7;
        if (!com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW() || (oAVar = this.NP) == null || (ew7 = this.dZO) == null || !oAVar.NP(i, ew7.EW())) {
            if (!com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA() || (np = this.Zd) == null || (ew6 = this.AJB) == null || !np.NP(i, ew6.EW())) {
                if (!com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP() || (ew4 = this.lc) == null || (ew5 = this.seu) == null || !ew4.NP(i, ew5.EW())) {
                    if (!com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc() || (oif = this.oA) == null || (ew3 = this.YB) == null || !oif.NP(i, ew3.EW())) {
                        if (!com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd() || (lcVar = this.bTk) == null || (ew2 = this.ypP) == null || !lcVar.NP(i, ew2.EW())) {
                            return com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk() && (btk = this.oIF) != null && (ew = this.dms) != null && btk.NP(i, ew.EW());
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
