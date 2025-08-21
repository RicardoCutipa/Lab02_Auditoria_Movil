package com.bytedance.sdk.component.bTk.NP.EW.EW;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oIF;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class lc implements Zd {
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW AJB;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.Zd EW;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW NP;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW YB;
    private oIF Zd;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oA bTk;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW dZO;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.NP lc;
    private com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.bTk oA;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW oIF;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW seu;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ypP;

    public lc() {
        Context bTk = dZO.oIF().bTk();
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ypP = dZO.oIF().ypP();
            this.oIF = ypP;
            this.EW = new com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.Zd(bTk, ypP);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA()) {
            if (dZO.oIF().AJB() != null) {
                this.seu = dZO.oIF().AJB();
            } else {
                this.seu = dZO.oIF().dms();
            }
            this.lc = new com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.NP(bTk, this.seu);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW dms = dZO.oIF().dms();
            this.dZO = dms;
            this.NP = new com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW(bTk, dms);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW dms2 = dZO.oIF().dms();
            this.AJB = dms2;
            this.Zd = new oIF(bTk, dms2);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW Wd = dZO.oIF().Wd();
            this.YB = Wd;
            this.oA = new com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.bTk(bTk, Wd);
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk()) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW Jjt = dZO.oIF().Jjt();
            this.ypP = Jjt;
            this.bTk = new com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oA(bTk, Jjt);
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew, int i) {
        if (ew == null) {
            return;
        }
        try {
            ew.NP(System.currentTimeMillis());
            if (ew.Zd() == 0 && ew.oA() == 1) {
                if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW()) {
                    this.EW.EW(ew);
                }
            } else if (ew.Zd() == 3 && ew.oA() == 2) {
                if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA()) {
                    this.lc.EW(ew);
                }
            } else if (ew.Zd() == 0 && ew.oA() == 2) {
                if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP()) {
                    this.NP.EW(ew);
                }
            } else if (ew.Zd() == 1 && ew.oA() == 2) {
                if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc()) {
                    this.Zd.EW(ew);
                }
            } else if (ew.Zd() == 1 && ew.oA() == 3) {
                if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd()) {
                    this.oA.EW(ew);
                }
            } else if (ew.Zd() == 2 && ew.oA() == 3 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk()) {
                this.bTk.EW(ew);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.xW(), 1);
        }
    }

    public List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> NP(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew, int i) {
        if (ew.Zd() == 0 && ew.oA() == 1 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW()) {
            if (this.oIF.NP() <= i) {
                return null;
            }
            List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW = this.EW.EW(this.oIF.NP() - i, "_id");
            if (EW != null && EW.size() != 0) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.PVN(), 1);
            }
            return EW;
        }
        if (ew.Zd() == 3 && ew.oA() == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA()) {
            if (this.seu.NP() > i) {
                return this.lc.EW(this.seu.NP() - i, "_id");
            }
        } else if (ew.Zd() == 0 && ew.oA() == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP()) {
            if (this.dZO.NP() > i) {
                List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW2 = this.NP.EW(this.dZO.NP() - i, "_id");
                if (EW2 != null && EW2.size() != 0) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.MsH(), 1);
                }
                return EW2;
            }
        } else if (ew.Zd() == 1 && ew.oA() == 2 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc()) {
            if (this.AJB.NP() > i) {
                List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW3 = this.Zd.EW(this.AJB.NP() - i, "_id");
                if (EW3 != null && EW3.size() != 0) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.KW(), 1);
                }
                return EW3;
            }
        } else if (ew.Zd() == 1 && ew.oA() == 3 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd()) {
            if (this.YB.NP() > i) {
                List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW4 = this.oA.EW(this.YB.NP() - i, "_id");
                if (EW4 != null && EW4.size() != 0) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.nY(), 1);
                }
                return EW4;
            }
        } else if (ew.Zd() == 2 && ew.oA() == 3 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk() && this.ypP.NP() > i) {
            return this.bTk.EW(this.ypP.NP() - i, "_id");
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public void EW(int i, List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("dbCache handleResult start");
        if (list != null && list.size() != 0 && list.get(0) != null) {
            com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew = list.get(0);
            if (i == 200 || i == -1) {
                com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW ew2 = com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd;
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew2.Jd(), list.size());
                if (i != 200) {
                    com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(ew2.ob(), list.size());
                }
                if (ew.Zd() == 0 && ew.oA() == 1) {
                    if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW()) {
                        this.EW.NP(list);
                    }
                } else if (ew.Zd() == 3 && ew.oA() == 2) {
                    if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA()) {
                        this.lc.NP(list);
                    }
                } else if (ew.Zd() == 0 && ew.oA() == 2) {
                    if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP()) {
                        this.NP.NP(list);
                    }
                } else if (ew.Zd() == 1 && ew.oA() == 2) {
                    if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc()) {
                        this.Zd.NP(list);
                    }
                } else if (ew.Zd() == 1 && ew.oA() == 3) {
                    if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd()) {
                        this.oA.NP(list);
                    }
                } else if (ew.Zd() == 2 && ew.oA() == 3 && com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk()) {
                    this.bTk.NP(list);
                }
            }
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("dbCache handleResult end");
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW(int i, int i2, List<String> list) {
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW()) {
            List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW = this.EW.EW("_id");
            if (EW(EW, list)) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("high db get size:" + EW.size());
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.rHn(), 1);
                return EW;
            }
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA()) {
            List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW2 = this.lc.EW("_id");
            if (EW(EW2, list)) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("v3ad db get :" + EW2.size());
                return EW2;
            }
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP()) {
            List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW3 = this.NP.EW("_id");
            if (EW(EW3, list)) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("adevent db get :" + EW3.size());
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.fH(), 1);
                return EW3;
            }
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc()) {
            List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> NP = this.Zd.NP("_id");
            if (EW(NP, list)) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("real stats db get :" + NP.size());
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.rkJ(), 1);
                return NP;
            }
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd()) {
            List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> NP2 = this.oA.NP("_id");
            if (EW(NP2, list)) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("batch db get :" + NP2.size());
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.XiW(), 1);
                return NP2;
            }
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk()) {
            List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> NP3 = this.bTk.NP("_id");
            if (EW(NP3, list)) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("other db get :" + NP3.size());
                return NP3;
            }
            return null;
        }
        return null;
    }

    private boolean EW(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> it2 = list.iterator();
                while (it2.hasNext()) {
                    com.bytedance.sdk.component.bTk.NP.EW.Zd.EW next = it2.next();
                    if (next != null) {
                        String lc = next.lc();
                        if (!TextUtils.isEmpty(lc) && list2.contains(lc)) {
                            it2.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.NP("DBCacheStrategy", "deleteMemList: " + th.getMessage());
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public boolean EW(int i, boolean z) {
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oA oAVar;
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.bTk btk;
        oIF oif;
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW ew;
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.NP np;
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.Zd zd;
        if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW() && (zd = this.EW) != null && zd.EW(i)) {
            com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.Wd(), 1);
            return true;
        } else if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.oA() && (np = this.lc) != null && np.EW(i)) {
            return true;
        } else {
            if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.NP() && (ew = this.NP) != null && ew.EW(i)) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.Jjt(), 1);
                return true;
            } else if (com.bytedance.sdk.component.bTk.NP.EW.NP.EW.lc() && (oif = this.Zd) != null && oif.EW(i)) {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.Mw(), 1);
                return true;
            } else if (!com.bytedance.sdk.component.bTk.NP.EW.NP.EW.Zd() || (btk = this.oA) == null || !btk.EW(i)) {
                return com.bytedance.sdk.component.bTk.NP.EW.NP.EW.bTk() && (oAVar = this.bTk) != null && oAVar.EW(i);
            } else {
                com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.PS(), 1);
                return true;
            }
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.Zd
    public void EW(int i, long j) {
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.Zd zd = this.EW;
        if (zd != null) {
            zd.EW(i, j);
        }
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.NP np = this.lc;
        if (np != null) {
            np.EW(i, j);
        }
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW ew = this.NP;
        if (ew != null) {
            ew.EW(i, j);
        }
        oIF oif = this.Zd;
        if (oif != null) {
            oif.EW(i, j);
        }
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.bTk btk = this.oA;
        if (btk != null) {
            btk.EW(i, j);
        }
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oA oAVar = this.bTk;
        if (oAVar != null) {
            oAVar.EW(i, j);
        }
    }
}
