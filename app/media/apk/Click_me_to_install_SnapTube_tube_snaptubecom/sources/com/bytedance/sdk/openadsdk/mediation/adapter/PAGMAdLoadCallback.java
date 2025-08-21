package com.bytedance.sdk.openadsdk.mediation.adapter;

import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public interface PAGMAdLoadCallback<PAGMediationAdT> {
    void onFailure(@NonNull PAGMErrorModel pAGMErrorModel);

    void onSuccess(PAGMediationAdT pagmediationadt);
}
