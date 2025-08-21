package com.bytedance.sdk.openadsdk.mediation.adapter.banner;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdConfiguration;
/* loaded from: classes.dex */
public class PAGMBannerAdConfiguration extends PAGMAdConfiguration {
    private final PAGMBannerSize EW;

    public PAGMBannerAdConfiguration(Context context, String str, Bundle bundle, Bundle bundle2, int i, int i2, int i3, PAGMBannerSize pAGMBannerSize, int i4) {
        super(context, str, bundle, bundle2, i, i2, i3, i4);
        this.EW = pAGMBannerSize;
    }

    public PAGMBannerSize getPagBannerSize() {
        return this.EW;
    }
}
