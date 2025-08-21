package com.bytedance.sdk.openadsdk.core.dms.EW;

import androidx.annotation.NonNull;
import com.vungle.ads.internal.protos.Sdk;
/* loaded from: classes.dex */
public enum EW {
    XML_PARSING_ERROR(100),
    SCHEMA_VALIDATION_ERROR(101),
    WRAPPER_TIMEOUT(Sdk.SDKError.Reason.MRAID_ERROR_VALUE),
    NO_ADS_VAST_RESPONSE(303),
    GENERAL_LINEAR_AD_ERROR(400),
    GENERAL_COMPANION_AD_ERROR(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE),
    UNDEFINED_ERROR(900);
    
    private final int dZO;

    EW(int i) {
        this.dZO = i;
    }

    @NonNull
    public String EW() {
        return String.valueOf(this.dZO);
    }
}
