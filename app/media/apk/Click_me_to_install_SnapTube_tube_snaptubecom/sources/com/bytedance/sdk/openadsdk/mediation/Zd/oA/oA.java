package com.bytedance.sdk.openadsdk.mediation.Zd.oA;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.EW.oA;
import com.bytedance.sdk.openadsdk.mediation.YB.MsH;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.EW.NP;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu;
import com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.ypP;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class oA extends lc implements oA.EW {
    protected NP.lc AVU;
    protected com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk FEW;
    protected com.bytedance.sdk.openadsdk.mediation.lc.lc OfG;
    protected long Uo;
    protected com.bytedance.sdk.openadsdk.mediation.lc.lc XDO;
    private boolean XS;
    protected int eUA;
    protected long jio;
    protected Context kso;
    protected int ob;
    protected com.bytedance.sdk.openadsdk.mediation.EW.NP.oA pi;
    protected com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd qcH;
    protected long uZU;
    protected long vWG;
    private final long xW = 500;
    protected volatile boolean ktR = false;
    protected volatile boolean Yx = false;
    protected volatile boolean oKp = false;
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.EW.oA> QK = new HashMap();
    protected int vx = -1000;
    protected int Zw = -1000;
    protected final AtomicBoolean eZ = new AtomicBoolean(false);
    private ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.NP.NP> gJT = new ConcurrentHashMap<>();
    protected long Jd = 0;
    private long XN = 0;
    private final Map<Integer, List<Jjt>> yh = new HashMap();
    protected boolean ltG = false;
    private final AtomicBoolean Gx = new AtomicBoolean(false);
    protected int sq = 0;
    private final ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Zd> chG = new ConcurrentHashMap<>();
    private final Comparator<Jjt> Dz = new Comparator<Jjt>() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.6
        @Override // java.util.Comparator
        /* renamed from: EW */
        public int compare(Jjt jjt, Jjt jjt2) {
            return jjt.rHn() - jjt2.rHn();
        }
    };
    private final Comparator<Jjt> oKG = new Comparator<Jjt>() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.7
        @Override // java.util.Comparator
        /* renamed from: EW */
        public int compare(Jjt jjt, Jjt jjt2) {
            if (jjt.phC() >= jjt2.phC()) {
                return -1;
            }
            return 1;
        }
    };
    protected final long WDI = SystemClock.elapsedRealtime();

    public oA(Context context, String str) {
        Map<Integer, List<Jjt>> PS;
        this.kso = context;
        this.bTk = str;
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd lc = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc();
        this.qcH = lc;
        if (lc != null) {
            NP(lc.qcH());
            EW(this.qcH.dZO());
            com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA EW = this.qcH.EW(this.bTk);
            this.Zd = EW;
            this.MP.EW(EW);
            oKp();
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && (PS = oAVar.PS()) != null) {
            for (Map.Entry<Integer, List<Jjt>> entry : PS.entrySet()) {
                List<Jjt> value = entry.getValue();
                if (value != null && value.size() > 0 && value.get(0).PS() == 100) {
                    this.yh.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Looper NP = com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP();
        if (NP != null) {
            this.oIF = new Handler(NP) { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    oA.this.EW(message);
                }
            };
        }
    }

    private boolean Dz() {
        if (k_() && l_() == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gx() {
        String str;
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.dZO;
        if ((lcVar != null && lcVar.MsH() == 7) || this.dZO.MsH() == 8) {
            com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2 = this.dZO;
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 = this.XDO;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.XN;
            com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
            if (oAVar != null) {
                str = oAVar.jio();
            } else {
                str = null;
            }
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar2, lcVar3, elapsedRealtime, str);
        }
    }

    private boolean XS() {
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list = this.UtC;
        if (list != null) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : list) {
                if (lcVar.sq()) {
                    return true;
                }
            }
        }
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2 = this.PS;
        if (list2 != null) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : list2) {
                if (lcVar2.sq()) {
                    return true;
                }
            }
        }
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3 = this.Mw;
        if (list3 != null) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : list3) {
                if (lcVar3.sq()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private com.bytedance.sdk.openadsdk.mediation.lc.lc bTk(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list) {
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = null;
        if (list != null && list.size() != 0) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : list) {
                if (lcVar == null || lcVar2.Mw() < lcVar.Mw()) {
                    lcVar = lcVar2;
                }
            }
        }
        return lcVar;
    }

    private boolean chG() {
        if (!k_()) {
            return true;
        }
        return false;
    }

    @JProtect
    private void kso() {
        if (this.FEW == null) {
            NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(40027, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40027)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
            return;
        }
        throw null;
    }

    private void ktR() {
        Handler handler = this.oIF;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private int pi() {
        List<Jjt> list;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        int i = 0;
        if (oAVar == null) {
            return 0;
        }
        Map<Integer, List<Jjt>> PS = oAVar.PS();
        if (PS != null && PS.size() != 0) {
            ArrayList<Integer> arrayList = new ArrayList();
            arrayList.addAll(PS.keySet());
            for (Integer num : arrayList) {
                if (this.phC.Zd(num.intValue()) && (list = PS.get(num)) != null) {
                    i += list.size();
                }
            }
        }
        return i;
    }

    private void yh() {
        if (this.oIF != null) {
            if (XS()) {
                if (this.EW.get() && !this.lc.get()) {
                    this.lc.set(true);
                    com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.dZO;
                    if ((lcVar != null && lcVar.MsH() == 7) || this.dZO.MsH() == 8) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "From onAdLoaded to external invokeAdVideoCache");
                    }
                    if (k_()) {
                        return;
                    }
                    Gx();
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.3
                        @Override // java.lang.Runnable
                        public void run() {
                        }
                    });
                    return;
                }
                return;
            }
            this.oIF.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.4
                @Override // java.lang.Runnable
                public void run() {
                    if (oA.this.EW.get() && !oA.this.lc.get()) {
                        oA.this.lc.set(true);
                        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2 = oA.this.dZO;
                        if ((lcVar2 != null && lcVar2.MsH() == 7) || oA.this.dZO.MsH() == 8) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.bTk) + "M-SDK ---- Setting CacheTimeout has reached time [" + com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().NP(oA.this.dZO.Jjt()) + "], Give the external invokeadvideocache ...");
                        }
                        if (!oA.this.k_()) {
                            oA.this.Gx();
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                }
                            });
                        }
                    }
                }
            }, com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().NP(this.dZO.Jjt()));
        }
    }

    public void AVU() {
        this.eZ.set(false);
        this.rHn.set(false);
        this.PS.clear();
        this.Mw.clear();
        this.UtC.clear();
        this.EW.set(false);
        this.NP.set(false);
        this.lc.set(false);
        Handler handler = this.oIF;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        dZO dzo = this.phC;
        if (dzo != null) {
            dzo.oA();
        }
        ypP ypp = this.rkJ;
        if (ypp != null) {
            ypp.EW = null;
        }
    }

    public abstract void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew);

    public void FEW() {
        EW(0, false);
    }

    public void Jd() {
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2;
        this.phC.EW(true);
        ob();
        if (!this.EW.get() && !this.NP.get()) {
            List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3 = this.UtC;
            if ((list3 != null && list3.size() > 0) || (((list = this.Mw) != null && list.size() > 0) || ((list2 = this.PS) != null && list2.size() > 0))) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "total load time timeout ....... there is a successful recovery");
                Uo();
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "total load time timeout ....... without advertising recovery failure");
            NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(10003, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(10003)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
        }
    }

    public void NP(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
    }

    public void OfG() {
        if (this.FEW == null) {
            lc(41006);
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.dZO, -4);
            kso();
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk);
        throw null;
    }

    public void QK() {
        Jjt FEW = this.Zd.FEW();
        if (FEW == null) {
            return;
        }
        int Ps = FEW.Ps();
        List<Integer> list = this.Jjt;
        if (list != null) {
            list.add(Integer.valueOf(Ps));
        }
        List<Jjt> list2 = this.oA.get(Integer.valueOf(Ps));
        if (list2 == null) {
            list2 = new ArrayList<>();
            this.oA.put(Integer.valueOf(Ps), list2);
        }
        list2.add(FEW);
        dZO dzo = this.phC;
        dzo.EW(dzo.Zd() + 1);
        EW(this.Jjt.size() - 1, false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public void Uo() {
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar;
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2;
        int size;
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar;
        if (this.Gx.compareAndSet(false, true) && (oAVar = this.Zd) != null && oAVar.kso() && this.Zd.FEW() != null && this.UtC.size() < this.Ps) {
            QK();
        } else if (sq()) {
        } else {
            ktR();
            if (!this.EW.get() && !this.NP.get()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + " advertisement is successfully loaded! Return to the outside: InvokeadloadCallBackonMainui ........ P.Size:" + this.UtC.size() + "   bidding.size:" + this.PS.size() + "   normal.size:" + this.Mw.size() + " filter.size " + this.du.size());
                this.EW.set(true);
                Ps();
                String str = null;
                if ((Dz() || (chG() && !this.ltG)) && (PS() || UtC())) {
                    List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW = KW();
                    if (KW.size() > 0) {
                        lcVar = KW.get(0);
                    } else {
                        lcVar = null;
                    }
                    if (KW.size() > 1) {
                        lcVar2 = KW.get(1);
                    } else {
                        lcVar2 = null;
                    }
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar, lcVar2, this.DF, this.dZO);
                }
                if (k_()) {
                    EW(true);
                    return;
                }
                if (this.UtC.size() + this.Mw.size() + this.PS.size() >= MP()) {
                    size = MP();
                } else {
                    size = this.UtC.size() + this.Mw.size() + this.PS.size();
                }
                int i = size;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.11
                    @Override // java.lang.Runnable
                    public void run() {
                        oA.this.oA();
                    }
                });
                List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW2 = KW();
                if (KW2 != null && !KW2.isEmpty()) {
                    lcVar3 = KW2.get(0);
                } else {
                    lcVar3 = null;
                }
                com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar4 = this.dZO;
                long elapsedRealtime = SystemClock.elapsedRealtime() - this.Jd;
                int pi = pi();
                int bTk = bTk(this.vx);
                com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar2 = this.Zd;
                if (oAVar2 != null) {
                    str = oAVar2.jio();
                }
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar4, lcVar3, elapsedRealtime, pi, bTk, 0, str, i, !k_());
                yh();
            }
        }
    }

    public void XDO() {
        this.dZO.oA(seu());
        this.dZO.bTk(YB());
        this.dZO.EW(this.bTk);
        this.dZO.oIF(oIF.Zd());
        this.dZO.dZO(oIF.lc());
        this.dZO.EW(this.Zd);
        if (this.dZO.dms() != null) {
            this.dZO.dms().EW().put("tt_request_ad_type", Integer.valueOf(this.dZO.Wd()));
        }
        this.dZO.seu(com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().NP(this.bTk, seu()));
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null) {
            this.dZO.EW(oAVar.UtC());
            this.dZO.NP(this.Zd.rHn());
            this.dZO.bTk(this.Zd.du());
            this.dZO.oIF(this.Zd.fg());
            this.dZO.oA(this.Zd.YB());
            this.dZO.EW(this.Zd.seu());
            this.dZO.EW(this.Zd.Uo());
            this.dZO.NP(this.Zd.vWG());
        }
    }

    public List<Jjt> XN() {
        boolean z;
        List<Jjt> arrayList = new ArrayList<>();
        if (this.oKp) {
            return arrayList;
        }
        List<Integer> list = this.Jjt;
        int i = 0;
        if (list != null && list.size() > 0) {
            int i2 = 0;
            z = false;
            while (i < list.size()) {
                Integer num = list.get(i);
                int intValue = num.intValue();
                if (intValue == -100) {
                    i2 = 1;
                }
                if (intValue < -100) {
                    z = true;
                }
                if (this.oA.get(num) != null) {
                    arrayList.addAll(this.oA.get(num));
                }
                i++;
            }
            i = i2;
        } else {
            z = false;
        }
        if (i == 0 && UtC() && !rHn.NP(this.PS)) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : this.PS) {
                if (this.Zd != null && (lcVar.kso() || lcVar.qcH())) {
                    Jjt bTk = this.Zd.bTk(lcVar.rkJ());
                    if (bTk != null) {
                        arrayList.add(bTk);
                    }
                }
            }
        }
        if (!z) {
            List<Jjt> Jjt = Jjt();
            if (!rHn.EW(Jjt)) {
                arrayList.addAll(Jjt);
            }
        }
        Iterator<Jjt> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                it2.remove();
            }
        }
        if (!PS() && !UtC()) {
            Collections.sort(arrayList, this.Dz);
            return arrayList;
        }
        return oIF(arrayList);
    }

    public int Yx() {
        return this.eUA;
    }

    public boolean Zd(int i) {
        Jjt jjt;
        List<Jjt> list = this.oA.get(Integer.valueOf(i));
        if (list != null) {
            Iterator<Jjt> it2 = list.iterator();
            while (it2.hasNext()) {
                jjt = it2.next();
                if (jjt != null && jjt.MsH() && TextUtils.equals(jjt.Wd(), "pangle")) {
                    break;
                }
            }
        }
        jjt = null;
        return jjt != null && jjt.seu() == 3;
    }

    public boolean Zw() {
        String str;
        List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> Zd;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "mLoadSortList: " + this.Jjt);
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null) {
            str = oAVar.jio();
        } else {
            str = null;
        }
        if (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().EW(this.bTk, this.dZO, str) && (Zd = com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().Zd(this.bTk)) != null && Zd.size() > 0) {
            for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar2 : Zd) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(oAVar2.EW);
                Zd(arrayList);
            }
            if (this.UtC.size() > 0 || this.PS.size() > 0 || this.Mw.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "--==-- hit cache!!! -----");
                return true;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "--==-- not hit cache!!! -----");
        return false;
    }

    @JProtect
    public void dZO() {
        final StackTraceElement[] stackTraceElementArr;
        final boolean Uo = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Uo();
        if (Uo) {
            stackTraceElementArr = Thread.currentThread().getStackTrace();
        } else {
            stackTraceElementArr = null;
        }
        if (this.oIF == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "msdk ThreadHandler can't be null!");
            lc(41043);
            NP(new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(41043, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(41043)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.8
            @Override // java.lang.Runnable
            public void run() {
                List<Integer> list;
                Map<Integer, List<Jjt>> map;
                boolean z;
                com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd zd;
                oA.this.Jd = SystemClock.elapsedRealtime();
                oA.this.lc();
                if (!com.bytedance.sdk.openadsdk.mediation.seu.NP.NP()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.bTk) + "msdk is not initialized !!!");
                    oA.this.lc(1);
                    oA.this.NP(new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(1, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(1)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                } else if (oA.this.oKp) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "Call the destroyer_destroy () !!!");
                    oA.this.lc(41044);
                    oA.this.NP(new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(41044, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(41044)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                } else {
                    oA oAVar = oA.this;
                    if (oAVar.kso == null) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "context is null !!!");
                        oA.this.lc(41005);
                        oA.this.NP(new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(41005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(41005)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                    } else if (oAVar.dZO == null) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.bTk) + "adslot cannot be null!");
                        oA.this.lc(40026);
                        oA.this.NP(new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(40026, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40026)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                    } else {
                        if (oAVar.Zd == null && (zd = oAVar.qcH) != null) {
                            oAVar.Zd = zd.EW(oAVar.bTk);
                            oA.this.oKp();
                            oA.this.lc();
                        }
                        oA.this.ktR = true;
                        oA.this.AVU();
                        if (EW.EW().NP()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.bTk) + "request too frequent, triggers the fusion mechanism");
                            oA.this.lc(40043);
                            oA.this.NP(new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(40043, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40043)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                            return;
                        }
                        String EW = com.bytedance.sdk.openadsdk.mediation.Zd.YB.EW.EW(oA.this.dZO.AJB());
                        if (!TextUtils.isEmpty(EW)) {
                            oA.this.AJB();
                            oA oAVar2 = oA.this;
                            oAVar2.Zd = com.bytedance.sdk.openadsdk.mediation.Zd.YB.EW.EW(oAVar2.Zd, EW);
                            oA.this.oKp();
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.bTk) + "test tool loaded advertisements ......... TotalWaterfallCount:  ,rit_id:" + oA.this.bTk + " ,slot_id:" + EW);
                        } else if (com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
                            String EW2 = com.bytedance.sdk.component.NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), "tt_single_source").EW("single_source", "");
                            if (!TextUtils.isEmpty(EW2)) {
                                oA.this.AJB();
                                oA oAVar3 = oA.this;
                                oAVar3.Zd = com.bytedance.sdk.openadsdk.mediation.Zd.YB.EW.NP(oAVar3.Zd, EW2);
                                oA.this.oKp();
                            }
                        }
                        oA.this.XDO();
                        if (oA.this.dZO.MsH() == 3 && TextUtils.equals(MsH.EW(), "com.header.app.untext") && oA.this.dZO.bTk()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "Forced opening the screen pocket ...");
                            oA.this.OfG();
                            return;
                        }
                        oA oAVar4 = oA.this;
                        if (oAVar4.Zd == null) {
                            if (oAVar4.dZO.MsH() == 3 && !com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().xW() && oA.this.FEW != null) {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "execute the opening of the screen pocket ...");
                                oA.this.OfG();
                                return;
                            }
                            if (oA.this.qcH != null && !com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().oA()) {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.bTk) + "settings config ....... note, adUnitId =" + oA.this.dZO.Jjt() + " configuration information is null !!");
                                oA.this.lc(40045);
                                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(oA.this.dZO, 2);
                            } else {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.bTk) + "settings config.......no settings config configuration information, AdUnitId = " + oA.this.dZO.Jjt());
                                oA.this.lc(40045);
                                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(oA.this.dZO, 1);
                            }
                            oA oAVar5 = oA.this;
                            oAVar5.EW(oAVar5.bTk, oAVar5.eZ);
                            return;
                        }
                        oAVar4.Ps = oAVar4.dZO.phC();
                        oA oAVar6 = oA.this;
                        oAVar6.oA = oAVar6.Zd.PS();
                        oA.this.Jjt = new ArrayList(oA.this.Zd.fH());
                        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().bTk(oA.this.bTk) && (list = oA.this.Jjt) != null && list.size() != 0 && (map = oA.this.oA) != null && map.size() != 0) {
                            dms EW3 = dms.EW();
                            if (!EW3.dZO(oA.this.bTk)) {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "Advertising in request trigger frequency interception ...");
                                dms EW4 = dms.EW();
                                com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF AJB = EW4.AJB(oA.this.bTk);
                                Pair<String, String> bTk = dms.EW().bTk(oA.this.bTk);
                                if (AJB != null && bTk != null) {
                                    com.bytedance.sdk.openadsdk.mediation.NP.NP.NP np = new com.bytedance.sdk.openadsdk.mediation.NP.NP.NP(40041, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40041), (String) bTk.second, (String) bTk.first);
                                    oA.this.lc(np.EW);
                                    oA.this.NP(np, (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                                    return;
                                }
                                return;
                            }
                            dms EW5 = dms.EW();
                            if (!EW5.lc(oA.this.bTk) && !oA.this.k_()) {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "Advertising request trigger time interval ...");
                                dms EW6 = dms.EW();
                                seu oA = EW6.oA(oA.this.bTk);
                                if (oA != null) {
                                    String EW7 = com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40042);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(dms.EW().EW(oA.this.bTk));
                                    com.bytedance.sdk.openadsdk.mediation.NP.NP.lc lcVar = new com.bytedance.sdk.openadsdk.mediation.NP.NP.lc(40042, EW7, sb.toString(), oA.ypP());
                                    oA.this.lc(lcVar.EW);
                                    oA.this.NP(lcVar, (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                                    return;
                                }
                                return;
                            }
                            NP.EW(oA.this.Jjt);
                            if (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().EW(oA.this.bTk) == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!oA.this.k_() && !z && oA.this.Zw()) {
                                oA oAVar7 = oA.this;
                                oAVar7.ltG = true;
                                oAVar7.eZ();
                                return;
                            }
                            if (!oA.this.k_() && !z) {
                                oA.this.dZO.dZO(3);
                            }
                            com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP EW8 = com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW();
                            oA oAVar8 = oA.this;
                            EW8.EW(oAVar8.bTk, oAVar8.dZO);
                            oA.this.uZU();
                            oA.this.lc(0);
                            oA.this.EW(Uo, stackTraceElementArr);
                            oA oAVar9 = oA.this;
                            oAVar9.phC.EW(oAVar9.Jjt);
                            oA oAVar10 = oA.this;
                            oAVar10.phC.EW(oAVar10.Zd.Jjt());
                            oA oAVar11 = oA.this;
                            Handler handler = oAVar11.oIF;
                            if (handler != null) {
                                handler.sendEmptyMessageDelayed(2, oAVar11.vWG);
                            }
                            oA.this.FEW();
                            com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc()).NP(1);
                            return;
                        }
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.bTk) + "settings config.......Attention, AdUnitId = " + oA.this.dZO.Jjt() + " There is no corresponding waterfall configuration information");
                        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(oA.this.dZO, 3);
                        oA.this.lc(40045);
                        oA oAVar12 = oA.this;
                        oAVar12.EW(oAVar12.bTk, oAVar12.eZ);
                    }
                }
            }
        });
    }

    public void eUA() {
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3;
        if (this.phC.NP() == 0 && !this.PVN.get()) {
            this.oIF.removeMessages(5);
            if (PS() && fg()) {
                if (WDI()) {
                    com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
                    if (oAVar != null && oAVar.oA() && this.Mw.size() >= MP()) {
                        if (this.MP.EW()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "price mode, best price CallBackForClientBidding ...Give a successful callback...");
                            Uo();
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding advertisement successfully returned ... All clientBidding has returned results and did not reach its layer time ... The number of advertisements in the current advertising pool meets the requirements ... Return directly ... ");
                        Uo();
                    }
                }
                if (!this.phC.EW() && this.phC.oIF()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all ads have been loaded ...");
                    List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list4 = this.UtC;
                    if ((list4 != null && list4.size() > 0) || (((list = this.Mw) != null && list.size() > 0) || (((list2 = this.PS) != null && list2.size() > 0) || ((list3 = this.du) != null && list3.size() > 0)))) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding advertisement returns and reaches clientBidding, all the advertisements have returned results ... directly ...");
                        Uo();
                        return;
                    }
                    NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                }
            }
        }
    }

    public void eZ() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc NP = com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().NP(this.bTk);
        if (NP != null) {
            this.dZO.dZO(NP.qcH());
            this.dZO.dZO(NP.kso());
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().EW(this.bTk, this.dZO);
        lc(0);
        lc((List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null);
        com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.lc lc = com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().lc(this.bTk);
        if (lc != null) {
            this.rkJ = lc.rkJ;
            this.gJT = lc.vx();
        }
        Uo();
    }

    public Map<String, Object> gJT() {
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
        if (lcVar != null) {
            return lcVar.yh();
        }
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW = KW();
        if (KW != null && KW.size() != 0) {
            return KW.get(0).yh();
        }
        return new HashMap();
    }

    public void ltG() {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "exceeds the shortest loading time of the current layer ...");
        if (!this.EW.get() && !this.NP.get()) {
            if (xW()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Exceeded the shortest loading time of the current layer...There is a P-layer advertisement callback successfully sent out....");
                Uo();
            }
            if (PS() && !fg()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "exceeds the shortest loading time of the current layer ..... There is currently a Serverbidding advertisement, the serverBidding request has not been launched or returned ...");
            } else if (WDI() && dms()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "exceeds the shortest loading time of the current layer and meets the client bidding restriction.... There is an advertisement callback successfully sent out....");
                Uo();
            }
        }
    }

    public abstract void oA();

    @JProtect
    public boolean oA(int i) {
        List<Jjt> list;
        long j;
        Handler handler;
        Handler handler2;
        Map<Integer, List<Jjt>> map = this.oA;
        if (map == null || (list = map.get(Integer.valueOf(i))) == null || list.size() == 0) {
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "loadAdByLoadSort start...execute the currently loaded level：loadSort:" + i + "  waterFallConfig.size:" + list.size());
        boolean z = list.get(0) != null && list.get(0).PS() == 100;
        boolean z2 = list.get(0) != null && (list.get(0).PS() == 1 || list.get(0).PS() == 3);
        boolean z3 = list.get(0) != null && list.get(0).PS() == 2;
        boolean z4 = list.get(0) != null && list.get(0).PS() == 0;
        if (z2) {
            this.phC.NP(list.size());
        }
        this.phC.EW(i, list.size());
        Message message = new Message();
        if (z) {
            message.what = 4;
        } else if (z2) {
            message.what = 5;
        } else if (z4) {
            message.what = 1;
            message.arg1 = 10003;
        }
        if (z2) {
            j = this.uZU;
        } else {
            j = this.Uo;
        }
        if (!z3 && (handler2 = this.oIF) != null) {
            if (message.what == 4) {
                handler2.removeMessages(4);
            } else {
                handler2.removeMessages(1);
            }
            this.oIF.sendMessageDelayed(message, j);
        }
        if (this.jio != 0 && (handler = this.oIF) != null) {
            handler.removeMessages(3);
            this.oIF.sendEmptyMessageDelayed(3, this.jio);
        }
        boolean z5 = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            try {
                if (EW(list.get(i2), list.size())) {
                    z5 = true;
                }
            } catch (Throwable unused) {
            }
        }
        return z5;
    }

    public boolean oIF(int i) {
        Map<Integer, List<Jjt>> map = this.oA;
        if (map == null) {
            this.sq = 2;
            return false;
        }
        List<Jjt> list = map.get(0);
        if (list != null && list.size() != 0) {
            Jjt jjt = list.get(i);
            boolean EW = EW(jjt, list.size());
            if (EW) {
                this.oIF.sendEmptyMessageDelayed(10, jjt != null ? jjt.uZU() : DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            } else {
                this.sq = 2;
            }
            return EW;
        }
        this.sq = 2;
        return false;
    }

    public void oKp() {
        boolean z;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null) {
            this.seu = oAVar.Mw();
            this.jio = this.Zd.PVN();
            this.Uo = this.Zd.MsH();
            this.vWG = this.Zd.KW();
            this.uZU = this.Zd.dms();
            this.YB = this.Zd.Ps();
            this.AJB = this.Zd.phC();
            if (this.Zd.ypP() == 0) {
                z = true;
            } else {
                z = false;
            }
            this.ypP = z;
            this.ob = this.Zd.Uo();
            this.eUA = this.Zd.vWG();
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "mRitConfig=" + this.Zd.toString());
        }
    }

    public void ob() {
        com.bytedance.sdk.openadsdk.mediation.EW.oA value;
        for (Map.Entry<String, com.bytedance.sdk.openadsdk.mediation.EW.oA> entry : this.QK.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null) {
                value.EW(true);
            }
        }
    }

    public boolean sq() {
        List<YB> list;
        int i;
        if (!PS() || !phC() || (list = this.DF) == null || list.size() == 0 || (i = this.sq) == 2) {
            return false;
        }
        if (i == 1) {
            return true;
        }
        int MP = MP();
        this.sq = 1;
        if (this.UtC.size() + this.Mw.size() + this.PS.size() >= MP) {
            List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW = KW();
            if (KW.size() < MP) {
                return oIF(0);
            }
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = KW.get(MP - 1);
            if (!lcVar.ktR() && Double.parseDouble(this.DF.get(0).bTk()) >= lcVar.MsH()) {
                return oIF(0);
            }
            this.sq = 3;
            return false;
        }
        return oIF(0);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public void vWG() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.dZO;
        if ((lcVar != null && lcVar.MsH() == 7) || this.dZO.MsH() == 8) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "advertising cache is successful! Return to the outside: InvokeAdvideocacheonMainui ...");
        }
        if (k_()) {
            return;
        }
        Gx();
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.5
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.NP.NP> vx() {
        return this.gJT;
    }

    public void EW(String str, String str2, String str3, String str4, int i, String str5) {
        com.bytedance.sdk.openadsdk.mediation.NP.NP np = this.gJT.get(str);
        if (np == null) {
            np = new com.bytedance.sdk.openadsdk.mediation.NP.NP();
        }
        np.NP(str).lc(str2).Zd(str3).EW(i).oA(str5).EW(str4);
        this.gJT.put(str, np);
    }

    public void lc(int i) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.dZO, oAVar != null ? oAVar.jio() : null, !k_(), rHn(), i);
    }

    private com.bytedance.sdk.openadsdk.mediation.EW.oA NP(Jjt jjt) {
        if (jjt == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, "wfcBean is null getTTAbsAdLoaderAdapter fail");
            return null;
        }
        return oIF.EW(this.bTk, jjt);
    }

    public int bTk(int i) {
        List<Integer> list = this.Jjt;
        if (list == null) {
            return -1;
        }
        return list.indexOf(Integer.valueOf(i)) + 1;
    }

    private void NP(com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        this.XS = true;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.dZO, ew, oAVar != null ? oAVar.jio() : null, rHn(), SystemClock.elapsedRealtime() - this.WDI, !k_());
    }

    public void Zd(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list) {
        String str;
        if (rHn.NP(list)) {
            return;
        }
        if (this.phC.EW()) {
            NP((List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null, new com.bytedance.sdk.openadsdk.mediation.NP.EW(10012, "load ad timeout !!!"));
        } else {
            NP(list, (com.bytedance.sdk.openadsdk.mediation.NP.EW) null);
        }
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = list.get(0);
        if (lcVar.ktR()) {
            this.UtC.addAll(list);
            oIF.EW(this.UtC, (Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null);
            if (com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : list) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The advertisement was successfully loaded ................................................................................................................................................................................................................................... have P -layer advertisements_The number of ads cache pools in the current P layer:" + this.UtC.size() + ", slotid:" + lcVar2.rkJ() + ", advertising type:" + lcVar2.du() + ",loadSort=" + lcVar2.XDO() + ",showSort=" + lcVar2.oKp() + ",CPM=" + lcVar2.MsH());
                }
            }
        } else if (lcVar.Uo()) {
            this.PS.addAll(list);
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : list) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Advertisement loaded successfully.......Returned ServerBidding layer advertisement_Current ServerBidding layer advertisement buffer pool quantity:" + this.PS.size() + ",slotId：" + lcVar3.rkJ() + ",adType：" + lcVar3.du() + ",loadSort=" + lcVar3.XDO() + ",showSort=" + lcVar3.oKp() + ",CPM=" + lcVar3.MsH());
            }
        } else if (!lcVar.kso() && !lcVar.qcH()) {
            this.Mw.addAll(list);
            oIF.EW(this.Mw, (Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null);
            if (com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar4 : list) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Advertisement loaded successfully.......Returned ordinary layer advertisement_the current number of common advertisement cache pool:" + this.Mw.size() + ",slotId: " + lcVar4.rkJ() + ", Ad type: " + lcVar4.du() + ",loadSort=" + lcVar4.XDO() + ",showSort=" + lcVar4.oKp() + ",CPM=" + lcVar4.MsH());
                }
            }
        } else {
            this.PS.addAll(list);
            if (lcVar.kso()) {
                str = "Multi-level base price";
            } else {
                str = "clientBidding";
            }
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar5 : list) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Ad loaded successfully.......returned " + str + " layer advertisement_current " + str + " number of layer advertisement buffer pools:" + this.PS.size() + ", slotId: " + lcVar5.rkJ() + ", ad type: " + lcVar5.du() + ",loadSort=" + lcVar5.XDO() + ",showSort=" + lcVar5.oKp() + ",CPM=" + lcVar5.MsH());
            }
            this.phC.lc();
            eUA();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.dZO;
        if (lcVar == null || this.Zd == null) {
            return;
        }
        lcVar.Zd("network_ad_num_" + this.Zd.dZO());
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np = this.XiW;
        if (np != null) {
            np.EW("network_ad_num_" + this.Zd.dZO());
        }
    }

    @JProtect
    public void EW(int i, boolean z) {
        if (this.EW.get() || this.NP.get()) {
            return;
        }
        if (i < this.Jjt.size()) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...start to execute index: " + i + " Layer number: " + this.Jjt.get(i) + " config configuration. ..........");
        }
        if (this.oKp) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... have been called Destroy method, no longer continue to advertise requests");
            return;
        }
        if (i >= this.Jjt.size() || this.phC.Zd(this.Jjt.get(i).intValue())) {
            if (this.phC.oIF()) {
                if (this.UtC.size() <= 0 && this.Mw.size() <= 0 && this.PS.size() <= 0) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... all advertisements have been loaded and no advertisement returns ...");
                    NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... All advertisements have been loaded and there are advertisements returning ..............invokeAdLoadedOnMSDKThread");
                if (dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "existing client bidding and satisfying the condition of triggering successful recovery, then successfully call back ...");
                    Uo();
                    return;
                }
            }
            if (z) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...the advertisement of this layer has been loaded, isFromFailCallback is true....");
                return;
            } else if (i >= this.Jjt.size()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... index >= totalSize .........");
                return;
            } else if (this.Jjt.get(i).intValue() == -100 && du()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... This layer of advertisements have been loaded, PRO and ClientBidding multi -order base advertisement is parallel, and the P layer has been executed and and the PRE has been executed. All requests fail, no need to request the next layer ... ");
                return;
            }
        }
        Integer num = this.Jjt.get(i);
        int intValue = num.intValue();
        if (!this.phC.Zd(intValue)) {
            if (intValue < -100) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...Start executing P-layer advertisement....");
            } else if (intValue == -100) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation...Start executing clientBidding and multi -order base price layer advertisements ...");
            } else if (intValue == 0) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...began to execute serverBidding layer advertisement...hasServerBidding: " + PS());
            } else {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...began to execute common layer advertisement....");
            }
            if (intValue == 0 && PS() && !this.phC.dZO()) {
                this.phC.NP(true);
                if (Zd(intValue)) {
                    NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW("wrong render type"), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                    return;
                }
                EW(this.kso, this.dZO, this.oA.get(num), !k_());
                EW(i + 1, false);
                return;
            }
            if (intValue < -100) {
                this.Zw = intValue;
            } else {
                this.vx = intValue;
            }
            this.phC.oA(intValue);
            this.phC.EW(intValue, true);
            if (!oA(intValue)) {
                EW(i + 1, false);
                return;
            } else if (intValue == -100 || intValue == 0) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "execute......ClientBidding,ServerBidding ,Simultaneous filing request............");
                EW(i + 1, false);
                return;
            } else {
                return;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... INDEX:" + i + "layer:" + this.Jjt.get(i) + "has been loaded over , Start executing the next layer ... ");
        EW(i + 1, false);
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.Zd bTk() {
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
        if (lcVar == null) {
            return null;
        }
        return com.bytedance.sdk.openadsdk.mediation.YB.YB.EW(lcVar, true);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public void NP(final com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        int i;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar;
        if (ew != null && (((i = ew.EW) == 20005 || i == 10013 || i == 10003) && this.Gx.compareAndSet(false, true) && (oAVar = this.Zd) != null && oAVar.kso() && this.Zd.FEW() != null && this.UtC.size() < this.Ps)) {
            QK();
        } else if (sq()) {
        } else {
            if (ew == null) {
                ew = new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005));
            }
            ktR();
            if (this.NP.get() || this.EW.get()) {
                return;
            }
            this.NP.set(true);
            NP(ew);
            if (k_()) {
                EW(false);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Ad loading failed! to the external callback: invokeAdLoadFailCallbackOnMainUI...... error Code = " + ew.EW + " error Message = " + ew.NP);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.12
                @Override // java.lang.Runnable
                public void run() {
                    oA.this.EW(ew);
                }
            });
        }
    }

    private List<Jjt> oIF(List<Jjt> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Jjt> it2 = list.iterator();
        while (it2.hasNext()) {
            Jjt next = it2.next();
            if (next.nY()) {
                it2.remove();
                arrayList2.add(next);
            } else if (next.MsH() || next.DF() || next.KW()) {
                it2.remove();
                Jjt jjt = new Jjt();
                jjt.oA(next.Mw());
                jjt.seu(next.PS());
                jjt.lc(next.Wd());
                jjt.lc(next.oIF());
                jjt.EW(next.bTk());
                jjt.AJB(next.Ps());
                jjt.YB(next.rHn());
                jjt.dZO(next.ypP());
                StringBuilder sb = new StringBuilder();
                sb.append(next.phC());
                jjt.bTk(sb.toString());
                jjt.NP(next.dms());
                jjt.oIF(next.fH());
                jjt.dZO(next.rkJ());
                jjt.EW(next.XiW());
                com.bytedance.sdk.openadsdk.mediation.lc.lc lc = lc(jjt);
                if (lc != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(lc.DF());
                    jjt.bTk(sb2.toString());
                }
                arrayList.add(jjt);
            }
        }
        list.addAll(arrayList);
        Collections.sort(list, this.oKG);
        Collections.sort(arrayList2, this.Dz);
        list.addAll(0, arrayList2);
        return list;
    }

    private static JSONObject lc(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (lcVar.chG()) {
            jSONObject.put(BidResponsed.KEY_PRICE, 0.0d);
        } else {
            jSONObject.put(BidResponsed.KEY_PRICE, lcVar.MsH());
        }
        jSONObject.put("adn_name", lcVar.du());
        jSONObject.put("adn_slot_id", lcVar.rkJ());
        jSONObject.put("is_def", lcVar.chG() ? 1 : 0);
        return jSONObject;
    }

    public void lc(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        if (list == null || list.size() <= 0) {
            return;
        }
        String rkJ = list.get(0).rkJ();
        if (list.get(0).vWG() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, rkJ, seu())) {
            ArrayList arrayList = new ArrayList();
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : list) {
                if (lcVar != null) {
                    arrayList.add(new com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA(lcVar, btk, 0L, this.dZO));
                }
            }
            if (arrayList.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = ((com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA) arrayList.get(0)).EW;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising replica: successful advertising cache ------" + lcVar2.du() + ", adType: " + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar2.eZ(), lcVar2.YB()) + ", adslotid:" + lcVar2.rkJ() + ", number ad:" + arrayList.size());
                com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(rkJ, arrayList);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public final void NP(final List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, final com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar == null || !oAVar.bTk()) {
            return;
        }
        if (this.oKp) {
            ew = new com.bytedance.sdk.openadsdk.mediation.NP.EW(41044, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(41044));
            list = null;
        }
        if (k_()) {
            return;
        }
        if (!rHn.EW(list)) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Single ad loaded! to the external callback: invokeSingleAdLoadCallbackUI......");
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : list) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk, "fill") + "AdNetWorkName[" + lcVar.du() + "] AdUnitId[" + lcVar.rkJ() + "]  successful request (loadSort=" + lcVar.XDO() + ",showSort=" + lcVar.oKp() + ")");
            }
        }
        if (ew != null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Single ad failed to load! to the external callback: invokeSingleAdLoadCallbackUI...... errorCode:" + ew.EW + "  errorMsg:" + ew.NP);
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.2
            @Override // java.lang.Runnable
            public void run() {
                oA.this.EW(list, ew);
            }
        });
    }

    public void lc(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list) {
        if (this.OfG == null) {
            this.OfG = bTk(list);
        }
        if (this.rHn.get() || this.XS) {
            return;
        }
        this.XN = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.OfG, this.dZO, this.Zd, this.XN - this.Jd, rHn(), !k_(), list != null ? list.size() : 0);
        this.rHn.set(true);
    }

    public HashMap<String, com.bytedance.sdk.openadsdk.mediation.lc.lc> oA(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list) {
        HashMap<String, com.bytedance.sdk.openadsdk.mediation.lc.lc> hashMap = new HashMap<>();
        if (list != null && list.size() > 0) {
            for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : list) {
                if (lcVar != null) {
                    hashMap.put(lcVar.rkJ(), lcVar);
                }
            }
        }
        return hashMap;
    }

    private com.bytedance.sdk.openadsdk.mediation.lc.lc lc(Jjt jjt) {
        if (jjt == null) {
            return null;
        }
        String Mw = jjt.Mw();
        String lc = jjt.XiW() != null ? jjt.XiW().lc() : null;
        if (TextUtils.isEmpty(Mw)) {
            return null;
        }
        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar : this.UtC) {
            if (lcVar != null && Mw.equals(lcVar.rkJ())) {
                return lcVar;
            }
        }
        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : this.Mw) {
            if (lcVar2 != null && Mw.equals(lcVar2.rkJ())) {
                return lcVar2;
            }
        }
        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : this.PS) {
            if (lcVar3 != null) {
                if (lcVar3.Uo() && !TextUtils.isEmpty(lc) && !TextUtils.isEmpty(lcVar3.dZO())) {
                    if (Mw.equals(lcVar3.rkJ()) && lc.equals(lcVar3.dZO())) {
                        return lcVar3;
                    }
                } else if (Mw.equals(lcVar3.rkJ())) {
                    return lcVar3;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02b5  */
    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    @com.bytedance.JProtect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean EW(com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt r23, int r24) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.EW(com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt, int):boolean");
    }

    public void lc(String str) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Zd zd = this.chG.get(str);
        if (zd != null) {
            this.oIF.removeMessages(6, zd);
        }
    }

    public void Zd() {
        try {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
            if (lcVar != null) {
                lcVar.XN();
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP();
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Handler handler = oA.this.oIF;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                    List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list = oA.this.UtC;
                    if (list != null) {
                        list.clear();
                    }
                    List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2 = oA.this.Mw;
                    if (list2 != null) {
                        list2.clear();
                    }
                    List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3 = oA.this.PS;
                    if (list3 != null) {
                        list3.clear();
                    }
                    if (oA.this.QK != null) {
                        for (Map.Entry entry : oA.this.QK.entrySet()) {
                            if (entry != null) {
                                com.bytedance.sdk.openadsdk.mediation.EW.oA oAVar = (com.bytedance.sdk.openadsdk.mediation.EW.oA) entry.getValue();
                                oAVar.EW((oA.EW) null);
                                oAVar.seu();
                            }
                        }
                        oA.this.QK.clear();
                    }
                    oA.this.phC.oA();
                } catch (Throwable unused2) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP();
                }
                oA oAVar2 = oA.this;
                oAVar2.pi = null;
                oAVar2.qcH = null;
                oAVar2.oA = null;
                oAVar2.kso = null;
                oAVar2.FEW = null;
                oAVar2.oKp = true;
                if (oA.this.ktR) {
                    oA.this.NP(new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(41044, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(41044)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                }
            }
        });
    }

    public void Zd(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2 = this.dZO;
        int bTk = lcVar.bTk(lcVar2 != null ? lcVar2.qcH() : null);
        lcVar.bTk(3);
        lcVar.oIF(bTk);
    }

    private boolean EW(int i, int i2, Jjt jjt, int i3, long j, com.bytedance.sdk.openadsdk.mediation.Zd.EW.NP np, com.bytedance.sdk.openadsdk.mediation.EW.oA oAVar) {
        PAGMAdapter NP;
        if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().oA(jjt.Wd())) {
            NP = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().EW(jjt.Wd());
        } else {
            NP = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().NP(jjt.Wd());
        }
        PAGMAdapter pAGMAdapter = NP;
        if (oAVar != null && pAGMAdapter != null) {
            oAVar.dZO = pAGMAdapter;
            if (this.kso != null) {
                oAVar.EW(this);
                ypP ypp = this.rkJ;
                if (ypp != null) {
                    jjt.dZO(ypp.EW);
                }
                if (jjt.PS() == 2 && jjt.XiW() != null) {
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(jjt, this.dZO, oAVar.dZO());
                }
                oAVar.EW(this.kso, jjt, EW(i, i2, jjt, j), this.dZO, this.rkJ, i3, this.XiW, pAGMAdapter, this.Zd, np);
                com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(this.bTk, jjt.Mw(), jjt, i3);
                return true;
            }
            EW(jjt, i, i2);
            return false;
        }
        EW(jjt, i, i2);
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "creation TTAbsAdLoaderAdapter failure");
        return false;
    }

    private Map<String, Object> EW(int i, int i2, Jjt jjt, long j) {
        Map<String, Object> EW = oIF.EW(jjt, this.dZO, this.fg, this.FEW, i, i2, !k_(), j);
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.FEW() == jjt) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_bottom", jjt.jio() ? 1 : 0);
                jSONObject.put("req_bidding_type", jjt.PS());
                jSONObject.put("bid_floor", Math.max(this.Zd.seu(), jjt.vWG()));
                List<com.bytedance.sdk.openadsdk.mediation.lc.lc> nY = nY();
                if (!nY.isEmpty()) {
                    jSONObject.put("max_bid_price", lc(nY.get(0)));
                    if (nY.size() > 1) {
                        jSONObject.put("sec_bid_price", lc(nY.get(1)));
                    } else {
                        List<YB> list = this.DF;
                        if (list != null && !list.isEmpty()) {
                            jSONObject.put("sec_bid_price", EW(this.DF.get(0)));
                        }
                    }
                } else {
                    List<YB> list2 = this.DF;
                    if (list2 != null && !list2.isEmpty()) {
                        jSONObject.put("max_bid_price", EW(this.DF.get(0)));
                        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> DF = DF();
                        if (!DF.isEmpty()) {
                            jSONObject.put("sec_bid_price", lc(DF.get(0)));
                        }
                    }
                }
                EW.put(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS, jSONObject.toString());
            } catch (Exception unused) {
            }
        }
        return EW;
    }

    private static JSONObject EW(YB yb) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (yb.dms()) {
            jSONObject.put(BidResponsed.KEY_PRICE, 0.0d);
        } else {
            jSONObject.put(BidResponsed.KEY_PRICE, yb.bTk());
        }
        jSONObject.put("adn_name", yb.dZO());
        jSONObject.put("adn_slot_id", yb.seu());
        jSONObject.put("is_def", yb.dms() ? 1 : 0);
        return jSONObject;
    }

    public void EW(Jjt jjt, int i, int i2) {
        if (jjt != null) {
            EW(jjt);
            jjt.dZO(rHn());
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(jjt, this.dZO, i, i2);
        }
    }

    private boolean EW(String str, Jjt jjt, int i) {
        String str2;
        com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(this.bTk, str, jjt, i);
        List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> EW = com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(str, this.dZO);
        if (EW == null || EW.size() <= 0) {
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = EW.get(0).EW;
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2 = this.dZO;
        int bTk = lcVar.bTk(lcVar2 != null ? lcVar2.qcH() : null);
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(jjt, this.dZO, 3, bTk);
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(jjt, this.dZO, com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(str), !k_(), 1, i, 3, bTk, (com.bytedance.sdk.openadsdk.mediation.NP.EW) null, -1L);
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar : EW) {
            oAVar.EW.bTk(3);
            oAVar.EW.oIF(bTk);
            EW(oAVar.EW, str);
            arrayList.add(oAVar.EW);
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA oAVar2 = EW.get(0);
        com.bytedance.sdk.openadsdk.mediation.NP.lc lc = oAVar2.lc();
        if (lc != null) {
            str2 = lc.qcH();
        } else {
            str2 = "";
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(oAVar2.EW, 0, "adn cache hit", 0L, this.dZO, i, arrayList.size(), 2, (String) null, -1L, str2);
        EW(arrayList, EW.get(0).NP);
        return true;
    }

    @JProtect
    public void EW(Message message) {
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3;
        NP.EW AJB;
        int i = message.what;
        if (i != 10) {
            switch (i) {
                case 1:
                    if (PS() && !fg()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timed out.... server Bidding has not returned an interface, try to execute the lower layer (not necessarily executed)....mTTCommonAdPoolList.size()=" + this.Mw.size());
                        EW(bTk(this.vx), false);
                        return;
                    } else if (!WDI()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timed out...the common advertising pool has no advertisements or the number is not up to the standard, try to execute the lower layer (not necessarily executed)....mTTCommonAdPoolList.size()=" + this.Mw.size());
                        EW(bTk(this.vx), false);
                        return;
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer has timed out...the advertisement pool already has an advertisement and does not execute the lower layer...mTTCommonAdPoolList.size()=" + this.Mw.size());
                        if (dms()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timed out...the advertisement pool already has an advertisement that does not execute the lower layer and meets the return conditions of client bidding...mTTCommonAdPoolList.size()=" + this.Mw.size());
                            Uo();
                            return;
                        }
                        return;
                    }
                case 2:
                    Jd();
                    return;
                case 3:
                    ltG();
                    return;
                case 4:
                    if (!xW()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Current layer timed out.... P layer advertising pool has no advertisements or the number is not up to the standard. Try to execute the lower layer (not necessarily executed)....mTTPAdPoolList.size()=" + this.UtC.size());
                        EW(bTk(this.Zw), false);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timed out...the advertisement pool already has a P-type advertisement and does not execute the lower layer...mTTPAdPoolList.size()=" + this.UtC.size());
                    Uo();
                    return;
                case 5:
                    this.PVN.set(true);
                    if (PS() && fg()) {
                        if (WDI()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The waiting time for SeverBidding advertisements to return and reach ClientBidding, the number of advertisements in the advertisement pool is sufficient...Return directly...");
                            Uo();
                        }
                        if (this.phC.EW() || !this.phC.oIF()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all ads have been loaded ...");
                        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list4 = this.UtC;
                        if ((list4 != null && list4.size() > 0) || (((list = this.Mw) != null && list.size() > 0) || (((list2 = this.PS) != null && list2.size() > 0) || ((list3 = this.du) != null && list3.size() > 0)))) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding advertisement returns and reaches clientBidding, all the advertisements have returned results ... directly ...");
                            Uo();
                            return;
                        }
                        NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                        return;
                    }
                    return;
                case 6:
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "ADN_REQUEST_TIME_OUT");
                    com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Zd zd = (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Zd) message.obj;
                    Jjt EW = zd.EW();
                    com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk = new com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk();
                    if (EW != null) {
                        btk.EW(EW.oA()).lc(EW.PS()).Zd(EW.Ps()).oA(EW.rHn()).NP(EW.Wd()).EW(EW.Jjt()).lc(EW.Mw());
                    }
                    btk.NP(this.dZO.MsH()).EW(true);
                    com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
                    if (oAVar != null && oAVar.oA() && (AJB = zd.NP().AJB()) != null) {
                        this.MP.EW(AJB, 4);
                    }
                    EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(95102, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(95102)), btk);
                    return;
                default:
                    return;
            }
        }
        this.sq = 2;
        if (jio()) {
            Uo();
        } else {
            NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20006, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20006)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
    public void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(lcVar);
        EW(arrayList, btk);
    }

    @JProtect
    public void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        if (this.oIF == null || btk == null) {
            return;
        }
        lc(btk.dms());
        EW(btk.dms(), btk.YB(), btk.ypP(), com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(btk.NP(), btk.EW()), 0, "Profit Load");
        lc(list, btk);
        if (btk.dZO() == 0 && !rHn.NP(list)) {
            String rkJ = list.get(0).rkJ();
            if (NP(rkJ)) {
                this.du.addAll(list);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "returned ordinary advertisements were filtered by Server Bidding ... Slotid:" + rkJ);
                return;
            }
        }
        if (!btk.lc()) {
            this.phC.EW(btk.dms());
        }
        if (k_()) {
            NP(list, btk);
        }
        Zd(list);
        lc(list);
        if (btk.lc()) {
            this.sq = 2;
            Uo();
        } else if (!this.EW.get() && !this.NP.get()) {
            if (!rHn.NP(list) && list.get(0).ktR() && xW()) {
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = list.get(0);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "P layer advertisement has successfully returned loadSort:" + lcVar.XDO() + " ,showSort:" + lcVar.XDO() + " mTTPAdPoolList.size:" + this.UtC.size());
                Uo();
            } else if (((!PS() && !UtC()) || (PS() && fg())) && !rHn.NP(list) && EW(list.get(0)) && WDI()) {
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = list.get(0);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The ad with the highest priority in the current layer of common ad has successfully returned loadSort:" + lcVar2.XDO() + " ,showSort:" + lcVar2.oKp() + " mTTCommonAdPoolList.size:" + this.Mw.size());
                if (dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Satisfies the return conditions of the advertisement...return directly...");
                    Uo();
                }
            } else {
                if (btk.lc() && WDI()) {
                    if (this.UtC.size() >= MP()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding ads have ads in the P layer pool and return directly ...");
                        Uo();
                        return;
                    }
                    for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : this.Mw) {
                        if (EW(lcVar3) && dms()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding advertisement returns and meets clientBidding. There is an advertisement in the ordinary pool directly ...");
                            Uo();
                            return;
                        }
                    }
                }
                if (this.phC.oIF() && dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all levels and all Waterfall have been completed and met the clientBidding waiting time directly ...");
                    Uo();
                }
            }
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3;
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar;
        if (this.oIF == null || btk == null) {
            return;
        }
        lc(btk.dms());
        NP((List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null, ew);
        if (ew != null) {
            EW(btk.dms(), btk.YB(), btk.ypP(), com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(btk.NP(), btk.EW()), ew.lc, ew.Zd);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Failed to load ad...........adnName:" + btk.YB() + " ,slotId:" + btk.dms() + ",slotType:" + btk.dZO() + ",loadSort:" + btk.seu() + ",showSort:" + btk.AJB() + ", adError:" + ew.toString());
        }
        if (btk.dZO() == 0 && NP(btk.dms())) {
            return;
        }
        if (!btk.lc()) {
            this.phC.EW(btk.dms());
        }
        this.phC.EW(btk.seu(), btk.dms());
        if (btk.oA() || btk.Zd()) {
            this.phC.lc();
            eUA();
        }
        if (btk.lc()) {
            if (WDI()) {
                if (this.UtC.size() >= MP()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding ads have ads in the P layer pool directly ...");
                    Uo();
                    return;
                }
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : this.Mw) {
                    if (EW(lcVar2) && dms()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding advertisement has a return result and meets clientBidding. There is an advertisement in the ordinary pool directly ...");
                        Uo();
                        return;
                    }
                }
            }
            this.sq = 2;
            if (jio()) {
                Uo();
            } else {
                NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20006, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20006)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
            }
        } else if (!this.EW.get() && !this.NP.get()) {
            List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list4 = this.UtC;
            if ((list4 != null && list4.size() > 0) || (((list = this.Mw) != null && list.size() > 0) || (((list2 = this.PS) != null && list2.size() > 0) || ((list3 = this.du) != null && list3.size() > 0)))) {
                if (!this.phC.EW() && this.phC.oIF() && dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "There are advertisements in the current advertisement pool and the return conditions of client bididing are met...Give a successful callback...");
                    Uo();
                    return;
                }
            } else if (!this.phC.EW() && this.phC.oIF() && (lcVar = this.dZO) != null && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.mediation.Zd.YB.EW.EW(lcVar.AJB()))) {
                NP(ew, btk);
                return;
            }
            if (!EW(btk) && this.phC.lc(btk.seu()) == 0) {
                int bTk = bTk(btk.seu());
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "onAdFailed--》 load the next layer -nextIdx=" + bTk);
                if (bTk < this.Jjt.size() && !this.phC.Zd(this.Jjt.get(bTk).intValue())) {
                    if (btk.bTk()) {
                        Handler handler = this.oIF;
                        if (handler != null) {
                            handler.removeMessages(4);
                        }
                    } else {
                        Handler handler2 = this.oIF;
                        if (handler2 != null) {
                            handler2.removeMessages(1);
                        }
                    }
                }
                EW(bTk, true);
            }
            if ((this.phC.EW() || this.phC.oIF()) && dms()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all ads have failed to load ....");
                NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), btk);
            }
        }
    }

    public void EW(Jjt jjt) {
        if (jjt == null || jjt.MsH()) {
            return;
        }
        this.phC.EW(jjt.Mw());
        this.phC.EW(jjt.Ps(), jjt.Mw());
        if (jjt.DF() || jjt.KW()) {
            this.phC.lc();
            eUA();
        }
    }

    public boolean EW(com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        if (btk == null) {
            return false;
        }
        return btk.Zd() || btk.oA() || btk.lc();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
    public void EW() {
        if (this.oIF == null || this.NP.get() || this.lc.get() || !this.EW.get()) {
            return;
        }
        this.lc.set(true);
        vWG();
    }

    @JProtect
    public void EW(String str, AtomicBoolean atomicBoolean) {
        if (k_()) {
            return;
        }
        if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().dZO(str)) {
            com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk = new com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk();
            btk.Zd(-1);
            btk.oA(-1);
            NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(44406, "Ad slot ID is invalid"), btk);
        }
        EW(oIF.EW(this.dZO, -1, -1), -1);
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc()).NP(1);
    }

    private void EW(final boolean z) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA.10
            @Override // java.lang.Runnable
            public void run() {
                oA oAVar = oA.this;
                NP.lc lcVar = oAVar.AVU;
                if (lcVar != null) {
                    lcVar.EW(oAVar.bTk, z);
                }
            }
        });
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, String str) {
        Jjt oA = com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().oA(this.bTk, str);
        if (lcVar == null || oA == null) {
            return;
        }
        lcVar.ypP(oA.Ps());
        lcVar.YB(oA.rHn());
        if (lcVar.uZU()) {
            return;
        }
        lcVar.seu(oA.dms());
        lcVar.AJB(oA.PS());
        lcVar.EW(oA.phC());
    }
}
