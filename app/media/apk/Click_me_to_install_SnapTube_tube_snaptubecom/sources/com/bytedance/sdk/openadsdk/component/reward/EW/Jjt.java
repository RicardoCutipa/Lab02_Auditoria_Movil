package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class Jjt {
    final com.bytedance.sdk.openadsdk.core.model.UtC EW;
    private final EW NP;
    private boolean PS;
    private com.bytedance.adsdk.ugeno.NP.lc Wd;
    private volatile long bTk;
    private volatile long dZO;
    private com.bytedance.adsdk.ugeno.NP.lc dms;
    private FrameLayout lc;
    private volatile long oIF;
    private String seu;
    private final AtomicBoolean Zd = new AtomicBoolean(false);
    private final AtomicBoolean oA = new AtomicBoolean(false);
    private final AtomicBoolean AJB = new AtomicBoolean(false);
    private long YB = 0;
    private long ypP = 0;
    private String Jjt = null;
    private boolean Mw = false;

    public Jjt(EW ew) {
        this.NP = ew;
        this.EW = ew.NP;
        this.seu = ew.oA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        com.bytedance.sdk.openadsdk.core.ypP.bTk.EW cl;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW;
        if (utC == null || (cl = utC.cl()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ypP.lc.NP np = new com.bytedance.sdk.openadsdk.core.ypP.lc.NP(this.NP.uZU, this.EW, cl, this.seu, new com.bytedance.sdk.openadsdk.core.ypP.oA.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.Jjt.3
            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.NP
            public void EW() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
            public void NP(String str) {
                Jjt jjt = Jjt.this;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(jjt.EW, true, jjt.seu, "success", SystemClock.elapsedRealtime() - Jjt.this.ypP, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
            public void EW(String str) {
                Jjt.this.ypP = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
            public void EW(int i, String str, String str2) {
                Jjt.this.oA.set(false);
                Jjt jjt = Jjt.this;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(jjt.EW, true, jjt.seu, "fail", SystemClock.elapsedRealtime() - Jjt.this.ypP, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.NP
            public void EW(int i, String str) {
                Jjt.this.oA.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.NP
            public void EW(com.bytedance.adsdk.ugeno.NP.lc<View> lcVar) {
                Jjt.this.Wd = lcVar;
                Jjt.this.oA.set(true);
            }
        });
        np.EW(new com.bytedance.sdk.openadsdk.core.ypP.oA.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.Jjt.4
            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.EW
            public String EW() {
                return "overlay";
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.EW
            public void NP() {
                Jjt.this.Mw = true;
                Jjt.this.NP.Uo.AJB().performClick();
            }
        });
        np.EW();
        np.EW(this.NP.Uo.AJB());
    }

    public void AJB() {
        com.bytedance.sdk.openadsdk.Zd.lc.lc(this.EW, this.seu);
    }

    public void YB() {
        com.bytedance.sdk.openadsdk.Zd.lc.EW(SystemClock.elapsedRealtime() - this.dZO, this.EW, this.seu);
    }

    public boolean dms() {
        return this.oA.get();
    }

    public boolean ypP() {
        return this.Zd.get();
    }

    public boolean Zd() {
        return this.Mw;
    }

    public void bTk() {
        this.dZO = SystemClock.elapsedRealtime();
    }

    public void dZO() {
        com.bytedance.adsdk.ugeno.NP.lc lcVar = this.Wd;
        if (lcVar != null) {
            this.lc.addView(lcVar.seu(), new FrameLayout.LayoutParams(this.Wd.MP(), this.Wd.xW()));
        }
    }

    public void oA() {
        this.bTk = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.Zd.lc.EW(this.EW, this.seu);
    }

    public void oIF() {
        AJB();
        seu();
        com.bytedance.adsdk.ugeno.NP.lc lcVar = this.dms;
        if (lcVar != null) {
            this.lc.addView(lcVar.seu(), new FrameLayout.LayoutParams(this.dms.MP(), this.dms.xW()));
        }
    }

    public void seu() {
        if (this.dZO <= 0 || this.oIF <= 0 || this.AJB.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.Zd.lc.NP(this.oIF - this.dZO, this.EW, this.seu, this.Jjt);
    }

    public void lc() {
        com.bytedance.sdk.openadsdk.core.ypP.bTk.EW Opr;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW;
        if (utC == null || (Opr = utC.Opr()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ypP.lc.NP np = new com.bytedance.sdk.openadsdk.core.ypP.lc.NP(this.NP.uZU, this.EW, Opr, this.seu, new com.bytedance.sdk.openadsdk.core.ypP.oA.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.Jjt.1
            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
            public void EW(String str) {
                Jjt.this.YB = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
            public void NP(String str) {
                Jjt.this.Jjt = str;
                Jjt jjt = Jjt.this;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(jjt.EW, false, jjt.seu, "success", SystemClock.elapsedRealtime() - Jjt.this.YB, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
            public void EW(int i, String str, String str2) {
                Jjt.this.Jjt = str2;
                Jjt.this.Zd.set(false);
                Jjt jjt = Jjt.this;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(jjt.EW, false, jjt.seu, "fail", SystemClock.elapsedRealtime() - Jjt.this.YB, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.NP
            public void EW() {
                Jjt.this.oA();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.NP
            public void EW(int i, String str) {
                Jjt.this.Zd.set(false);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Jjt jjt = Jjt.this;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(jjt.EW, jjt.seu, elapsedRealtime - Jjt.this.bTk, i, str, (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.NP
            public void EW(com.bytedance.adsdk.ugeno.NP.lc<View> lcVar) {
                Jjt.this.dms = lcVar;
                Jjt.this.Zd.set(true);
                Jjt.this.oIF = SystemClock.elapsedRealtime();
                if (Jjt.this.NP.MP.XiW()) {
                    View AJB = Jjt.this.NP.Uo.AJB();
                    if (AJB instanceof com.bytedance.sdk.openadsdk.core.oA.Zd) {
                        ((com.bytedance.sdk.openadsdk.core.oA.Zd) AJB).setImageResource(com.bytedance.sdk.component.utils.du.Zd(Jjt.this.NP.kso, "tt_skip_btn"));
                    }
                }
                Jjt.this.Wd();
                Jjt.this.seu();
                Jjt jjt = Jjt.this;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(jjt.EW, jjt.seu, Jjt.this.oIF - Jjt.this.bTk);
            }
        });
        if (this.EW.cl() != null) {
            np.EW(new com.bytedance.sdk.openadsdk.core.ypP.oA.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.Jjt.2
                @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.EW
                public String EW() {
                    return "normal";
                }

                @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.EW
                public void NP() {
                }
            });
        }
        np.EW();
        np.EW(this.NP.Uo.AJB());
    }

    public void NP() {
        this.lc = (FrameLayout) this.NP.vWG.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Jjt);
    }

    public void EW() {
        if (this.PS) {
            return;
        }
        this.PS = true;
        NP();
    }

    public void EW(int i) {
        jio.EW((View) this.lc, i);
    }
}
