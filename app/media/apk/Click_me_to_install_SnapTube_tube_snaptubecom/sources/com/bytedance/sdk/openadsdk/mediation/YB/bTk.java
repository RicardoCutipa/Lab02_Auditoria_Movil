package com.bytedance.sdk.openadsdk.mediation.YB;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
/* loaded from: classes.dex */
public class bTk {
    private EW EW;
    private final Application.ActivityLifecycleCallbacks NP = new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.sdk.openadsdk.mediation.YB.bTk.1
        private int NP = 0;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            int i = this.NP + 1;
            this.NP = i;
            if (i == 1 && bTk.this.EW != null) {
                bTk.this.EW.EW();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i = this.NP - 1;
            this.NP = i;
            if (i == 0 && bTk.this.EW != null) {
                bTk.this.EW.NP();
            }
        }
    };

    /* loaded from: classes.dex */
    public interface EW {
        void EW();

        void NP();
    }

    public void EW(Application application, EW ew) {
        if (application != null) {
            this.EW = ew;
            application.registerActivityLifecycleCallbacks(this.NP);
        }
    }

    public void EW(Application application) {
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.NP);
        }
    }
}
