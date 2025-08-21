package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class oA implements com.bytedance.sdk.openadsdk.EW.Zd.NP {
    private final PAGAppOpenAdInteractionListener EW;
    private final AtomicBoolean NP = new AtomicBoolean(false);

    public oA(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.EW = pAGAppOpenAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.EW.Zd.NP
    public void EW() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.EW;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.EW.Zd.NP
    public void NP() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (!this.NP.getAndSet(true) && (pAGAppOpenAdInteractionListener = this.EW) != null) {
            pAGAppOpenAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.EW.Zd.NP
    public void lc() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (!this.NP.getAndSet(true) && (pAGAppOpenAdInteractionListener = this.EW) != null) {
            pAGAppOpenAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.EW;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdClicked();
        }
    }
}
