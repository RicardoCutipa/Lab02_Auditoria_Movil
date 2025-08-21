package com.tencent.shadow.core.runtime;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.VersionedPackage;
import java.util.List;
/* loaded from: classes.dex */
public class PackageManagerInvokeRedirect {
    public static ActivityInfo getActivityInfo(ClassLoader classLoader, ComponentName componentName, int i6) {
        return getPluginPackageManager(classLoader).getActivityInfo(componentName, i6);
    }

    public static ApplicationInfo getApplicationInfo(ClassLoader classLoader, String str, int i6) {
        return getPluginPackageManager(classLoader).getApplicationInfo(str, i6);
    }

    public static PackageInfo getPackageInfo(ClassLoader classLoader, String str, int i6) {
        return getPluginPackageManager(classLoader).getPackageInfo(str, i6);
    }

    private static PluginPackageManager getPluginPackageManager(ClassLoader classLoader) {
        return PluginPartInfoManager.getPluginInfo(classLoader).packageManager;
    }

    public static ServiceInfo getServiceInfo(ClassLoader classLoader, ComponentName componentName, int i6) {
        return getPluginPackageManager(classLoader).getServiceInfo(componentName, i6);
    }

    public static List<ResolveInfo> queryIntentActivities(ClassLoader classLoader, Intent intent, int i6) {
        return getPluginPackageManager(classLoader).queryIntentActivities(intent, i6);
    }

    public static List<ResolveInfo> queryIntentServices(ClassLoader classLoader, Intent intent, int i6) {
        return getPluginPackageManager(classLoader).queryIntentServices(intent, i6);
    }

    public static ResolveInfo resolveActivity(ClassLoader classLoader, Intent intent, int i6) {
        return getPluginPackageManager(classLoader).resolveActivity(intent, i6);
    }

    public static ProviderInfo resolveContentProvider(ClassLoader classLoader, String str, int i6) {
        return getPluginPackageManager(classLoader).resolveContentProvider(str, i6);
    }

    @TargetApi(26)
    public static PackageInfo getPackageInfo(ClassLoader classLoader, VersionedPackage versionedPackage, int i6) {
        return getPluginPackageManager(classLoader).getPackageInfo(versionedPackage.getPackageName(), i6);
    }
}
