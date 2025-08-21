package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.NP.NP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu.dZO;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.core.seu.seu;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends lc {
    private com.bytedance.sdk.openadsdk.component.seu.oIF Jjt;
    private boolean Wd;
    private com.bytedance.sdk.openadsdk.component.seu.NP dms;
    private final com.bytedance.sdk.openadsdk.component.bTk.NP ypP;

    public NP(Activity activity, UtC utC, FrameLayout frameLayout, EW ew, int i, boolean z, com.bytedance.sdk.openadsdk.component.dZO.EW ew2, com.bytedance.sdk.openadsdk.component.bTk.NP np) {
        super(activity, utC, frameLayout, ew, i, z, ew2);
        this.ypP = np;
    }

    @Override // com.bytedance.sdk.openadsdk.component.lc
    public void oA() {
        com.bytedance.sdk.openadsdk.component.seu.NP np = this.dms;
        if (np != null) {
            np.dZO();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.lc
    public void NP() {
        this.dms.seu();
    }

    @Override // com.bytedance.sdk.openadsdk.component.lc
    public int Zd() {
        return this.dms.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.lc
    public void lc() {
        super.lc();
        com.bytedance.sdk.openadsdk.component.seu.NP np = this.dms;
        if (np != null) {
            np.YB();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.lc
    public void EW(ViewGroup viewGroup) {
        Pair<Float, Float> EW = com.bytedance.sdk.openadsdk.core.seu.EW.EW.EW(this.EW.getWindow(), this.oIF);
        com.bytedance.sdk.openadsdk.component.seu.NP np = new com.bytedance.sdk.openadsdk.component.seu.NP(this.EW, this.NP, new AdSlot.Builder().setCodeId(String.valueOf(this.NP.KO())).setExpressViewAcceptedSize(((Float) EW.first).floatValue(), ((Float) EW.second).floatValue()).build(), "open_ad", this.oA, this.ypP, this.YB);
        this.dms = np;
        np.setTopListener(this.oA);
        this.dms.setExpressVideoListenerProxy(this.oA);
        this.dms.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.NP.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i) {
                NP.this.oA.Zd();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                if (NP.this.dms.dms()) {
                    NP.this.Wd = true;
                    if (NP.this.Jjt != null) {
                        NP np2 = NP.this;
                        if (np2.Zd == np2.Jjt.getParent()) {
                            NP np3 = NP.this;
                            np3.Zd.removeView(np3.Jjt);
                        }
                    }
                    NP np4 = NP.this;
                    NP.super.EW((ViewGroup) np4.Zd);
                    NP.super.EW();
                    NP.super.NP();
                } else if (NP.this.NP.nt()) {
                    NP.this.oA.lc();
                } else {
                    NP np5 = NP.this;
                    if (np5.lc) {
                        if (np5.EW(np5.dms.getVideoFrameLayout())) {
                            NP.this.dms.setVideoManager(NP.this.oIF());
                            NP.this.oA.lc();
                            return;
                        }
                        NP.this.oA.Zd();
                        return;
                    }
                    np5.oA.lc();
                }
            }
        });
        this.NP.dZO(1);
        this.Zd.addView(this.dms, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.seu.oIF oif = new com.bytedance.sdk.openadsdk.component.seu.oIF(this.EW);
        this.Jjt = oif;
        this.Zd.addView(oif);
        this.seu = this.Jjt.getTopDislike();
        com.bytedance.sdk.openadsdk.core.oA.Zd topSkip = this.Jjt.getTopSkip();
        this.AJB = topSkip;
        topSkip.setVisibility(4);
    }

    @Override // com.bytedance.sdk.openadsdk.component.lc
    public void EW() {
        seu EW = com.bytedance.sdk.openadsdk.component.EW.NP.EW(this.NP, this.EW, this.YB, this.dms);
        EW.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.component.NP.2
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view, int i) {
                NP.this.oA.oA();
            }
        });
        this.dms.setClickListener(EW);
        dZO NP = com.bytedance.sdk.openadsdk.component.EW.NP.NP(this.NP, this.EW, this.YB, this.dms);
        this.dms.setClickCreativeListener(NP);
        NP.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.component.NP.3
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view, int i) {
                NP.this.oA.oA();
            }
        });
        super.bTk();
        this.dms.setBackupListener(new com.bytedance.sdk.component.adexpress.NP.lc() { // from class: com.bytedance.sdk.openadsdk.component.NP.4
            @Override // com.bytedance.sdk.component.adexpress.NP.lc
            public boolean EW(ViewGroup viewGroup, int i) {
                StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
                sb.append(viewGroup);
                sb.append("], errCode = [");
                sb.append(i);
                sb.append("]");
                try {
                    ((du) viewGroup).ypP();
                    new com.bytedance.sdk.openadsdk.component.seu.EW(NP.this.EW).EW((du) NP.this.dms);
                    return true;
                } catch (Exception e) {
                    Log.e("AppOpenAdExpressManager", "", e);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.lc
    public void EW(int i, int i2, boolean z) {
        super.EW(i, i2, z);
    }

    @Override // com.bytedance.sdk.openadsdk.component.lc
    public JSONObject EW(JSONObject jSONObject) {
        return this.dms.EW(jSONObject, this.NP);
    }
}
