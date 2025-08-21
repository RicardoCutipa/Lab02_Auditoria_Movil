package com.tencent.shadow.core.loader.managers;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.tencent.shadow.core.runtime.PluginPackageManager;
import java.util.List;
import u1.a;
import y4.f;
/* compiled from: PluginPackageManagerImpl.kt */
/* loaded from: classes.dex */
public final class PluginPackageManagerImpl implements PluginPackageManager {
    private final PackageManager hostPackageManager;
    private final PackageInfo packageInfo;

    public PluginPackageManagerImpl(PackageManager packageManager, PackageInfo packageInfo) {
        this.hostPackageManager = packageManager;
        this.packageInfo = packageInfo;
    }

    @Override // com.tencent.shadow.core.runtime.PluginPackageManager
    public ActivityInfo getActivityInfo(ComponentName componentName, int i6) {
        if (f.a(componentName.getPackageName(), this.packageInfo.applicationInfo.packageName)) {
            ActivityInfo[] activityInfoArr = this.packageInfo.activities;
            ActivityInfo activityInfo = null;
            if (activityInfoArr != null) {
                int length = activityInfoArr.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        break;
                    }
                    ActivityInfo activityInfo2 = activityInfoArr[i7];
                    if (f.a(activityInfo2.name, componentName.getClassName())) {
                        activityInfo = activityInfo2;
                        break;
                    }
                    i7++;
                }
            }
            if (activityInfo != null) {
                return activityInfo;
            }
        }
        ActivityInfo activityInfo3 = this.hostPackageManager.getActivityInfo(componentName, i6);
        f.b(activityInfo3, "hostPackageManager.getAc…ityInfo(component, flags)");
        return activityInfo3;
    }

    @Override // com.tencent.shadow.core.runtime.PluginPackageManager
    public ApplicationInfo getApplicationInfo(String str, int i6) {
        if (f.a(this.packageInfo.applicationInfo.packageName, str)) {
            ApplicationInfo applicationInfo = this.packageInfo.applicationInfo;
            f.b(applicationInfo, "packageInfo.applicationInfo");
            return applicationInfo;
        }
        ApplicationInfo applicationInfo2 = this.hostPackageManager.getApplicationInfo(str, i6);
        f.b(applicationInfo2, "hostPackageManager.getAp…packageName ?: \"\", flags)");
        return applicationInfo2;
    }

    @Override // com.tencent.shadow.core.runtime.PluginPackageManager
    public PackageInfo getPackageInfo(String str, int i6) {
        if (f.a(this.packageInfo.applicationInfo.packageName, str)) {
            return this.packageInfo;
        }
        return this.hostPackageManager.getPackageInfo(str, i6);
    }

    @Override // com.tencent.shadow.core.runtime.PluginPackageManager
    public ServiceInfo getServiceInfo(ComponentName componentName, int i6) {
        if (f.a(componentName.getPackageName(), this.packageInfo.applicationInfo.packageName)) {
            ServiceInfo[] serviceInfoArr = this.packageInfo.services;
            ServiceInfo serviceInfo = null;
            if (serviceInfoArr != null) {
                int length = serviceInfoArr.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        break;
                    }
                    ServiceInfo serviceInfo2 = serviceInfoArr[i7];
                    if (f.a(serviceInfo2.name, componentName.getClassName())) {
                        serviceInfo = serviceInfo2;
                        break;
                    }
                    i7++;
                }
            }
            if (serviceInfo != null) {
                return serviceInfo;
            }
        }
        ServiceInfo serviceInfo3 = this.hostPackageManager.getServiceInfo(componentName, i6);
        f.b(serviceInfo3, "hostPackageManager.getSe…iceInfo(component, flags)");
        return serviceInfo3;
    }

    @Override // com.tencent.shadow.core.runtime.PluginPackageManager
    public List<ResolveInfo> queryIntentActivities(Intent intent, int i6) {
        if (intent.getComponent() == null) {
            List<ResolveInfo> queryIntentActivities = this.hostPackageManager.queryIntentActivities(intent, i6);
            f.b(queryIntentActivities, "hostPackageManager.query…Activities(intent, flags)");
            return queryIntentActivities;
        }
        ComponentName component = intent.getComponent();
        ActivityInfo activityInfo = null;
        if (component != null) {
            f.b(component, "intent.component!!");
            if (f.a(component.getPackageName(), this.packageInfo.applicationInfo.packageName)) {
                ActivityInfo[] activityInfoArr = this.packageInfo.activities;
                if (activityInfoArr != null) {
                    int length = activityInfoArr.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length) {
                            break;
                        }
                        ActivityInfo activityInfo2 = activityInfoArr[i7];
                        if (f.a(activityInfo2.name, component.getClassName())) {
                            activityInfo = activityInfo2;
                            break;
                        }
                        i7++;
                    }
                }
                if (activityInfo != null) {
                    ResolveInfo resolveInfo = new ResolveInfo();
                    resolveInfo.activityInfo = activityInfo;
                    return a.t(resolveInfo);
                }
            }
            List<ResolveInfo> queryIntentActivities2 = this.hostPackageManager.queryIntentActivities(intent, i6);
            f.b(queryIntentActivities2, "hostPackageManager.query…Activities(intent, flags)");
            return queryIntentActivities2;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.PluginPackageManager
    public List<ResolveInfo> queryIntentServices(Intent intent, int i6) {
        if (intent.getComponent() == null) {
            List<ResolveInfo> queryIntentServices = this.hostPackageManager.queryIntentServices(intent, i6);
            f.b(queryIntentServices, "hostPackageManager.query…ntServices(intent, flags)");
            return queryIntentServices;
        }
        ComponentName component = intent.getComponent();
        ServiceInfo serviceInfo = null;
        if (component != null) {
            f.b(component, "intent.component!!");
            if (f.a(component.getPackageName(), this.packageInfo.applicationInfo.packageName)) {
                ServiceInfo[] serviceInfoArr = this.packageInfo.services;
                if (serviceInfoArr != null) {
                    int length = serviceInfoArr.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length) {
                            break;
                        }
                        ServiceInfo serviceInfo2 = serviceInfoArr[i7];
                        if (f.a(serviceInfo2.name, component.getClassName())) {
                            serviceInfo = serviceInfo2;
                            break;
                        }
                        i7++;
                    }
                }
                if (serviceInfo != null) {
                    ResolveInfo resolveInfo = new ResolveInfo();
                    resolveInfo.serviceInfo = serviceInfo;
                    return a.t(resolveInfo);
                }
            }
            List<ResolveInfo> queryIntentServices2 = this.hostPackageManager.queryIntentServices(intent, i6);
            f.b(queryIntentServices2, "hostPackageManager.query…ntServices(intent, flags)");
            return queryIntentServices2;
        }
        f.i();
        throw null;
    }

    @Override // com.tencent.shadow.core.runtime.PluginPackageManager
    public ResolveInfo resolveActivity(Intent intent, int i6) {
        if (intent.getComponent() != null) {
            ResolveInfo resolveInfo = new ResolveInfo();
            try {
                ComponentName component = intent.getComponent();
                if (component != null) {
                    f.b(component, "intent.component!!");
                    resolveInfo.activityInfo = getActivityInfo(component, 0);
                    return resolveInfo;
                }
                f.i();
                throw null;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return this.hostPackageManager.resolveActivity(intent, i6);
    }

    @Override // com.tencent.shadow.core.runtime.PluginPackageManager
    public ProviderInfo resolveContentProvider(String str, int i6) {
        ProviderInfo[] providerInfoArr = this.packageInfo.providers;
        ProviderInfo providerInfo = null;
        if (providerInfoArr != null) {
            int length = providerInfoArr.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                ProviderInfo providerInfo2 = providerInfoArr[i7];
                if (f.a(providerInfo2.authority, str)) {
                    providerInfo = providerInfo2;
                    break;
                }
                i7++;
            }
        }
        if (providerInfo != null) {
            return providerInfo;
        }
        return this.hostPackageManager.resolveContentProvider(str, i6);
    }
}
