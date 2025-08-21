package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.activity.NP;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.fg;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.NP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.YB;
import com.bytedance.sdk.openadsdk.utils.rHn;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.HashMap;
import java.util.Iterator;
import o.ui9;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA extends EW {
    private static String Jjt;
    private static String Mw;
    private static String PS;
    private static String Wd;
    private static String dms;
    private String UtC;
    protected int bTk;
    private String du;
    private int fg;
    protected int oA;
    int oIF;

    public oA(NP np, UtC utC, int i) {
        super(np, utC, i);
        this.fg = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0076, code lost:
        if (r3.lc.Mw.get() == false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void DF() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt$EW r0 = new com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt$EW
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            long r1 = r1.oIF()
            r0.EW(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            long r1 = r1.du()
            r0.lc(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            long r1 = r1.YB()
            r0.NP(r1)
            r1 = 3
            r0.lc(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            int r1 = r1.UtC()
            r0.Zd(r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            o.f02 r1 = r1.lc()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r2 = r3.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r2 = r2.rHn
            com.bytedance.sdk.openadsdk.Zd.oIF r2 = r2.EW()
            com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(r1, r0, r2)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.lc
            int r0 = r0.bTk
            com.bytedance.sdk.openadsdk.core.fH.lc(r0)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r0 = r0.rHn
            java.lang.String r1 = "skip"
            r2 = 0
            r0.EW(r1, r2)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.lc
            boolean r0 = r0.lc
            if (r0 == 0) goto L78
            r0 = 1
            r1 = 4
            r3.EW(r0, r1)
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.lc
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.Mw.EW(r0)
            if (r0 == 0) goto L7b
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.lc
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.Mw
            boolean r0 = r0.get()
            if (r0 != 0) goto L7b
        L78:
            r3.XiW()
        L7b:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.lc
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            com.bytedance.sdk.openadsdk.core.dms.EW r0 = r0.Pfm()
            if (r0 == 0) goto L97
            com.bytedance.sdk.openadsdk.core.dms.Zd r0 = r0.EW()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r3.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            long r1 = r1.oIF()
            r0.bTk(r1)
            r0.oA(r1)
        L97:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r0 = r3.lc
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r0.NP
            r1 = 5
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.oA.DF():void");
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
            jSONObject.put("play_start_ts", this.bTk);
            jSONObject.put("play_end_ts", this.oA);
            jSONObject.put(IntentUtil.DURATION, fg);
            jSONObject.put("user_id", this.UtC);
            jSONObject.put("trans_id", rHn.EW().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            ypP.EW("TTAD.RewardAdScene", "", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW
    public void NP() {
        this.lc.WDI.EW(null, TTAdDislikeToast.getSkipText());
        this.lc.WDI.oA(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008d, code lost:
        if (r1 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003d, code lost:
        if (((1.0d - (r8.oIF / r8.lc.rHn.MsH())) * 100.0d) >= r0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
        r2 = true;
     */
    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.activity.bTk, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Wd() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r8.dZO
            boolean r0 = r0.oO()
            if (r0 != 0) goto L9
            return
        L9:
            com.bytedance.sdk.openadsdk.core.settings.bTk r0 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.lc
            int r1 = r1.bTk
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.NP r0 = r0.PVN(r1)
            int r0 = r0.bTk
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.lc
            com.bytedance.sdk.openadsdk.core.model.UtC r1 = r1.NP
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.rHn.du(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L41
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.PS r1 = r1.rHn
            double r4 = r1.MsH()
            int r1 = r8.oIF
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 < 0) goto L93
        L3f:
            r2 = 1
            goto L93
        L41:
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.lc
            com.bytedance.sdk.openadsdk.core.model.UtC r1 = r1.NP
            int r1 = r1.JWZ()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r4 = r8.lc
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
            if (r0 < 0) goto L61
            r0 = 1
            goto L62
        L61:
            r0 = 0
        L62:
            com.bytedance.sdk.openadsdk.core.settings.bTk r1 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r4 = r8.lc
            int r4 = r4.bTk
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.EW(r4)
            if (r1 != 0) goto L90
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r1 = r8.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.UtC r1 = r1.MP
            com.bytedance.sdk.openadsdk.core.DF r1 = r1.ypP()
            boolean r1 = r1.oA()
            com.bytedance.sdk.openadsdk.component.reward.EW.EW r4 = r8.lc
            com.bytedance.sdk.openadsdk.component.reward.EW.dZO r4 = r4.rkJ
            boolean r4 = r4.lc()
            if (r4 == 0) goto L8b
            r1 = 1
        L8b:
            if (r0 == 0) goto L93
            if (r1 == 0) goto L93
            goto L3f
        L90:
            if (r1 != r3) goto L93
            r2 = r0
        L93:
            if (r2 == 0) goto L98
            r8.rHn()
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.oA.Wd():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public String b_() {
        return "rewarded_video";
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void c_() {
        KW();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW
    public void lc() {
        final View AJB = this.lc.Uo.AJB();
        if (AJB != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.oA.1
                /* JADX WARN: Removed duplicated region for block: B:30:0x00d8 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00d9  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 269
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.oA.AnonymousClass1.onClick(android.view.View):void");
                }
            };
            AJB.setOnClickListener(onClickListener);
            AJB.setTag(AJB.getId(), onClickListener);
        }
        this.lc.WDI.EW(new com.bytedance.sdk.openadsdk.component.reward.top.NP() { // from class: com.bytedance.sdk.openadsdk.activity.oA.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void EW(View view) {
                if (oA.this.lc.NP.xp()) {
                    if (oA.this.lc.Uo.YB() != null) {
                        oA.this.lc.NP.xW(2);
                        oA.this.lc.Uo.PS();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = oA.this.lc;
                if (!ew.lc && ew.NP.amr() && !oA.this.lc.NP.ZdT()) {
                    oA.this.lc.NP.xW(13);
                    try {
                        oA.this.lc.Uo.PS();
                        return;
                    } catch (Exception unused) {
                    }
                }
                oA oAVar = oA.this;
                oAVar.EW(com.bytedance.sdk.openadsdk.core.model.rHn.lc(oAVar.lc.NP), false, (Runnable) null);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.NP
            public void NP(View view) {
                com.bytedance.sdk.openadsdk.component.reward.NP.NP np = oA.this.NP;
                if (np != null && np.Zd() != null) {
                    oA.this.NP.Zd().EW(oA.this.lc.oKp);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = oA.this.lc;
                ew.oKp = !ew.oKp;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(oA.this.lc.oKp);
                sb.append(" mLastVolume=");
                sb.append(oA.this.lc.DF.EW());
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = oA.this.lc;
                ew2.rHn.NP(ew2.oKp);
                if (com.bytedance.sdk.openadsdk.core.model.rHn.du(oA.this.lc.NP) && !oA.this.lc.AJB.get()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.rHn.oIF(oA.this.lc.NP)) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = oA.this.lc;
                    ew3.DF.EW(ew3.oKp, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = oA.this.lc;
                ew4.MP.Zd(ew4.oKp);
                UtC utC = oA.this.lc.NP;
                if (utC != null && utC.Pfm() != null && oA.this.lc.NP.Pfm().EW() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew5 = oA.this.lc;
                    if (ew5.rHn != null) {
                        if (ew5.oKp) {
                            ew5.NP.Pfm().EW().dZO(oA.this.lc.rHn.oIF());
                        } else {
                            ew5.NP.Pfm().EW().seu(oA.this.lc.rHn.oIF());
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
                oA oAVar = oA.this;
                oAVar.lc.nY.EW(oAVar.NP);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW
    public void oIF() {
        MsH();
        if (this.dZO.EW()) {
            this.lc.XiW.AJB();
        }
    }

    public void rHn() {
        if (!fH().AJB().getBoolean("reward_verify", false) && !fH().Wd()) {
            fH().AJB().putBoolean("reward_verify", true);
            if (PS.Zd().Mw(String.valueOf(this.lc.bTk))) {
                EW(true, this.lc.NP.phC(), this.lc.NP.fg(), 0, "");
                return;
            }
            PS.lc().EW(nY(), new du.NP() { // from class: com.bytedance.sdk.openadsdk.activity.oA.6
                @Override // com.bytedance.sdk.openadsdk.core.du.NP
                public void EW(int i, String str) {
                    oA.this.EW(false, 0, "", i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.du.NP
                public void EW(fg.NP np) {
                    boolean z = np.NP;
                    oA.this.EW(np.NP, np.lc.EW(), np.lc.NP(), 0, "");
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void ypP() {
        rHn();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.activity.bTk
    public void EW(Activity activity, NP.oA oAVar) {
        super.EW(activity, oAVar);
        if (activity.isFinishing()) {
            return;
        }
        Intent intent = activity.getIntent();
        this.du = intent.getStringExtra("media_extra");
        this.UtC = intent.getStringExtra("user_id");
        try {
            if (Mw == null) {
                Mw = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_reward_msg");
                dms = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_msgPlayable");
                Jjt = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_negtiveBtnBtnText");
                PS = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_postiveBtnText");
                Wd = com.bytedance.sdk.component.utils.du.EW(this.lc.kso, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            ypP.EW("TTAD.RewardAdScene", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(int i) {
        if (i == 10000) {
            rHn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public boolean EW(long j, boolean z) {
        oIF oif;
        if (this.dZO.EW()) {
            dZO dzo = this.lc.XiW;
            if (dzo != null && dzo.EW() != null) {
                oif = this.lc.XiW.EW().getAdShowTime();
            } else {
                oif = new oIF();
            }
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
            ew.rHn.EW(ew.XiW.NP(), oif);
            HashMap hashMap = new HashMap();
            dZO dzo2 = this.lc.XiW;
            if (dzo2 != null) {
                hashMap.put("dynamic_show_type", Integer.valueOf(dzo2.seu()));
                JSONObject EW = this.lc.XiW.EW((JSONObject) null);
                if (EW != null) {
                    Iterator<String> keys = EW.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        try {
                            hashMap.put(next, EW.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            this.lc.rHn.EW(new ui9.a() { // from class: com.bytedance.sdk.openadsdk.activity.oA.3
                boolean EW;

                @Override // o.ui9.a
                public void EW(long j2, int i) {
                    if (this.EW) {
                        return;
                    }
                    this.EW = true;
                    ((EW) oA.this).EW.removeMessages(300);
                    oA.this.dms();
                    oA.this.lc.rHn.EW(j2, j2);
                    oA.this.lc.XiW.NP(true);
                    if (oA.this.lc.NP.Mw() == 36) {
                        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = oA.this.lc;
                        if (ew2.lc) {
                            ew2.fH.lc().Zd();
                            com.bytedance.sdk.openadsdk.utils.ypP.NP();
                        }
                    }
                    if (oA.this.lc.NP.Mw() == 21 && !oA.this.lc.NP.Zd()) {
                        oA.this.lc.NP.NP(true);
                        oA.this.lc.Uo.PS();
                    }
                    oA oAVar = oA.this;
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = oAVar.lc;
                    if (ew3.yh) {
                        NP fH = oAVar.fH();
                        oA oAVar2 = oA.this;
                        fH.EW(oAVar2, oAVar2.NP(5));
                    } else if (ew3.lc) {
                        if (ew3.NP.ck()) {
                            if (oA.this.lc.XiW.seu() == 1) {
                                oA.this.lc.WDI.lc();
                            }
                        } else {
                            oA.this.EW(false, 5);
                            if (!UtC.oA(oA.this.lc.NP)) {
                                oA.this.lc.rHn.EW(ActionType.SKIP, true);
                            }
                        }
                    } else if (ew3.NP.ck()) {
                        if (oA.this.lc.XiW.seu() == 1) {
                            oA.this.lc.WDI.lc();
                        }
                    } else {
                        if (!UtC.oA(oA.this.lc.NP)) {
                            oA.this.lc.rHn.EW(ActionType.SKIP, true);
                        }
                        oA.this.XiW();
                    }
                    oA.this.oA = (int) (System.currentTimeMillis() / 1000);
                    oA oAVar3 = oA.this;
                    if (oAVar3.lc.yh) {
                        return;
                    }
                    oAVar3.rHn();
                }

                @Override // o.ui9.a
                public void NP(long j2, int i) {
                    ((EW) oA.this).EW.removeMessages(300);
                    if (oA.this.lc.rHn.NP()) {
                        oA.this.oA();
                        return;
                    }
                    oA.this.rHn();
                    oA.this.lc.rHn.dms();
                    oA.this.lc.XiW.EW(true);
                    NP fH = oA.this.fH();
                    oA oAVar = oA.this;
                    fH.EW(oAVar, oAVar.NP(3));
                }

                @Override // o.ui9.a
                public void EW() {
                    ((EW) oA.this).EW.removeMessages(300);
                    oA.this.dms();
                    oA.this.rHn();
                    NP fH = oA.this.fH();
                    oA oAVar = oA.this;
                    fH.EW(oAVar, oAVar.NP(6));
                }

                @Override // o.ui9.a
                public void EW(long j2, long j3) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = oA.this.lc;
                    if (!ew2.XDO && ew2.rHn.NP()) {
                        oA.this.lc.rHn.Jjt();
                    }
                    if (oA.this.lc.AJB.get()) {
                        return;
                    }
                    ((EW) oA.this).EW.removeMessages(300);
                    if (j2 != oA.this.lc.rHn.dZO()) {
                        oA.this.dms();
                    }
                    if (oA.this.lc.rHn.NP()) {
                        oA.this.lc.rHn.EW(j2, j3);
                        int AJB = PS.Zd().AJB(String.valueOf(oA.this.lc.bTk));
                        boolean z2 = oA.this.lc.XiW.dZO() && AJB != -1 && AJB >= 0;
                        oA oAVar = oA.this;
                        long j4 = j2 / 1000;
                        oAVar.oIF = (int) (oAVar.lc.rHn.MsH() - j4);
                        int i = (int) j4;
                        if ((oA.this.lc.fg.get() || oA.this.lc.YB.get()) && oA.this.lc.rHn.NP()) {
                            oA.this.lc.rHn.Jjt();
                        }
                        oA oAVar2 = oA.this;
                        int i2 = oAVar2.oIF;
                        if (i2 >= 0) {
                            oAVar2.lc.WDI.EW(String.valueOf(i2), null);
                        }
                        oA.this.lc.Uo.Zd(i);
                        oA.this.EW(j2, j3);
                        dZO dzo3 = oA.this.lc.XiW;
                        if (dzo3 != null && dzo3.EW() != null) {
                            oA.this.lc.XiW.EW().setTime(String.valueOf(oA.this.oIF), i, 0, false);
                        }
                        oA.this.EW((((float) j2) * 1.0f) / ((float) j3));
                        oA oAVar3 = oA.this;
                        if (oAVar3.oIF > 0) {
                            if (z2 && i >= AJB && oAVar3.lc.NP.Mw() != 5) {
                                oA.this.lc.EW(true);
                                oA oAVar4 = oA.this;
                                oAVar4.lc.WDI.EW(String.valueOf(oAVar4.oIF), TTAdDislikeToast.getSkipText());
                                oA.this.lc.WDI.oA(true);
                                return;
                            }
                            oA oAVar5 = oA.this;
                            oAVar5.lc.WDI.EW(String.valueOf(oAVar5.oIF), null);
                        }
                    }
                }
            });
            boolean EW2 = this.lc.rHn.EW(j, z, hashMap, this.NP);
            if (EW2 && !z) {
                this.bTk = (int) (System.currentTimeMillis() / 1000);
            }
            return EW2;
        }
        oIF oif2 = new oIF();
        oif2.EW(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
        ew2.rHn.EW(ew2.Uo.bTk(), oif2);
        ui9.a aVar = new ui9.a() { // from class: com.bytedance.sdk.openadsdk.activity.oA.4
            boolean EW;

            @Override // o.ui9.a
            public void EW(long j2, int i) {
                YB yb;
                if (this.EW) {
                    return;
                }
                this.EW = true;
                ((EW) oA.this).EW.removeMessages(300);
                oA.this.dms();
                oA oAVar = oA.this;
                if (!oAVar.lc.yh) {
                    oAVar.rHn();
                }
                oA.this.lc.rHn.EW(j2, j2);
                oA.this.lc.du.set(true);
                if (oA.this.lc.NP.wtv()) {
                    oA.this.lc.NP.xW(1);
                    oA.this.lc.Uo.PS();
                }
                if (oA.this.lc.NP.Mw() == 21 && !oA.this.lc.NP.Zd()) {
                    oA.this.lc.NP.NP(true);
                    oA.this.lc.Uo.PS();
                }
                oA.this.oA = (int) (System.currentTimeMillis() / 1000);
                oA oAVar2 = oA.this;
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = oAVar2.lc;
                if (ew3.yh) {
                    NP.oA NP = oAVar2.NP(5);
                    NP.oA = true;
                    oA.this.fH().EW(oA.this, NP);
                } else if (!Mw.lc(ew3.NP) && !Mw.NP(oA.this.lc.NP) && !Mw.Zd(oA.this.lc.NP)) {
                    if (Mw.EW(oA.this.lc.NP) && !oA.this.lc.Mw.get()) {
                        oA.this.lc.EW(true);
                        oA.this.lc.WDI.oA(true);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = oA.this.lc;
                    if (ew4.lc) {
                        if (ew4.NP.ck()) {
                            oA.this.lc.WDI.lc();
                            return;
                        }
                        oA.this.EW(false, 5);
                        if (UtC.oA(oA.this.lc.NP)) {
                            return;
                        }
                        oA.this.lc.rHn.EW(ActionType.SKIP, true);
                    } else if (ew4.NP.ck()) {
                        oA.this.lc.WDI.lc();
                    } else {
                        if (!UtC.oA(oA.this.lc.NP)) {
                            oA.this.lc.rHn.EW(ActionType.SKIP, true);
                        }
                        oA.this.XiW();
                    }
                } else {
                    oA.this.EW(false, 5);
                    if (!Mw.NP(oA.this.lc.NP) || (yb = oA.this.lc.XS) == null) {
                        return;
                    }
                    yb.EW(0L);
                }
            }

            @Override // o.ui9.a
            public void NP(long j2, int i) {
                ((EW) oA.this).EW.removeMessages(300);
                if (oA.this.lc.rHn.NP()) {
                    oA.this.oA();
                    return;
                }
                oA.this.lc.rHn.dms();
                oA.this.rHn();
                NP fH = oA.this.fH();
                oA oAVar = oA.this;
                fH.EW(oAVar, oAVar.NP(3));
            }

            @Override // o.ui9.a
            public void EW() {
                ((EW) oA.this).EW.removeMessages(300);
                oA.this.dms();
                oA.this.rHn();
                NP fH = oA.this.fH();
                oA oAVar = oA.this;
                fH.EW(oAVar, oAVar.NP(6));
            }

            @Override // o.ui9.a
            public void EW(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = oA.this.lc;
                if (!ew3.XDO && ew3.rHn.NP()) {
                    oA.this.lc.rHn.Jjt();
                }
                if (oA.this.lc.AJB.get()) {
                    return;
                }
                ((EW) oA.this).EW.removeMessages(300);
                if (j2 != oA.this.lc.rHn.dZO()) {
                    oA.this.dms();
                }
                oA.this.lc.rHn.EW(j2, j3);
                oA oAVar = oA.this;
                long j4 = j2 / 1000;
                double d = j4;
                oAVar.oIF = (int) (oAVar.lc.rHn.MsH() - d);
                oA oAVar2 = oA.this;
                int i = oAVar2.oIF;
                if (i >= 0) {
                    oAVar2.lc.WDI.EW(String.valueOf(i), null);
                }
                oA oAVar3 = oA.this;
                oAVar3.oIF = (int) (oAVar3.lc.rHn.MsH() - d);
                int i2 = (int) j4;
                int AJB = PS.Zd().AJB(String.valueOf(oA.this.lc.bTk));
                boolean z2 = AJB >= 0;
                if ((oA.this.lc.fg.get() || oA.this.lc.YB.get()) && oA.this.lc.rHn.NP()) {
                    oA.this.lc.rHn.Jjt();
                }
                oA.this.lc.Uo.Zd(i2);
                oA.this.EW(j2, j3);
                oA.this.EW((((float) j2) * 1.0f) / ((float) j3));
                oA oAVar4 = oA.this;
                if (oAVar4.oIF > 0) {
                    oAVar4.lc.WDI.Zd(true);
                    if (z2 && i2 >= AJB) {
                        oA.this.lc.EW(true);
                        oA oAVar5 = oA.this;
                        oAVar5.lc.WDI.EW(String.valueOf(oAVar5.oIF), TTAdDislikeToast.getSkipText());
                        oA.this.lc.WDI.oA(true);
                        return;
                    }
                    oA oAVar6 = oA.this;
                    oAVar6.lc.WDI.EW(String.valueOf(oAVar6.oIF), null);
                }
            }
        };
        this.lc.rHn.EW(aVar);
        Mw mw = this.lc.Uo.Jjt;
        if (mw != null) {
            mw.EW(aVar);
        }
        boolean EW3 = this.lc.rHn.EW(j, z, null, this.NP);
        if (EW3 && !z) {
            this.bTk = (int) (System.currentTimeMillis() / 1000);
        }
        return EW3;
    }

    public void EW(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew.yh) {
            return;
        }
        long j3 = j + (ew.vx * 1000);
        if (this.fg == -1) {
            this.fg = PS.Zd().PVN(String.valueOf(this.lc.bTk)).bTk;
        }
        if (j2 <= 0) {
            return;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            rHn();
        } else if (((float) (j3 * 100)) / ((float) j2) >= this.fg) {
            rHn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(final boolean z, boolean z2, final Runnable runnable) {
        if (!z2 && fH().AJB().getBoolean("user_has_give_up_reward", false) && (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(this.lc.NP) || runnable != null)) {
            if (runnable == null) {
                DF();
            }
            return false;
        } else if (!PS.Zd().dZO(String.valueOf(this.lc.bTk))) {
            if (runnable == null) {
                if (z) {
                    XiW();
                    return false;
                }
                DF();
            }
            return false;
        } else if (fH().AJB().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(this.lc.NP)) {
                    DF();
                    return false;
                } else if (z) {
                    XiW();
                    return false;
                } else {
                    DF();
                }
            }
            return false;
        } else {
            this.lc.fg.set(true);
            this.lc.rHn.Jjt();
            if (z) {
                this.lc.rkJ.Wd();
            }
            final com.bytedance.sdk.openadsdk.core.widget.NP np = new com.bytedance.sdk.openadsdk.core.widget.NP(rkJ());
            this.NP.dms = np;
            if (z) {
                np.EW(dms).NP(Wd).lc(Jjt);
            } else {
                np.EW(Mw).NP(PS).lc(Jjt);
            }
            this.NP.dms.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.activity.oA.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.NP.EW
                public void EW() {
                    oA.this.lc.rHn.Wd();
                    if (z) {
                        oA.this.lc.rkJ.oA(1000);
                    }
                    np.dismiss();
                    oA.this.lc.fg.set(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.NP.EW
                public void NP() {
                    np.dismiss();
                    oA.this.fH().AJB().putBoolean("user_has_give_up_reward", true);
                    oA.this.lc.fg.set(false);
                    oA.this.lc.rkJ.bTk(Integer.MAX_VALUE);
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    } else if (!z) {
                        oA.this.DF();
                    } else if (com.bytedance.sdk.openadsdk.core.model.rHn.dZO(oA.this.lc.NP)) {
                        if (!oA.this.lc.rkJ.EW()) {
                            oA.this.DF();
                        } else {
                            oA.this.lc.rkJ.EW(5);
                        }
                    } else {
                        oA.this.lc.MsH.bTk();
                        if (oA.this.lc.rkJ.EW()) {
                            oA.this.lc.rkJ.EW(4);
                        }
                        oA.this.XiW();
                    }
                }
            }).show();
            return true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && this.lc.chG != null && fH().bTk() == null && EW(com.bytedance.sdk.openadsdk.core.model.rHn.lc(this.lc.NP), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.oA.7
            @Override // java.lang.Runnable
            public void run() {
                oA.super.EW(str, jSONObject);
            }
        })) {
            return;
        }
        super.EW(str, jSONObject);
    }
}
