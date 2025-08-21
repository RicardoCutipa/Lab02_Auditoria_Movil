package com.tencent.shadow.core.loader.delegates;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import com.tencent.shadow.core.loader.infos.PluginActivityInfo;
import com.tencent.shadow.core.loader.infos.PluginComponentInfo;
import com.tencent.shadow.core.loader.managers.ComponentManager;
import com.tencent.shadow.core.runtime.GeneratedPluginActivity;
import com.tencent.shadow.core.runtime.MixResources;
import com.tencent.shadow.core.runtime.PluginActivity;
import com.tencent.shadow.core.runtime.ShadowActivity;
import com.tencent.shadow.core.runtime.ShadowAppComponentFactory;
import com.tencent.shadow.core.runtime.ShadowLayoutInflater;
import com.tencent.shadow.core.runtime.container.HostActivity;
import com.tencent.shadow.core.runtime.container.HostActivityDelegate;
import com.tencent.shadow.core.runtime.container.HostActivityDelegator;
import d5.b;
import e5.h;
import e5.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import q4.c;
import q4.g;
import u1.a;
import y4.e;
import y4.f;
/* compiled from: ShadowActivityDelegate.kt */
/* loaded from: classes.dex */
public final class ShadowActivityDelegate extends GeneratedShadowActivityDelegate implements HostActivityDelegate {
    public static final String PLUGIN_OUT_STATE_KEY = "PLUGIN_OUT_STATE_KEY";
    private WindowManager.LayoutParams mBeforeOnCreateOnWindowAttributesChangedCalledParams;
    private String mBusinessName;
    private boolean mCallOnWindowAttributesChanged;
    private ComponentName mCallingActivity;
    private Configuration mCurrentConfiguration;
    private final DI mDI;
    private boolean mDependenciesInjected;
    private HostActivityDelegator mHostActivityDelegator;
    private MixResources mMixResources;
    private String mPartKey;
    private String mPluginActClassName;
    private String mPluginActPackageName;
    private boolean mPluginActivityCreated;
    private int mPluginHandleConfigurationChange;
    private boolean mRecreateCalled;
    public static final Companion Companion = new Companion(null);
    private static final Logger mLogger = LoggerFactory.getLogger(ShadowActivityDelegate.class);

