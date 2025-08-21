package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.fH;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import io.intercom.android.sdk.models.carousel.ActionType;
/* loaded from: classes.dex */
public class Zd extends EW {
    private boolean bTk;
    int oA;

    public Zd(NP np, UtC utC, int i) {
        super(np, utC, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zd(int i) {
        int du = PS.Zd().du(String.valueOf(this.lc.bTk));
        if (PS.Zd().bTk(String.valueOf(this.lc.bTk)) && (UtC.oA(this.lc.NP) || this.lc.lc)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
            if (!ew.eUA) {
                ew.EW(true);
            }
            if (i <= du) {
                oA(du - i);
                this.lc.WDI.oA(false);
                return;
            }
            NP();
        } else if (i >= du) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
            if (!ew2.eUA) {
                ew2.EW(true);
            }
            NP();
        }
    }

    private void oA(int i) {
        this.lc.WDI.EW(null, new SpannableStringBuilder(String.format(du.EW(PS.EW(), "tt_skip_ad_time_text"), Integer.valueOf(i))));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW
    public void NP() {
        if (!UtC.oA(this.lc.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
            if (!ew.lc) {
                ew.WDI.EW(null, "X");
                this.lc.WDI.oA(true);
            }
        }
        this.lc.WDI.EW(null, TTAdDislikeToast.getSkipText());
        this.lc.WDI.oA(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public boolean a_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public String b_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void c_() {
        if (this.lc.NP.sZ() != 100.0f) {
            this.bTk = true;
        }
        KW();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.activity.bTk
    public void lc(Activity activity) {
        super.lc(activity);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew == null || !NP(ew.NP) || EW(this.lc.NP)) {
            return;
        }
        if (this.bTk) {
            this.bTk = false;
            XiW();
        } else if (this.lc.MP.xW()) {
            XiW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW
    public void oIF() {
        MsH();
        if (this.dZO.EW()) {
            this.lc.XiW.AJB();
        }
    }

    private boolean EW(UtC utC) {
        return utC == null || utC.sZ() == 100.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean EW(long r10, boolean r12) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.Zd.EW(long, boolean):boolean");
    }

    private boolean NP(UtC utC) {
        if (utC == null) {
            return false;
        }
        return PS.Zd().fg(String.valueOf(this.lc.bTk));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW
    public void lc() {
        final View AJB = this.lc.Uo.AJB();
        if (AJB != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.Zd.1
                /* JADX WARN: Removed duplicated region for block: B:30:0x00d7 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00d8  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 249
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.Zd.AnonymousClass1.onClick(android.view.View):void");
                }
            };
            AJB.setOnClickListener(onClickListener);
            AJB.setTag(AJB.getId(), onClickListener);
        }
        this.lc.WDI.EW(new com.bytedance.sdk.openadsdk.component.reward.top.NP() { // from class: com.bytedance.sdk.openadsdk.activity.Zd.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void EW(View view) {
                if (rHn.dZO(Zd.this.lc.NP) && (rHn.UtC(Zd.this.lc.NP) || Zd.this.lc.AJB.get())) {
                    if (Zd.this.lc.rkJ.EW()) {
                        Zd.this.lc.rkJ.EW(5);
                    } else {
                        Zd.this.lc.MP.dZO();
                    }
                } else if (!rHn.UtC(Zd.this.lc.NP) && (!Mw.EW(Zd.this.lc.NP) || Zd.this.lc.Mw.get())) {
                    if (Zd.this.lc.NP.xp()) {
                        if (Zd.this.lc.Uo.YB() != null) {
                            Zd.this.lc.NP.xW(2);
                            Zd.this.lc.Uo.PS();
                            return;
                        }
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = Zd.this.lc;
                    if (!ew.lc && ew.NP.amr() && !Zd.this.lc.NP.ZdT()) {
                        Zd.this.lc.NP.xW(13);
                        try {
                            Zd.this.lc.Uo.PS();
                            return;
                        } catch (Exception unused) {
                        }
                    }
                    Jjt.EW ew2 = new Jjt.EW();
                    ew2.EW(Zd.this.lc.rHn.oIF());
                    ew2.lc(Zd.this.lc.rHn.du());
                    ew2.NP(Zd.this.lc.rHn.YB());
                    ew2.lc(3);
                    ew2.Zd(Zd.this.lc.rHn.UtC());
                    com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(Zd.this.lc.rHn.lc(), ew2, Zd.this.lc.rHn.EW());
                    fH.lc(Zd.this.lc.bTk);
                    Zd.this.lc.rHn.EW(ActionType.SKIP, false);
                    Zd.this.lc.WDI.Zd(false);
                    Zd zd = Zd.this;
                    if (zd.lc.lc) {
                        zd.EW(true, 4);
                    } else {
                        zd.XiW();
                    }
                    UtC utC = Zd.this.lc.NP;
                    if (utC != null && utC.Pfm() != null) {
                        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = Zd.this.lc;
                        if (ew3.rHn != null) {
                            ew3.NP.Pfm().EW().bTk(Zd.this.lc.rHn.oIF());
                            Zd.this.lc.NP.Pfm().EW().oA(Zd.this.lc.rHn.oIF());
                        }
                    }
                    com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(Zd.this.lc.NP, 5);
                } else {
                    if (!rHn.dZO(Zd.this.lc.NP) && Zd.this.lc.rkJ.EW()) {
                        Zd.this.lc.rkJ.EW(4);
                    }
                    Zd.this.XiW();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void NP(View view) {
                Zd zd = Zd.this;
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = zd.lc;
                ew.oKp = !ew.oKp;
                com.bytedance.sdk.openadsdk.component.reward.NP.NP np = zd.NP;
                if (np != null && np.Zd() != null) {
                    Zd.this.NP.Zd().EW(Zd.this.lc.oKp);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = Zd.this.lc;
                ew2.rHn.NP(ew2.oKp);
                if (rHn.du(Zd.this.lc.NP) && !Zd.this.lc.AJB.get()) {
                    return;
                }
                if (rHn.oIF(Zd.this.lc.NP)) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = Zd.this.lc;
                    ew3.DF.EW(ew3.oKp, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = Zd.this.lc;
                ew4.MP.Zd(ew4.oKp);
                UtC utC = Zd.this.lc.NP;
                if (utC != null && utC.Pfm() != null && Zd.this.lc.NP.Pfm().EW() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew5 = Zd.this.lc;
                    if (ew5.rHn != null) {
                        if (ew5.oKp) {
                            ew5.NP.Pfm().EW().dZO(Zd.this.lc.rHn.oIF());
                        } else {
                            ew5.NP.Pfm().EW().seu(Zd.this.lc.rHn.oIF());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void Zd(View view) {
                View view2 = AJB;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void lc(View view) {
                Zd zd = Zd.this;
                zd.lc.nY.EW(zd.NP);
            }
        });
    }
}
