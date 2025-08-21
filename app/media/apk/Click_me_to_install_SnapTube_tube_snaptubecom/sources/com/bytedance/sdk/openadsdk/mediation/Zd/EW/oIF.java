package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class oIF extends oA {
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.NP XN;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.lc xW;

    public oIF(Context context, String str) {
        super(context, str);
    }

    private void bTk(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list) {
        if (list != null && list.size() > 0) {
            ArrayList<com.bytedance.sdk.openadsdk.mediation.lc.lc> arrayList = new ArrayList(list.size());
            arrayList.addAll(list);
            list.clear();
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : arrayList) {
                if (lcVar != null && !lcVar.Jjt() && lcVar.Mw(fH())) {
                    list.add(lcVar);
                }
            }
        }
    }

    @JProtect
    private List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW> kso() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.dZO;
        if (lcVar == null) {
            return null;
        }
        int phC = lcVar.phC();
        bTk(this.UtC);
        bTk(this.PS);
        bTk(this.Mw);
        lc();
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW = KW();
        if (KW.size() >= phC) {
            return EW(KW, phC);
        }
        return EW(KW, phC);
    }

    private void lc() {
        try {
            List<Jjt> XN = XN();
            if (XN != null && XN.size() > 0) {
                for (Jjt jjt : XN) {
                    if (jjt != null) {
                        String Mw = jjt.Mw();
                        if (com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, Mw, seu())) {
                            if (jjt.PS() == 100) {
                                EW(Mw, this.UtC);
                            } else if (jjt.PS() == 0) {
                                EW(Mw, this.Mw);
                            }
                        }
                    }
                }
                com.bytedance.sdk.openadsdk.mediation.Zd.oA.oIF.EW(this.UtC, (Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null);
                com.bytedance.sdk.openadsdk.mediation.Zd.oA.oIF.EW(this.Mw, (Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null);
                com.bytedance.sdk.openadsdk.mediation.Zd.oA.oIF.EW(this.PS, com.bytedance.sdk.openadsdk.mediation.Zd.oA.oIF.EW());
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- sorted ok");
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void Zd() {
        super.Zd();
        this.xW = null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void oA() {
        List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW> kso;
        if (this.xW != null && (kso = kso()) != null && kso.size() > 0) {
            if (com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "The number of ads returned to external developers: sumlist.size =" + kso.size());
            }
            for (com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew : kso) {
                if (ew != null) {
                    if (ew instanceof com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW) {
                        ((com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW) ew).EW(true);
                    }
                    if (ew.dms() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, ew.dZO(), seu())) {
                        EW(ew.NP(), ew.dZO());
                    }
                }
            }
            this.xW.EW(kso);
        }
    }

    private boolean NP(String str, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : list) {
            if (lcVar != null && TextUtils.equals(str, lcVar.rkJ())) {
                return true;
            }
        }
        return false;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF oif, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.lc lcVar2) {
        this.xW = lcVar2;
        EW(lcVar, oif);
    }

    private void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF oif) {
        if (oIF()) {
            this.dZO = lcVar;
            if (lcVar != null) {
                lcVar.Zd(5);
                if (this.dZO.phC() <= 0) {
                    this.dZO.lc(1);
                } else if (this.dZO.phC() > 3) {
                    this.dZO.lc(3);
                }
            }
            this.XiW = oif;
            dZO();
        }
    }

    private void EW(String str, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list) {
        List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> EW;
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar;
        if (NP(str, list) || com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(str, this.dZO, false) != 3 || (EW = com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(str, this.dZO)) == null || EW.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar : EW) {
            if (oAVar != null && (lcVar = oAVar.EW) != null && !lcVar.Jjt() && oAVar.EW.Mw(this.bTk)) {
                list.add(oAVar.EW);
                Zd(oAVar.EW);
            }
        }
    }

    private List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW> EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, int i) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<com.bytedance.sdk.openadsdk.mediation.lc.lc> it2 = list.iterator();
        while (it2.hasNext() && arrayList2.size() < i) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc next = it2.next();
            arrayList.add(next);
            if (com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "");
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk, "show") + "Return to developer for final ad：slotId=" + next.rkJ() + ",slotType:" + next.Yx() + ",cpm=" + next.MsH() + ",advertisement type：" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(next.fH()) + ",ImageMode=" + next.rHn() + ",showSort=" + next.oKp() + ",isExpressAd=" + next.Ps());
            }
            arrayList2.add(new com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW(next, this.dZO, new EW.InterfaceC0181EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.oIF.1
                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW.InterfaceC0181EW
                public void EW() {
                    ((com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA) oIF.this).Yx = true;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW.InterfaceC0181EW
                public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew) {
                    oIF.this.EW(ew, false);
                    oIF.this.EW(ew);
                }
            }));
            it2.remove();
        }
        NP(arrayList);
        return arrayList2;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.lc.lc NP = ew.NP();
        if (NP != null && NP.vWG() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, ew.dZO(), seu())) {
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(ew.dZO(), this.dZO, this.fg, z, this.FEW, this.rkJ, this.kso, this.XiW);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar;
        com.bytedance.sdk.openadsdk.mediation.lc.lc NP = ew.NP();
        if (NP == null || NP.XS() || (oAVar = this.Zd) == null || oAVar.bTk()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().NP(this.kso, this.bTk, seu());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.lc lcVar = this.xW;
        if (lcVar != null) {
            lcVar.EW(ew);
        }
        if (this.KW != 0 || this.MsH || this.XN == null) {
            return;
        }
        this.KW = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        super.EW(list, ew);
        if (!(this.xW instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.Zd) || rHn.EW(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : list) {
            arrayList.add(new com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW(lcVar, this.dZO, new EW.InterfaceC0181EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.oIF.2
                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW.InterfaceC0181EW
                public void EW() {
                    ((com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA) oIF.this).Yx = true;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.dZO.EW.InterfaceC0181EW
                public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew2) {
                    oIF.this.EW(ew2, false);
                }
            }));
        }
    }
}
