package com.bytedance.sdk.openadsdk.mediation.adapter.interstitial;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
/* loaded from: classes.dex */
public abstract class PAGMInterstitialAd extends PAGMBaseAd {
    @Nullable
    public PAGMInterstitialAdCallback pagmInterstitialAdCallback;

    public abstract void showAd(Activity activity);
}
