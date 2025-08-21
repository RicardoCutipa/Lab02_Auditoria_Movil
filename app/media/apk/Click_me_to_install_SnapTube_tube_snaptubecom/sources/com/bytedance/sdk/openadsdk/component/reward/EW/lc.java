package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.Jjt;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes.dex */
public class lc {
    private final EW EW;
    private com.bytedance.sdk.openadsdk.common.Jjt NP;
    private TTAdDislikeToast lc;

    public lc(EW ew) {
        this.EW = ew;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc() {
        this.lc.show(TTAdDislikeToast.getDislikeSendTip());
    }

    public void EW(com.bytedance.sdk.openadsdk.component.reward.NP.NP np) {
        if (this.EW.uZU.isFinishing()) {
            return;
        }
        if (this.EW.ypP.get()) {
            this.lc.show(TTAdDislikeToast.getDislikeTip());
            return;
        }
        if (this.NP == null) {
            try {
                NP(np);
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
            }
        }
        com.bytedance.sdk.openadsdk.common.Jjt jjt = this.NP;
        if (jjt != null) {
            jjt.EW();
        }
    }

    public void NP() {
        TTAdDislikeToast tTAdDislikeToast = this.lc;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    private void NP(final com.bytedance.sdk.openadsdk.component.reward.NP.NP np) {
        if (this.NP == null) {
            EW ew = this.EW;
            com.bytedance.sdk.openadsdk.common.Jjt jjt = new com.bytedance.sdk.openadsdk.common.Jjt(ew.uZU, ew.NP);
            this.NP = jjt;
            jjt.setCallback(new Jjt.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.lc.1
                @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                public void EW(View view) {
                    lc.this.EW.YB.set(true);
                    String str = "landing_page";
                    if (!com.bytedance.sdk.openadsdk.core.model.Mw.NP(lc.this.EW.NP) && !com.bytedance.sdk.openadsdk.core.model.Mw.lc(lc.this.EW.NP) && !com.bytedance.sdk.openadsdk.core.model.Mw.Zd(lc.this.EW.NP)) {
                        if (lc.this.EW.AJB.get()) {
                            if (!rHn.NP(lc.this.EW.NP)) {
                                if (!lc.this.EW.NP.WDI()) {
                                    str = CampaignEx.JSON_NATIVE_VIDEO_ENDCARD;
                                }
                            } else {
                                str = Format.Fields.PLAYABLE;
                            }
                        } else {
                            str = "video_player";
                        }
                    }
                    lc.this.NP.setDislikeSource(str);
                    if (lc.this.EW.rHn.oA) {
                        if (lc.this.EW.XiW != null) {
                            lc.this.EW.XiW.EW(8, false);
                            return;
                        }
                        return;
                    }
                    np.Mw();
                    if (lc.this.EW.rHn.NP()) {
                        lc.this.EW.rHn.Jjt();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                public void NP(View view) {
                    lc.this.EW.YB.set(false);
                    if (lc.this.EW.rHn.oA) {
                        if (lc.this.EW.XiW != null) {
                            lc.this.EW.XiW.EW(0, true);
                            return;
                        }
                        return;
                    }
                    lc.this.EW.rHn.EW(np);
                    if (lc.this.EW.rHn.Zd()) {
                        lc.this.EW.rHn.Wd();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                public void EW(FilterWord filterWord) {
                    if (lc.this.EW.ypP.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    lc.this.EW.ypP.set(true);
                    lc.this.lc();
                }
            });
            ((FrameLayout) this.EW.uZU.findViewById(16908290)).addView(this.NP);
        }
        if (this.lc == null) {
            this.lc = new TTAdDislikeToast(this.EW.uZU);
            ((FrameLayout) this.EW.uZU.findViewById(16908290)).addView(this.lc);
        }
    }

    public void EW() {
        TTAdDislikeToast tTAdDislikeToast = this.lc;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }
}
