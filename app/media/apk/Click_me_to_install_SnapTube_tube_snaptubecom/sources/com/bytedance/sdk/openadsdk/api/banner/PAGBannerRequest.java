package com.bytedance.sdk.openadsdk.api.banner;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
/* loaded from: classes.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize EW;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.EW = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.EW;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.EW = pAGBannerSize;
    }

    public PAGBannerRequest(Context context, PAGBannerSize pAGBannerSize) {
        super(context);
        this.EW = pAGBannerSize;
    }
}
