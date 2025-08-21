package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
/* loaded from: classes.dex */
public class NP {
    public static Boolean EW;

    public static void EW() {
        Boolean bool = Boolean.TRUE;
        EW = bool;
        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_info", "is_support_multi_process", bool);
    }

    public static void NP() {
        EW = Boolean.FALSE;
        BinderPoolService.EW = true;
    }

    public static boolean lc() {
        Boolean bool = EW;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!Wd.oA()) {
            return false;
        }
        if (EW == null) {
            EW = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_info", "is_support_multi_process", false));
        }
        return EW.booleanValue();
    }
}
