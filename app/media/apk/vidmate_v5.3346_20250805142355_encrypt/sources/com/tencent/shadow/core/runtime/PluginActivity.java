package com.tencent.shadow.core.runtime;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.SearchEvent;
import com.tencent.shadow.core.loader.managers.ComponentManager;
import com.tencent.shadow.core.runtime.container.HostActivityDelegator;
import com.tencent.shadow.core.runtime.container.PluginContainerActivity;
/* loaded from: classes.dex */
public abstract class PluginActivity extends GeneratedPluginActivity {
    public HostActivityDelegator hostActivityDelegator;
    public ComponentName mCallingActivity;
    public ShadowApplication mPluginApplication;

    public static PluginActivity get(PluginContainerActivity pluginContainerActivity) {
        Object pluginActivity = pluginContainerActivity.getPluginActivity();
        if (pluginActivity != null) {
            return (PluginActivity) pluginActivity;
        }
        return new ShadowActivity() { // from class: com.tencent.shadow.core.runtime.PluginActivity.1
            @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity, android.view.Window.Callback
            public boolean onSearchRequested() {
                return false;
            }

            @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity, android.view.Window.Callback
            public boolean onSearchRequested(SearchEvent searchEvent) {
                return false;
            }
        };
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public Intent getIntent() {
        Intent intent = super.getIntent();
        if (intent == null) {
            return null;
        }
        Intent intent2 = new Intent(intent);
        String stringExtra = intent.getStringExtra(ComponentManager.CM_PACKAGE_NAME_KEY);
        String stringExtra2 = intent.getStringExtra(ComponentManager.CM_CLASS_NAME_KEY);
        if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
            intent2.setComponent(new ComponentName(stringExtra, stringExtra2));
            intent2.removeExtra(ComponentManager.CM_CLASS_NAME_KEY);
        }
        return intent2;
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public LayoutInflater getLayoutInflater() {
        return (LayoutInflater) super.getSystemService("layout_inflater");
    }

    public void onChildTitleChanged(Activity activity, CharSequence charSequence) {
        this.hostActivityDelegator.superOnChildTitleChanged(activity, charSequence);
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i6, Menu menu) {
        if (i6 == 0) {
            return onCreateOptionsMenu(menu);
        }
        return this.hostActivityDelegator.superOnCreatePanelMenu(i6, menu);
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public boolean onNavigateUpFromChild(ShadowActivity shadowActivity) {
        throw new UnsupportedOperationException("Unsupported Yet");
    }

    public void setCallingActivity(ComponentName componentName) {
        this.mCallingActivity = componentName;
    }

    public void setHostActivityDelegator(HostActivityDelegator hostActivityDelegator) {
        super.hostActivityDelegator = hostActivityDelegator;
        this.hostActivityDelegator = hostActivityDelegator;
    }

    public final void setHostContextAsBase(Context context) {
        attachBaseContext(context);
    }

    public void setPluginApplication(ShadowApplication shadowApplication) {
        this.mPluginApplication = shadowApplication;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        super.setTheme(i6);
        this.hostActivityDelegator.setTheme(i6);
    }

    @Override // com.tencent.shadow.core.runtime.GeneratedPluginActivity
    public void onChildTitleChanged(ShadowActivity shadowActivity, CharSequence charSequence) {
        throw new UnsupportedOperationException("Unsupported Yet");
    }
}
