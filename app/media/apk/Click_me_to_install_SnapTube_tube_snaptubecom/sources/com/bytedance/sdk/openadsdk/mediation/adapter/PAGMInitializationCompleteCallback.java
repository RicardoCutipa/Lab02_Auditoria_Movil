package com.bytedance.sdk.openadsdk.mediation.adapter;

import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public interface PAGMInitializationCompleteCallback {
    void onInitializationFailed(@NonNull PAGMErrorModel pAGMErrorModel);

    void onInitializationSucceeded();
}
