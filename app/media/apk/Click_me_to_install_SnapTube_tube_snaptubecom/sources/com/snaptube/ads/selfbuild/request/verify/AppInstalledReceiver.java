package com.snaptube.ads.selfbuild.request.verify;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.LruCache;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ad.guardian.GuardianUtils;
import com.snaptube.ads.selfbuild.AppsUploadUtils;
import com.snaptube.ads.selfbuild.request.model.AppEvent;
import o.eb8;
import o.go3;
import o.ke5;
import o.la4;
import o.me6;
import o.q54;
/* loaded from: classes3.dex */
public class AppInstalledReceiver extends BroadcastReceiver {
    public static final LruCache a = new LruCache(20);

    public static String a(String str, String str2) {
        return str + str2;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("package:", "").trim();
    }

    public boolean b() {
        return false;
    }

    public final void d(Context context, Intent intent) {
        String str;
        String action = intent.getAction();
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        if (intent.getData() != null) {
            str = intent.getData().getEncodedSchemeSpecificPart();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("android.intent.action.PACKAGE_ADDED".equals(action) && !booleanExtra) {
            e(context, AppEvent.APP_INSTALL, str);
        } else if ("android.intent.action.PACKAGE_REPLACED".equals(action)) {
            e(context, AppEvent.APP_UPDATE, str);
        } else if ("android.intent.action.PACKAGE_REMOVED".equals(action) && !booleanExtra) {
            e(context, AppEvent.APP_UNINSTALL, str);
        }
    }

    public final void e(Context context, String str, String str2) {
        long j;
        String g = eb8.g(context);
        AppEvent appEvent = new AppEvent(g, str, str2, b());
        if (AppEvent.APP_INSTALL.equals(str)) {
            PackageInfo packageInfo = GuardianUtils.INSTANCE.getPackageInfo(context, str2);
            long j2 = 0;
            if (packageInfo != null) {
                j = packageInfo.firstInstallTime;
            } else {
                j = 0;
            }
            appEvent.setPackageInfoInstallTime(j);
            Long installStartTime = GuardianManager.Companion.getInstance().getInstallStartTime(str2);
            if (installStartTime != null) {
                j2 = installStartTime.longValue();
            }
            appEvent.setInstallStartTime(j2);
            appEvent.setReceivedInstallEndBroadcastTime(System.currentTimeMillis());
        }
        AppsUploadUtils.j(context, g, appEvent, ke5.a(context));
    }

    public final void f(Context context, String str, String str2) {
        Intent intent = new Intent("com.android.vending.INSTALL_REFERRER");
        intent.putExtra("referrer", str2);
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        intent.setFlags(32);
        context.sendBroadcast(intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        String c = c(intent.getDataString());
        String a2 = a(c, action);
        LruCache lruCache = a;
        Boolean bool = (Boolean) lruCache.get(a2);
        if (bool != null && bool.booleanValue() != b()) {
            return;
        }
        lruCache.put(a2, Boolean.valueOf(b()));
        if ("android.intent.action.PACKAGE_ADDED".equals(action) || "android.intent.action.PACKAGE_FIRST_LAUNCH".equals(action)) {
            f(context, c, me6.b(context, c));
            boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
            if ("android.intent.action.PACKAGE_ADDED".equals(action) && !booleanExtra) {
                q54.b(context).d(la4.a("log.apk.installed", c));
            }
        }
        if ("android.intent.action.PACKAGE_ADDED".equals(action) || "android.intent.action.PACKAGE_REPLACED".equals(action) || "android.intent.action.PACKAGE_REMOVED".equals(action)) {
            d(context, intent);
            go3.e(c);
        }
    }
}
