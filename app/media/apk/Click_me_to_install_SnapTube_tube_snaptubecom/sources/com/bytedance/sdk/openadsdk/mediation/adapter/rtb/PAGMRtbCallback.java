package com.bytedance.sdk.openadsdk.mediation.adapter.rtb;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
/* loaded from: classes.dex */
public interface PAGMRtbCallback {
    void onFailure(@NonNull PAGMErrorModel pAGMErrorModel);

    void onSuccess(String str);
}
