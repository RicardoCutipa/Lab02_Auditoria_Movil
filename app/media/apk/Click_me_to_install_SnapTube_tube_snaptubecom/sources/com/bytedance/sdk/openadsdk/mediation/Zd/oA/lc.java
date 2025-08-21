package com.bytedance.sdk.openadsdk.mediation.Zd.oA;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP;
import com.bytedance.sdk.openadsdk.mediation.YB.Wd;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.seu;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.ypP;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public abstract class lc {
    protected boolean AJB;
    protected List<YB> DF;
    protected List<Integer> Jjt;
    protected int Ps;
    protected com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP XiW;
    protected boolean YB;
    protected com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA Zd;
    protected String bTk;
    protected com.bytedance.sdk.openadsdk.mediation.NP.lc dZO;
    protected Map<Integer, List<Jjt>> oA;
    protected Handler oIF;
    protected double seu;
    private List<com.bytedance.sdk.openadsdk.mediation.lc.lc> xW;
    protected boolean ypP;
    protected final AtomicBoolean EW = new AtomicBoolean(false);
    protected final AtomicBoolean NP = new AtomicBoolean(false);
    protected final AtomicBoolean lc = new AtomicBoolean(false);
    protected int dms = -1;
    protected final List<Jjt> Wd = new CopyOnWriteArrayList();
    protected List<com.bytedance.sdk.openadsdk.mediation.lc.lc> Mw = new CopyOnWriteArrayList();
    protected List<com.bytedance.sdk.openadsdk.mediation.lc.lc> PS = new CopyOnWriteArrayList();
    protected final List<com.bytedance.sdk.openadsdk.mediation.lc.lc> UtC = new CopyOnWriteArrayList();
    protected List<com.bytedance.sdk.openadsdk.mediation.lc.lc> du = new CopyOnWriteArrayList();
    protected Map<String, Object> fg = new HashMap();
    protected dZO phC = new dZO();
    protected AtomicBoolean rHn = new AtomicBoolean(false);
    protected boolean fH = true;
    protected ypP rkJ = new ypP();
    protected final AtomicBoolean PVN = new AtomicBoolean(false);
    protected boolean MsH = false;
    protected int KW = 0;
    protected Map<String, com.bytedance.sdk.openadsdk.mediation.EW.oA> nY = new ConcurrentHashMap();
    protected final com.bytedance.sdk.openadsdk.mediation.Zd.EW.NP MP = new com.bytedance.sdk.openadsdk.mediation.Zd.EW.NP();

    private void lc(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2;
        if (lcVar != null && (lcVar2 = this.dZO) != null && lcVar2.oIF() && !lcVar.kso() && !lcVar.qcH()) {
            lcVar.Uo();
        }
    }

    public void AJB() {
        ypP ypp = this.rkJ;
        if (ypp != null) {
            ypp.NP = 2;
        }
    }

    public List<com.bytedance.sdk.openadsdk.mediation.lc.lc> DF() {
        ArrayList arrayList = new ArrayList();
        if (!rHn.EW(this.du)) {
            arrayList.addAll(this.du);
        }
        oIF.EW(arrayList, oIF.EW());
        return arrayList;
    }

    abstract void EW(int i, boolean z);

    public void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
    }

    public abstract boolean EW(Jjt jjt, int i);

    public List<Jjt> Jjt() {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.WDI() != null && this.Zd.WDI().size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (Jjt jjt : this.Zd.WDI()) {
                if (jjt != null && jjt.PS() == 100) {
                    arrayList.add(jjt);
                }
            }
            return arrayList;
        }
        return null;
    }

    public List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW() {
        ArrayList arrayList = new ArrayList();
        if (!rHn.EW(this.du)) {
            arrayList.addAll(this.du);
        }
        if (!rHn.EW(this.Mw)) {
            arrayList.addAll(this.Mw);
        }
        if (!rHn.EW(this.PS)) {
            arrayList.addAll(this.PS);
        }
        oIF.EW(arrayList, oIF.EW());
        if (!rHn.EW(this.UtC)) {
            arrayList.addAll(0, this.UtC);
        }
        return arrayList;
    }

    public int MP() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.dZO;
        if (lcVar == null) {
            return 1;
        }
        return lcVar.phC();
    }

    public String MsH() {
        if (this.xW == null) {
            this.xW = KW();
        }
        if (this.xW.size() == 0) {
            return "";
        }
        return this.xW.get(0).ds();
    }

    public List<Jjt> Mw() {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.WDI() != null && this.Zd.WDI().size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (Jjt jjt : this.Zd.WDI()) {
                if (jjt != null && !jjt.jio() && (jjt.PS() == 1 || jjt.PS() == 3)) {
                    arrayList.add(jjt);
                }
            }
            return arrayList;
        }
        return null;
    }

    public abstract void NP(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk);

    public abstract void NP(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.NP.EW ew);

    @JProtect
    public boolean NP(String str) {
        if (!TextUtils.isEmpty(str) && PS() && phC()) {
            for (Jjt jjt : this.Wd) {
                if (str.equals(jjt.Mw())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean PS() {
        return this.AJB;
    }

    public String PVN() {
        if (this.xW == null) {
            this.xW = KW();
        }
        if (this.xW.size() == 0) {
            return "";
        }
        return this.xW.get(0).oKG();
    }

    @JProtect
    public void Ps() {
        ypP ypp;
        if (PS() && (ypp = this.rkJ) != null && !TextUtils.isEmpty(ypp.EW)) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : this.UtC) {
                lcVar.NP("server_bidding_extra", this.rkJ.EW);
            }
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : this.PS) {
                lcVar2.NP("server_bidding_extra", this.rkJ.EW);
            }
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : this.Mw) {
                lcVar3.NP("server_bidding_extra", this.rkJ.EW);
            }
        }
    }

    public abstract void Uo();

    public boolean UtC() {
        return this.YB;
    }

    public boolean WDI() {
        if (this.UtC.size() + this.Mw.size() >= MP()) {
            return true;
        }
        return false;
    }

    public void Wd() {
        if (WDI()) {
            if (this.UtC.size() >= MP()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "throw successful recovery_P -layer pool ads satisfied the quantity, returned directly ...");
                Uo();
                return;
            }
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : this.Mw) {
                if (EW(lcVar) && dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "throw successful recovery _ advertisements in the ordinary layer pool meet the quantity, and meet the return conditions of Client Bidding, give successful callbacks, return directly ...... ");
                    Uo();
                    return;
                }
            }
        }
    }

    public String XiW() {
        if (this.xW == null) {
            this.xW = KW();
        }
        if (this.xW.size() == 0) {
            return "undefined";
        }
        return this.xW.get(0).Dz();
    }

    public String YB() {
        ypP ypp = this.rkJ;
        if (ypp != null) {
            return ypp.lc;
        }
        return null;
    }

    public boolean dms() {
        if (!UtC() || this.PVN.get() || this.phC.NP() == 0) {
            return true;
        }
        return false;
    }

    public boolean du() {
        return this.ypP;
    }

    public String fH() {
        return this.bTk;
    }

    public boolean fg() {
        if (this.dms > 0) {
            return true;
        }
        return false;
    }

    public boolean jio() {
        if (this.UtC.size() == 0 && this.Mw.size() == 0 && this.PS.size() == 0 && this.du.size() == 0) {
            return false;
        }
        return true;
    }

    public boolean k_() {
        return false;
    }

    public int l_() {
        return -1;
    }

    public List<com.bytedance.sdk.openadsdk.mediation.lc.lc> nY() {
        ArrayList arrayList = new ArrayList();
        if (!rHn.EW(this.Mw)) {
            arrayList.addAll(this.Mw);
        }
        if (!rHn.EW(this.PS)) {
            arrayList.addAll(this.PS);
        }
        oIF.EW(arrayList, oIF.EW());
        return arrayList;
    }

    public boolean phC() {
        if (this.dms == 1) {
            return true;
        }
        return false;
    }

    public String qcH() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.dZO;
        if (lcVar == null) {
            return "";
        }
        return lcVar.qcH();
    }

    public String rHn() {
        ypP ypp = this.rkJ;
        if (ypp == null) {
            return null;
        }
        return ypp.EW;
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.Zd rkJ() {
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW;
        if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().MsH() || (KW = KW()) == null || KW.size() == 0) {
            return null;
        }
        return com.bytedance.sdk.openadsdk.mediation.YB.YB.EW(KW.get(0), false);
    }

    public int seu() {
        ypP ypp = this.rkJ;
        if (ypp != null) {
            return ypp.NP;
        }
        return 0;
    }

    public void uZU() {
        if (k_() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().NP(this.bTk, seu()) == 3) {
            int i = 0;
            int i2 = 0;
            for (List<Jjt> list : this.oA.values()) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    Jjt jjt = list.get(size);
                    if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW.EW(jjt.Mw())) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, "ignore shown ad ", jjt.Mw(), "for preL V3");
                        list.remove(jjt);
                    }
                    int PS = jjt.PS();
                    if (PS == 2) {
                        i++;
                    } else if (PS == 1 || PS == 3) {
                        i2++;
                    }
                }
            }
            for (Map.Entry<Integer, List<Jjt>> entry : this.oA.entrySet()) {
                Integer key = entry.getKey();
                if (entry.getValue().isEmpty()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, "ignore level", key, "for preL V3");
                    this.Jjt.remove(key);
                }
            }
            if (this.Jjt.isEmpty()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "no config after ignore shown ads for preL V3");
                return;
            }
            if (i == 0) {
                this.AJB = false;
            }
            if (i2 == 0) {
                this.YB = false;
            }
        }
    }

    public abstract void vWG();

    public boolean xW() {
        if (this.UtC.size() >= MP()) {
            return true;
        }
        return false;
    }

    public void ypP() {
        EW(0, false);
        Wd();
    }

    public void EW(String str) {
        ypP ypp = this.rkJ;
        if (ypp != null) {
            ypp.lc = str;
        }
    }

    @JProtect
    public void EW(Context context, final com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, final List<Jjt> list, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA oAVar = new com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA();
        this.dms = 0;
        ypP ypp = this.rkJ;
        if (ypp != null) {
            ypp.Zd = true;
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.NP.NP np = new com.bytedance.sdk.openadsdk.mediation.Zd.NP.NP();
        np.EW = lcVar;
        np.NP = list;
        np.Zd = this.Zd;
        np.bTk = z;
        np.oA = lcVar != null ? lcVar.kso() : 1;
        oAVar.EW(this.nY, context, np, new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc.1
            @Override // com.bytedance.sdk.openadsdk.mediation.Zd.NP.Zd.EW
            public void EW(com.bytedance.sdk.openadsdk.mediation.Zd.NP.EW ew, seu seuVar) {
                lc.this.EW(lcVar, list, ew, seuVar);
            }
        });
    }

    public void NP(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        ArrayList<com.bytedance.sdk.openadsdk.mediation.lc.lc> arrayList = new ArrayList();
        arrayList.addAll(list);
        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : arrayList) {
            lc(lcVar);
        }
        if (this.PS.size() == 0) {
            return;
        }
        ArrayList<com.bytedance.sdk.openadsdk.mediation.lc.lc> arrayList2 = new ArrayList();
        arrayList2.addAll(this.PS);
        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : arrayList2) {
            Iterator<com.bytedance.sdk.openadsdk.mediation.lc.lc> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    EW(lcVar2, NP.EW.LOW_PRICE);
                    break;
                }
                com.bytedance.sdk.openadsdk.mediation.lc.lc next = it2.next();
                if (next == null || lcVar2 == null || next != lcVar2) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, List<Jjt> list, com.bytedance.sdk.openadsdk.mediation.Zd.NP.EW ew, seu seuVar) {
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list4;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list5;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list6;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list7;
        if (this.rkJ != null && ew != null && !TextUtils.isEmpty(ew.lc)) {
            this.rkJ.EW = ew.lc;
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        String jio = oAVar != null ? oAVar.jio() : null;
        if (ew != null) {
            this.DF = ew.seu;
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar, ew.oA, ew.bTk, jio, ew.lc, this.phC.EW() ? 1 : 0, ew.oIF, ew.dZO, ew.seu, seuVar);
        }
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.phC.EW((String) null);
            }
        }
        this.phC.EW(0, true);
        if (ew != null && !rHn.EW(ew.EW)) {
            this.dms = 1;
            if (this.EW.get() || this.NP.get()) {
                return;
            }
            Handler handler = this.oIF;
            if (handler != null) {
                handler.removeMessages(4);
                this.oIF.removeMessages(1);
                this.oIF.removeMessages(3);
            }
            this.Wd.clear();
            List<Jjt> list8 = ew.EW;
            if (list8 != null) {
                this.Wd.addAll(list8);
            }
            EW(this.Wd, this.Zd.Zd());
            if (rHn.EW(this.Wd)) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "serverBidding response ......... There is no P layer, and ordinary advertisements have not won ..... directly");
                List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list9 = this.UtC;
                if ((list9 != null && list9.size() > 0) || (((list5 = this.Mw) != null && list5.size() > 0) || (((list6 = this.PS) != null && list6.size() > 0) || ((list7 = this.du) != null && list7.size() > 0)))) {
                    if (!this.YB) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "No client bidding....Successful callback....");
                        Uo();
                    } else if (dms()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "If there is client bidding and the conditions for triggering a successful callback are met, then a successful callback is given....");
                        Uo();
                    }
                } else {
                    NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                }
            } else {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "serverBidding responds back.......Start requesting waterFallConfig from scratch");
                ypP();
            }
        } else {
            this.dms = 2;
            if (this.EW.get() || this.NP.get()) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "serverBidding response failed .........");
            if (!this.phC.EW() && this.phC.oIF()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all ads have been loaded ...");
                List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list10 = this.UtC;
                if ((list10 != null && list10.size() > 0) || (((list2 = this.Mw) != null && list2.size() > 0) || (((list3 = this.PS) != null && list3.size() > 0) || ((list4 = this.du) != null && list4.size() > 0)))) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "exchange's response failed and all advertisements have been loaded, then successfully recovered ...");
                    Uo();
                } else {
                    com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar2 = this.Zd;
                    if (oAVar2 != null && oAVar2.bTk()) {
                        NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(10013, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(10013)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                    } else {
                        NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                    }
                }
            } else {
                Wd();
            }
        }
        if (ew == null || !ew.NP) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc()).EW().NP(1);
    }

    public void NP(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Uo()) {
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar, this.dZO, Wd.EW(Thread.currentThread().getStackTrace()), 2);
        }
    }

    public void NP(int i) {
        ypP ypp = this.rkJ;
        if (ypp != null) {
            ypp.NP = i;
        }
    }

    public boolean EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        Map<Integer, List<Jjt>> map;
        if (lcVar == null || TextUtils.isEmpty(lcVar.rkJ()) || !lcVar.pi() || (map = this.oA) == null) {
            return false;
        }
        List<Jjt> list = map.get(Integer.valueOf(lcVar.XDO()));
        if (rHn.EW(list)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Collections.sort(arrayList);
        return !rHn.NP(arrayList) && lcVar.rkJ().equals(((Jjt) arrayList.get(0)).Mw());
    }

    @JProtect
    public void EW(List<Jjt> list, boolean z) {
        Map<Integer, List<Jjt>> EW;
        this.MP.EW(list);
        if (list == null) {
            list = new ArrayList<>();
        }
        if (z) {
            EW = com.bytedance.sdk.openadsdk.mediation.Zd.NP.lc.NP(list);
        } else {
            EW = com.bytedance.sdk.openadsdk.mediation.Zd.NP.lc.EW(list);
        }
        if (EW == null) {
            EW = new HashMap<>();
        }
        this.oA = EW;
        ArrayList arrayList = new ArrayList();
        this.Jjt = arrayList;
        arrayList.addAll(this.oA.keySet());
        uZU();
        NP.EW(this.Jjt);
        this.phC.NP(this.Jjt);
        this.phC.EW(list, Jjt(), Mw());
        EW(list);
    }

    @JProtect
    public void EW(List<Jjt> list) {
        if (list != null && list.size() != 0) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : this.Mw) {
                Iterator<Jjt> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Ads that have responded: " + lcVar.rkJ() + " are not in the waterFall list of severBidding and need to be removed");
                        this.Mw.remove(lcVar);
                        this.du.add(lcVar);
                        break;
                    }
                    Jjt next = it2.next();
                    if (lcVar == null || next == null || !lcVar.rkJ().equals(next.Mw())) {
                    }
                }
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The advertisements that have responded have been filtered by serverBidding: " + this.Mw.size());
            return;
        }
        this.Mw.clear();
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "There is no winning ordinary advertisement, ordinary advertisements are all filtered out:" + this.Mw.size());
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, NP.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2;
        if (lcVar == null || (lcVar2 = this.dZO) == null || ew == null || !lcVar2.oIF()) {
            return;
        }
        new HashMap().put("bidding_lose_reason", ew);
    }

    public void EW(boolean z, StackTraceElement[] stackTraceElementArr) {
        if (z) {
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW((com.bytedance.sdk.openadsdk.mediation.lc.lc) null, this.dZO, Wd.EW(stackTraceElementArr), 3);
        }
    }
}