    /* compiled from: ShadowActivityDelegate.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final Logger getMLogger() {
            return ShadowActivityDelegate.mLogger;
        }
    }

    public ShadowActivityDelegate(DI di) {
        this.mDI = di;
    }

    private final GeneratedPluginActivity getMPluginActivity() {
        return this.pluginActivity;
    }

    private final void initPluginActivity(PluginActivity pluginActivity, PluginActivityInfo pluginActivityInfo) {
        HostActivityDelegator hostActivityDelegator = this.mHostActivityDelegator;
        if (hostActivityDelegator != null) {
            pluginActivity.setHostActivityDelegator(hostActivityDelegator);
            pluginActivity.setPluginResources(getMPluginResources());
            pluginActivity.setPluginClassLoader(getMPluginClassLoader());
            pluginActivity.setPluginComponentLauncher(getMComponentManager());
            pluginActivity.setPluginApplication(getMPluginApplication());
            pluginActivity.setShadowApplication(getMPluginApplication());
            pluginActivity.setApplicationInfo(getMPluginApplication().getApplicationInfo());
            String str = this.mBusinessName;
            if (str != null) {
                pluginActivity.setBusinessName(str);
                pluginActivity.setCallingActivity(this.mCallingActivity);
                String str2 = this.mPartKey;
                if (str2 != null) {
                    pluginActivity.setPluginPartKey(str2);
                    HostActivityDelegator hostActivityDelegator2 = this.mHostActivityDelegator;
                    if (hostActivityDelegator2 != null) {
                        HostActivity hostActivity = hostActivityDelegator2.getHostActivity();
                        if (hostActivity != null) {
                            pluginActivity.setHostContextAsBase((Context) hostActivity);
                            pluginActivity.setTheme(pluginActivityInfo.getThemeResource());
                            return;
                        }
                        throw new g("null cannot be cast to non-null type android.content.Context");
                    }
                    f.j("mHostActivityDelegator");
                    throw null;
                }
                f.j("mPartKey");
                throw null;
            }
            f.j("mBusinessName");
            throw null;
        }
        f.j("mHostActivityDelegator");
        throw null;
    }

    private final Intent toBusinessIntent(Intent intent) {
        boolean z5;
        if (intent != null) {
            String stringExtra = intent.getStringExtra(ComponentManager.CM_PACKAGE_NAME_KEY);
            String stringExtra2 = intent.getStringExtra(ComponentManager.CM_CLASS_NAME_KEY);
            boolean z6 = true;
            if (stringExtra != null && !e5.g.w(stringExtra)) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                if (stringExtra2 != null && !e5.g.w(stringExtra2)) {
                    z6 = false;
                }
                if (!z6) {
                    intent.setComponent(new ComponentName(stringExtra, stringExtra2));
                    intent.removeExtra(ComponentManager.CM_CLASS_NAME_KEY);
                }
            }
            return intent;
        }
        return null;
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public ClassLoader getClassLoader() {
        return getMPluginClassLoader();
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public LayoutInflater getLayoutInflater() {
        HostActivityDelegator hostActivityDelegator = this.mHostActivityDelegator;
        if (hostActivityDelegator != null) {
            Object systemService = hostActivityDelegator.getApplicationContext().getSystemService("layout_inflater");
            if (systemService != null) {
                LayoutInflater layoutInflater = (LayoutInflater) systemService;
                GeneratedPluginActivity mPluginActivity = getMPluginActivity();
                String str = this.mPartKey;
                if (str != null) {
                    ShadowLayoutInflater build = ShadowLayoutInflater.build(layoutInflater, mPluginActivity, str);
                    f.b(build, "ShadowLayoutInflater.bui…PluginActivity, mPartKey)");
                    return build;
                }
                f.j("mPartKey");
                throw null;
            }
            throw new g("null cannot be cast to non-null type android.view.LayoutInflater");
        }
        f.j("mHostActivityDelegator");
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivityDelegate
    public String getLoaderVersion() {
        return "2.3.27.04";
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivityDelegate
    public Object getPluginActivity() {
        return getMPluginActivity();
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public Resources getResources() {
        if (this.mDependenciesInjected) {
            MixResources mixResources = this.mMixResources;
            if (mixResources != null) {
                return mixResources;
            }
            f.j("mMixResources");
            throw null;
        }
        Resources system = Resources.getSystem();
        f.b(system, "Resources.getSystem()");
        return system;
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onApplyThemeResource(Resources.Theme theme, int i6, boolean z5) {
        GeneratedPluginActivity mPluginActivity;
        HostActivityDelegator hostActivityDelegator = this.mHostActivityDelegator;
        if (hostActivityDelegator != null) {
            hostActivityDelegator.superOnApplyThemeResource(theme, i6, z5);
            if (this.mPluginActivityCreated && (mPluginActivity = getMPluginActivity()) != null) {
                mPluginActivity.onApplyThemeResource(theme, i6, z5);
                return;
            }
            return;
        }
        f.j("mHostActivityDelegator");
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onChildTitleChanged(Activity activity, CharSequence charSequence) {
        throw new c();
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onConfigurationChanged(Configuration configuration) {
        GeneratedPluginActivity mPluginActivity = getMPluginActivity();
        if (mPluginActivity != null) {
            mPluginActivity.onConfigurationChanged(configuration);
        }
        this.mCurrentConfiguration = new Configuration(configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onCreate(Bundle bundle) {
        Bundle extras;
        Bundle bundle2;
        Class<?> loadClass;
        String str;
        boolean z5;
        ?? arrayList;
        if (bundle != null) {
            extras = bundle;
        } else {
            HostActivityDelegator hostActivityDelegator = this.mHostActivityDelegator;
            if (hostActivityDelegator != null) {
                Intent intent = hostActivityDelegator.getIntent();
                f.b(intent, "mHostActivityDelegator.intent");
                extras = intent.getExtras();
                if (extras == null) {
                    f.i();
                    throw null;
                }
            } else {
                f.j("mHostActivityDelegator");
                throw null;
            }
        }
        DI di = this.mDI;
        String str2 = this.mPartKey;
        if (str2 != null) {
            di.inject(this, str2);
            extras.setClassLoader(getMPluginClassLoader());
            HostActivityDelegator hostActivityDelegator2 = this.mHostActivityDelegator;
            if (hostActivityDelegator2 != null) {
                hostActivityDelegator2.getIntent().setExtrasClassLoader(getMPluginClassLoader());
                this.mCallingActivity = (ComponentName) extras.getParcelable(ComponentManager.CM_CALLING_ACTIVITY_KEY);
                String string = extras.getString(ComponentManager.CM_BUSINESS_NAME_KEY, "");
                f.b(string, "pluginInitBundle.getStri…CM_BUSINESS_NAME_KEY, \"\")");
                this.mBusinessName = string;
                this.mDependenciesInjected = true;
                HostActivityDelegator hostActivityDelegator3 = this.mHostActivityDelegator;
                if (hostActivityDelegator3 != null) {
                    this.mMixResources = new MixResources(hostActivityDelegator3.superGetResources(), getMPluginResources());
                    String string2 = extras.getString(ComponentManager.CM_CLASS_NAME_KEY);
                    if (string2 != null) {
                        this.mPluginActClassName = string2;
                        String string3 = extras.getString(ComponentManager.CM_PACKAGE_NAME_KEY);
                        if (string3 != null) {
                            this.mPluginActPackageName = string3;
                            ComponentManager mComponentManager = getMComponentManager();
                            String str3 = this.mPluginActPackageName;
                            if (str3 != null) {
                                PluginComponentInfo pluginComponentInfo = mComponentManager.getPluginComponentInfo(str3, string2);
                                if (pluginComponentInfo != null) {
                                    PluginActivityInfo pluginActivityInfo = (PluginActivityInfo) pluginComponentInfo;
                                    Logger logger = mLogger;
                                    f.b(logger, "mLogger");
                                    if (logger.isDebugEnabled()) {
                                        logger.info("className to delegate: {}", string2);
                                    }
                                    if (i.A(string2, "$")) {
                                        String[] strArr = {"$"};
                                        String str4 = strArr[0];
                                        if (str4.length() == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        int i6 = 10;
                                        if (!z5) {
                                            i.F(0);
                                            int C = i.C(0, string2, str4, false);
                                            if (C != -1) {
                                                arrayList = new ArrayList(10);
                                                int i7 = 0;
                                                do {
                                                    arrayList.add(string2.subSequence(i7, C).toString());
                                                    i7 = str4.length() + C;
                                                    C = i.C(i7, string2, str4, false);
                                                } while (C != -1);
                                                arrayList.add(string2.subSequence(i7, string2.length()).toString());
                                            } else {
                                                arrayList = a.t(string2.toString());
                                            }
                                        } else {
                                            i.F(0);
                                            List asList = Arrays.asList(strArr);
                                            f.e(asList, "asList(...)");
                                            b bVar = new b(new e5.c(string2, 0, 0, new h(asList, false)));
                                            if (bVar instanceof Collection) {
                                                i6 = ((Collection) bVar).size();
                                            }
                                            arrayList = new ArrayList(i6);
                                            Iterator<Object> it = bVar.iterator();
                                            while (true) {
                                                e5.b bVar2 = (e5.b) it;
                                                if (!bVar2.hasNext()) {
                                                    break;
                                                }
                                                b5.c next = bVar2.next();
                                                f.f(next, "range");
                                                arrayList.add(string2.subSequence(Integer.valueOf(next.f333a).intValue(), Integer.valueOf(next.f334b).intValue() + 1).toString());
                                            }
                                        }
                                        string2 = (String) arrayList.get(0);
                                        mLogger.info("className contains $ and transform to realy acitivity: {}", string2);
                                    }
                                    this.mCurrentConfiguration = new Configuration(getResources().getConfiguration());
                                    ActivityInfo activityInfo = pluginActivityInfo.getActivityInfo();
                                    if (activityInfo != null) {
                                        this.mPluginHandleConfigurationChange = activityInfo.configChanges | 1024 | 2048 | 536870912;
                                        try {
                                            ShadowAppComponentFactory mAppComponentFactory = getMAppComponentFactory();
                                            ClassLoader mPluginClassLoader = getMPluginClassLoader();
                                            HostActivityDelegator hostActivityDelegator4 = this.mHostActivityDelegator;
                                            if (hostActivityDelegator4 != null) {
                                                ShadowActivity instantiateActivity = mAppComponentFactory.instantiateActivity(mPluginClassLoader, string2, hostActivityDelegator4.getIntent());
                                                f.b(instantiateActivity, "pluginActivity");
                                                initPluginActivity(instantiateActivity, pluginActivityInfo);
                                                this.pluginActivity = instantiateActivity;
                                                Logger logger2 = mLogger;
                                                f.b(logger2, "mLogger");
                                                if (logger2.isDebugEnabled()) {
                                                    GeneratedPluginActivity mPluginActivity = getMPluginActivity();
                                                    if (mPluginActivity != null) {
                                                        str = mPluginActivity.getClass().getCanonicalName();
                                                    } else {
                                                        str = null;
                                                    }
                                                    logger2.debug("{} mPluginHandleConfigurationChange=={}", str, Integer.valueOf(this.mPluginHandleConfigurationChange));
                                                }
                                                HostActivityDelegator hostActivityDelegator5 = this.mHostActivityDelegator;
                                                if (hostActivityDelegator5 != null) {
                                                    Window window = hostActivityDelegator5.getWindow();
                                                    f.b(window, "mHostActivityDelegator.window");
                                                    window.setCallback(instantiateActivity);
                                                    HostActivityDelegator hostActivityDelegator6 = this.mHostActivityDelegator;
                                                    if (hostActivityDelegator6 != null) {
                                                        hostActivityDelegator6.getWindow().setSoftInputMode(pluginActivityInfo.getActivityInfo().softInputMode);
                                                        if (this.mCallOnWindowAttributesChanged) {
                                                            instantiateActivity.onWindowAttributesChanged(this.mBeforeOnCreateOnWindowAttributesChangedCalledParams);
                                                            this.mBeforeOnCreateOnWindowAttributesChangedCalledParams = null;
                                                        }
                                                        if (bundle != null) {
                                                            bundle2 = bundle.getBundle(PLUGIN_OUT_STATE_KEY);
                                                        } else {
                                                            bundle2 = null;
                                                        }
                                                        if (bundle2 != null) {
                                                            bundle2.setClassLoader(getMPluginClassLoader());
                                                        }
                                                        instantiateActivity.onCreate(bundle2);
                                                        try {
                                                            loadClass = getMPluginClassLoader().loadClass("androidx.lifecycle.ShadowReportFragment");
                                                        } catch (IllegalStateException e) {
                                                            throw e;
                                                        } catch (Exception unused) {
                                                        }
                                                        if (loadClass != null) {
                                                            loadClass.getMethod("injectIfNeededIn", ShadowActivity.class).invoke(null, instantiateActivity);
                                                            this.mPluginActivityCreated = true;
                                                            return;
                                                        }
                                                        throw new IllegalStateException("必须在插件中实现一个androidx.lifecycle.ShadowReportFragment类，否则安卓10以上lifecycle无法正常工作");
                                                    }
                                                    f.j("mHostActivityDelegator");
                                                    throw null;
                                                }
                                                f.j("mHostActivityDelegator");
                                                throw null;
                                            }
                                            f.j("mHostActivityDelegator");
                                            throw null;
                                        } catch (Exception e6) {
                                            throw new RuntimeException(e6);
                                        }
                                    }
                                    f.i();
                                    throw null;
                                }
                                throw new g("null cannot be cast to non-null type com.tencent.shadow.core.loader.infos.PluginActivityInfo");
                            }
                            f.j("mPluginActPackageName");
                            throw null;
                        }
                        f.i();
                        throw null;
                    }
                    f.i();
                    throw null;
                }
                f.j("mHostActivityDelegator");
                throw null;
            }
            f.j("mHostActivityDelegator");
            throw null;
        }
        f.j("mPartKey");
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public boolean onNavigateUpFromChild(Activity activity) {
        throw new c();
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onNewIntent(Intent intent) {
        Intent intent2 = new Intent(intent);
        GeneratedPluginActivity mPluginActivity = getMPluginActivity();
        if (mPluginActivity != null) {
            mPluginActivity.onNewIntent(toBusinessIntent(intent2));
        }
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onPostCreate(Bundle bundle) {
        Bundle bundle2;
        if (bundle != null) {
            bundle2 = bundle.getBundle(PLUGIN_OUT_STATE_KEY);
        } else {
            bundle2 = null;
        }
        GeneratedPluginActivity mPluginActivity = getMPluginActivity();
        if (mPluginActivity != null) {
            mPluginActivity.onPostCreate(bundle2);
        }
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onRestoreInstanceState(Bundle bundle) {
        Bundle bundle2;
        if (bundle != null) {
            bundle2 = bundle.getBundle(PLUGIN_OUT_STATE_KEY);
        } else {
            bundle2 = null;
        }
        GeneratedPluginActivity mPluginActivity = getMPluginActivity();
        if (mPluginActivity != null) {
            mPluginActivity.onRestoreInstanceState(bundle2);
        }
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onSaveInstanceState(Bundle bundle) {
        bundle.setClassLoader(getMPluginClassLoader());
        Bundle bundle2 = new Bundle(getMPluginClassLoader());
        GeneratedPluginActivity mPluginActivity = getMPluginActivity();
        if (mPluginActivity != null) {
            mPluginActivity.onSaveInstanceState(bundle2);
        }
        bundle.putBundle(PLUGIN_OUT_STATE_KEY, bundle2);
        bundle.putParcelable(ComponentManager.CM_CALLING_ACTIVITY_KEY, this.mCallingActivity);
        String str = this.mBusinessName;
        if (str != null) {
            bundle.putString(ComponentManager.CM_BUSINESS_NAME_KEY, str);
            String str2 = this.mPluginActClassName;
            if (str2 != null) {
                bundle.putString(ComponentManager.CM_CLASS_NAME_KEY, str2);
                String str3 = this.mPluginActPackageName;
                if (str3 != null) {
                    bundle.putString(ComponentManager.CM_PACKAGE_NAME_KEY, str3);
                    return;
                } else {
                    f.j("mPluginActPackageName");
                    throw null;
                }
            }
            f.j("mPluginActClassName");
            throw null;
        }
        f.j("mBusinessName");
        throw null;
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        if (this.mPluginActivityCreated) {
            GeneratedPluginActivity mPluginActivity = getMPluginActivity();
            if (mPluginActivity != null) {
                mPluginActivity.onWindowAttributesChanged(layoutParams);
            }
        } else {
            this.mBeforeOnCreateOnWindowAttributesChangedCalledParams = layoutParams;
        }
        this.mCallOnWindowAttributesChanged = true;
    }

    @Override // com.tencent.shadow.core.loader.delegates.GeneratedShadowActivityDelegate, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegate
    public void recreate() {
        this.mRecreateCalled = true;
        HostActivityDelegator hostActivityDelegator = this.mHostActivityDelegator;
        if (hostActivityDelegator != null) {
            hostActivityDelegator.superRecreate();
        } else {
            f.j("mHostActivityDelegator");
            throw null;
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivityDelegate
    public void setDelegator(HostActivityDelegator hostActivityDelegator) {
        this.mHostActivityDelegator = hostActivityDelegator;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivityDelegate
    public void setPartKey(String str) {
        if (str != null) {
            this.mPartKey = str;
        } else {
            f.i();
            throw null;
        }
    }
}
