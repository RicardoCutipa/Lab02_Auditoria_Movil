package com.bytedance.sdk.openadsdk.core.AJB.EW;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
/* loaded from: classes.dex */
public class EW implements Application.ActivityLifecycleCallbacks {
    private static volatile EW EW;
    private final NP NP;

    private EW(Application application) {
        this.NP = NP.EW(application);
    }

    public static EW EW(Application application) {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW(application);
                        application.registerActivityLifecycleCallbacks(EW);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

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
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        NP np = this.NP;
        if (np != null) {
            np.EW(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        NP np = this.NP;
        if (np != null) {
            np.NP(activity);
        }
    }

    public String EW(String str, long j, int i) {
        NP np = this.NP;
        if (np != null) {
            return np.EW(str, j, i);
        }
        return "null";
    }
}
