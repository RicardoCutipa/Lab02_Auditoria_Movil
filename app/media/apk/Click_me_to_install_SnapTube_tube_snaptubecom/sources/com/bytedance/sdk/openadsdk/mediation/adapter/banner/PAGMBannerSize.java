package com.bytedance.sdk.openadsdk.mediation.adapter.banner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
/* loaded from: classes.dex */
public class PAGMBannerSize {
    private int EW;
    private int NP;
    private MappingModel lc;

    /* loaded from: classes.dex */
    public enum MappingModel {
        DEFAULT_PENETRATE,
        PRECISE,
        ADAPTIVE
    }

    public PAGMBannerSize(int i, int i2) {
        this.lc = MappingModel.DEFAULT_PENETRATE;
        this.EW = i;
        this.NP = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj != null && (obj instanceof PAGMBannerSize)) {
            PAGMBannerSize pAGMBannerSize = (PAGMBannerSize) obj;
            if (this.EW == pAGMBannerSize.EW && this.NP == pAGMBannerSize.NP) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.NP;
    }

    public MappingModel getMappingModel() {
        return this.lc;
    }

    public int getWidth() {
        return this.EW;
    }

    public PAGMBannerSize(@NonNull PAGMBannerSize pAGMBannerSize, @NonNull MappingModel mappingModel) {
        this.lc = MappingModel.DEFAULT_PENETRATE;
        this.EW = pAGMBannerSize.getWidth();
        this.NP = pAGMBannerSize.getHeight();
        this.lc = mappingModel;
    }
}
