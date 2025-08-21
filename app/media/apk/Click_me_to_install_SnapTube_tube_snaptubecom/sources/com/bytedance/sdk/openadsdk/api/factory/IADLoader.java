package com.bytedance.sdk.openadsdk.api.factory;

import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.common.bTk;
/* loaded from: classes.dex */
public interface IADLoader<R extends PAGRequest, L extends bTk> {
    void loadAd(String str, R r, L l);
}
