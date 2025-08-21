package com.bytedance.sdk.openadsdk.core.lc;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class lc extends com.bytedance.sdk.openadsdk.core.oA.lc {
    protected final Context EW;
    protected du NP;
    protected AdSlot Zd;
    protected String bTk;
    protected UtC lc;
    protected PAGBannerAdWrapperListener oA;

    public lc(@NonNull Context context, UtC utC, AdSlot adSlot) {
        super(context);
        this.bTk = "banner_ad";
        this.EW = context;
        this.lc = utC;
        this.Zd = adSlot;
        EW();
        AdSlot adSlot2 = this.Zd;
        if (adSlot2 != null) {
            EW(adSlot2.getExpressViewAcceptedWidth(), this.Zd.getExpressViewAcceptedHeight());
        }
    }

    public void EW() {
        du duVar = new du(this.EW, this.lc, this.Zd, this.bTk);
        this.NP = duVar;
        addView(duVar, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.oA;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public void NP() {
        du duVar = this.NP;
        if (duVar != null) {
            duVar.seu();
        }
    }

    public du getCurView() {
        return this.NP;
    }

    public void lc() {
        if (this.NP != null) {
            seu.NP().bTk(this.NP.getClosedListenerKey());
            removeView(this.NP);
            this.NP.YB();
            this.NP = null;
        }
        seu.NP().phC();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.NP == null) {
            EW();
        }
        com.bytedance.sdk.openadsdk.utils.lc.EW(this, this.lc);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.oA = pAGBannerAdWrapperListener;
        du duVar = this.NP;
        if (duVar != null) {
            duVar.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.bTk() { // from class: com.bytedance.sdk.openadsdk.core.lc.lc.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.bTk
                public void EW() {
                    lc.this.oA.onAdClicked();
                }
            });
            this.NP.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.lc.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2;
                    UtC utC = lc.this.lc;
                    if (utC != null && utC.TgP() && (pAGBannerAdWrapperListener2 = lc.this.oA) != null) {
                        pAGBannerAdWrapperListener2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                    lc lcVar = lc.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = lcVar.oA;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderFail(lcVar, str, i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    du duVar2 = lc.this.NP;
                    if (duVar2 != null) {
                        duVar2.setSoundMute(true);
                    }
                    du duVar3 = lc.this.NP;
                    if (duVar3 != null && !com.bytedance.sdk.openadsdk.core.ypP.lc.EW(duVar3.getDynamicShowType())) {
                        lc.this.EW(f, f2);
                    }
                    lc lcVar = lc.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = lcVar.oA;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderSuccess(lcVar, f, f2);
                    }
                }
            });
        }
    }

    public void EW(float f, float f2) {
        int lc = jio.lc(this.EW, f);
        int lc2 = jio.lc(this.EW, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(lc, lc2);
        }
        layoutParams.width = lc;
        layoutParams.height = lc2;
        setLayoutParams(layoutParams);
    }
}
