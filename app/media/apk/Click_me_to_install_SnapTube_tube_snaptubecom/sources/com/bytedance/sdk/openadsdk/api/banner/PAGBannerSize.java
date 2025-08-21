package com.bytedance.sdk.openadsdk.api.banner;

import androidx.recyclerview.widget.k;
/* loaded from: classes.dex */
public final class PAGBannerSize {
    private final int EW;
    private final int NP;
    public static final PAGBannerSize BANNER_W_320_H_50 = new PAGBannerSize(320, 50);
    public static final PAGBannerSize BANNER_W_300_H_250 = new PAGBannerSize(300, k.e.DEFAULT_SWIPE_ANIMATION_DURATION);
    public static final PAGBannerSize BANNER_W_728_H_90 = new PAGBannerSize(728, 90);
    public static final PAGBannerSize BANNER_W_320_H_100 = new PAGBannerSize(320, 100);
    public static final PAGBannerSize BANNER_W_468_H_60 = new PAGBannerSize(468, 60);

    public PAGBannerSize(int i, int i2) {
        this.EW = i;
        this.NP = i2;
    }

    public int getHeight() {
        return this.NP;
    }

    public int getWidth() {
        return this.EW;
    }
}
