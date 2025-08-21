package com.bytedance.sdk.openadsdk.mediation.adapter.reward;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
/* loaded from: classes.dex */
public abstract class PAGMRewardAd extends PAGMBaseAd {
    @Nullable
    public PAGMRewardAdCallback pagmRewardAdCallback;

    public abstract void showAd(Activity activity);
}
