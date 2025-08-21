package com.tencent.shadow.core.runtime;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.shadow.core.runtime.ShadowActivityLifecycleCallbacks;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class ShadowActivity extends PluginActivity {
    private final Map<ShadowActivityLifecycleCallbacks, Application.ActivityLifecycleCallbacks> mActivityLifecycleCallbacksMap = new HashMap();

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void finishActivityFromChild(ShadowActivity shadowActivity, int i6) {
        throw new UnsupportedOperationException("Unsupported Yet");
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void finishFromChild(ShadowActivity shadowActivity) {
        throw new UnsupportedOperationException("Unsupported Yet");
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public final ShadowApplication getApplication() {
        return this.mPluginApplication;
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public ComponentName getCallingActivity() {
        return this.mCallingActivity;
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public String getLocalClassName() {
        return getClass().getName();
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public final ShadowActivity getParent() {
        return null;
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public SharedPreferences getPreferences(int i6) {
        return super.getSharedPreferences(getLocalClassName(), i6);
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public boolean navigateUpTo(Intent intent) {
        return ((PluginActivity) this).hostActivityDelegator.navigateUpTo(this.mPluginComponentLauncher.convertPluginActivityIntent(intent));
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public boolean navigateUpToFromChild(ShadowActivity shadowActivity, Intent intent) {
        throw new UnsupportedOperationException("Unsupported Yet");
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void overridePendingTransition(int i6, int i7) {
        if ((i6 & (-16777216)) != 16777216) {
            i6 = 0;
        }
        if (((-16777216) & i7) != 16777216) {
            i7 = 0;
        }
        ((PluginActivity) this).hostActivityDelegator.overridePendingTransition(i6, i7);
    }

    public void registerActivityLifecycleCallbacks(ShadowActivityLifecycleCallbacks shadowActivityLifecycleCallbacks) {
        synchronized (this.mActivityLifecycleCallbacksMap) {
            ShadowActivityLifecycleCallbacks.Wrapper wrapper = new ShadowActivityLifecycleCallbacks.Wrapper(shadowActivityLifecycleCallbacks, this.mPluginApplication);
            this.mActivityLifecycleCallbacksMap.put(shadowActivityLifecycleCallbacks, wrapper);
            ((PluginActivity) this).hostActivityDelegator.registerActivityLifecycleCallbacks(wrapper);
        }
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public final <T extends View> T requireViewById(int i6) {
        T t6 = (T) findViewById(i6);
        if (t6 != null) {
            return t6;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void setContentView(int i6) {
        if ("merge".equals(XmlPullParserUtil.getLayoutStartTagName(getResources(), i6))) {
            LayoutInflater.from(this).inflate(i6, (ViewGroup) ((PluginActivity) this).hostActivityDelegator.getWindow().getDecorView().findViewById(16908290));
            return;
        }
        ((PluginActivity) this).hostActivityDelegator.setContentView(LayoutInflater.from(this).inflate(i6, (ViewGroup) null));
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public boolean shouldUpRecreateTask(Intent intent) {
        return ((PluginActivity) this).hostActivityDelegator.shouldUpRecreateTask(this.mPluginComponentLauncher.convertPluginActivityIntent(intent));
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void startActivityForResult(Intent intent, int i6) {
        startActivityForResult(intent, i6, null);
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void startActivityFromChild(ShadowActivity shadowActivity, Intent intent, int i6) {
        throw new UnsupportedOperationException("Unsupported");
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void startIntentSenderFromChild(ShadowActivity shadowActivity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9) {
        throw new UnsupportedOperationException("Unsupported Yet");
    }

    public void unregisterActivityLifecycleCallbacks(ShadowActivityLifecycleCallbacks shadowActivityLifecycleCallbacks) {
        synchronized (this.mActivityLifecycleCallbacksMap) {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.mActivityLifecycleCallbacksMap.get(shadowActivityLifecycleCallbacks);
            if (activityLifecycleCallbacks != null) {
                ((PluginActivity) this).hostActivityDelegator.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                this.mActivityLifecycleCallbacksMap.remove(shadowActivityLifecycleCallbacks);
            }
        }
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void startActivityForResult(Intent intent, int i6, Bundle bundle) {
        Intent intent2 = new Intent(intent);
        intent2.setExtrasClassLoader(this.mPluginClassLoader);
        if (this.mPluginComponentLauncher.startActivityForResult(((PluginActivity) this).hostActivityDelegator, intent2, i6, bundle, new ComponentName(getPackageName(), getClass().getName()))) {
            return;
        }
        ((PluginActivity) this).hostActivityDelegator.startActivityForResult(intent, i6, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void startActivityFromChild(ShadowActivity shadowActivity, Intent intent, int i6, Bundle bundle) {
        throw new UnsupportedOperationException("Unsupported");
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void startIntentSenderFromChild(ShadowActivity shadowActivity, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        throw new UnsupportedOperationException("Unsupported Yet");
    }
}
