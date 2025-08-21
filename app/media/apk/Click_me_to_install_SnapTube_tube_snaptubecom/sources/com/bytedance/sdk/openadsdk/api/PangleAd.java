package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import java.util.Map;
/* loaded from: classes.dex */
public interface PangleAd {
    Object getExtraInfo(String str);

    @Deprecated
    Map<String, Object> getMediaExtraInfo();

    @Nullable
    PAGRevenueInfo getPAGRevenueInfo();

    boolean isReady();
}
