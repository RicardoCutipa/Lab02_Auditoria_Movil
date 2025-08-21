package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.Wd;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.ypP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class AJB extends oA implements com.bytedance.sdk.openadsdk.mediation.EW.NP.Zd {
    private AtomicBoolean Gx;
    private boolean XN;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc XS;
    private Context xW;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.NP yh;

    public AJB(Context context, String str) {
        super(context, str);
        this.XN = false;
        this.Gx = new AtomicBoolean(false);
        this.xW = context;
    }

    public boolean NP() {
        List<Jjt> list;
        String str = null;
        try {
            list = XN();
        } catch (Throwable unused) {
            list = null;
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null) {
            str = oAVar.jio();
        }
        return com.bytedance.sdk.openadsdk.mediation.YB.YB.EW(this.UtC, this.PS, this.Mw, this.dZO, this.Yx, this.NP, fH(), seu(), list, str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void Zd() {
        super.Zd();
        this.xW = null;
        this.yh = null;
        this.XS = null;
    }

    public void lc() {
        if (this.XDO.vWG() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, this.XDO.rkJ(), seu())) {
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(this.XDO.rkJ(), this.dZO, this.fg, true, this.FEW, this.rkJ, this.xW, this.XiW);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void oA() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc lcVar = this.XS;
        if (lcVar != null) {
            lcVar.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdClicked() {
        String str;
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.NP np = this.yh;
        if (np != null) {
            np.onAdClicked();
        }
        if (Wd.EW(this.XDO)) {
            str = Wd.NP(Thread.currentThread().getStackTrace());
        } else {
            str = null;
        }
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(lcVar, this.dZO, 0, str, lcVar.Zd());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdDismissed() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.NP np = this.yh;
        if (np != null) {
            np.onAdDismissed();
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().EW(this.xW, this.bTk, seu());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdReturnRevenue(HashMap<String, String> hashMap) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.NP np = this.yh;
        if (np != null) {
            np.onAdReturnRevenue(hashMap);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
        String str;
        if (Wd.EW(this.XDO)) {
            str = Wd.NP(Thread.currentThread().getStackTrace());
        } else {
            str = null;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, new com.bytedance.sdk.openadsdk.mediation.NP.EW(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()), 1, 0, str);
        EW(pAGMErrorModel);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdShowed() {
        String str;
        if (this.yh != null) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
            if (lcVar != null && "admob_m".equals(lcVar.du())) {
                if (!this.Gx.get()) {
                    this.Gx.set(true);
                }
            }
            this.yh.onAdShowed();
        }
        dms EW = dms.EW();
        EW.oIF(this.bTk);
        if (this.XDO != null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk, "show_listen") + "adSlotId：" + this.XDO.rkJ() + ", adType: " + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(this.XDO.fH()));
            com.bytedance.sdk.openadsdk.mediation.Zd.bTk.YB.EW().NP(this.bTk, this.XDO.rkJ());
        }
        lc();
        if (Wd.EW(this.XDO)) {
            str = Wd.NP(Thread.currentThread().getStackTrace());
        } else {
            str = null;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 0, str, this.XDO.lc());
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.NP.EW().EW(this.XDO.eZ(), this.XDO.MsH());
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.seu seuVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk btk, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc lcVar2, int i) {
        if (oIF()) {
            this.dZO = lcVar;
            if (lcVar != null) {
                lcVar.Zd(3);
                this.dZO.lc(1);
            }
            this.FEW = btk;
            this.XS = lcVar2;
            if (i != -1) {
                this.fg.put("ad_load_timeout", Integer.valueOf(i));
            }
            this.pi = this;
            this.XiW = seuVar;
            dZO();
        }
    }

    private void lc(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        if (lcVar != null) {
            lcVar.EW(this.dZO, false, lcVar.Mw(this.bTk), lcVar.Jjt());
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.seu seuVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk btk, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc lcVar2) {
        EW(lcVar, seuVar, btk, lcVar2, -1);
    }

    public void EW(int i) {
        this.fg.put("ad_load_timeout", Integer.valueOf(i));
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.NP np) {
        this.yh = np;
    }

    @JProtect
    public void EW(Activity activity) {
        boolean z;
        boolean z2;
        List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> EW;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        List<Jjt> list = null;
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(this.dZO, oAVar != null ? oAVar.jio() : null);
        if (this.Yx) {
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW((List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null, this.dZO);
            EW(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40052)));
            return;
        }
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW = KW();
        if (activity != null && !this.NP.get()) {
            try {
                list = XN();
            } catch (Throwable unused) {
            }
            if (list != null && list.size() > 0) {
                HashMap<String, com.bytedance.sdk.openadsdk.mediation.lc.lc> oA = oA(KW);
                for (Jjt jjt : list) {
                    if (jjt != null) {
                        String Mw = jjt.Mw();
                        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = oA.get(Mw);
                        if (lcVar != null && lcVar.Mw(this.bTk) && !lcVar.Jjt()) {
                            EW(lcVar, activity);
                        } else {
                            lc(lcVar);
                            if (jjt.UtC() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, Mw, seu()) && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw, this.dZO, false) == 3 && (EW = com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw, this.dZO)) != null && EW.size() > 0) {
                                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = EW.get(0).EW;
                                if (lcVar2 != null && lcVar2.Mw(this.bTk) && !lcVar2.Jjt()) {
                                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk, "show") + "adSlotId: " + lcVar2.rkJ() + ", ad type: " + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar2.fH()) + ",isReady():" + lcVar2.Mw(this.bTk));
                                    Zd(lcVar2);
                                    EW(lcVar2, activity);
                                } else {
                                    lc(lcVar2);
                                }
                            }
                        }
                        z = true;
                        z2 = true;
                        break;
                    }
                }
            }
            z = false;
            z2 = false;
            if (!z && KW != null && KW.size() > 0) {
                Iterator<com.bytedance.sdk.openadsdk.mediation.lc.lc> it2 = KW.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    com.bytedance.sdk.openadsdk.mediation.lc.lc next = it2.next();
                    if (next != null && next.Mw(this.bTk) && !next.Jjt()) {
                        EW(next, activity);
                        z2 = true;
                        break;
                    }
                    lc(next);
                }
            }
            if (z2) {
                this.Yx = true;
                if (this.XDO != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.XDO);
                    NP(arrayList);
                }
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, false);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(KW, this.dZO);
            EW(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40052)));
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(KW, this.dZO);
        EW(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40052)));
    }

    private void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, Activity activity) {
        this.XDO = lcVar;
        lcVar.EW(true);
        this.XDO.EW(this.dZO, true, true, false);
        if (this.XDO.vWG() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, this.XDO.rkJ(), seu())) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = this.XDO;
            EW(lcVar2, lcVar2.rkJ());
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk, "show") + "show ad type：" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(this.XDO.fH()) + ",slotId：" + this.XDO.rkJ() + ",slotType:" + this.XDO.Yx());
        dms EW = dms.EW();
        StringBuilder sb = new StringBuilder();
        sb.append(this.bTk);
        EW.NP(sb.toString());
        ypP.EW().NP(this.bTk, this.XDO.rkJ());
        try {
            ((PAGMAppOpenAd) this.XDO.EW()).pagmAppOpenAdCallback = (PAGMAppOpenAdCallback) this.pi;
            ((PAGMAppOpenAd) this.XDO.EW()).showAd(activity);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc lcVar = this.XS;
        if (lcVar != null) {
            lcVar.EW(ew);
        }
    }

    private void EW(@NonNull final PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.AJB.1
            @Override // java.lang.Runnable
            public void run() {
                if (AJB.this.yh != null) {
                    AJB.this.yh.onAdShowFailed(pAGMErrorModel);
                }
            }
        });
    }
}
