package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Zd.NP;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA {
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW EW;
    private final com.bytedance.sdk.openadsdk.component.reward.view.bTk NP;
    private EW lc;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.NP.NP np, int i);

        void Mw();
    }

    public oA(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.EW = ew;
        this.NP = new com.bytedance.sdk.openadsdk.component.reward.view.bTk(ew);
    }

    private int dZO() {
        int Ws = this.EW.NP.Ws();
        if (Ws <= 5000 && Ws >= 0) {
            if (Ws < 1000) {
                Ws += 1000;
            }
            int EW2 = com.bytedance.sdk.openadsdk.core.PS.Zd().EW(this.EW.NP.KO());
            if (EW2 <= 5000 && EW2 >= 0) {
                if (EW2 < 1000) {
                    EW2 += 1000;
                }
                return Math.min(Ws, EW2);
            }
        }
        return -1;
    }

    private void seu() {
        if (rHn.du(this.EW.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            if (ew.oKp) {
                ew.WDI.NP(true);
                this.EW.DF.EW(true);
            }
        }
    }

    public void EW() {
        this.NP.EW();
    }

    public void NP() {
        this.NP.lc();
    }

    public void Zd() {
        EW(true);
    }

    public EW bTk() {
        return this.lc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
        if (com.bytedance.sdk.openadsdk.core.model.rHn.seu(r5.EW.NP) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean lc(com.bytedance.sdk.openadsdk.component.reward.NP.NP r6) {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r5.EW
            int r1 = r5.dZO()
            r0.dZO = r1
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r5.EW
            int r1 = r0.dZO
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            boolean r0 = r0.oA()
            r1 = 0
            if (r0 != 0) goto L91
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r5.EW
            int r2 = r0.dZO
            r3 = -1
            r4 = 1
            if (r2 != r3) goto L50
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.rHn.dZO(r0)
            if (r0 == 0) goto L33
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r5.EW
            com.bytedance.sdk.openadsdk.component.reward.EW.UtC r0 = r0.MP
            boolean r0 = r0.UtC()
            if (r0 == 0) goto L33
            r6.fH()
            goto L75
        L33:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r5.EW
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.rHn.AJB(r0)
            if (r0 == 0) goto L4b
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r5.EW
            com.bytedance.sdk.openadsdk.component.reward.EW.UtC r0 = r0.MP
            boolean r0 = r0.UtC()
            if (r0 == 0) goto L4b
            r6.fH()
            goto L75
        L4b:
            r6.Jjt()
        L4e:
            r6 = 1
            goto L76
        L50:
            if (r2 < 0) goto L75
            java.util.concurrent.atomic.AtomicBoolean r6 = r0.phC
            r6.set(r1)
            android.os.Message r6 = android.os.Message.obtain()
            r0 = 700(0x2bc, float:9.81E-43)
            r6.what = r0
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r5.EW
            int r2 = r0.dZO
            r6.arg1 = r2
            com.bytedance.sdk.component.utils.rkJ r0 = r0.pi
            r0.sendMessage(r6)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r6 = r5.EW
            com.bytedance.sdk.openadsdk.core.model.UtC r6 = r6.NP
            boolean r6 = com.bytedance.sdk.openadsdk.core.model.rHn.seu(r6)
            if (r6 != 0) goto L75
            goto L4e
        L75:
            r6 = 0
        L76:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r5.EW
            com.bytedance.sdk.openadsdk.component.reward.EW.UtC r0 = r0.MP
            boolean r0 = r0.XiW()
            if (r0 == 0) goto L81
            goto L82
        L81:
            r1 = r6
        L82:
            if (r1 == 0) goto L90
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r6 = r5.EW
            com.bytedance.sdk.openadsdk.utils.YB r0 = r6.XS
            if (r0 == 0) goto L90
            int r6 = r6.dZO
            long r1 = (long) r6
            r0.EW(r1)
        L90:
            return r4
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.EW.oA.lc(com.bytedance.sdk.openadsdk.component.reward.NP.NP):boolean");
    }

    public boolean oA() {
        com.bytedance.sdk.openadsdk.component.reward.view.bTk btk = this.NP;
        if (btk != null) {
            return btk.oA();
        }
        return false;
    }

    public boolean oIF() {
        return this.NP.bTk();
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.oA oAVar) {
        this.NP.EW(oAVar);
    }

    public void NP(com.bytedance.sdk.openadsdk.component.reward.NP.NP np) {
        int xPu = this.EW.NP.xPu();
        if (rHn.UtC(this.EW.NP)) {
            xPu = (this.EW.NP.JWZ() + 1) * 1000;
        }
        if (xPu == -1) {
            if (rHn.dZO(this.EW.NP)) {
                if (rHn.rHn(this.EW.NP) && this.EW.rkJ.oIF()) {
                    np.Jjt();
                    return;
                } else {
                    np.fH();
                    return;
                }
            }
            np.Jjt();
        } else if (xPu < 0) {
            return;
        } else {
            this.EW.WDI.Zd(false);
            if (rHn.dZO(this.EW.NP)) {
                if (rHn.rHn(this.EW.NP) && this.EW.rkJ.oIF()) {
                    this.EW.pi.sendEmptyMessageDelayed(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, xPu);
                } else {
                    this.EW.pi.sendEmptyMessageDelayed(1, xPu);
                    return;
                }
            } else {
                this.EW.pi.sendEmptyMessageDelayed(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, xPu);
            }
        }
        com.bytedance.sdk.openadsdk.utils.YB yb = this.EW.XS;
        if (yb != null) {
            yb.EW(xPu);
        }
    }

    public void EW(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.NP.NP np, int i) {
        int i2;
        if (this.EW != null) {
            com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("videoForceBreak", this.EW.NP);
        }
        Objects.toString(np);
        if (this.EW.uZU.isFinishing() || np == null) {
            return;
        }
        this.EW.Uo.ypP();
        if (z2) {
            this.EW.Jjt.set(true);
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        boolean z4 = false;
        if (ew.XN && !ew.Mw.get() && !com.bytedance.sdk.openadsdk.core.model.Mw.dZO(this.EW.NP) && (!com.bytedance.sdk.openadsdk.core.model.Mw.NP(this.EW.NP) || !this.EW.Jjt.get() || !this.EW.PS.get())) {
            if (com.bytedance.sdk.openadsdk.core.model.Mw.NP(this.EW.NP) && z3) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.core.model.Mw.NP(this.EW.NP) || com.bytedance.sdk.openadsdk.core.model.Mw.lc(this.EW.NP) || com.bytedance.sdk.openadsdk.core.model.Mw.Zd(this.EW.NP)) {
                this.EW.WDI.lc(false);
                np.Jjt();
                return;
            }
        }
        if (this.EW.uZU.isDestroyed() || this.EW.uZU.isFinishing()) {
            return;
        }
        if (this.EW.NP.PKB()) {
            com.bytedance.sdk.openadsdk.component.reward.view.dZO dzo = this.EW.XiW;
            com.bytedance.sdk.openadsdk.core.seu.lc brandBannerController = (dzo == null || dzo.EW() == null) ? null : dzo.EW().getBrandBannerController();
            if (brandBannerController != null) {
                brandBannerController.NP();
            }
            this.EW.uZU.finish();
            return;
        }
        EW ew2 = this.lc;
        if (ew2 != null) {
            ew2.EW(z, z2, z3, np, i);
            return;
        }
        this.EW.rHn.dms();
        this.EW.MP.MsH();
        this.EW.YB.set(false);
        this.EW.ypP.set(false);
        this.EW.nY.EW();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
        Wd wd = ew3.WDI;
        if (!ew3.oIF && ew3.NP.YG()) {
            z4 = true;
        }
        wd.EW(z4);
        if (this.EW.AJB.getAndSet(true)) {
            return;
        }
        if (rHn.NP(this.EW.NP)) {
            HashMap hashMap = new HashMap();
            if (this.EW.MP.Uo()) {
                i2 = 1;
            } else {
                i2 = !this.EW.MP.du() ? -1 : 2;
            }
            hashMap.put("webview_state", Integer.valueOf(i2));
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = this.EW;
            com.bytedance.sdk.openadsdk.Zd.lc.EW(ew4.NP, ew4.oA, z, z2, z3, ew4.uZU.isFinishing(), i, hashMap);
        }
        if (this.EW.NP.EW() && rHn.oIF(this.EW.NP) && z) {
            this.EW.WDI.Zd(true);
        }
        if (rHn.oIF(this.EW.NP)) {
            this.EW.WDI.lc(true);
        }
        seu();
        if (rHn.oA(this.EW.NP)) {
            this.EW.WDI.lc(true);
            this.EW.Uo.lc();
            com.bytedance.sdk.openadsdk.component.reward.view.dZO dzo2 = this.EW.XiW;
            if (dzo2 != null) {
                dzo2.bTk();
            }
            this.EW.rkJ.UtC();
            return;
        }
        EW(z, np);
    }

    public void lc() {
        this.NP.Zd();
    }

    public void EW(boolean z, com.bytedance.sdk.openadsdk.component.reward.NP.NP np) {
        Jjt jjt;
        if (rHn.UtC(this.EW.NP)) {
            return;
        }
        this.EW.UtC.set(z);
        np.Wd();
        if (this.EW.NP.ZdT()) {
            this.EW.WDI.Zd(false);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            ew.WDI.Zd(rHn.UtC(ew.NP));
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
        ew2.WDI.lc(rHn.oIF(ew2.NP));
        if (this.EW.NP.EW() && rHn.oIF(this.EW.NP) && z) {
            this.EW.WDI.Zd(true);
        }
        this.EW.MP.KW();
        com.bytedance.sdk.openadsdk.core.model.Mw mw = this.EW.Uo.Jjt;
        if (mw != null) {
            mw.Zd();
        }
        this.EW.Uo.lc();
        com.bytedance.sdk.openadsdk.component.reward.view.dZO dzo = this.EW.XiW;
        if (dzo != null) {
            dzo.bTk();
        }
        dZO dzo2 = this.EW.rkJ;
        if (dzo2 != null) {
            dzo2.oIF(dZO.NP);
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.UtC.EW(ew3.kso, ew3.NP))) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = this.EW;
            com.bytedance.sdk.openadsdk.utils.du.EW(ew4.uZU, rHn.dms(ew4.NP), this.EW.NP, NP.EW.lc);
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.EW.NP) && (jjt = this.EW.xW) != null) {
            jjt.bTk();
        }
        if (!com.bytedance.sdk.openadsdk.core.model.UtC.EW(this.EW.NP) && (com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.EW.NP) || !this.EW.MP.uZU())) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew5 = this.EW;
            if (com.bytedance.sdk.openadsdk.core.model.UtC.EW(ew5.NP, ew5.MP.UtC(), this.EW.MP.pi(), this.EW.xW.ypP(), this.EW.MP.nY()) || rHn.oIF(this.EW.NP)) {
                if (!com.bytedance.sdk.openadsdk.core.model.UtC.Zd(this.EW.NP) && !rHn.oIF(this.EW.NP) && !com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.EW.NP)) {
                    this.EW.MP.EW(true, 0, (String) null);
                }
                if (rHn.oIF(this.EW.NP)) {
                    if (rHn.rHn(this.EW.NP) && !this.EW.MP.Uo()) {
                        if (!this.EW.MP.UtC()) {
                            if (this.EW.rkJ.Zd() != null) {
                                this.EW.rkJ.Zd().EW(2);
                            }
                            this.EW.rkJ.oA();
                            return;
                        }
                        if (this.EW.rkJ.Zd() != null) {
                            this.EW.rkJ.Zd().EW(-1);
                        }
                        this.EW.rkJ.bTk();
                        this.EW.WDI.Zd(false);
                        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew6 = this.EW;
                        ew6.rkJ.EW(ew6.MsH.oA());
                        return;
                    }
                    if (this.EW.MP.Uo() && this.EW.rkJ.Zd() != null) {
                        this.EW.rkJ.Zd().EW(1);
                    }
                    NP(np);
                } else {
                    lc(np);
                }
                EW(np);
                return;
            }
        }
        Zd();
    }

    public void EW(com.bytedance.sdk.openadsdk.component.reward.NP.NP np) {
        this.EW.MP.EW(0.0f);
        this.EW.Uo.EW(0.0f);
        if (!com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.EW.NP)) {
            this.EW.xW.EW(8);
            this.EW.MP.NP(0);
            this.EW.MP.qcH();
        } else {
            this.EW.MP.NP(8);
            this.EW.xW.EW(0);
            this.EW.xW.oIF();
        }
        if (this.EW.oIF) {
            jio.EW((View) np.Wd, 0);
            this.EW.Uo.oA(8);
        }
        this.EW.Uo.lc(8);
        this.EW.Uo.oIF();
        if (com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.EW.NP)) {
            this.EW.pi.sendEmptyMessageDelayed(800, 100L);
            return;
        }
        this.EW.pi.sendEmptyMessageDelayed(500, 100L);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        ew.MP.EW(ew.oKp, true);
        this.EW.MP.lc(true);
        this.EW.MP.NP(true);
        DF ypP = this.EW.MP.ypP();
        if (ypP != null) {
            ypP.EW("prerender_page_show", (JSONObject) null);
        }
    }

    public void EW(boolean z) {
        if (!com.bytedance.sdk.openadsdk.core.model.UtC.Zd(this.EW.NP)) {
            this.EW.MP.EW(false, TTAdConstant.DOWNLOAD_URL_CODE, "end_card_timeout");
        }
        this.EW.MP.DF();
        this.EW.MP.NP(8);
        this.EW.xW.EW(8);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        if (ew.oIF) {
            jio.EW((View) ew.gJT.Wd, 8);
            this.EW.Uo.oA(0);
        }
        this.EW.Uo.lc(8);
        if (this.EW.NP.ZdT()) {
            if (!this.NP.EW(this.EW.rHn)) {
                this.EW.uZU.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.bTk btk = this.EW.chG;
            if (btk != null) {
                this.NP.EW(btk.fH().oIF());
            }
            this.NP.NP();
        }
        this.EW.Uo.oIF();
        if (z) {
            lc(this.EW.gJT);
        }
        this.EW.WDI.lc(false);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
        ew2.MsH.EW(ew2.NP.oO());
    }

    public void EW(EW ew) {
        this.lc = ew;
    }
}
