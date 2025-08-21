package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.MainThread;
import com.bytedance.sdk.openadsdk.common.bTk;
/* loaded from: classes.dex */
public interface PAGLoadListener<Ad> extends bTk {
    @MainThread
    void onAdLoaded(Ad ad);

    @Override // com.bytedance.sdk.openadsdk.common.bTk
    @MainThread
    void onError(int i, String str);
}
