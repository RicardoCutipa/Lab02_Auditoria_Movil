package com.tencent.shadow.core.runtime;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import com.tencent.shadow.core.runtime.ShadowActivityLifecycleCallbacks;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class ShadowApplication extends ShadowContext {
    public static ShadowApplication instance;
    public boolean isCallOnCreate;
    private final Map<ShadowActivityLifecycleCallbacks, Application.ActivityLifecycleCallbacks> mActivityLifecycleCallbacksMap = new HashMap();
    private ShadowAppComponentFactory mAppComponentFactory;
    private Map<String, List<String>> mBroadcasts;
    private Application mHostApplication;

    public static String getProcessName() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            return (String) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
    }

    @Override // com.tencent.shadow.core.runtime.ShadowContext, android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this;
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onCreate() {
        if (this.isCallOnCreate) {
            return;
        }
        this.isCallOnCreate = true;
        Map<String, List<String>> map = this.mBroadcasts;
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                try {
                    BroadcastReceiver broadcastReceiver = (BroadcastReceiver) this.mPluginClassLoader.loadClass(entry.getKey()).newInstance();
                    this.mAppComponentFactory.instantiateReceiver(this.mPluginClassLoader, entry.getKey(), null);
                    IntentFilter intentFilter = new IntentFilter();
                    List<String> value = entry.getValue();
                    if (value != null) {
                        for (String str : value) {
                            intentFilter.addAction(str);
                        }
                    }
                    registerReceiver(broadcastReceiver, intentFilter);
                } catch (Exception unused) {
                }
            }
        }
        Application application = this.mHostApplication;
        if (application != null) {
            application.registerComponentCallbacks(new ComponentCallbacks2() { // from class: com.tencent.shadow.core.runtime.ShadowApplication.1
                @Override // android.content.ComponentCallbacks
                public void onConfigurationChanged(Configuration configuration) {
                    ShadowApplication.this.onConfigurationChanged(configuration);
                }

                @Override // android.content.ComponentCallbacks
                public void onLowMemory() {
                    ShadowApplication.this.onLowMemory();
                }

                @Override // android.content.ComponentCallbacks2
                public void onTrimMemory(int i6) {
                    ShadowApplication.this.onTrimMemory(i6);
                }
            });
        }
    }

    public void onLowMemory() {
    }

    public void onTerminate() {
        throw new UnsupportedOperationException();
    }

    public void onTrimMemory(int i6) {
    }

    public void registerActivityLifecycleCallbacks(ShadowActivityLifecycleCallbacks shadowActivityLifecycleCallbacks) {
        synchronized (this.mActivityLifecycleCallbacksMap) {
            ShadowActivityLifecycleCallbacks.Wrapper wrapper = new ShadowActivityLifecycleCallbacks.Wrapper(shadowActivityLifecycleCallbacks, this);
            this.mActivityLifecycleCallbacksMap.put(shadowActivityLifecycleCallbacks, wrapper);
            Application application = this.mHostApplication;
            if (application != null) {
                application.registerActivityLifecycleCallbacks(wrapper);
            }
        }
    }

    @Override // android.content.Context
    public void registerComponentCallbacks(ComponentCallbacks componentCallbacks) {
        Application application = this.mHostApplication;
        if (application != null) {
            application.registerComponentCallbacks(componentCallbacks);
        }
    }

    @TargetApi(18)
    public void registerOnProvideAssistDataListener(Application.OnProvideAssistDataListener onProvideAssistDataListener) {
        this.mHostApplication.registerOnProvideAssistDataListener(onProvideAssistDataListener);
    }

    public void setAppComponentFactory(ShadowAppComponentFactory shadowAppComponentFactory) {
        this.mAppComponentFactory = shadowAppComponentFactory;
    }

    public void setBroadcasts(Map<String, List<String>> map) {
        this.mBroadcasts = map;
    }

    public void setHostApplicationContextAsBase(Context context) {
        super.attachBaseContext(context);
        this.mHostApplication = (Application) context;
    }

    public void unregisterActivityLifecycleCallbacks(ShadowActivityLifecycleCallbacks shadowActivityLifecycleCallbacks) {
        synchronized (this.mActivityLifecycleCallbacksMap) {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.mActivityLifecycleCallbacksMap.get(shadowActivityLifecycleCallbacks);
            if (activityLifecycleCallbacks != null) {
                Application application = this.mHostApplication;
                if (application != null) {
                    application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
                this.mActivityLifecycleCallbacksMap.remove(shadowActivityLifecycleCallbacks);
            }
        }
    }

    @Override // android.content.Context
    public void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        Application application = this.mHostApplication;
        if (application != null) {
            application.unregisterComponentCallbacks(componentCallbacks);
        }
    }

    @TargetApi(18)
    public void unregisterOnProvideAssistDataListener(Application.OnProvideAssistDataListener onProvideAssistDataListener) {
        this.mHostApplication.unregisterOnProvideAssistDataListener(onProvideAssistDataListener);
    }
}
