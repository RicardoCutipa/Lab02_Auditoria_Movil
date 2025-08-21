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
import android.os.UserHandle;
import java.util.List;
/* compiled from: PackageManagerExForAd.java */
/* loaded from: classes.dex */
public final class d extends PackageManager {

    /* renamed from: a  reason: collision with root package name */
    public PackageManager f402a;

    /* renamed from: b  reason: collision with root package name */
    public String f403b = "com.video.fun.app";

    public d(PackageManager packageManager) {
        this.f402a = packageManager;
    }

    public static boolean a(String str) {
        if (!str.equals("com.google.android.webview") && !str.equals("com.google.android.gms") && !str.equals("projekt.substratum") && !str.equals("org.chromium.webview_log_verbosifier")) {
            return false;
        }
        return true;
    }

    @Override // android.content.pm.PackageManager
    public final void addPackageToPreferred(String str) {
        if (a(str)) {
            this.f402a.addPackageToPreferred(str);
        }
        this.f402a.addPackageToPreferred(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final boolean addPermission(PermissionInfo permissionInfo) {
        return this.f402a.addPermission(permissionInfo);
    }

    @Override // android.content.pm.PackageManager
    public final boolean addPermissionAsync(PermissionInfo permissionInfo) {
        return this.f402a.addPermissionAsync(permissionInfo);
    }

    @Override // android.content.pm.PackageManager
    public final void addPreferredActivity(IntentFilter intentFilter, int i6, ComponentName[] componentNameArr, ComponentName componentName) {
        this.f402a.addPreferredActivity(intentFilter, i6, componentNameArr, componentName);
    }

    @Override // android.content.pm.PackageManager
    public final boolean canRequestPackageInstalls() {
        return this.f402a.canRequestPackageInstalls();
    }

    @Override // android.content.pm.PackageManager
    public final String[] canonicalToCurrentPackageNames(String[] strArr) {
        return this.f402a.canonicalToCurrentPackageNames(strArr);
    }

    @Override // android.content.pm.PackageManager
    public final int checkPermission(String str, String str2) {
        return this.f402a.checkPermission(str, str2);
    }

    @Override // android.content.pm.PackageManager
    public final int checkSignatures(String str, String str2) {
        return this.f402a.checkSignatures(str, str2);
    }

    @Override // android.content.pm.PackageManager
    public final void clearInstantAppCookie() {
        this.f402a.clearInstantAppCookie();
    }

    @Override // android.content.pm.PackageManager
    public final void clearPackagePreferredActivities(String str) {
        if (a(str)) {
            this.f402a.clearPackagePreferredActivities(str);
        }
        this.f402a.clearPackagePreferredActivities(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final String[] currentToCanonicalPackageNames(String[] strArr) {
        return this.f402a.currentToCanonicalPackageNames(strArr);
    }

    @Override // android.content.pm.PackageManager
    public final void extendVerificationTimeout(int i6, int i7, long j6) {
        this.f402a.extendVerificationTimeout(i6, i7, j6);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityBanner(ComponentName componentName) {
        return this.f402a.getActivityBanner(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityIcon(ComponentName componentName) {
        return this.f402a.getActivityIcon(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final ActivityInfo getActivityInfo(ComponentName componentName, int i6) {
        return this.f402a.getActivityInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityLogo(ComponentName componentName) {
        return this.f402a.getActivityLogo(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final List<PermissionGroupInfo> getAllPermissionGroups(int i6) {
        return this.f402a.getAllPermissionGroups(i6);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationBanner(ApplicationInfo applicationInfo) {
        return this.f402a.getApplicationBanner(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final int getApplicationEnabledSetting(String str) {
        if (a(str)) {
            return this.f402a.getApplicationEnabledSetting(str);
        }
        return this.f402a.getApplicationEnabledSetting(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationIcon(ApplicationInfo applicationInfo) {
        return this.f402a.getApplicationIcon(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final ApplicationInfo getApplicationInfo(String str, int i6) {
        if (a(str)) {
            return this.f402a.getApplicationInfo(str, i6);
        }
        return this.f402a.getApplicationInfo(this.f403b, i6);
    }

    @Override // android.content.pm.PackageManager
    public final CharSequence getApplicationLabel(ApplicationInfo applicationInfo) {
        return this.f402a.getApplicationLabel(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationLogo(ApplicationInfo applicationInfo) {
        return this.f402a.getApplicationLogo(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final ChangedPackages getChangedPackages(int i6) {
        return this.f402a.getChangedPackages(i6);
    }

    @Override // android.content.pm.PackageManager
    public final int getComponentEnabledSetting(ComponentName componentName) {
        return this.f402a.getComponentEnabledSetting(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getDefaultActivityIcon() {
        return this.f402a.getDefaultActivityIcon();
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getDrawable(String str, int i6, ApplicationInfo applicationInfo) {
        if (a(str)) {
            return this.f402a.getDrawable(str, i6, applicationInfo);
        }
        return this.f402a.getDrawable(this.f403b, i6, applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final List<ApplicationInfo> getInstalledApplications(int i6) {
        return this.f402a.getInstalledApplications(i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<PackageInfo> getInstalledPackages(int i6) {
        return this.f402a.getInstalledPackages(i6);
    }

    @Override // android.content.pm.PackageManager
    public final String getInstallerPackageName(String str) {
        if (a(str)) {
            return this.f402a.getInstallerPackageName(str);
        }
        return this.f402a.getInstallerPackageName(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final byte[] getInstantAppCookie() {
        return this.f402a.getInstantAppCookie();
    }

    @Override // android.content.pm.PackageManager
    public final int getInstantAppCookieMaxBytes() {
        return this.f402a.getInstantAppCookieMaxBytes();
    }

    @Override // android.content.pm.PackageManager
    public final InstrumentationInfo getInstrumentationInfo(ComponentName componentName, int i6) {
        return this.f402a.getInstrumentationInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final Intent getLaunchIntentForPackage(String str) {
        if (a(str)) {
            return this.f402a.getLaunchIntentForPackage(str);
        }
        return this.f402a.getLaunchIntentForPackage(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final Intent getLeanbackLaunchIntentForPackage(String str) {
        if (a(str)) {
            return this.f402a.getLeanbackLaunchIntentForPackage(str);
        }
        return this.f402a.getLeanbackLaunchIntentForPackage(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final String getNameForUid(int i6) {
        return this.f402a.getNameForUid(i6);
    }

    @Override // android.content.pm.PackageManager
    public final int[] getPackageGids(String str) {
        if (a(str)) {
            return this.f402a.getPackageGids(str);
        }
        return this.f402a.getPackageGids(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final PackageInfo getPackageInfo(String str, int i6) {
        if (a(str)) {
            return this.f402a.getPackageInfo(str, i6);
        }
        return this.f402a.getPackageInfo(this.f403b, i6);
    }

    @Override // android.content.pm.PackageManager
    public final PackageInstaller getPackageInstaller() {
        return this.f402a.getPackageInstaller();
    }

    @Override // android.content.pm.PackageManager
    public final int getPackageUid(String str, int i6) {
        if (a(str)) {
            return this.f402a.getPackageUid(str, i6);
        }
        return this.f402a.getPackageUid(this.f403b, i6);
    }

    @Override // android.content.pm.PackageManager
    public final String[] getPackagesForUid(int i6) {
        return this.f402a.getPackagesForUid(i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<PackageInfo> getPackagesHoldingPermissions(String[] strArr, int i6) {
        return this.f402a.getPackagesHoldingPermissions(strArr, i6);
    }

    @Override // android.content.pm.PackageManager
    public final PermissionGroupInfo getPermissionGroupInfo(String str, int i6) {
        return this.f402a.getPermissionGroupInfo(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final PermissionInfo getPermissionInfo(String str, int i6) {
        return this.f402a.getPermissionInfo(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final int getPreferredActivities(List<IntentFilter> list, List<ComponentName> list2, String str) {
        if (a(str)) {
            return this.f402a.getPreferredActivities(list, list2, str);
        }
        return this.f402a.getPreferredActivities(list, list2, this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final List<PackageInfo> getPreferredPackages(int i6) {
        return this.f402a.getPreferredPackages(i6);
    }

    @Override // android.content.pm.PackageManager
    public final ProviderInfo getProviderInfo(ComponentName componentName, int i6) {
        return this.f402a.getProviderInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final ActivityInfo getReceiverInfo(ComponentName componentName, int i6) {
        return this.f402a.getReceiverInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final Resources getResourcesForActivity(ComponentName componentName) {
        return this.f402a.getResourcesForActivity(componentName);
    }

    @Override // android.content.pm.PackageManager
    public final Resources getResourcesForApplication(ApplicationInfo applicationInfo) {
        return this.f402a.getResourcesForApplication(applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final ServiceInfo getServiceInfo(ComponentName componentName, int i6) {
        return this.f402a.getServiceInfo(componentName, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<SharedLibraryInfo> getSharedLibraries(int i6) {
        return this.f402a.getSharedLibraries(i6);
    }

    @Override // android.content.pm.PackageManager
    public final FeatureInfo[] getSystemAvailableFeatures() {
        return this.f402a.getSystemAvailableFeatures();
    }

    @Override // android.content.pm.PackageManager
    public final String[] getSystemSharedLibraryNames() {
        return this.f402a.getSystemSharedLibraryNames();
    }

    @Override // android.content.pm.PackageManager
    public final CharSequence getText(String str, int i6, ApplicationInfo applicationInfo) {
        if (a(str)) {
            return this.f402a.getText(str, i6, applicationInfo);
        }
        return this.f402a.getText(this.f403b, i6, applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getUserBadgedDrawableForDensity(Drawable drawable, UserHandle userHandle, Rect rect, int i6) {
        return this.f402a.getUserBadgedDrawableForDensity(drawable, userHandle, rect, i6);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getUserBadgedIcon(Drawable drawable, UserHandle userHandle) {
        return this.f402a.getUserBadgedIcon(drawable, userHandle);
    }

    @Override // android.content.pm.PackageManager
    public final CharSequence getUserBadgedLabel(CharSequence charSequence, UserHandle userHandle) {
        return this.f402a.getUserBadgedLabel(charSequence, userHandle);
    }

    @Override // android.content.pm.PackageManager
    public final XmlResourceParser getXml(String str, int i6, ApplicationInfo applicationInfo) {
        if (a(str)) {
            return this.f402a.getXml(str, i6, applicationInfo);
        }
        return this.f402a.getXml(this.f403b, i6, applicationInfo);
    }

    @Override // android.content.pm.PackageManager
    public final boolean hasSystemFeature(String str) {
        return this.f402a.hasSystemFeature(str);
    }

    @Override // android.content.pm.PackageManager
    public final boolean isInstantApp() {
        return this.f402a.isInstantApp();
    }

    @Override // android.content.pm.PackageManager
    public final boolean isPermissionRevokedByPolicy(String str, String str2) {
        return this.f402a.isPermissionRevokedByPolicy(str, str2);
    }

    @Override // android.content.pm.PackageManager
    public final boolean isSafeMode() {
        return this.f402a.isSafeMode();
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i6) {
        return this.f402a.queryBroadcastReceivers(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ProviderInfo> queryContentProviders(String str, int i6, int i7) {
        return this.f402a.queryContentProviders(str, i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final List<InstrumentationInfo> queryInstrumentation(String str, int i6) {
        return this.f402a.queryInstrumentation(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryIntentActivities(Intent intent, int i6) {
        return this.f402a.queryIntentActivities(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryIntentActivityOptions(ComponentName componentName, Intent[] intentArr, Intent intent, int i6) {
        return this.f402a.queryIntentActivityOptions(componentName, intentArr, intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryIntentContentProviders(Intent intent, int i6) {
        return this.f402a.queryIntentServices(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<ResolveInfo> queryIntentServices(Intent intent, int i6) {
        return this.f402a.queryIntentServices(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final List<PermissionInfo> queryPermissionsByGroup(String str, int i6) {
        return this.f402a.queryPermissionsByGroup(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final void removePackageFromPreferred(String str) {
        if (a(str)) {
            this.f402a.removePackageFromPreferred(str);
        }
        this.f402a.removePackageFromPreferred(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final void removePermission(String str) {
        this.f402a.removePermission(str);
    }

    @Override // android.content.pm.PackageManager
    public final ResolveInfo resolveActivity(Intent intent, int i6) {
        return this.f402a.resolveActivity(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final ProviderInfo resolveContentProvider(String str, int i6) {
        return this.f402a.resolveContentProvider(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final ResolveInfo resolveService(Intent intent, int i6) {
        return this.f402a.resolveService(intent, i6);
    }

    @Override // android.content.pm.PackageManager
    public final void setApplicationCategoryHint(String str, int i6) {
        if (a(str)) {
            this.f402a.setApplicationCategoryHint(str, i6);
        }
        this.f402a.setApplicationCategoryHint(this.f403b, i6);
    }

    @Override // android.content.pm.PackageManager
    public final void setApplicationEnabledSetting(String str, int i6, int i7) {
        if (a(str)) {
            this.f402a.setApplicationEnabledSetting(str, i6, i7);
        }
        this.f402a.setApplicationEnabledSetting(this.f403b, i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final void setComponentEnabledSetting(ComponentName componentName, int i6, int i7) {
        this.f402a.setComponentEnabledSetting(componentName, i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final void setInstallerPackageName(String str, String str2) {
        this.f402a.setInstallerPackageName(str, str2);
    }

    @Override // android.content.pm.PackageManager
    public final void updateInstantAppCookie(byte[] bArr) {
        this.f402a.updateInstantAppCookie(bArr);
    }

    @Override // android.content.pm.PackageManager
    public final void verifyPendingInstall(int i6, int i7) {
        this.f402a.verifyPendingInstall(i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final int checkSignatures(int i6, int i7) {
        return this.f402a.checkSignatures(i6, i7);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityBanner(Intent intent) {
        return this.f402a.getActivityBanner(intent);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityIcon(Intent intent) {
        return this.f402a.getActivityIcon(intent);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getActivityLogo(Intent intent) {
        return this.f402a.getActivityLogo(intent);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationBanner(String str) {
        if (a(str)) {
            return this.f402a.getApplicationBanner(str);
        }
        return this.f402a.getApplicationBanner(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationIcon(String str) {
        if (a(str)) {
            return this.f402a.getApplicationIcon(str);
        }
        return this.f402a.getApplicationIcon(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final Drawable getApplicationLogo(String str) {
        if (a(str)) {
            return this.f402a.getApplicationLogo(str);
        }
        return this.f402a.getApplicationLogo(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final Resources getResourcesForApplication(String str) {
        return this.f402a.getResourcesForApplication(str);
    }

    @Override // android.content.pm.PackageManager
    public final boolean hasSystemFeature(String str, int i6) {
        return this.f402a.hasSystemFeature(str, i6);
    }

    @Override // android.content.pm.PackageManager
    public final boolean isInstantApp(String str) {
        if (a(str)) {
            return this.f402a.isInstantApp(str);
        }
        return this.f402a.isInstantApp(this.f403b);
    }

    @Override // android.content.pm.PackageManager
    public final int[] getPackageGids(String str, int i6) {
        if (a(str)) {
            return this.f402a.getPackageGids(str, i6);
        }
        return this.f402a.getPackageGids(this.f403b, i6);
    }

    @Override // android.content.pm.PackageManager
    public final PackageInfo getPackageInfo(VersionedPackage versionedPackage, int i6) {
        return this.f402a.getPackageInfo(this.f403b, i6);
    }
}
