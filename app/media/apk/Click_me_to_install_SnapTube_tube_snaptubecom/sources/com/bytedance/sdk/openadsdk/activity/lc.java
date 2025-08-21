package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.NP;
import com.bytedance.sdk.openadsdk.component.reward.EW.YB;
import com.bytedance.sdk.openadsdk.component.reward.view.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.fg;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.NP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.rHn;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.Objects;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc extends bTk implements rkJ.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP {
    private static String Zd;
    private static String bTk;
    private static String dms;
    private static String oA;
    private static String oIF;
    protected final rkJ EW;
    private int Jjt;
    private NP.oA Mw;
    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.NP.NP NP;
    private boolean PS;
    private String UtC;
    private Bundle Wd;
    private String du;
    private boolean fg;
    protected com.bytedance.sdk.openadsdk.component.reward.EW.EW lc;

    public lc(NP np, UtC utC, int i) {
        super(np, utC, i);
        this.EW = new rkJ(Looper.getMainLooper(), this);
        this.Jjt = 0;
        this.fg = true;
        EW(utC, this.Wd);
        try {
            Mw();
        } catch (Throwable th) {
            ypP.EW("TTAD.EndCardScene", "onCreate: ", th);
            XiW();
        }
    }

    private void Mw() {
        this.lc.vWG.EW(this.NP);
        this.NP.EW(this, this.EW);
        this.NP.YB();
    }

    private void UtC() {
        if (this.PS) {
            return;
        }
        this.PS = true;
        this.NP.EW(this.ypP);
        phC();
    }

    private JSONObject nY() {
        JSONObject jSONObject = new JSONObject();
        int fg = (int) this.lc.rHn.fg();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.lc.NP.fg());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.lc.NP.phC());
            jSONObject.put("network", Jjt.lc(this.lc.kso));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int jio = this.lc.NP.jio();
            String str = "unKnow";
            if (jio == 2) {
                str = WDI.NP();
            } else if (jio == 1) {
                str = WDI.lc();
            }
            jSONObject.put(SiteExtractLog.INFO_USER_AGENT, str);
            jSONObject.put("extra", this.lc.NP.BNu());
            jSONObject.put("media_extra", this.du);
            jSONObject.put("video_duration", this.lc.NP.kso().u());
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put(IntentUtil.DURATION, fg);
            jSONObject.put("user_id", this.UtC);
            jSONObject.put("trans_id", rHn.EW().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            ypP.EW("TTAD.EndCardScene", "", th);
            return null;
        }
    }

    private void phC() {
        final View AJB = this.lc.Uo.AJB();
        if (AJB != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.lc.1
                /* JADX WARN: Removed duplicated region for block: B:31:0x00e3 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 282
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.lc.AnonymousClass1.onClick(android.view.View):void");
                }
            };
            AJB.setOnClickListener(onClickListener);
            AJB.setTag(AJB.getId(), onClickListener);
        }
        this.lc.WDI.EW(new com.bytedance.sdk.openadsdk.component.reward.top.NP() { // from class: com.bytedance.sdk.openadsdk.activity.lc.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void EW(View view) {
                lc lcVar = lc.this;
                if (lcVar.EW(com.bytedance.sdk.openadsdk.core.model.rHn.lc(lcVar.lc.NP), false)) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.rHn.oA(lc.this.lc.NP)) {
                    if (com.bytedance.sdk.openadsdk.core.model.rHn.AJB(lc.this.lc.NP)) {
                        lc.this.lc.rkJ.PS();
                        return;
                    }
                    View view2 = AJB;
                    if (view2 != null) {
                        view2.performClick();
                    } else {
                        lc.this.XiW();
                    }
                } else if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(lc.this.lc.NP)) {
                    if (lc.this.lc.rkJ.EW()) {
                        lc.this.lc.rkJ.EW(5);
                    } else {
                        lc.this.lc.MP.dZO();
                    }
                } else if (!com.bytedance.sdk.openadsdk.core.model.rHn.UtC(lc.this.lc.NP) && (!Mw.EW(lc.this.lc.NP) || lc.this.lc.Mw.get())) {
                    lc.this.XiW();
                } else {
                    if (!com.bytedance.sdk.openadsdk.core.model.rHn.dZO(lc.this.lc.NP) && lc.this.lc.rkJ.EW()) {
                        lc.this.lc.rkJ.EW(4);
                    }
                    lc.this.XiW();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void NP(View view) {
                com.bytedance.sdk.openadsdk.component.reward.NP.NP np = lc.this.NP;
                if (np != null && np.Zd() != null) {
                    lc.this.NP.Zd().EW(lc.this.lc.oKp);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = lc.this.lc;
                ew.oKp = !ew.oKp;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(lc.this.lc.oKp);
                sb.append(" mLastVolume=");
                sb.append(lc.this.lc.DF.EW());
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = lc.this.lc;
                ew2.rHn.NP(ew2.oKp);
                if (com.bytedance.sdk.openadsdk.core.model.rHn.du(lc.this.lc.NP) && !lc.this.lc.AJB.get()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.rHn.oIF(lc.this.lc.NP)) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = lc.this.lc;
                    ew3.DF.EW(ew3.oKp, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = lc.this.lc;
                ew4.MP.Zd(ew4.oKp);
                UtC utC = lc.this.lc.NP;
                if (utC != null && utC.Pfm() != null && lc.this.lc.NP.Pfm().EW() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew5 = lc.this.lc;
                    if (ew5.rHn != null) {
                        if (ew5.oKp) {
                            ew5.NP.Pfm().EW().dZO(lc.this.lc.rHn.oIF());
                        } else {
                            ew5.NP.Pfm().EW().seu(lc.this.lc.rHn.oIF());
                        }
                    }
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew6 = lc.this.lc;
                ew6.rkJ.bTk(ew6.oKp);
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
                lc lcVar = lc.this;
                lcVar.lc.nY.EW(lcVar.NP);
            }
        });
    }

    private boolean rHn() {
        if (this.lc.AJB.get() && this.lc.oIF) {
            return false;
        }
        if (this.dZO.EW()) {
            return this.lc.AJB.get();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final View AJB() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void Jjt() {
        super.Jjt();
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.Ps();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final void NP(Activity activity) {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np;
        super.NP(activity);
        if (this.lc == null || (np = this.NP) == null) {
            return;
        }
        np.PS();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        ew.XDO = true;
        ew.PVN.NP(this.EW);
        if (rHn()) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
            ew2.WDI.EW(ew2.NP.YG());
        }
        this.lc.Uo.Jjt();
        this.lc.MP.Ps();
        this.lc.rkJ.dms();
        if (this.NP.NP()) {
            this.lc.rHn.EW(this.NP);
            this.lc.rHn.EW(false, this, this.Jjt != 0);
        }
        this.Jjt++;
        dZO dzo = this.lc.XiW;
        if (dzo != null) {
            dzo.oIF();
        }
        this.lc.PVN.EW(this.EW);
        this.NP.du();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void PS() {
        super.PS();
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np != null) {
            np.rHn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public com.bytedance.sdk.openadsdk.component.reward.EW.EW Ps() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void Wd() {
        boolean z;
        boolean z2 = true;
        boolean z3 = false;
        if ((1.0f - (this.lc.rkJ.NP() / this.lc.NP.JWZ())) * 100.0f >= PS.Zd().PVN(String.valueOf(this.lc.bTk)).bTk) {
            z = true;
        } else {
            z = false;
        }
        int EW = PS.Zd().EW(String.valueOf(this.lc.bTk));
        if (EW == 0) {
            boolean oA2 = this.lc.MP.ypP().oA();
            if (this.lc.rkJ.lc()) {
                oA2 = true;
            }
            z3 = (z && oA2) ? false : false;
        } else if (EW == 1) {
            z3 = z;
        }
        if (z3) {
            lc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void YB() {
        if (this.lc.Wd.getAndSet(true) && !com.bytedance.sdk.openadsdk.core.model.rHn.UtC(this.lc.NP)) {
            return;
        }
        this.lc.MsH.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void Zd() {
        KW();
        this.lc.NP.by();
        this.lc.NP.EW(true);
        if (UtC.oA(this.lc.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
            UtC utC = ew.NP;
            com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, ew.oA, utC.pW());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public boolean a_() {
        return this.lc.Zd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void bTk() {
        MsH();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public String b_() {
        return this.lc.oA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void c_() {
        KW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void dZO() {
        if (fH() == null) {
            return;
        }
        this.lc.jio.EW(this.Mw.EW.getBoolean("isSkip", false), this.Mw.EW.getBoolean("force", false), this.Mw.EW.getBoolean("isFromLandingPage", false), this.NP, this.Mw.NP);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public boolean du() {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew != null && ew.rHn.fH()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public String fg() {
        return this.lc.Yx;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void lc(Activity activity) {
        super.lc(activity);
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.phC();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final void oA(Activity activity) {
        super.oA(activity);
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.fg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void seu() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void ypP() {
        lc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public boolean EW(long j, boolean z) {
        return false;
    }

    public void lc() {
        if (fH().AJB().getBoolean("reward_verify", false) || fH().Wd()) {
            return;
        }
        fH().AJB().putBoolean("reward_verify", true);
        if (PS.Zd().Mw(String.valueOf(this.lc.bTk))) {
            EW(true, this.lc.NP.phC(), this.lc.NP.fg(), 0, "");
            return;
        }
        PS.lc().EW(nY(), new du.NP() { // from class: com.bytedance.sdk.openadsdk.activity.lc.3
            @Override // com.bytedance.sdk.openadsdk.core.du.NP
            public void EW(int i, String str) {
                lc.this.EW(false, 0, "", i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.du.NP
            public void EW(fg.NP np) {
                lc.this.EW(np.NP, np.lc.EW(), np.lc.NP(), 0, "");
            }
        });
    }

    public void oA() {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.PVN();
        this.lc.jio.NP();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final void EW(Activity activity, Bundle bundle) {
        this.Wd = bundle;
        super.EW(activity, bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final void Zd(Activity activity) {
        super.Zd(activity);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew == null) {
            return;
        }
        ew.MP.MP();
        com.bytedance.sdk.openadsdk.utils.lc.EW(activity, this.lc.NP);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final View EW() {
        return this.lc.vWG;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void EW(Activity activity, NP.oA oAVar) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew;
        super.EW(activity, oAVar);
        this.Mw = oAVar;
        Intent intent = activity.getIntent();
        this.du = intent.getStringExtra("media_extra");
        this.UtC = intent.getStringExtra("user_id");
        try {
            if (oIF == null) {
                oIF = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_reward_msg");
                Zd = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_msgPlayable");
                bTk = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_negtiveBtnBtnText");
                dms = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_postiveBtnText");
                oA = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            ypP.EW("TTAD.EndCardScene", th.getMessage());
        }
        if (oAVar != null && (ew = oAVar.lc) != null) {
            this.lc.dms.set(ew.dms.get());
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
            ew2.AVU = ew.AVU;
            ew2.Wd.set(ew.Wd.get());
            this.lc.rHn.EW(ew.rHn.EW());
        }
        UtC();
        dZO();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void NP(boolean z) {
        YB yb;
        long j = this.fg ? this.lc.AVU : 0L;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew != null && (yb = ew.MsH) != null) {
            yb.NP(z);
            this.lc.MsH.lc(z);
            if (z && j > 0) {
                this.lc.AVU = j;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
        if (ew2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.NP.NP np = ew2.gJT;
            if (np instanceof com.bytedance.sdk.openadsdk.component.reward.NP.oA) {
                ((com.bytedance.sdk.openadsdk.component.reward.NP.oA) np).NP(z);
            }
        }
        if (z) {
            this.fg = false;
        }
    }

    private void EW(UtC utC, Bundle bundle) {
        Activity rkJ = rkJ();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = new com.bytedance.sdk.openadsdk.component.reward.EW.EW(rkJ, this.EW, utC, this, 2);
        this.lc = ew;
        ew.yh = fH().EW();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
        ew2.chG = this;
        ew2.DF = fH().UtC();
        com.bytedance.sdk.openadsdk.component.reward.EW.NP.EW(this.lc, rkJ.getIntent(), bundle);
        com.bytedance.sdk.openadsdk.component.reward.NP.NP EW = com.bytedance.sdk.openadsdk.component.reward.NP.bTk.EW(this.lc);
        this.NP = EW;
        this.lc.gJT = EW;
        Objects.toString(this.NP);
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public final void EW(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.EW(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(boolean z) {
        if (z) {
            lc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void EW(bTk btk, bTk btk2, NP.oA oAVar) {
        super.EW(btk, btk2, oAVar);
        if (btk != null || btk2 == this) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.model.rHn.oIF(this.lc.NP) || com.bytedance.sdk.openadsdk.fg.EW.EW("ivrv_new_arch_endcard_view_add_at_first", 0) == 1) {
            fH().EW(EW());
        }
        UtC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(final boolean z, boolean z2) {
        if (!this.lc.Zd || fH().AJB().getBoolean("reward_verify", false) || fH().Wd()) {
            return false;
        }
        if (z2 || !fH().AJB().getBoolean("user_has_give_up_reward", false)) {
            if (!PS.Zd().dZO(String.valueOf(this.lc.bTk))) {
                if (!z2) {
                    return false;
                }
                if (z) {
                    XiW();
                    return true;
                }
            }
            this.lc.fg.set(true);
            if (z) {
                this.lc.rkJ.Wd();
            }
            final com.bytedance.sdk.openadsdk.core.widget.NP np = new com.bytedance.sdk.openadsdk.core.widget.NP(this.lc.uZU);
            this.NP.dms = np;
            if (z) {
                np.EW(Zd).NP(oA).lc(bTk);
            } else {
                np.EW(oIF).NP(dms).lc(bTk);
            }
            this.NP.dms.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.activity.lc.4
                @Override // com.bytedance.sdk.openadsdk.core.widget.NP.EW
                public void EW() {
                    if (z) {
                        lc.this.lc.rkJ.oA(1000);
                    }
                    np.dismiss();
                    lc.this.lc.fg.set(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.NP.EW
                public void NP() {
                    np.dismiss();
                    lc.this.fH().AJB().putBoolean("user_has_give_up_reward", true);
                    lc.this.lc.fg.set(false);
                    lc.this.lc.rkJ.bTk(Integer.MAX_VALUE);
                    if (z) {
                        if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(lc.this.lc.NP)) {
                            if (lc.this.lc.rkJ.EW()) {
                                lc.this.lc.rkJ.EW(5);
                                return;
                            } else {
                                lc.this.lc.MP.dZO();
                                return;
                            }
                        }
                        lc.this.lc.MsH.bTk();
                        if (lc.this.lc.rkJ.EW()) {
                            lc.this.lc.rkJ.EW(4);
                        }
                        lc.this.XiW();
                    }
                }
            }).show();
            return true;
        }
        return false;
    }
}
