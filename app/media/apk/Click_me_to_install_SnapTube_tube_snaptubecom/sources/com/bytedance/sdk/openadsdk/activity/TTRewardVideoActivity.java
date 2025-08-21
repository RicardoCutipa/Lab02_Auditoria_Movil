package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.XiW;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.fg;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.NP;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.YB;
import com.bytedance.sdk.openadsdk.utils.fg;
import com.bytedance.sdk.openadsdk.utils.rHn;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.concurrent.atomic.AtomicBoolean;
import o.ui9;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String Jjt;
    private static String Mw;
    private static String PS;
    private static String UtC;
    private static String Wd;
    private static com.bytedance.sdk.openadsdk.EW.oA.EW phC;
    protected int YB;
    protected com.bytedance.sdk.openadsdk.EW.oA.EW dms;
    private String du;
    private boolean fH;
    private String fg;
    protected int ypP;
    private final AtomicBoolean Ps = new AtomicBoolean(false);
    private int rHn = -1;

    private JSONObject Ps() {
        JSONObject jSONObject = new JSONObject();
        int fg = (int) this.NP.rHn.fg();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.NP.NP.fg());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.NP.NP.phC());
            jSONObject.put("network", Jjt.lc(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int jio = this.NP.NP.jio();
            String str = "unKnow";
            if (jio == 2) {
                str = WDI.NP();
            } else if (jio == 1) {
                str = WDI.lc();
            }
            jSONObject.put(SiteExtractLog.INFO_USER_AGENT, str);
            jSONObject.put("extra", this.NP.NP.BNu());
            jSONObject.put("media_extra", this.du);
            jSONObject.put("video_duration", this.NP.NP.kso().u());
            jSONObject.put("play_start_ts", this.YB);
            jSONObject.put("play_end_ts", this.ypP);
            jSONObject.put(IntentUtil.DURATION, fg);
            jSONObject.put("user_id", this.fg);
            jSONObject.put("trans_id", rHn.EW().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            ypP.EW("TTAD.RVA", "", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0076, code lost:
        if (r3.NP.Mw.get() == false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void fg() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt$EW r0 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt$EW
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            long r1 = r1.oIF()
            r0.EW(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            long r1 = r1.du()
            r0.lc(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            long r1 = r1.YB()
            r0.NP(r1)
            r1 = 3
            r0.lc(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            int r1 = r1.UtC()
            r0.Zd(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            o.f02 r1 = r1.lc()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r2 = r3.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r2 = r2.rHn
            com.bytedance.sdk.openadsdk.Zd.oIF r2 = r2.EW()
            com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(r1, r0, r2)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.NP
            int r0 = r0.bTk
            com.bytedance.sdk.openadsdk.core.fH.lc(r0)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r0 = r0.rHn
            java.lang.String r1 = "skip"
            r2 = 0
            r0.EW(r1, r2)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.NP
            boolean r0 = r0.lc
            if (r0 == 0) goto L78
            r0 = 1
            r1 = 4
            r3.EW(r0, r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.NP
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.Mw.EW(r0)
            if (r0 == 0) goto L7b
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.NP
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.Mw
            boolean r0 = r0.get()
            if (r0 != 0) goto L7b
        L78:
            r3.finish()
        L7b:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.NP
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            com.bytedance.sdk.openadsdk.core.dms.EW r0 = r0.Pfm()
            if (r0 == 0) goto L97
            com.bytedance.sdk.openadsdk.core.dms.Zd r0 = r0.EW()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            long r1 = r1.oIF()
            r0.bTk(r1)
            r0.oA(r1)
        L97:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.NP
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            r1 = 5
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.fg():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void phC() {
        fg.EW("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.EW.oA.EW ew = this.dms;
        if (ew != null) {
            ew.onAdClicked();
        }
    }

    private void rHn() {
        if (!this.dZO) {
            this.dZO = true;
            fg.EW("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                EW("onAdClose");
                return;
            }
            com.bytedance.sdk.openadsdk.EW.oA.EW ew = this.dms;
            if (ew != null) {
                ew.NP();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void Mw() {
        final View AJB = this.NP.Uo.AJB();
        if (AJB != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
                /* JADX WARN: Removed duplicated region for block: B:33:0x00ef A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00f0  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 291
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.AnonymousClass3.onClick(android.view.View):void");
                }
            };
            AJB.setOnClickListener(onClickListener);
            AJB.setTag(AJB.getId(), onClickListener);
        }
        this.NP.WDI.EW(new com.bytedance.sdk.openadsdk.component.reward.top.NP() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void EW(View view) {
                if (TTRewardVideoActivity.this.NP.NP.xp()) {
                    if (TTRewardVideoActivity.this.NP.Uo.YB() != null) {
                        TTRewardVideoActivity.this.NP.NP.xW(2);
                        TTRewardVideoActivity.this.NP.Uo.PS();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = TTRewardVideoActivity.this.NP;
                if (!ew.lc && ew.NP.amr() && !TTRewardVideoActivity.this.NP.NP.ZdT()) {
                    TTRewardVideoActivity.this.NP.NP.xW(13);
                    try {
                        TTRewardVideoActivity.this.NP.Uo.PS();
                        return;
                    } catch (Exception unused) {
                    }
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.EW(com.bytedance.sdk.openadsdk.core.model.rHn.lc(tTRewardVideoActivity.NP.NP), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void NP(View view) {
                com.bytedance.sdk.openadsdk.component.reward.NP.NP np = TTRewardVideoActivity.this.lc;
                if (np != null && np.Zd() != null) {
                    TTRewardVideoActivity.this.lc.Zd().EW(TTRewardVideoActivity.this.NP.oKp);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = TTRewardVideoActivity.this.NP;
                ew.oKp = !ew.oKp;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(TTRewardVideoActivity.this.NP.oKp);
                sb.append(" mLastVolume=");
                sb.append(TTRewardVideoActivity.this.NP.DF.EW());
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = TTRewardVideoActivity.this.NP;
                ew2.rHn.NP(ew2.oKp);
                if (com.bytedance.sdk.openadsdk.core.model.rHn.du(TTRewardVideoActivity.this.NP.NP) && !TTRewardVideoActivity.this.NP.AJB.get()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.rHn.oIF(TTRewardVideoActivity.this.NP.NP)) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = TTRewardVideoActivity.this.NP;
                    ew3.DF.EW(ew3.oKp, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = TTRewardVideoActivity.this.NP;
                ew4.MP.Zd(ew4.oKp);
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew5 = TTRewardVideoActivity.this.NP;
                ew5.rkJ.bTk(ew5.oKp);
                UtC utC = TTRewardVideoActivity.this.NP.NP;
                if (utC != null && utC.Pfm() != null && TTRewardVideoActivity.this.NP.NP.Pfm().EW() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew6 = TTRewardVideoActivity.this.NP;
                    if (ew6.rHn != null) {
                        if (ew6.oKp) {
                            ew6.NP.Pfm().EW().dZO(TTRewardVideoActivity.this.NP.rHn.oIF());
                        } else {
                            ew6.NP.Pfm().EW().seu(TTRewardVideoActivity.this.NP.rHn.oIF());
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
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.NP.nY.EW(tTRewardVideoActivity.lc);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean PS() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
        if (r1 != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0034, code lost:
        if (((1.0d - (r8.bTk / r8.NP.rHn.MsH())) * 100.0d) >= r0) goto L6;
     */
    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Wd() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.settings.bTk r0 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.NP
            int r1 = r1.bTk
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.NP r0 = r0.PVN(r1)
            int r0 = r0.bTk
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.NP
            com.bytedance.sdk.openadsdk.core.model.UtC r1 = r1.NP
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.rHn.du(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3a
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            double r4 = r1.MsH()
            int r1 = r8.bTk
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 < 0) goto L37
            goto L38
        L37:
            r2 = 0
        L38:
            r3 = r2
            goto L8c
        L3a:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.NP
            com.bytedance.sdk.openadsdk.core.model.UtC r1 = r1.NP
            int r1 = r1.JWZ()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r4 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.dZO r4 = r4.rkJ
            float r4 = r4.NP()
            float r1 = (float) r1
            float r4 = r4 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r4
            r4 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L5a
            r0 = 1
            goto L5b
        L5a:
            r0 = 0
        L5b:
            com.bytedance.sdk.openadsdk.core.settings.bTk r1 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r4 = r8.NP
            int r4 = r4.bTk
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.EW(r4)
            if (r1 != 0) goto L89
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.UtC r1 = r1.MP
            com.bytedance.sdk.openadsdk.core.DF r1 = r1.ypP()
            boolean r1 = r1.oA()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r4 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.EW.dZO r4 = r4.rkJ
            boolean r4 = r4.lc()
            if (r4 == 0) goto L84
            r1 = 1
        L84:
            if (r0 == 0) goto L37
            if (r1 == 0) goto L37
            goto L38
        L89:
            if (r1 != r2) goto L8c
            r3 = r0
        L8c:
            if (r3 == 0) goto L91
            r8.du()
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.Wd():void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void Zd() {
        phC();
        this.NP.NP.by();
        this.NP.NP.EW(true);
        if (UtC.oA(this.NP.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
            UtC utC = ew.NP;
            com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, ew.oA, utC.pW());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void c_() {
        phC();
    }

    public void du() {
        if (this.Ps.get()) {
            return;
        }
        this.Ps.set(true);
        if (PS.Zd().Mw(String.valueOf(this.NP.bTk))) {
            EW(true, this.NP.NP.phC(), this.NP.NP.fg(), 0, "");
            return;
        }
        PS.lc().EW(Ps(), new du.NP() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
            @Override // com.bytedance.sdk.openadsdk.core.du.NP
            public void EW(int i, String str) {
                TTRewardVideoActivity.this.EW(false, 0, "", i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.du.NP
            public void EW(fg.NP np) {
                boolean z = np.NP;
                TTRewardVideoActivity.this.EW(np.NP, np.lc.EW(), np.lc.NP(), 0, "");
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        phC = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.NP != null) {
            com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("videoForceBreak", this.NP.NP);
        }
        rHn();
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void oA() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.EW.oA.EW ew = this.dms;
            if (ew != null) {
                ew.EW();
            }
        }
        if (UtC()) {
            this.NP.XiW.AJB();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew;
        super.onCreate(bundle);
        try {
            if (Wd == null) {
                Wd = com.bytedance.sdk.component.utils.du.EW(this, "tt_reward_msg");
                Jjt = com.bytedance.sdk.component.utils.du.EW(this, "tt_msgPlayable");
                Mw = com.bytedance.sdk.component.utils.du.EW(this, "tt_negtiveBtnBtnText");
                PS = com.bytedance.sdk.component.utils.du.EW(this, "tt_postiveBtnText");
                UtC = com.bytedance.sdk.component.utils.du.EW(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            ypP.EW("TTAD.RVA", th.getMessage());
        }
        if (bundle != null && (ew = this.NP) != null && ew.NP.YoF()) {
            this.Ps.set(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rHn();
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("recycleRes");
        }
        this.dms = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.view.NP EW;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew != null && (EW = ew.XiW.EW()) != null) {
            EW.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.bTk() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.bTk
                public void EW() {
                    TTRewardVideoActivity.this.phC();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew;
        if (bundle == null) {
            bundle = new Bundle();
        }
        phC = this.dms;
        if (this.Ps.get() && (ew = this.NP) != null) {
            ew.NP.Abv();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void ypP() {
        du();
    }

    public void EW(String str) {
        EW(str, false, 0, "", 0, "");
    }

    private void EW(final String str, final boolean z, final int i, final String str2, final int i2, final String str3) {
        MP.lc(new dZO("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.NP(0).executeRewardVideoCallback(TTRewardVideoActivity.this.NP.Yx, str, z, i, str2, i2, str3);
                } catch (Throwable th) {
                    ypP.EW("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            this.dms = XiW.EW().lc();
        }
        if (this.dms != null || bundle == null) {
            return;
        }
        this.dms = phC;
        phC = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void EW() {
        this.NP.WDI.EW(null, TTAdDislikeToast.getSkipText());
        this.NP.WDI.oA(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final boolean z, boolean z2) {
        if (!z2 && this.fH && this.NP.AJB.get()) {
            if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(this.NP.NP)) {
                this.NP.MP.dZO();
                return;
            } else if (com.bytedance.sdk.openadsdk.core.model.rHn.AJB(this.NP.NP)) {
                this.NP.rkJ.PS();
                return;
            }
        }
        if (!PS.Zd().dZO(String.valueOf(this.NP.bTk))) {
            if (!z2 && this.NP.AJB.get()) {
                if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(this.NP.NP)) {
                    this.NP.MP.dZO();
                    return;
                } else if (com.bytedance.sdk.openadsdk.core.model.rHn.AJB(this.NP.NP)) {
                    this.NP.rkJ.PS();
                    return;
                }
            }
            if (z) {
                finish();
            } else {
                fg();
            }
        } else if (this.Ps.get()) {
            if (this.NP.AJB.get()) {
                if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(this.NP.NP)) {
                    this.NP.MP.dZO();
                    return;
                } else if (com.bytedance.sdk.openadsdk.core.model.rHn.AJB(this.NP.NP)) {
                    this.NP.rkJ.PS();
                    return;
                }
            }
            if (z) {
                finish();
            } else {
                fg();
            }
        } else if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(this.NP.NP) && this.NP.MP.YB().getVisibility() == 0) {
            this.NP.MP.dZO();
        } else if (com.bytedance.sdk.openadsdk.core.model.rHn.AJB(this.NP.NP) && this.NP.MP.AJB().getVisibility() == 0) {
            this.NP.rkJ.PS();
        } else {
            this.NP.fg.set(true);
            this.NP.rHn.Jjt();
            if (z) {
                this.NP.rkJ.Wd();
            }
            final com.bytedance.sdk.openadsdk.core.widget.NP np = new com.bytedance.sdk.openadsdk.core.widget.NP(this);
            this.lc.dms = np;
            if (z) {
                np.EW(Jjt).NP(UtC).lc(Mw);
            } else {
                np.EW(Wd).NP(PS).lc(Mw);
            }
            this.lc.dms.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.NP.EW
                public void EW() {
                    TTRewardVideoActivity.this.NP.rHn.Wd();
                    if (z) {
                        TTRewardVideoActivity.this.NP.rkJ.oA(1000);
                    }
                    np.dismiss();
                    TTRewardVideoActivity.this.NP.fg.set(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.NP.EW
                public void NP() {
                    np.dismiss();
                    TTRewardVideoActivity.this.fH = true;
                    TTRewardVideoActivity.this.NP.fg.set(false);
                    TTRewardVideoActivity.this.NP.rkJ.bTk(Integer.MAX_VALUE);
                    if (z) {
                        if (com.bytedance.sdk.openadsdk.core.model.rHn.UtC(TTRewardVideoActivity.this.NP.NP)) {
                            if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(TTRewardVideoActivity.this.NP.NP)) {
                                if (TTRewardVideoActivity.this.NP.rkJ.EW()) {
                                    TTRewardVideoActivity.this.NP.rkJ.EW(5);
                                    return;
                                } else {
                                    TTRewardVideoActivity.this.NP.MP.dZO();
                                    return;
                                }
                            }
                            TTRewardVideoActivity.this.NP.MsH.bTk();
                            if (TTRewardVideoActivity.this.NP.rkJ.EW()) {
                                TTRewardVideoActivity.this.NP.rkJ.EW(4);
                            }
                            TTRewardVideoActivity.this.finish();
                            return;
                        } else if (com.bytedance.sdk.openadsdk.core.model.rHn.bTk(TTRewardVideoActivity.this.NP.NP)) {
                            if (com.bytedance.sdk.openadsdk.core.model.rHn.AJB(TTRewardVideoActivity.this.NP.NP)) {
                                TTRewardVideoActivity.this.NP.rkJ.PS();
                                return;
                            }
                            TTRewardVideoActivity.this.NP.MsH.bTk();
                            TTRewardVideoActivity.this.finish();
                            return;
                        }
                    }
                    TTRewardVideoActivity.this.fg();
                }
            }).show();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void EW(@NonNull Intent intent) {
        super.EW(intent);
        this.du = intent.getStringExtra("media_extra");
        this.fg = intent.getStringExtra("user_id");
    }

    public boolean EW(long j, boolean z) {
        oIF oif = new oIF();
        oif.EW(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        ew.rHn.EW(ew.Uo.bTk(), oif);
        ui9.a aVar = new ui9.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            boolean EW;

            @Override // o.ui9.a
            public void EW(long j2, int i) {
                YB yb;
                if (this.EW) {
                    return;
                }
                this.EW = true;
                TTRewardVideoActivity.this.Zd.removeMessages(300);
                TTRewardVideoActivity.this.Jjt();
                TTRewardVideoActivity.this.du();
                TTRewardVideoActivity.this.NP.rHn.EW(j2, j2);
                TTRewardVideoActivity.this.NP.du.set(true);
                if (TTRewardVideoActivity.this.NP.NP.Mw() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = TTRewardVideoActivity.this.NP;
                    if (ew2.lc) {
                        ew2.fH.lc().Zd();
                        com.bytedance.sdk.openadsdk.utils.ypP.NP();
                    }
                }
                if (TTRewardVideoActivity.this.NP.NP.wtv()) {
                    TTRewardVideoActivity.this.NP.NP.xW(1);
                    TTRewardVideoActivity.this.NP.Uo.PS();
                }
                if (TTRewardVideoActivity.this.NP.NP.Mw() == 21 && !TTRewardVideoActivity.this.NP.NP.Zd()) {
                    TTRewardVideoActivity.this.NP.NP.NP(true);
                    TTRewardVideoActivity.this.NP.Uo.PS();
                }
                TTRewardVideoActivity.this.ypP = (int) (System.currentTimeMillis() / 1000);
                if (!Mw.lc(TTRewardVideoActivity.this.NP.NP) && !Mw.NP(TTRewardVideoActivity.this.NP.NP) && !Mw.Zd(TTRewardVideoActivity.this.NP.NP)) {
                    if (Mw.EW(TTRewardVideoActivity.this.NP.NP) && !TTRewardVideoActivity.this.NP.Mw.get()) {
                        TTRewardVideoActivity.this.NP.EW(true);
                        TTRewardVideoActivity.this.NP.WDI.oA(true);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = TTRewardVideoActivity.this.NP;
                    if (ew3.lc) {
                        if (ew3.NP.ck()) {
                            TTRewardVideoActivity.this.NP.WDI.lc();
                            return;
                        }
                        TTRewardVideoActivity.this.EW(false, 5);
                        if (UtC.oA(TTRewardVideoActivity.this.NP.NP)) {
                            return;
                        }
                        TTRewardVideoActivity.this.NP.rHn.EW(ActionType.SKIP, true);
                        return;
                    } else if (ew3.NP.ck()) {
                        TTRewardVideoActivity.this.NP.WDI.lc();
                        return;
                    } else {
                        if (!UtC.oA(TTRewardVideoActivity.this.NP.NP)) {
                            TTRewardVideoActivity.this.NP.rHn.EW(ActionType.SKIP, true);
                        }
                        TTRewardVideoActivity.this.finish();
                        return;
                    }
                }
                TTRewardVideoActivity.this.EW(false, 5);
                if (!Mw.NP(TTRewardVideoActivity.this.NP.NP) || (yb = TTRewardVideoActivity.this.NP.XS) == null) {
                    return;
                }
                yb.EW(0L);
            }

            @Override // o.ui9.a
            public void NP(long j2, int i) {
                TTRewardVideoActivity.this.Zd.removeMessages(300);
                if (TTRewardVideoActivity.this.NP.rHn.NP()) {
                    TTRewardVideoActivity.this.dms();
                    return;
                }
                TTRewardVideoActivity.this.NP.rHn.dms();
                TTRewardVideoActivity.this.du();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.NP.lc) {
                    tTRewardVideoActivity.EW(false, true, 3);
                } else {
                    tTRewardVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.PS ps = TTRewardVideoActivity.this.NP.rHn;
                ps.EW(!ps.PVN(), 2);
            }

            @Override // o.ui9.a
            public void EW() {
                TTRewardVideoActivity.this.Zd.removeMessages(300);
                TTRewardVideoActivity.this.Jjt();
                TTRewardVideoActivity.this.du();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.NP.lc) {
                    tTRewardVideoActivity.EW(false, true, 6);
                } else {
                    tTRewardVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.PS ps = TTRewardVideoActivity.this.NP.rHn;
                ps.EW(!ps.PVN(), 1 ^ TTRewardVideoActivity.this.NP.rHn.PVN());
                TTRewardVideoActivity.this.NP.rHn.dms();
            }

            @Override // o.ui9.a
            public void EW(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = TTRewardVideoActivity.this.NP;
                if (!ew2.XDO && ew2.rHn.NP()) {
                    TTRewardVideoActivity.this.NP.rHn.Jjt();
                }
                if (TTRewardVideoActivity.this.NP.AJB.get()) {
                    return;
                }
                TTRewardVideoActivity.this.Zd.removeMessages(300);
                if (j2 != TTRewardVideoActivity.this.NP.rHn.dZO()) {
                    TTRewardVideoActivity.this.Jjt();
                }
                TTRewardVideoActivity.this.NP.rHn.EW(j2, j3);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                long j4 = j2 / 1000;
                double d = j4;
                tTRewardVideoActivity.bTk = (int) (tTRewardVideoActivity.NP.rHn.MsH() - d);
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                int i = tTRewardVideoActivity2.bTk;
                if (i >= 0) {
                    tTRewardVideoActivity2.NP.WDI.EW(String.valueOf(i), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                tTRewardVideoActivity3.bTk = (int) (tTRewardVideoActivity3.NP.rHn.MsH() - d);
                int i2 = (int) j4;
                int AJB = PS.Zd().AJB(String.valueOf(TTRewardVideoActivity.this.NP.bTk));
                boolean z2 = AJB >= 0;
                if ((TTRewardVideoActivity.this.NP.fg.get() || TTRewardVideoActivity.this.NP.YB.get()) && TTRewardVideoActivity.this.NP.rHn.NP()) {
                    TTRewardVideoActivity.this.NP.rHn.Jjt();
                }
                TTRewardVideoActivity.this.NP.Uo.Zd(i2);
                TTRewardVideoActivity.this.EW(j2, j3);
                TTRewardVideoActivity tTRewardVideoActivity4 = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity4.bTk > 0) {
                    tTRewardVideoActivity4.NP.WDI.Zd(true);
                    if (z2 && i2 >= AJB) {
                        TTRewardVideoActivity.this.NP.EW(true);
                        TTRewardVideoActivity tTRewardVideoActivity5 = TTRewardVideoActivity.this;
                        tTRewardVideoActivity5.NP.WDI.EW(String.valueOf(tTRewardVideoActivity5.bTk), TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.NP.WDI.oA(true);
                        return;
                    }
                    TTRewardVideoActivity tTRewardVideoActivity6 = TTRewardVideoActivity.this;
                    tTRewardVideoActivity6.NP.WDI.EW(String.valueOf(tTRewardVideoActivity6.bTk), null);
                }
            }
        };
        this.NP.rHn.EW(aVar);
        Mw mw = this.NP.Uo.Jjt;
        if (mw != null) {
            mw.EW(aVar);
        }
        boolean EW = this.NP.rHn.EW(j, z, null, this.lc);
        if (EW && !z) {
            this.YB = (int) (System.currentTimeMillis() / 1000);
        }
        return EW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final boolean z, final int i, final String str, final int i2, final String str2) {
        com.bytedance.sdk.openadsdk.utils.fg.EW("BVA", "invoke callback onRewardVerify: " + z + ", " + i + ", " + str + ", " + i2 + ", " + str2 + "; " + this);
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onRewardVerify", z, i, str, i2, str2);
        } else {
            this.Zd.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.EW.oA.EW ew = TTRewardVideoActivity.this.dms;
                    if (ew != null) {
                        ew.EW(z, i, str, i2, str2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(int i) {
        if (i == 10000) {
            du();
        }
    }

    public void EW(long j, long j2) {
        long j3 = j + (this.NP.vx * 1000);
        if (this.rHn == -1) {
            this.rHn = PS.Zd().PVN(String.valueOf(this.NP.bTk)).bTk;
        }
        if (j2 <= 0) {
            return;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            du();
        } else if (((float) (j3 * 100)) / ((float) j2) >= this.rHn) {
            du();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(boolean z) {
        if (z) {
            du();
            return;
        }
        int i = PS.Zd().PVN(String.valueOf(this.NP.bTk)).bTk;
        if ((1.0d - (this.bTk / this.NP.rHn.MsH())) * 100.0d >= i) {
            du();
        }
    }
}
