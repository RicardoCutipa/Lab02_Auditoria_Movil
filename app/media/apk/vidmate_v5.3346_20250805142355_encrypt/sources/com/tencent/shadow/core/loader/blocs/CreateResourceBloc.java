package com.tencent.shadow.core.loader.blocs;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import y4.f;
/* compiled from: CreateResourceBloc.kt */
/* loaded from: classes.dex */
public final class CreateResourceBloc {
    public static final CreateResourceBloc INSTANCE = new CreateResourceBloc();

    private CreateResourceBloc() {
    }

    public final Resources create(PackageInfo packageInfo, String str, Context context, boolean z5) {
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = context.getApplicationInfo().sourceDir;
        packageInfo.applicationInfo.uid = context.getApplicationInfo().uid;
        packageInfo.applicationInfo.sharedLibraryFiles = context.getApplicationInfo().sharedLibraryFiles;
        try {
            if (z5) {
                Resources resources = context.getResources();
                f.b(resources, "hostAppContext.resources");
                return resources;
            }
            Resources resourcesForApplication = packageManager.getResourcesForApplication(packageInfo.applicationInfo);
            f.b(resourcesForApplication, "packageManager.getResour…hiveInfo.applicationInfo)");
            AssetManager assets = resourcesForApplication.getAssets();
            assets.getClass().getMethod("addAssetPath", String.class).invoke(assets, packageInfo.applicationInfo.publicSourceDir);
            return resourcesForApplication;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
