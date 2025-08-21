package com.bytedance.sdk.openadsdk.common;

import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
/* loaded from: classes.dex */
public class oA {
    private static boolean EW = false;

    public static void EW(boolean z) {
        EW = z;
    }

    public static ISDKTypeFactory EW(PAGLoadListener pAGLoadListener) {
        if (EW) {
            if (pAGLoadListener != null) {
                pAGLoadListener.onError(-1, PAGErrorCode.LOAD_SDK_DISABLE_MSG);
            }
            return null;
        }
        ISDKTypeFactory sdkTypeFactory = SDKTypeConfig.getSdkTypeFactory();
        if (sdkTypeFactory == null) {
            if (pAGLoadListener != null) {
                pAGLoadListener.onError(5000, PAGErrorCode.LOAD_FACTORY_NULL_MSG);
            }
            return null;
        }
        return sdkTypeFactory;
    }

    public static boolean EW() {
        return EW;
    }
}
