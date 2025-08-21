package com.dayuwuxian.clean.repository;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.os.Build;
import android.os.storage.StorageManager;
import com.dayuwuxian.clean.bean.AppInfo;
import com.dayuwuxian.clean.repository.AppInfoRepository;
import com.dayuwuxian.clean.util.AppUtil;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import o.cr3;
import o.io2;
import o.mo2;
import o.no;
import o.oo;
/* loaded from: classes2.dex */
public final class AppInfoRepository {
    public static final AppInfoRepository a = new AppInfoRepository();
    public static final List b = new ArrayList();

    /* loaded from: classes2.dex */
    public interface a {
        void onUpdate();
    }

    public static final void f(List list, List list2) {
        cr3.f(list, "$callBackList");
        cr3.e(list2, "appInfo");
        list.addAll(list2);
    }

    public final void d(a aVar) {
        b.add(aVar);
    }

    public final List e(List list) {
        long j;
        cr3.f(list, "list");
        try {
            ArrayList arrayList = new ArrayList();
            if (list.isEmpty()) {
                return arrayList;
            }
            HashMap hashMap = new HashMap();
            boolean R = AppUtil.R();
            if (Build.VERSION.SDK_INT >= 22) {
                if (!R) {
                    return list;
                }
                Object systemService = GlobalConfig.getAppContext().getSystemService("usagestats");
                cr3.d(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
                for (UsageStats usageStats : ((UsageStatsManager) systemService).queryUsageStats(3, 0L, System.currentTimeMillis())) {
                    String packageName = usageStats.getPackageName();
                    cr3.e(packageName, "item.packageName");
                    hashMap.put(packageName, usageStats);
                }
            }
            final ArrayList arrayList2 = new ArrayList();
            AppUtil.PackageStatsObserver packageStatsObserver = new AppUtil.PackageStatsObserver(list, new AppUtil.a() { // from class: o.to
                @Override // com.dayuwuxian.clean.util.AppUtil.a
                public final void a(List list2) {
                    AppInfoRepository.f(arrayList2, list2);
                }
            });
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AppInfo appInfo = (AppInfo) it2.next();
                if (com.snaptube.ads_log_v2.a.b(GlobalConfig.getAppContext(), appInfo.getPackageName())) {
                    if (hashMap.get(appInfo.getPackageName()) != null) {
                        UsageStats usageStats2 = (UsageStats) hashMap.get(appInfo.getPackageName());
                        if (usageStats2 != null) {
                            j = usageStats2.getLastTimeUsed();
                        } else {
                            j = 0;
                        }
                        appInfo.setLastUsedTime(j);
                        if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - appInfo.getLastUsedTime()) >= 365) {
                            appInfo.setLaunchCount(0);
                        } else {
                            appInfo.setLaunchCount(-1);
                        }
                    } else if (!R) {
                        appInfo.setLastUsedTime(GlobalConfig.getAppContext().getPackageManager().getPackageInfo(appInfo.getPackageName(), 0).lastUpdateTime);
                        appInfo.setLaunchCount(-1);
                    } else {
                        appInfo.setLaunchCount(0);
                    }
                    if (Build.VERSION.SDK_INT < 26) {
                        AppUtil.s(appInfo.getPackageName(), packageStatsObserver);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 26) {
                return h(list);
            }
            return arrayList2;
        } catch (Exception unused) {
            return list;
        }
    }

    public final io2 g() {
        return mo2.E(new AppInfoRepository$getAppInfos$1(null));
    }

    public final List h(List list) {
        StorageStatsManager storageStatsManager;
        UUID uuid;
        StorageStats queryStatsForUid;
        long appBytes;
        long dataBytes;
        cr3.f(list, "list");
        Object systemService = GlobalConfig.getAppContext().getSystemService("storagestats");
        StorageManager storageManager = null;
        if (no.a(systemService)) {
            storageStatsManager = oo.a(systemService);
        } else {
            storageStatsManager = null;
        }
        Object systemService2 = GlobalConfig.getAppContext().getSystemService("storage");
        if (systemService2 instanceof StorageManager) {
            storageManager = (StorageManager) systemService2;
        }
        if (storageManager != null && storageStatsManager != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AppInfo appInfo = (AppInfo) it2.next();
                uuid = StorageManager.UUID_DEFAULT;
                queryStatsForUid = storageStatsManager.queryStatsForUid(uuid, AppUtil.N(GlobalConfig.getAppContext(), appInfo.getPackageName()));
                cr3.e(queryStatsForUid, "storageStatsManager.quer…item.packageName)\n      )");
                appBytes = queryStatsForUid.getAppBytes();
                dataBytes = queryStatsForUid.getDataBytes();
                appInfo.setAppSize(new AppInfo.AppSize(appBytes, dataBytes));
            }
        }
        return list;
    }

    public final void i() {
        for (a aVar : b) {
            aVar.onUpdate();
        }
    }

    public final void j(a aVar) {
        b.remove(aVar);
    }

    public final void k() {
        i();
    }
}
