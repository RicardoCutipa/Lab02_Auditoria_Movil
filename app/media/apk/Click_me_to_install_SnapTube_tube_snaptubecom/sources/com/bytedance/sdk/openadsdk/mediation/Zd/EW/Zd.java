package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.Wd;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.ypP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class Zd extends oA implements com.bytedance.sdk.openadsdk.mediation.EW.NP.EW {
    private AtomicBoolean Gx;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc XN;
    private boolean XS;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP xW;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.oA yh;

    public Zd(Context context, String str) {
        super(context, str);
        this.XS = false;
        this.Gx = new AtomicBoolean(false);
    }

    private View lc(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        final View ob;
        this.XDO = lcVar;
        lcVar.EW(true);
        this.XDO.EW(this.dZO, true, true, false);
        if (this.XDO.vWG() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, this.XDO.rkJ(), seu())) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = this.XDO;
            EW(lcVar2, lcVar2.rkJ());
        }
        NP(false);
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk, "show") + "The type of ad shown：" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(this.XDO.fH()) + ",slotId：" + this.XDO.rkJ() + ",slotType:" + this.XDO.Yx());
        try {
            ((PAGMBannerAd) this.XDO.EW()).pagmBannerAdCallback = (PAGMBannerAdCallback) this.pi;
            ob = ((PAGMBannerAd) this.XDO.EW()).getBannerView();
        } catch (Throwable unused) {
            ob = this.XDO.ob();
        }
        if (!this.XDO.XS() && this.XDO.YB() == 4 && this.XDO.ypP() == 2 && this.yh != null) {
            try {
                bTk(this.XDO);
                throw null;
            } catch (Throwable unused2) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- getGMBannerViewFromNativeAd() has an exception, the information is as follows:");
            }
        }
        if (this.XDO.gJT()) {
            new Object() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.Zd.1
            };
        }
        return ob;
    }

    @JProtect
    public synchronized View NP() {
        List<Jjt> list;
        View view;
        List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> EW;
        try {
            com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(this.dZO, oAVar != null ? oAVar.jio() : null);
            if (!this.Yx && !this.NP.get()) {
                List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW = KW();
                try {
                    list = XN();
                } catch (Throwable unused) {
                    list = null;
                }
                if (list == null || list.size() <= 0) {
                    view = null;
                } else {
                    HashMap<String, com.bytedance.sdk.openadsdk.mediation.lc.lc> oA = oA(KW);
                    view = null;
                    for (Jjt jjt : list) {
                        if (jjt != null) {
                            String Mw = jjt.Mw();
                            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = oA.get(Mw);
                            if (lcVar != null && lcVar.Mw(this.bTk) && !lcVar.Jjt()) {
                                view = lc(lcVar);
                                if (view != null) {
                                    break;
                                }
                            } else {
                                oA(lcVar);
                            }
                            if (jjt.UtC() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, Mw, seu()) && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw, this.dZO, false) == 3 && (EW = com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw, this.dZO)) != null && EW.size() > 0) {
                                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = EW.get(0).EW;
                                if (lcVar2 != null && lcVar2.Mw(this.bTk) && !lcVar2.Jjt()) {
                                    Zd(lcVar2);
                                    view = lc(lcVar2);
                                    if (view != null) {
                                        break;
                                    }
                                } else {
                                    oA(lcVar);
                                }
                            }
                        }
                    }
                }
                if (view == null && KW != null && KW.size() > 0) {
                    for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : KW) {
                        if (lcVar3 != null && lcVar3.Mw(this.bTk) && !lcVar3.Jjt()) {
                            view = lc(lcVar3);
                            if (view != null) {
                                break;
                            }
                        } else {
                            oA(lcVar3);
                        }
                    }
                }
                if (view != null) {
                    this.Yx = true;
                    if (this.XDO != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.XDO);
                        NP(arrayList);
                    }
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, false);
                    return view;
                }
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(KW, this.dZO);
                EW(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40052)));
                return null;
            }
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW((List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null, this.dZO);
            EW(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40052)));
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void Zd() {
        super.Zd();
        this.xW = null;
        this.XN = null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd bTk() {
        if (this.XS) {
            return super.bTk();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void oA() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc lcVar = this.XN;
        if (lcVar != null) {
            lcVar.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdClicked() {
        String str;
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP np = this.xW;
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
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP np = this.xW;
        if (np != null) {
            np.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdReturnRevenue(HashMap<String, String> hashMap) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP np = this.xW;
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
        this.XS = true;
        if (this.xW != null) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
            if (lcVar != null && "admob_m".equals(lcVar.du())) {
                if (!this.Gx.get()) {
                    this.Gx.set(true);
                    dms EW = dms.EW();
                    EW.oIF(this.bTk);
                    dms EW2 = dms.EW();
                    EW2.NP(this.bTk);
                    this.xW.onAdShowed();
                }
            } else {
                dms EW3 = dms.EW();
                EW3.oIF(this.bTk);
                dms EW4 = dms.EW();
                EW4.NP(this.bTk);
                this.xW.onAdShowed();
            }
        }
        if (this.XDO != null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk, "show_listen") + "adSlotId：" + this.XDO.rkJ() + ", adType: " + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(this.XDO.fH()));
            com.bytedance.sdk.openadsdk.mediation.Zd.bTk.YB.EW().NP(this.bTk, this.XDO.rkJ());
            ypP.EW().NP(this.bTk, this.XDO.rkJ());
        }
        NP(true);
        if (Wd.EW(this.XDO)) {
            str = Wd.NP(Thread.currentThread().getStackTrace());
        } else {
            str = null;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 0, str, this.XDO.lc());
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.NP.EW().EW(this.XDO.eZ(), this.XDO.MsH());
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc lcVar2) {
        if (oIF()) {
            this.dZO = lcVar;
            if (lcVar != null) {
                lcVar.Zd(1);
                this.dZO.lc(1);
            }
            this.XN = lcVar2;
            this.pi = this;
            this.XiW = np;
            dZO();
        }
    }

    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.Zd bTk(final com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        return new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.Zd() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.Zd.3
        };
    }

    private void oA(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        if (lcVar != null) {
            lcVar.EW(this.dZO, false, lcVar.Mw(this.bTk), lcVar.Jjt());
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.oA oAVar) {
        this.yh = oAVar;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP np) {
        this.xW = np;
    }

    public void EW(boolean z) {
        this.fg.put("allow_show_close_btn", Boolean.valueOf(z));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc lcVar = this.XN;
        if (lcVar != null) {
            lcVar.EW(ew);
        }
    }

    private void EW(@NonNull final PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.Zd.2
            @Override // java.lang.Runnable
            public void run() {
                if (Zd.this.xW != null) {
                    Zd.this.xW.onAdShowFailed(pAGMErrorModel);
                }
            }
        });
    }

    public boolean lc() {
        List<Jjt> list;
        try {
            list = XN();
        } catch (Throwable unused) {
            list = null;
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        return com.bytedance.sdk.openadsdk.mediation.YB.YB.EW(this.UtC, this.PS, this.Mw, this.dZO, this.Yx, this.NP, fH(), seu(), list, oAVar != null ? oAVar.jio() : null);
    }

    private void NP(boolean z) {
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
        if (lcVar != null && lcVar.vWG() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, this.XDO.rkJ(), seu())) {
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(this.XDO.rkJ(), this.dZO, this.fg, z, this.FEW, this.rkJ, this.kso, this.XiW);
        }
    }
}
