package c3;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ChangedPackages;
import android.content.pm.FeatureInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.SharedLibraryInfo;
import android.content.pm.VersionedPackage;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.UserHandle;
import android.util.Log;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.update.a;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import java.util.List;
/* compiled from: PackageManagerEx.java */
/* loaded from: classes.dex */
public final class c extends PackageManager {

    /* renamed from: c  reason: collision with root package name */
    public static volatile String f398c = "5.3346";

    /* renamed from: d  reason: collision with root package name */
    public static volatile int f399d = 53346;
    public static volatile boolean e = false;

    /* renamed from: a  reason: collision with root package name */
    public PackageManager f400a;

    /* renamed from: b  reason: collision with root package name */
    public String f401b;

    public c(PackageManager packageManager, String str) {
        PluginConfig.FileInfo fileInfo;
        this.f400a = packageManager;
        this.f401b = str;
        if (!e) {
            com.nemo.vidmate.update.a aVar = a.C0015a.f1061a;
            boolean z5 = j3.c.f2079a;
            PluginConfig b6 = aVar != null ? aVar.b(true) : null;
            b6 = b6 == null ? j3.c.e(e3.d.f1200b) : b6;
            if (b6 != null && (fileInfo = b6.plugins.get("vidmate")) != null) {
                String g6 = j3.c.g(fileInfo.pluginVersion);
                int parseInt = Integer.parseInt(fileInfo.pluginVersion);
                synchronized (c.class) {
                    Log.w("setPluginVersion", "version=" + parseInt + " name=" + g6 + " process=" + MyApplication.f1032h);
                    f399d = parseInt;
                    f398c = g6;
                    e = true;
                }
            }
        }
    }

    @Override // android.content.pm.PackageManager
    public final void addPackageToPreferred(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        packageManager.addPackageToPreferred(str);
    }

    @Override // android.content.pm.PackageManager
    public final boolean addPermission(PermissionInfo permissionInfo) {
        return this.f400a.addPermission(permissionInfo);
    }

    @Override // android.content.pm.PackageManager
    public final boolean addPermissionAsync(PermissionInfo permissionInfo) {
        return this.f400a.addPermissionAsync(permissionInfo);
    }

    @Override // android.content.pm.PackageManager
    public final void addPreferredActivity(IntentFilter intentFilter, int i6, ComponentName[] componentNameArr, ComponentName componentName) {
        this.f400a.addPreferredActivity(intentFilter, i6, componentNameArr, componentName);
    }

    @Override // android.content.pm.PackageManager
    public final boolean canRequestPackageInstalls() {
        return this.f400a.canRequestPackageInstalls();
    }

    @Override // android.content.pm.PackageManager
    public final String[] canonicalToCurrentPackageNames(String[] strArr) {
        return this.f400a.canonicalToCurrentPackageNames(strArr);
    }

    @Override // android.content.pm.PackageManager
    public final int checkPermission(String str, String str2) {
        return this.f400a.checkPermission(str, str2);
    }

    @Override // android.content.pm.PackageManager
    public final int checkSignatures(String str, String str2) {
        return this.f400a.checkSignatures(str, str2);
    }

    @Override // android.content.pm.PackageManager
    public final void clearInstantAppCookie() {
        this.f400a.clearInstantAppCookie();
    }

    @Override // android.content.pm.PackageManager
    public final void clearPackagePreferredActivities(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        packageManager.clearPackagePreferredActivities(str);
    }

    @Override // android.content.pm.PackageManager
    public final String[] currentToCanonicalPackageNames(String[] strArr) {
        return this.f400a.currentToCanonicalPackageNames(strArr);
    }

