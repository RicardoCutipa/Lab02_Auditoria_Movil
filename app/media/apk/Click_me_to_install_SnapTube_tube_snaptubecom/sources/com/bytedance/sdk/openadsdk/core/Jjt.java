package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;
/* loaded from: classes.dex */
public class Jjt {
    private final com.bytedance.sdk.openadsdk.utils.EW EW = new com.bytedance.sdk.openadsdk.utils.EW();
    private boolean NP;

    /* loaded from: classes.dex */
    public static class EW {
        private static final Jjt EW = new Jjt();
    }

    public static Jjt EW() {
        return EW.EW;
    }

    public void NP() {
        try {
            Context EW2 = PS.EW();
            if (EW2 instanceof Application) {
                ((Application) EW2).registerActivityLifecycleCallbacks(this.EW);
                this.NP = true;
            } else if (EW2 != null && EW2.getApplicationContext() != null) {
                ((Application) EW2.getApplicationContext()).registerActivityLifecycleCallbacks(this.EW);
                this.NP = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    public boolean Zd() {
        return this.EW.EW();
    }

    public boolean lc() {
        return this.NP;
    }

    public com.bytedance.sdk.openadsdk.utils.EW oA() {
        return this.EW;
    }

    public boolean EW(boolean z) {
        return this.EW.EW(z);
    }
}
