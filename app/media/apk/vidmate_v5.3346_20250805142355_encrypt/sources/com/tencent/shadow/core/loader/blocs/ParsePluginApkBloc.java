package com.tencent.shadow.core.loader.blocs;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import android.content.pm.ProviderInfo;
import android.os.Build;
import c.b;
import com.tencent.shadow.core.loader.exceptions.ParsePluginApkException;
import com.tencent.shadow.core.loader.infos.PluginActivityInfo;
import com.tencent.shadow.core.loader.infos.PluginInfo;
import com.tencent.shadow.core.loader.infos.PluginProviderInfo;
import com.tencent.shadow.core.loader.infos.PluginServiceInfo;
import java.util.ArrayList;
import q4.d;
import y4.f;
/* compiled from: ParsePluginApkBloc.kt */
/* loaded from: classes.dex */
public final class ParsePluginApkBloc {
    public static final ParsePluginApkBloc INSTANCE = new ParsePluginApkBloc();

    private ParsePluginApkBloc() {
    }

    public final PluginInfo parse(String str, d<? extends PackageInfo, PackageParser.Package> dVar, Context context) {
        PackageInfo a6 = dVar.a();
        if (!(!f.a(a6.applicationInfo.packageName, context.getPackageName()))) {
            String str2 = a6.applicationInfo.packageName;
            f.b(str2, "packageArchiveInfo.applicationInfo.packageName");
            PluginInfo pluginInfo = new PluginInfo("", str, str2, a6.applicationInfo.className);
            if (Build.VERSION.SDK_INT >= 28) {
                pluginInfo.setAppComponentFactory$loader_release(a6.applicationInfo.appComponentFactory);
            }
            ArrayList<PackageParser.Activity> arrayList = dVar.b().activities;
            f.b(arrayList, "pkg.second.activities");
            for (PackageParser.Activity activity : arrayList) {
                ActivityInfo activityInfo = activity.info;
                pluginInfo.putActivityInfo(new PluginActivityInfo(activityInfo.name, activityInfo.getThemeResource(), activityInfo, activity.intents));
            }
            ArrayList<PackageParser.Service> arrayList2 = dVar.b().services;
            f.b(arrayList2, "pkg.second.services");
            for (PackageParser.Service service : arrayList2) {
                pluginInfo.putServiceInfo(new PluginServiceInfo(service.info.name, service.intents));
            }
            ArrayList<PackageParser.Provider> arrayList3 = dVar.b().providers;
            f.b(arrayList3, "pkg.second.providers");
            for (PackageParser.Provider provider : arrayList3) {
                ProviderInfo providerInfo = provider.info;
                pluginInfo.putPluginProviderInfo(new PluginProviderInfo(providerInfo.name, providerInfo.authority, providerInfo, provider.intents));
            }
            return pluginInfo;
        }
        StringBuilder c6 = b.c("插件和宿主包名不一致。宿主:");
        c6.append(context.getPackageName());
        c6.append(" 插件:");
        c6.append(a6.applicationInfo.packageName);
        throw new ParsePluginApkException(c6.toString());
    }
}
