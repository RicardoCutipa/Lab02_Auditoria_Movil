package com.sensorsdata.analytics.android.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.sensorsdata.analytics.android.sdk.DySensorsInitHelper;
import java.util.HashSet;
import java.util.Set;
@TargetApi(14)
/* loaded from: classes3.dex */
public class SensorsDataActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private final Set<SAActivityLifecycleCallbacks> mActivityCallbacks = new HashSet();

    /* loaded from: classes3.dex */
    public interface SAActivityLifecycleCallbacks extends Application.ActivityLifecycleCallbacks {
        void onNewIntent(Intent intent);
    }

    public void addActivityLifecycleCallbacks(SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks) {
        if (sAActivityLifecycleCallbacks != null) {
            this.mActivityCallbacks.add(sAActivityLifecycleCallbacks);
        }
    }

    public void doOnActivityCreated(Activity activity, Bundle bundle) {
        for (SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks : this.mActivityCallbacks) {
            try {
                sAActivityLifecycleCallbacks.onActivityCreated(activity, bundle);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public void doOnActivityDestroyed(Activity activity) {
        for (SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks : this.mActivityCallbacks) {
            try {
                sAActivityLifecycleCallbacks.onActivityDestroyed(activity);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public void doOnActivityPaused(Activity activity) {
        for (SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks : this.mActivityCallbacks) {
            try {
                sAActivityLifecycleCallbacks.onActivityPaused(activity);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public void doOnActivityResumed(Activity activity) {
        for (SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks : this.mActivityCallbacks) {
            try {
                sAActivityLifecycleCallbacks.onActivityResumed(activity);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public void doOnActivitySaveInstanceState(Activity activity, Bundle bundle) {
        for (SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks : this.mActivityCallbacks) {
            try {
                sAActivityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public void doOnActivityStarted(Activity activity) {
        for (SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks : this.mActivityCallbacks) {
            try {
                sAActivityLifecycleCallbacks.onActivityStarted(activity);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public void doOnActivityStopped(Activity activity) {
        for (SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks : this.mActivityCallbacks) {
            try {
                sAActivityLifecycleCallbacks.onActivityStopped(activity);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, final Bundle bundle) {
        DySensorsInitHelper.getInstance().addInitListener(new DySensorsInitHelper.SensorInitListener() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataActivityLifecycleCallbacks.1
            @Override // com.sensorsdata.analytics.android.sdk.DySensorsInitHelper.SensorInitListener
            public void onInit() {
                SensorsDataActivityLifecycleCallbacks.this.doOnActivityCreated(activity, bundle);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(final Activity activity) {
        DySensorsInitHelper.getInstance().addInitListener(new DySensorsInitHelper.SensorInitListener() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataActivityLifecycleCallbacks.7
            @Override // com.sensorsdata.analytics.android.sdk.DySensorsInitHelper.SensorInitListener
            public void onInit() {
                SensorsDataActivityLifecycleCallbacks.this.doOnActivityDestroyed(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(final Activity activity) {
        DySensorsInitHelper.getInstance().addInitListener(new DySensorsInitHelper.SensorInitListener() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataActivityLifecycleCallbacks.4
            @Override // com.sensorsdata.analytics.android.sdk.DySensorsInitHelper.SensorInitListener
            public void onInit() {
                SensorsDataActivityLifecycleCallbacks.this.doOnActivityPaused(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        DySensorsInitHelper.getInstance().addInitListener(new DySensorsInitHelper.SensorInitListener() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataActivityLifecycleCallbacks.3
            @Override // com.sensorsdata.analytics.android.sdk.DySensorsInitHelper.SensorInitListener
            public void onInit() {
                SensorsDataActivityLifecycleCallbacks.this.doOnActivityResumed(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(final Activity activity, final Bundle bundle) {
        DySensorsInitHelper.getInstance().addInitListener(new DySensorsInitHelper.SensorInitListener() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataActivityLifecycleCallbacks.6
            @Override // com.sensorsdata.analytics.android.sdk.DySensorsInitHelper.SensorInitListener
            public void onInit() {
                SensorsDataActivityLifecycleCallbacks.this.doOnActivitySaveInstanceState(activity, bundle);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        DySensorsInitHelper.getInstance().addInitListener(new DySensorsInitHelper.SensorInitListener() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataActivityLifecycleCallbacks.2
            @Override // com.sensorsdata.analytics.android.sdk.DySensorsInitHelper.SensorInitListener
            public void onInit() {
                SensorsDataActivityLifecycleCallbacks.this.doOnActivityStarted(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(final Activity activity) {
        DySensorsInitHelper.getInstance().addInitListener(new DySensorsInitHelper.SensorInitListener() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataActivityLifecycleCallbacks.5
            @Override // com.sensorsdata.analytics.android.sdk.DySensorsInitHelper.SensorInitListener
            public void onInit() {
                SensorsDataActivityLifecycleCallbacks.this.doOnActivityStopped(activity);
            }
        });
    }

    public void removeActivityLifecycleCallbacks(SAActivityLifecycleCallbacks sAActivityLifecycleCallbacks) {
        if (sAActivityLifecycleCallbacks != null) {
            this.mActivityCallbacks.remove(sAActivityLifecycleCallbacks);
        }
    }
}
