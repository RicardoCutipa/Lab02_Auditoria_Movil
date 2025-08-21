package com.bytedance.sdk.openadsdk.api.model;
/* loaded from: classes.dex */
public class PAGErrorModel {
    private final int EW;
    private final String NP;

    public PAGErrorModel(int i, String str) {
        this.EW = i;
        this.NP = str;
    }

    public int getErrorCode() {
        return this.EW;
    }

    public String getErrorMessage() {
        return this.NP;
    }
}
