package com.snaptube.extractor.pluginlib.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.PluginProvider;
import o.ax5;
import o.l44;
import o.n69;
/* loaded from: classes3.dex */
public class PluginContextUtil {
    private static final String INTENT_EXTRA_AUTO_DOWNLOAD = "auto_download";
    public static final String METHOD_SET_CONTEXT = "setAppContext";
    @SuppressLint({"StaticFieldLeak"})
    private static Context sAppContext;

    /* loaded from: classes3.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intent intent = activity.getIntent();
            if (intent == null || !"com.snaptube.premium.activity.YoutubeVideoWebViewActivity".equals(activity.getClass().getName()) || n69.e(this.a)) {
                return;
            }
            if (intent.getBooleanExtra(PluginContextUtil.INTENT_EXTRA_AUTO_DOWNLOAD, false)) {
                intent.putExtra(PluginContextUtil.INTENT_EXTRA_AUTO_DOWNLOAD, false);
            }
            if ("intent".equals(intent.getStringExtra(IntentUtil.POS))) {
                intent.putExtra(IntentUtil.POS, "intent_forbidden");
            }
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
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    private static void avoidNoClassDefFoundError() {
        System.out.println(SharedPreferences.class.getName());
    }

    public static Context getAppContext() {
        return sAppContext;
    }

    @Nullable
    public static ClassLoader getContextClassLoader() {
        Context appContext = getAppContext();
        if (appContext != null) {
            return appContext.getClassLoader();
        }
        return null;
    }

    public static int getVersionCode(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    private static void interceptWebAutoDownload(Context context) {
        if (!(context instanceof Application)) {
            return;
        }
        ((Application) context).registerActivityLifecycleCallbacks(new a(context));
    }

    public static void setAppContext(Context context) {
        int versionCode;
        if (context == null) {
            return;
        }
        sAppContext = context.getApplicationContext();
        if (context.getClassLoader() != PluginContextUtil.class.getClassLoader() && ((versionCode = getVersionCode(context)) == 4664010 || versionCode == 4663910 || (versionCode >= 4670000 && versionCode < 4671710))) {
            setAppContextToPlugin(context.getClassLoader(), context);
        }
        avoidNoClassDefFoundError();
        interceptWebAutoDownload(sAppContext);
        ax5.d(sAppContext);
        PluginProvider.init(sAppContext);
        l44.k(sAppContext);
    }

    public static void setAppContextToPlugin(ClassLoader classLoader, Context context) {
        try {
            classLoader.loadClass(PluginContextUtil.class.getName()).getMethod(METHOD_SET_CONTEXT, Context.class).invoke(null, context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
