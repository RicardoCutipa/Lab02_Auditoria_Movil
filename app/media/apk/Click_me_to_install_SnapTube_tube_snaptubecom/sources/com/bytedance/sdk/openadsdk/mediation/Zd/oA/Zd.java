package com.bytedance.sdk.openadsdk.mediation.Zd.oA;

import android.app.Activity;
import android.content.Context;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.UtC;
import com.bytedance.sdk.openadsdk.mediation.YB.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.ypP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public abstract class Zd extends com.bytedance.sdk.openadsdk.mediation.Zd.EW.oA {
    protected boolean xW;

    /* loaded from: classes.dex */
    public interface EW {
        void EW();
    }

    public Zd(Context context, String str) {
        super(context, str);
        this.xW = false;
    }

    private boolean chG() {
        boolean oA = UtC.oA(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
        boolean Zd = UtC.Zd(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Whether the setting is executed on a weak network: " + com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Jjt() + ", the current network environment: 2G-type=" + oA + ",3G-type=" + Zd);
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Jjt()) {
            if (oA || Zd) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void oA(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        if (lcVar != null) {
            lcVar.EW(this.dZO, false, lcVar.Mw(this.bTk), lcVar.Jjt());
        }
    }

    public void EW(boolean z) {
        this.xW = z;
    }

    public boolean kso() {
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
        return YB.EW(this.UtC, this.PS, this.Mw, this.dZO, this.Yx, this.NP, this.bTk, seu(), list, str);
    }

    public void ktR() {
        boolean z;
        if ((this.XDO.eZ() == 10 || this.XDO.eZ() == 8 || this.XDO.eZ() == 7) && this.XDO.AVU() && this.XDO.sq() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().NP(this.bTk, seu()) != 0) {
            z = false;
        } else {
            z = true;
        }
        if (this.XDO.vWG() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, this.XDO.rkJ(), seu())) {
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(this.XDO.rkJ(), this.dZO, this.fg, z, this.FEW, this.rkJ, this.kso, this.XiW);
        }
    }

    public boolean lc() {
        return this.xW;
    }

    public void pi() {
        com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().EW(this.kso, this.bTk, seu());
    }

    private boolean EW(List<Jjt> list, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2, boolean z, Activity activity) {
        List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> EW2;
        List<com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA> EW3;
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar;
        HashMap<String, com.bytedance.sdk.openadsdk.mediation.lc.lc> oA = oA(list2);
        for (Jjt jjt : list) {
            if (jjt != null) {
                String Mw = jjt.Mw();
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = oA.get(Mw);
                if (lcVar2 != null) {
                    if (z) {
                        if (lcVar2.sq()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(this.bTk, lcVar2.rkJ()) + "Advertisements that have been cached under weak network conditions, adType:" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar2.fH()) + ",isReady()：" + lcVar2.Mw(this.bTk));
                            if (lcVar2.Mw(this.bTk) && !lcVar2.Jjt()) {
                                EW(lcVar2, activity);
                                return true;
                            }
                            oA(lcVar2);
                        }
                    } else if (lcVar2.Mw(this.bTk) && !lcVar2.Jjt()) {
                        EW(lcVar2, activity);
                        return true;
                    } else {
                        oA(lcVar2);
                    }
                }
                if (jjt.UtC() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, Mw, seu()) && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw, this.dZO, false) == 3 && (EW3 = com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw, this.dZO)) != null && EW3.size() > 0 && (lcVar = EW3.get(0).EW) != null) {
                    if (z) {
                        if (lcVar.sq()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(this.bTk, lcVar.rkJ()) + "Advertisements that have been cached under weak network conditions, adType:" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar.fH()) + ",isReady()：" + lcVar.Mw(this.bTk));
                            if (lcVar.Mw(this.bTk) && !lcVar.Jjt()) {
                                Zd(lcVar);
                                EW(lcVar, activity);
                                return true;
                            }
                            oA(lcVar);
                        } else {
                            continue;
                        }
                    } else if (lcVar.Mw(this.bTk) && !lcVar.Jjt()) {
                        Zd(lcVar);
                        EW(lcVar, activity);
                        return true;
                    } else {
                        oA(lcVar);
                    }
                }
            }
        }
        if (z && this.XDO == null) {
            for (Jjt jjt2 : list) {
                if (jjt2 != null) {
                    String Mw2 = jjt2.Mw();
                    com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 = oA.get(Mw2);
                    if (lcVar3 != null && lcVar3.Mw(this.bTk) && !lcVar3.Jjt()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(this.bTk, lcVar3.rkJ()) + "There is no good advertisement in the case of weak networks, so directly displayed according to the priority, advertising type:" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar3.fH()) + ", isReady ():" + lcVar3.Mw(this.bTk));
                        EW(lcVar3, activity);
                        return true;
                    }
                    oA(lcVar3);
                    if (jjt2.UtC() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(this.bTk, Mw2, seu()) && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw2, this.dZO, false) == 3 && (EW2 = com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw2, this.dZO)) != null && EW2.size() > 0) {
                        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar4 = EW2.get(0).EW;
                        if (lcVar4 != null && lcVar4.Mw(this.bTk) && !lcVar4.Jjt()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(this.bTk, lcVar4.rkJ()) + "There is no good advertisement in the case of weak networks, so according to the priority display, the advertisement type:" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar4.fH()) + ", isReady ():" + lcVar4.Mw(this.bTk));
                            Zd(lcVar4);
                            EW(lcVar4, activity);
                            return true;
                        }
                        oA(lcVar4);
                    }
                }
            }
        }
        return false;
    }

    public void lc(final com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = lcVar;
                if (lcVar2 != null && lcVar2.AVU() && lcVar.sq() && !Zd.this.XDO.XS()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(Zd.this.bTk, lcVar.rkJ()) + "triggered preloading during show【" + lcVar.du() + "】, loadSort: " + lcVar.XDO() + ", showSort: " + lcVar.oKp());
                    com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP EW2 = com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW();
                    Zd zd = Zd.this;
                    EW2.NP(zd.kso, zd.bTk, zd.seu());
                }
            }
        });
    }

    @JProtect
    public void EW(Activity activity, EW ew) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        List<Jjt> list = null;
        String jio = oAVar != null ? oAVar.jio() : null;
        if (this.Yx) {
            com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.dZO;
            lcVar.lc(lcVar.qcH());
            this.dZO.dZO(oIF.lc());
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(this.dZO, jio);
        boolean chG = chG();
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> KW = KW();
        try {
            list = XN();
        } catch (Throwable unused) {
        }
        if (list == null || list.size() <= 0 || !EW(list, KW, chG, activity)) {
            if (KW != null && KW.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : KW) {
                    if (lcVar2 != null) {
                        if (chG) {
                            if (lcVar2.sq()) {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(this.bTk, lcVar2.rkJ()) + "In the case of weak networks, it has cached a good advertisement, advertising type:" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar2.fH()) + ", isReady ():" + lcVar2.Mw(this.bTk));
                            } else {
                                continue;
                            }
                        }
                        if (lcVar2.Mw(this.bTk) && !lcVar2.Jjt()) {
                            EW(lcVar2, activity);
                            return;
                        }
                        oA(lcVar2);
                    }
                }
                if (chG && this.XDO == null) {
                    for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : KW) {
                        if (lcVar3 != null && lcVar3.Mw(this.bTk) && !lcVar3.Jjt()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(this.bTk, lcVar3.rkJ()) + "There is no good advertisement in the case of weak networks, so directly displayed according to the priority, advertising type:" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar3.fH()) + ", isReady ():" + lcVar3.Mw(this.bTk));
                            EW(lcVar3, activity);
                            return;
                        }
                        oA(lcVar3);
                    }
                }
            }
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(KW, this.dZO);
            if (ew != null) {
                ew.EW();
            }
        }
    }

    @JProtect
    public void EW(final com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, final Activity activity) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.Zd.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = lcVar;
                if (lcVar2 != null) {
                    Zd.this.XDO = lcVar2;
                    lcVar2.EW(true);
                    Zd zd = Zd.this;
                    zd.XDO.EW(zd.dZO, true, true, false);
                    if (Zd.this.XDO.vWG()) {
                        com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW EW2 = com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW();
                        Zd zd2 = Zd.this;
                        if (EW2.Zd(zd2.bTk, zd2.XDO.rkJ(), Zd.this.seu())) {
                            Zd zd3 = Zd.this;
                            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 = zd3.XDO;
                            zd3.EW(lcVar3, lcVar3.rkJ());
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(Zd.this.bTk, "show"));
                    sb.append("Displayed advertising type:");
                    sb.append(com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(Zd.this.XDO.fH()));
                    sb.append(", slotid:");
                    sb.append(Zd.this.XDO.rkJ());
                    sb.append(", slottype:");
                    sb.append(Zd.this.XDO.Yx());
                    sb.append(", isready ():");
                    Zd zd4 = Zd.this;
                    sb.append(zd4.XDO.Mw(zd4.bTk));
                    sb.append(", Whether it is a cache advertisement:");
                    sb.append(Zd.this.XDO.sq());
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, sb.toString());
                    int eZ = Zd.this.XDO.eZ();
                    if (eZ == 7) {
                        Zd zd5 = Zd.this;
                        ((PAGMRewardAd) Zd.this.XDO.EW()).pagmRewardAdCallback = (PAGMRewardAdCallback) zd5.pi;
                        try {
                            ((PAGMRewardAd) zd5.XDO.EW()).showAd(activity);
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA(PAGUserInfoForSegment.TAG, "showRewardAd() failed, ", th.getMessage());
                        }
                    } else if (eZ == 8) {
                        Zd zd6 = Zd.this;
                        ((PAGMInterstitialAd) Zd.this.XDO.EW()).pagmInterstitialAdCallback = (PAGMInterstitialAdCallback) zd6.pi;
                        try {
                            ((PAGMInterstitialAd) zd6.XDO.EW()).showAd(activity);
                        } catch (Throwable th2) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA(PAGUserInfoForSegment.TAG, "showInterstitialAd() failed, ", th2.getMessage());
                        }
                    }
                    dms EW3 = dms.EW();
                    EW3.NP(Zd.this.bTk);
                    ypP EW4 = ypP.EW();
                    Zd zd7 = Zd.this;
                    EW4.NP(zd7.bTk, zd7.XDO.rkJ());
                    Zd.this.Yx = true;
                    if (Zd.this.XDO != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Zd.this.XDO);
                        Zd.this.NP(arrayList);
                    }
                    Zd zd8 = Zd.this;
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(zd8.XDO, zd8.dZO, false);
                    com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW.EW(Zd.this.XDO);
                    com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP EW5 = com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW();
                    Zd zd9 = Zd.this;
                    if (EW5.NP(zd9.bTk, zd9.seu()) == 3) {
                        if (eZ == 7 || eZ == 8) {
                            com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP EW6 = com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW();
                            Zd zd10 = Zd.this;
                            EW6.lc(zd10.kso, zd10.bTk, zd10.seu());
                        }
                    }
                }
            }
        });
    }
}
