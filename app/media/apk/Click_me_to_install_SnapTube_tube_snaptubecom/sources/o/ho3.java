package o;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.share.GenericFileProvider;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.model.AdPayload;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import o.x21;
/* loaded from: classes4.dex */
public abstract class ho3 {
    public static final String a = "ho3";
    public static Context b = PhoenixApplication.y();
    public static final SharedPreferences c = PhoenixApplication.y().getSharedPreferences("pref.install.info", 0);

    public static boolean a(Context context, String str) {
        if (!Config.d3() || TextUtils.isEmpty(str)) {
            return true;
        }
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        return b(context, file.length() * (GlobalConfig.getInstallSpaceSizeExtraMultiple() + 4));
    }

    public static boolean b(Context context, long j) {
        if (j <= 0) {
            return true;
        }
        try {
            if (j <= c(context)) {
                return true;
            }
            return false;
        } catch (IOException e) {
            ProductionEnv.printStacktrace(e);
            return true;
        }
    }

    public static long c(Context context) {
        UUID uuidForPath;
        long allocatableBytes;
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        if (Build.VERSION.SDK_INT >= 26) {
            uuidForPath = storageManager.getUuidForPath(Environment.getDataDirectory());
            allocatableBytes = storageManager.getAllocatableBytes(uuidForPath);
            return allocatableBytes;
        }
        return di2.y(Environment.getDataDirectory().getAbsolutePath()) - PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    public static Uri d(String str) {
        if (str.startsWith(AdPayload.FILE_SCHEME)) {
            return Uri.parse(str);
        }
        return Uri.fromFile(new File(str));
    }

    public static long e(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.firstInstallTime;
            }
            return 0L;
        } catch (PackageManager.NameNotFoundException e) {
            ProductionEnv.errorLog(a, e);
            return 0L;
        }
    }

    public static PackageInfo f(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean g(String str) {
        return h(str, null);
    }

    public static boolean h(String str, String str2) {
        boolean canRequestPackageInstalls;
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            if (Build.VERSION.SDK_INT >= 24) {
                j(intent, str);
            } else {
                intent.setDataAndType(d(str), x21.a.b());
            }
            if (!TextUtils.isEmpty(str2)) {
                intent.putExtra("android.intent.extra.INSTALLER_PACKAGE_NAME", str2);
            }
            n(intent);
            b.startActivity(intent);
            return true;
        } catch (Exception e) {
            String str3 = "Fail to install apk: " + str;
            if (Build.VERSION.SDK_INT >= 26) {
                canRequestPackageInstalls = b.getPackageManager().canRequestPackageInstalls();
                ProductionEnv.logException(str3, e);
                str3 = str3 + " haveInstallPermission: " + canRequestPackageInstalls;
            }
            m(str3, e);
            return false;
        }
    }

    public static boolean i(String str, String str2, com.snaptube.taskManager.datasets.a aVar, String str3) {
        String name;
        String packageName = aVar.getPackageName();
        PlayerGuideAdPos i = m03.i(aVar.D);
        if (!TextUtils.equals(str3, "auto_install") && i != null && m03.X(i) && l(Long.toString(aVar.a), packageName)) {
            return false;
        }
        AdLogV2Action adLogV2Action = null;
        if (m03.V(i)) {
            if (i == null) {
                name = null;
            } else {
                name = i.getName();
            }
            com.snaptube.player_guide.j.e(packageName, str3, name, null);
        }
        if (TextUtils.equals(str3, "auto_install")) {
            adLogV2Action = AdLogV2Action.AUTO_INSTALL;
        } else if (TextUtils.equals(str3, "manually_install")) {
            adLogV2Action = AdLogV2Action.MANUALLY_INSTALL;
        }
        if (adLogV2Action != null) {
            AdLogV2Event l = AdLogAttributionCache.j().l(packageName);
            if (l == null) {
                l = AdLogV2Event.a.b(adLogV2Action).H(packageName).a();
            } else {
                l.setAction(adLogV2Action);
            }
            if (!TextUtils.isEmpty(aVar.D)) {
                l.setAdPos(aVar.D);
            }
            com.snaptube.ads_log_v2.b.g().j(l);
        }
        return h(str, str2);
    }

    public static void j(Intent intent, String str) {
        intent.addFlags(1);
        intent.addFlags(2);
        intent.setDataAndType(GenericFileProvider.c(b, new File(str)), x21.a.b());
    }

    public static boolean k(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str) || f(context, str) == null) {
            return false;
        }
        return true;
    }

    public static boolean l(String str, String str2) {
        SharedPreferences sharedPreferences = c;
        String string = sharedPreferences.getString("KEY_TASK_ID", null);
        if (TextUtils.equals(string, str)) {
            int i = sharedPreferences.getInt(string, 0);
            sharedPreferences.edit().putInt(string, i + 1).apply();
            if (i >= Config.f0()) {
                m03.d0(b, str2, R.string.install_tips_title);
                return true;
            }
        } else {
            sharedPreferences.edit().putInt(string, 0).apply();
            sharedPreferences.edit().putString("KEY_TASK_ID", str).apply();
            sharedPreferences.edit().putInt(str, 1).apply();
        }
        return false;
    }

    public static void m(String str, Exception exc) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("AppError").setAction("install_apk_error").setProperty("error", str).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(exc)));
        ProductionEnv.throwExceptForDebugging(str, exc);
    }

    public static void n(Intent intent) {
        ActivityInfo activityInfo;
        String str;
        List<ResolveInfo> queryIntentActivities = b.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities != null && !queryIntentActivities.isEmpty()) {
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && (str = activityInfo.packageName) != null) {
                    if (TextUtils.equals(str, "com.android.packageinstaller")) {
                        intent.setPackage("com.android.packageinstaller");
                        return;
                    } else if (TextUtils.equals(resolveInfo.activityInfo.packageName, "com.google.android.packageinstaller")) {
                        intent.setPackage("com.google.android.packageinstaller");
                        return;
                    }
                }
            }
        }
    }
}
