package com.bytedance.sdk.openadsdk.EW.NP.EW;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.EW.NP.dZO;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class lc extends dZO {
    protected du AJB;
    protected String YB;
    protected final Context dZO;
    protected AdSlot seu;
    private boolean ypP;

    public lc(@NonNull Context context, UtC utC, AdSlot adSlot) {
        super(context, utC, 5, true);
        this.YB = "embeded_ad";
        this.ypP = false;
        this.NP.dZO(1);
        this.Zd.EW(this);
        this.dZO = context;
        this.seu = adSlot;
        EW();
        NP();
    }

    private void NP() {
        du duVar = this.AJB;
        if (duVar != null) {
            duVar.setBackupListener(new com.bytedance.sdk.component.adexpress.NP.lc() { // from class: com.bytedance.sdk.openadsdk.EW.NP.EW.lc.1
                @Override // com.bytedance.sdk.component.adexpress.NP.lc
                public boolean EW(ViewGroup viewGroup, int i) {
                    EW ew = new EW(lc.this.AJB.getContext());
                    ew.setExtraFuncationHelper(((dZO) lc.this).Zd);
                    ew.EW(lc.this.AJB);
                    return true;
                }
            });
        }
    }

    public du Zd() {
        return this.AJB;
    }

    public void lc() {
        du duVar = this.AJB;
        if (duVar != null) {
            duVar.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.EW.NP.EW.lc.2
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
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    if (!lc.this.AJB.dms()) {
                        lc.this.EW(f, f2);
                        if (lc.this.ypP) {
                            lc.this.AJB.dZO();
                            return;
                        }
                        return;
                    }
                    lc lcVar = lc.this;
                    Context context = lcVar.dZO;
                    UtC utC = ((dZO) lcVar).NP;
                    lc lcVar2 = lc.this;
                    com.bytedance.sdk.openadsdk.EW.NP.NP np = new com.bytedance.sdk.openadsdk.EW.NP.NP(context, utC, 5, lcVar2.seu, ((dZO) lcVar2).Zd, ((dZO) lc.this).EW);
                    lc lcVar3 = lc.this;
                    if (lcVar3 instanceof NP) {
                        np.EW(((com.bytedance.sdk.openadsdk.core.seu.UtC) lcVar3.Zd()).getVideoAdListener());
                    }
                    ((dZO) lc.this).Zd.EW((com.bytedance.sdk.openadsdk.core.NP.EW) lc.this.AJB.getClickCreativeListener());
                    PAGMediaView seu = ((dZO) lc.this).Zd.seu();
                    if (seu == null) {
                        seu = new PAGMediaView(lc.this.dZO);
                    }
                    lc.this.AJB.addView(seu);
                }
            });
        }
    }

    public void oA() {
        du duVar = this.AJB;
        if (duVar != null) {
            duVar.seu();
        }
    }

    public void EW() {
        this.AJB = new du(this.dZO, this.NP, this.seu, this.YB);
        lc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(float f, float f2) {
        du duVar = this.AJB;
        if (duVar != null && com.bytedance.sdk.openadsdk.core.ypP.lc.EW(duVar.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.AJB.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.AJB.setLayoutParams(layoutParams);
            return;
        }
        int lc = jio.lc(this.dZO, f);
        int lc2 = jio.lc(this.dZO, f2);
        ViewGroup.LayoutParams layoutParams2 = this.AJB.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(lc, lc2);
        } else {
            layoutParams2.width = lc;
            layoutParams2.height = lc2;
        }
        this.AJB.setLayoutParams(layoutParams2);
    }

    public void EW(boolean z) {
        this.ypP = z;
    }
}
