package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.EW.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.XiW;
import com.bytedance.sdk.openadsdk.core.fH;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.YB;
import com.bytedance.sdk.openadsdk.utils.fg;
import io.intercom.android.sdk.models.carousel.ActionType;
import o.e05;
import o.ui9;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.EW.lc.NP ypP;
    private com.bytedance.sdk.openadsdk.EW.lc.NP YB;
    private boolean dms;

    private boolean NP(UtC utC) {
        if (utC == null) {
            return false;
        }
        return PS.Zd().fg(String.valueOf(this.NP.bTk));
    }

    private void Zd(int i) {
        this.NP.WDI.EW(null, String.format(du.EW(PS.EW(), "tt_skip_ad_time_text"), Integer.valueOf(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void du() {
        fg.EW("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.EW.lc.NP np = this.YB;
        if (np != null) {
            np.onAdClicked();
        }
    }

    private void fg() {
        if (!this.dZO) {
            this.dZO = true;
            fg.EW("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                EW("onAdClose");
                return;
            }
            com.bytedance.sdk.openadsdk.EW.lc.NP np = this.YB;
            if (np != null) {
                np.NP();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void Mw() {
        final View AJB = this.NP.Uo.AJB();
        if (AJB != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                /* JADX WARN: Removed duplicated region for block: B:33:0x00ee A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 272
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.AnonymousClass3.onClick(android.view.View):void");
                }
            };
            AJB.setOnClickListener(onClickListener);
            AJB.setTag(AJB.getId(), onClickListener);
        }
        this.NP.WDI.EW(new com.bytedance.sdk.openadsdk.component.reward.top.NP() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void EW(View view) {
                if (!rHn.bTk(TTFullScreenVideoActivity.this.NP.NP) && (!rHn.oA(TTFullScreenVideoActivity.this.NP.NP) || !TTFullScreenVideoActivity.this.NP.rkJ.dZO(dZO.NP))) {
                    if (rHn.dZO(TTFullScreenVideoActivity.this.NP.NP) && (rHn.UtC(TTFullScreenVideoActivity.this.NP.NP) || TTFullScreenVideoActivity.this.NP.AJB.get())) {
                        if (TTFullScreenVideoActivity.this.NP.rkJ.EW()) {
                            TTFullScreenVideoActivity.this.NP.rkJ.EW(5);
                        } else {
                            TTFullScreenVideoActivity.this.NP.MP.dZO();
                        }
                    } else if (!rHn.UtC(TTFullScreenVideoActivity.this.NP.NP) && (!Mw.EW(TTFullScreenVideoActivity.this.NP.NP) || TTFullScreenVideoActivity.this.NP.Mw.get())) {
                        if (TTFullScreenVideoActivity.this.NP.NP.xp()) {
                            if (TTFullScreenVideoActivity.this.NP.Uo.YB() != null) {
                                TTFullScreenVideoActivity.this.NP.NP.xW(2);
                                TTFullScreenVideoActivity.this.NP.Uo.PS();
                                return;
                            }
                            return;
                        }
                        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = TTFullScreenVideoActivity.this.NP;
                        if (!ew.lc && ew.NP.amr() && !TTFullScreenVideoActivity.this.NP.NP.ZdT()) {
                            TTFullScreenVideoActivity.this.NP.NP.xW(13);
                            try {
                                TTFullScreenVideoActivity.this.NP.Uo.PS();
                                return;
                            } catch (Exception unused) {
                            }
                        }
                        Jjt.EW ew2 = new Jjt.EW();
                        ew2.EW(TTFullScreenVideoActivity.this.NP.rHn.oIF());
                        ew2.lc(TTFullScreenVideoActivity.this.NP.rHn.du());
                        ew2.NP(TTFullScreenVideoActivity.this.NP.rHn.YB());
                        ew2.lc(3);
                        ew2.Zd(TTFullScreenVideoActivity.this.NP.rHn.UtC());
                        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(TTFullScreenVideoActivity.this.NP.rHn.lc(), ew2, TTFullScreenVideoActivity.this.NP.rHn.EW());
                        fH.lc(TTFullScreenVideoActivity.this.NP.bTk);
                        TTFullScreenVideoActivity.this.NP.rHn.EW(ActionType.SKIP, false);
                        TTFullScreenVideoActivity.this.NP.WDI.Zd(false);
                        TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                        if (tTFullScreenVideoActivity.NP.lc) {
                            tTFullScreenVideoActivity.EW(true, 4);
                        } else {
                            tTFullScreenVideoActivity.finish();
                        }
                        UtC utC = TTFullScreenVideoActivity.this.NP.NP;
                        if (utC != null && utC.Pfm() != null) {
                            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = TTFullScreenVideoActivity.this.NP;
                            if (ew3.rHn != null) {
                                ew3.NP.Pfm().EW().bTk(TTFullScreenVideoActivity.this.NP.rHn.oIF());
                                TTFullScreenVideoActivity.this.NP.NP.Pfm().EW().oA(TTFullScreenVideoActivity.this.NP.rHn.oIF());
                            }
                        }
                        com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(TTFullScreenVideoActivity.this.NP.NP, 5);
                    } else {
                        if (!rHn.dZO(TTFullScreenVideoActivity.this.NP.NP) && TTFullScreenVideoActivity.this.NP.rkJ.EW()) {
                            TTFullScreenVideoActivity.this.NP.rkJ.EW(4);
                        }
                        TTFullScreenVideoActivity.this.finish();
                    }
                } else if (rHn.AJB(TTFullScreenVideoActivity.this.NP.NP)) {
                    TTFullScreenVideoActivity.this.NP.rkJ.PS();
                } else {
                    View view2 = AJB;
                    if (view2 != null) {
                        view2.performClick();
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void NP(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = tTFullScreenVideoActivity.NP;
                ew.oKp = !ew.oKp;
                com.bytedance.sdk.openadsdk.component.reward.NP.NP np = tTFullScreenVideoActivity.lc;
                if (np != null && np.Zd() != null) {
                    TTFullScreenVideoActivity.this.lc.Zd().EW(TTFullScreenVideoActivity.this.NP.oKp);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = TTFullScreenVideoActivity.this.NP;
                ew2.rHn.NP(ew2.oKp);
                if (rHn.du(TTFullScreenVideoActivity.this.NP.NP) && !TTFullScreenVideoActivity.this.NP.AJB.get()) {
                    return;
                }
                if (rHn.oIF(TTFullScreenVideoActivity.this.NP.NP)) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = TTFullScreenVideoActivity.this.NP;
                    ew3.DF.EW(ew3.oKp, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = TTFullScreenVideoActivity.this.NP;
                ew4.MP.Zd(ew4.oKp);
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew5 = TTFullScreenVideoActivity.this.NP;
                ew5.rkJ.bTk(ew5.oKp);
                UtC utC = TTFullScreenVideoActivity.this.NP.NP;
                if (utC != null && utC.Pfm() != null && TTFullScreenVideoActivity.this.NP.NP.Pfm().EW() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew6 = TTFullScreenVideoActivity.this.NP;
                    if (ew6.rHn != null) {
                        if (ew6.oKp) {
                            ew6.NP.Pfm().EW().dZO(TTFullScreenVideoActivity.this.NP.rHn.oIF());
                        } else {
                            ew6.NP.Pfm().EW().seu(TTFullScreenVideoActivity.this.NP.rHn.oIF());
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
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.NP.nY.EW(tTFullScreenVideoActivity.lc);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean PS() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void Wd() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void c_() {
        if (this.NP.NP.sZ() != 100.0f) {
            this.dms = true;
        }
        du();
    }

    public void finalize() throws Throwable {
        super.finalize();
        ypP = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.NP != null) {
            com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("videoForceBreak", this.NP.NP);
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
            ew.rkJ.EW(ew.OfG);
        }
        try {
            fg();
        } catch (Exception unused) {
        }
        super.finish();
    }

    public void lc(int i) {
        int du = PS.Zd().du(String.valueOf(this.NP.bTk));
        if (PS.Zd().bTk(String.valueOf(this.NP.bTk)) && (UtC.oA(this.NP.NP) || this.NP.lc)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
            if (!ew.eUA) {
                ew.EW(true);
            }
            if (i <= du) {
                Zd(du - i);
                this.NP.WDI.oA(false);
                return;
            }
            EW();
        } else if (i >= du) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.NP;
            if (!ew2.eUA) {
                ew2.EW(true);
            }
            EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void oA() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.EW.lc.NP np = this.YB;
            if (np != null) {
                np.EW();
            }
        }
        if (UtC()) {
            this.NP.XiW.AJB();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew != null && !UtC.oA(ew.NP)) {
            e05 kso = this.NP.NP.kso();
            if (kso == null) {
                e05 e05Var = new e05();
                e05Var.d(10.0d);
                this.NP.NP.EW(e05Var);
            } else if (kso.u() <= 0.0d) {
                kso.d(10.0d);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fg();
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("recycleRes");
        }
        this.YB = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.view.NP EW;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew != null && (EW = ew.XiW.EW()) != null) {
            EW.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.bTk() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.bTk
                public void EW() {
                    TTFullScreenVideoActivity.this.du();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        ypP = this.YB;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew != null && NP(ew.NP) && !EW(this.NP.NP)) {
            if (this.dms) {
                this.dms = false;
                finish();
            } else if (this.NP.MP.xW()) {
                finish();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void Zd() {
        du();
        this.NP.NP.by();
        this.NP.NP.EW(true);
        if (UtC.oA(this.NP.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
            UtC utC = ew.NP;
            com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, ew.oA, utC.pW());
        }
    }

    private void EW(final String str) {
        MP.lc(new com.bytedance.sdk.component.dZO.dZO("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.NP(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.NP.Yx, str);
                } catch (Throwable th) {
                    ypP.EW("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void EW(@NonNull Intent intent) {
        super.EW(intent);
        this.NP.OfG = intent.getBooleanExtra("is_verity_playable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            this.YB = XiW.EW().Zd();
        }
        if (this.YB != null || bundle == null) {
            return;
        }
        this.YB = ypP;
        ypP = null;
    }

    public boolean EW(long j, boolean z) {
        oIF oif = new oIF();
        oif.EW(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.lc;
        if (np != null && (np instanceof com.bytedance.sdk.openadsdk.component.reward.NP.dZO)) {
            this.NP.rHn.EW(((com.bytedance.sdk.openadsdk.component.reward.NP.dZO) np).KW(), oif);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
            ew.rHn.EW(ew.Uo.bTk(), oif);
        }
        ui9.a aVar = new ui9.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.5
            boolean EW;

            @Override // o.ui9.a
            public void EW(long j2, int i) {
                YB yb;
                if (this.EW) {
                    return;
                }
                this.EW = true;
                TTFullScreenVideoActivity.this.Zd.removeMessages(300);
                TTFullScreenVideoActivity.this.Jjt();
                TTFullScreenVideoActivity.this.NP.rHn.EW(j2, j2);
                TTFullScreenVideoActivity.this.NP.du.set(true);
                if (TTFullScreenVideoActivity.this.NP.NP.Mw() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = TTFullScreenVideoActivity.this.NP;
                    if (ew2.lc) {
                        ew2.fH.lc().Zd();
                        com.bytedance.sdk.openadsdk.utils.ypP.NP();
                    }
                }
                if (TTFullScreenVideoActivity.this.NP.NP.wtv()) {
                    TTFullScreenVideoActivity.this.NP.NP.xW(1);
                    TTFullScreenVideoActivity.this.NP.Uo.PS();
                }
                if (TTFullScreenVideoActivity.this.NP.NP.Mw() == 21 && !TTFullScreenVideoActivity.this.NP.NP.Zd()) {
                    TTFullScreenVideoActivity.this.NP.NP.NP(true);
                    TTFullScreenVideoActivity.this.NP.Uo.PS();
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = TTFullScreenVideoActivity.this.NP;
                if (ew3.lc) {
                    if (ew3.NP.ck()) {
                        TTFullScreenVideoActivity.this.NP.WDI.lc();
                        return;
                    }
                    TTFullScreenVideoActivity.this.EW(false, 5);
                    if (Mw.NP(TTFullScreenVideoActivity.this.NP.NP) && (yb = TTFullScreenVideoActivity.this.NP.XS) != null) {
                        yb.EW(0L);
                    }
                    if (UtC.oA(TTFullScreenVideoActivity.this.NP.NP)) {
                        return;
                    }
                    TTFullScreenVideoActivity.this.NP.rHn.EW(ActionType.SKIP, true);
                } else if (ew3.NP.ck()) {
                    TTFullScreenVideoActivity.this.NP.WDI.lc();
                } else {
                    if (!UtC.oA(TTFullScreenVideoActivity.this.NP.NP)) {
                        TTFullScreenVideoActivity.this.NP.rHn.EW(ActionType.SKIP, true);
                    }
                    TTFullScreenVideoActivity.this.finish();
                }
            }

            @Override // o.ui9.a
            public void NP(long j2, int i) {
                TTFullScreenVideoActivity.this.Zd.removeMessages(300);
                if (TTFullScreenVideoActivity.this.NP.rHn.NP()) {
                    TTFullScreenVideoActivity.this.dms();
                    return;
                }
                TTFullScreenVideoActivity.this.NP.rHn.dms();
                ypP.EW("TTAD.FSVA", "fullscreen_interstitial_ad", "onError、、、、、、、、");
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.NP.lc) {
                    tTFullScreenVideoActivity.EW(false, true, 3);
                    com.bytedance.sdk.openadsdk.component.reward.EW.PS ps = TTFullScreenVideoActivity.this.NP.rHn;
                    ps.EW(1 ^ ps.PVN(), 2);
                    return;
                }
                tTFullScreenVideoActivity.finish();
            }

            @Override // o.ui9.a
            public void EW() {
                TTFullScreenVideoActivity.this.Zd.removeMessages(300);
                TTFullScreenVideoActivity.this.Jjt();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.NP.lc) {
                    tTFullScreenVideoActivity.EW(false, true, 6);
                } else {
                    tTFullScreenVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.PS ps = TTFullScreenVideoActivity.this.NP.rHn;
                ps.EW(!ps.PVN(), 1 ^ TTFullScreenVideoActivity.this.NP.rHn.PVN());
                TTFullScreenVideoActivity.this.NP.rHn.dms();
            }

            @Override // o.ui9.a
            public void EW(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = TTFullScreenVideoActivity.this.NP;
                if (!ew2.XDO && ew2.rHn.NP()) {
                    TTFullScreenVideoActivity.this.NP.rHn.Jjt();
                }
                if (TTFullScreenVideoActivity.this.NP.AJB.get()) {
                    return;
                }
                TTFullScreenVideoActivity.this.Zd.removeMessages(300);
                if (j2 != TTFullScreenVideoActivity.this.NP.rHn.dZO()) {
                    TTFullScreenVideoActivity.this.Jjt();
                }
                TTFullScreenVideoActivity.this.NP.rHn.EW(j2, j3);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                long j4 = j2 / 1000;
                tTFullScreenVideoActivity.bTk = (int) (tTFullScreenVideoActivity.NP.rHn.MsH() - j4);
                int i = (int) j4;
                if ((TTFullScreenVideoActivity.this.NP.fg.get() || TTFullScreenVideoActivity.this.NP.YB.get()) && TTFullScreenVideoActivity.this.NP.rHn.NP()) {
                    TTFullScreenVideoActivity.this.NP.rHn.Jjt();
                }
                TTFullScreenVideoActivity.this.lc(i);
                TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                int i2 = tTFullScreenVideoActivity2.bTk;
                if (i2 >= 0) {
                    tTFullScreenVideoActivity2.NP.WDI.EW(String.valueOf(i2), null);
                }
            }
        };
        this.NP.rHn.EW(aVar);
        Mw mw = this.NP.Uo.Jjt;
        if (mw != null) {
            mw.EW(aVar);
        }
        return this.NP.rHn.EW(j, z, null, this.lc);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void EW() {
        if (!UtC.oA(this.NP.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
            if (!ew.lc) {
                ew.WDI.EW(null, "X");
                this.NP.WDI.oA(true);
            }
        }
        this.NP.WDI.EW(null, TTAdDislikeToast.getSkipText());
        this.NP.WDI.oA(true);
    }

    private boolean EW(UtC utC) {
        return utC == null || utC.sZ() == 100.0f;
    }
}