    @Override // android.content.pm.PackageManager
    public final void extendVerificationTimeout(int i6, int i7, long j6) {
        this.f400a.extendVerificationTimeout(i6, i7, j6);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityBanner(ComponentName componentName) {
        return this.f400a.getActivityBanner(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityIcon(ComponentName componentName) {
        return this.f400a.getActivityIcon(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final ActivityInfo getActivityInfo(ComponentName componentName, int i6) {
        return this.f400a.getActivityInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityLogo(ComponentName componentName) {
        return this.f400a.getActivityLogo(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final List<PermissionGroupInfo> getAllPermissionGroups(int i6) {
        return this.f400a.getAllPermissionGroups(i6);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationBanner(ApplicationInfo applicationInfo) {
        return this.f400a.getApplicationBanner(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final int getApplicationEnabledSetting(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getApplicationEnabledSetting(str);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationIcon(ApplicationInfo applicationInfo) {
        return this.f400a.getApplicationIcon(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final ApplicationInfo getApplicationInfo(String str, int i6) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getApplicationInfo(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final CharSequence getApplicationLabel(ApplicationInfo applicationInfo) {
        return this.f400a.getApplicationLabel(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationLogo(ApplicationInfo applicationInfo) {
        return this.f400a.getApplicationLogo(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final ChangedPackages getChangedPackages(int i6) {
        return this.f400a.getChangedPackages(i6);
    }

    @Override // android.content.pm.PackageManager
    public final int getComponentEnabledSetting(ComponentName componentName) {
        return this.f400a.getComponentEnabledSetting(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getDefaultActivityIcon() {
        return this.f400a.getDefaultActivityIcon();
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getDrawable(String str, int i6, ApplicationInfo applicationInfo) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getDrawable(str, i6, applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final List<ApplicationInfo> getInstalledApplications(int i6) {
        return this.f400a.getInstalledApplications(i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<PackageInfo> getInstalledPackages(int i6) {
        return this.f400a.getInstalledPackages(i6);
    }

    @Override // android.content.pm.PackageManager
    public final String getInstallerPackageName(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getInstallerPackageName(str);
    }

    @Override // android.content.pm.PackageManager
    public final byte[] getInstantAppCookie() {
        return this.f400a.getInstantAppCookie();
    }

    @Override // android.content.pm.PackageManager
    public final int getInstantAppCookieMaxBytes() {
        return this.f400a.getInstantAppCookieMaxBytes();
    }

    @Override // android.content.pm.PackageManager
    public final InstrumentationInfo getInstrumentationInfo(ComponentName componentName, int i6) {
        return this.f400a.getInstrumentationInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final Intent getLaunchIntentForPackage(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getLaunchIntentForPackage(str);
    }

    @Override // android.content.pm.PackageManager
    public final Intent getLeanbackLaunchIntentForPackage(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getLeanbackLaunchIntentForPackage(str);
    }

    @Override // android.content.pm.PackageManager
    public final String getNameForUid(int i6) {
        return this.f400a.getNameForUid(i6);
    }

    @Override // android.content.pm.PackageManager
    public final int[] getPackageGids(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getPackageGids(str);
    }

    @Override // android.content.pm.PackageManager
    public final PackageInfo getPackageInfo(String str, int i6) {
        if ("com.video.fun.app".equals(str) && e) {
            PackageManager packageManager = this.f400a;
            String str2 = this.f401b;
            if (str2 != null) {
                str = str2;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(str, i6);
            int i7 = f399d;
            String str3 = f398c;
            packageInfo.versionCode = i7;
            packageInfo.versionName = str3;
            if (Build.VERSION.SDK_INT >= 28) {
                packageInfo.setLongVersionCode(i7);
            }
            return packageInfo;
        }
        PackageManager packageManager2 = this.f400a;
        String str4 = this.f401b;
        if (str4 != null) {
            str = str4;
        }
        return packageManager2.getPackageInfo(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final PackageInstaller getPackageInstaller() {
        return this.f400a.getPackageInstaller();
    }

    @Override // android.content.pm.PackageManager
    public final int getPackageUid(String str, int i6) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getPackageUid(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final String[] getPackagesForUid(int i6) {
        return this.f400a.getPackagesForUid(i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<PackageInfo> getPackagesHoldingPermissions(String[] strArr, int i6) {
        return this.f400a.getPackagesHoldingPermissions(strArr, i6);
    }

    @Override // android.content.pm.PackageManager
    public final PermissionGroupInfo getPermissionGroupInfo(String str, int i6) {
        return this.f400a.getPermissionGroupInfo(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final PermissionInfo getPermissionInfo(String str, int i6) {
        return this.f400a.getPermissionInfo(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final int getPreferredActivities(List<IntentFilter> list, List<ComponentName> list2, String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getPreferredActivities(list, list2, str);
    }

    @Override // android.content.pm.PackageManager
    public final List<PackageInfo> getPreferredPackages(int i6) {
        return this.f400a.getPreferredPackages(i6);
    }

    @Override // android.content.pm.PackageManager
    public final ProviderInfo getProviderInfo(ComponentName componentName, int i6) {
        return this.f400a.getProviderInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final ActivityInfo getReceiverInfo(ComponentName componentName, int i6) {
        return this.f400a.getReceiverInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final Resources getResourcesForActivity(ComponentName componentName) {
        return this.f400a.getResourcesForActivity(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final Resources getResourcesForApplication(ApplicationInfo applicationInfo) {
        return this.f400a.getResourcesForApplication(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final ServiceInfo getServiceInfo(ComponentName componentName, int i6) {
        return this.f400a.getServiceInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<SharedLibraryInfo> getSharedLibraries(int i6) {
        return this.f400a.getSharedLibraries(i6);
    }

    @Override // android.content.pm.PackageManager
    public final FeatureInfo[] getSystemAvailableFeatures() {
        return this.f400a.getSystemAvailableFeatures();
    }

    @Override // android.content.pm.PackageManager
    public final String[] getSystemSharedLibraryNames() {
        return this.f400a.getSystemSharedLibraryNames();
    }

    @Override // android.content.pm.PackageManager
    public final CharSequence getText(String str, int i6, ApplicationInfo applicationInfo) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getText(str, i6, applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getUserBadgedDrawableForDensity(Drawable drawable, UserHandle userHandle, Rect rect, int i6) {
        return this.f400a.getUserBadgedDrawableForDensity(drawable, userHandle, rect, i6);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getUserBadgedIcon(Drawable drawable, UserHandle userHandle) {
        return this.f400a.getUserBadgedIcon(drawable, userHandle);
    }

    @Override // android.content.pm.PackageManager
    public final CharSequence getUserBadgedLabel(CharSequence charSequence, UserHandle userHandle) {
        return this.f400a.getUserBadgedLabel(charSequence, userHandle);
    }

    @Override // android.content.pm.PackageManager
    public final XmlResourceParser getXml(String str, int i6, ApplicationInfo applicationInfo) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getXml(str, i6, applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final boolean hasSystemFeature(String str) {
        return this.f400a.hasSystemFeature(str);
    }

    @Override // android.content.pm.PackageManager
    public final boolean isInstantApp() {
        return this.f400a.isInstantApp();
    }

    @Override // android.content.pm.PackageManager
    public final boolean isPermissionRevokedByPolicy(String str, String str2) {
        return this.f400a.isPermissionRevokedByPolicy(str, str2);
    }

    @Override // android.content.pm.PackageManager
    public final boolean isSafeMode() {
        return this.f400a.isSafeMode();
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i6) {
        return this.f400a.queryBroadcastReceivers(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ProviderInfo> queryContentProviders(String str, int i6, int i7) {
        return this.f400a.queryContentProviders(str, i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final List<InstrumentationInfo> queryInstrumentation(String str, int i6) {
        return this.f400a.queryInstrumentation(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryIntentActivities(Intent intent, int i6) {
        return this.f400a.queryIntentActivities(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryIntentActivityOptions(ComponentName componentName, Intent[] intentArr, Intent intent, int i6) {
        return this.f400a.queryIntentActivityOptions(componentName, intentArr, intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryIntentContentProviders(Intent intent, int i6) {
        return this.f400a.queryIntentServices(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryIntentServices(Intent intent, int i6) {
        return this.f400a.queryIntentServices(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<PermissionInfo> queryPermissionsByGroup(String str, int i6) {
        return this.f400a.queryPermissionsByGroup(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final void removePackageFromPreferred(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        packageManager.removePackageFromPreferred(str);
    }

    @Override // android.content.pm.PackageManager
    public final void removePermission(String str) {
        this.f400a.removePermission(str);
    }

    @Override // android.content.pm.PackageManager
    public final ResolveInfo resolveActivity(Intent intent, int i6) {
        return this.f400a.resolveActivity(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final ProviderInfo resolveContentProvider(String str, int i6) {
        return this.f400a.resolveContentProvider(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final ResolveInfo resolveService(Intent intent, int i6) {
        return this.f400a.resolveService(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final void setApplicationCategoryHint(String str, int i6) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        packageManager.setApplicationCategoryHint(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final void setApplicationEnabledSetting(String str, int i6, int i7) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        packageManager.setApplicationEnabledSetting(str, i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final void setComponentEnabledSetting(ComponentName componentName, int i6, int i7) {
        this.f400a.setComponentEnabledSetting(componentName, i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final void setInstallerPackageName(String str, String str2) {
        this.f400a.setInstallerPackageName(str, str2);
    }

    @Override // android.content.pm.PackageManager
    public final void updateInstantAppCookie(byte[] bArr) {
        this.f400a.updateInstantAppCookie(bArr);
    }

    @Override // android.content.pm.PackageManager
    public final void verifyPendingInstall(int i6, int i7) {
        this.f400a.verifyPendingInstall(i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final int checkSignatures(int i6, int i7) {
        return this.f400a.checkSignatures(i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityBanner(Intent intent) {
        return this.f400a.getActivityBanner(intent);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityIcon(Intent intent) {
        return this.f400a.getActivityIcon(intent);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityLogo(Intent intent) {
        return this.f400a.getActivityLogo(intent);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationBanner(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getApplicationBanner(str);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationIcon(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getApplicationIcon(str);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationLogo(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getApplicationLogo(str);
    }

    @Override // android.content.pm.PackageManager
    public final Resources getResourcesForApplication(String str) {
        return this.f400a.getResourcesForApplication(str);
    }

    @Override // android.content.pm.PackageManager
    public final boolean hasSystemFeature(String str, int i6) {
        return this.f400a.hasSystemFeature(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final boolean isInstantApp(String str) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.isInstantApp(str);
    }

    @Override // android.content.pm.PackageManager
    public final int[] getPackageGids(String str, int i6) {
        PackageManager packageManager = this.f400a;
        String str2 = this.f401b;
        if (str2 != null) {
            str = str2;
        }
        return packageManager.getPackageGids(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final PackageInfo getPackageInfo(VersionedPackage versionedPackage, int i6) {
        if ("com.video.fun.app".equals(versionedPackage.getPackageName()) && e) {
            PackageManager packageManager = this.f400a;
            String packageName = versionedPackage.getPackageName();
            String str = this.f401b;
            if (str != null) {
                packageName = str;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, i6);
            int i7 = f399d;
            String str2 = f398c;
            packageInfo.versionCode = i7;
            packageInfo.versionName = str2;
            if (Build.VERSION.SDK_INT >= 28) {
                packageInfo.setLongVersionCode(i7);
            }
            return packageInfo;
        }
        PackageManager packageManager2 = this.f400a;
        String packageName2 = versionedPackage.getPackageName();
        String str3 = this.f401b;
        if (str3 != null) {
            packageName2 = str3;
        }
        return packageManager2.getPackageInfo(packageName2, i6);
    }
}
