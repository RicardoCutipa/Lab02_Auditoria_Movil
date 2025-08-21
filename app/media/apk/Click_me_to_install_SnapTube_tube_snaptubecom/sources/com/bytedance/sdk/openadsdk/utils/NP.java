package com.bytedance.sdk.openadsdk.utils;

import java.lang.ref.SoftReference;
/* loaded from: classes2.dex */
public class NP {
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.UtC> EW;

    public static com.bytedance.sdk.openadsdk.core.model.UtC EW() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.UtC> softReference = EW;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC == null) {
            return;
        }
        EW = new SoftReference<>(utC);
    }
}
