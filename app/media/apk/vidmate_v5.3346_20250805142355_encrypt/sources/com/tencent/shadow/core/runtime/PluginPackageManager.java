package com.tencent.shadow.core.runtime;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;
/* loaded from: classes.dex */
public interface PluginPackageManager {
    ActivityInfo getActivityInfo(ComponentName componentName, int i6);

    ApplicationInfo getApplicationInfo(String str, int i6);

    PackageInfo getPackageInfo(String str, int i6);

    ServiceInfo getServiceInfo(ComponentName componentName, int i6);

    List<ResolveInfo> queryIntentActivities(Intent intent, int i6);

    List<ResolveInfo> queryIntentServices(Intent intent, int i6);

    ResolveInfo resolveActivity(Intent intent, int i6);

    ProviderInfo resolveContentProvider(String str, int i6);
}
