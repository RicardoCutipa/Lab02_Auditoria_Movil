package com.bytedance.sdk.openadsdk.mediation.NP.Zd;

import com.vungle.ads.internal.protos.Sdk;
/* loaded from: classes.dex */
public class NP {

    /* loaded from: classes.dex */
    public enum EW {
        LOW_PRICE(1),
        TIME_OUT(2),
        NO_AD(3),
        AD_DATA_ERROR(4),
        OTHER(Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
        
        final int bTk;

        EW(int i) {
            this.bTk = i;
        }
    }
}
