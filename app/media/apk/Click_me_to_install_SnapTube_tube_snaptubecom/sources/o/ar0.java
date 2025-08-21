package o;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Environment;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.bean.AppInfo;
import com.dayuwuxian.clean.notification.CleanNotification;
import com.dayuwuxian.clean.util.AppUtil;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.premium.activity.ScanAppJunkFinishActivity;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class ar0 {
    public static void A(Intent[] intentArr) {
        PendingIntent c = yn5.c(GlobalConfig.getAppContext(), 0, intentArr, 134217728);
        String string = GlobalConfig.getAppContext().getResources().getString(R$string.clean_outside_dialog_uninstall_tittle);
        String string2 = GlobalConfig.getAppContext().getResources().getString(R$string.clean_notification_apk_hint);
        CleanNotification cleanNotification = CleanNotification.UNINSTALL_RESIDUAL;
        cleanNotification.notify(GlobalConfig.getAppContext(), cleanNotification.builder(GlobalConfig.getAppContext()).p(string).o(string2).x(ib8.a(GlobalConfig.getAppContext(), ContextCompat.getDrawable(GlobalConfig.getAppContext(), R$drawable.ic_clean_notify))).n(c));
        r("clean_notification_show");
    }

    public static boolean a() {
        if (!p()) {
            return false;
        }
        s();
        GlobalConfig.setKeyLastShowBoostUpNotify(System.currentTimeMillis());
        return true;
    }

    public static boolean b(long j) {
        if (!m(j)) {
            return false;
        }
        t(j);
        return true;
    }

    public static boolean c(long j) {
        if (!n(j)) {
            return false;
        }
        v(j);
        return true;
    }

    public static boolean d() {
        if (!xp0.B()) {
            CleanNotification cleanNotification = CleanNotification.APP_MANAGER;
            if (!cleanNotification.canNotify() || System.currentTimeMillis() - xp0.m() < TimeUnit.HOURS.toMillis(24L)) {
                return false;
            }
            ir0.c("app_manager_notification_show");
            cleanNotification.notify(GlobalConfig.getAppContext(), cleanNotification.builder(GlobalConfig.getAppContext()).p(AppUtil.L(R$string.clean_notification_manager_tittle)).o(AppUtil.L(R$string.clean_notification_manager_hint)).x(ib8.a(GlobalConfig.getAppContext(), ln.b(GlobalConfig.getAppContext(), R$drawable.ic_app_manager))).n(dr0.b(GlobalConfig.getAppContext(), cleanNotification)));
            return true;
        }
        return false;
    }

    public static boolean e() {
        List b = r17.a.b();
        if (b.isEmpty() || !CleanModule.SELDOM_APP.isCacheValid() || !q()) {
            return false;
        }
        x(b);
        return true;
    }

    public static Set f(List list) {
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet.add(((AppInfo) it2.next()).getPackageName());
        }
        return hashSet;
    }

    public static long g(List list) {
        Iterator it2 = list.iterator();
        long j = 0;
        while (it2.hasNext()) {
            j += ((AppInfo) it2.next()).getSize();
        }
        return j;
    }

    public static Intent h(Context context, BigDecimal bigDecimal, List list, String str) {
        Intent intent;
        String m = AppUtil.m(bigDecimal);
        Intent intent2 = null;
        try {
            int i = ScanAppJunkFinishActivity.s;
            intent = new Intent(context, ScanAppJunkFinishActivity.class);
        } catch (ClassNotFoundException e) {
            e = e;
        }
        try {
            intent.setFlags(268435456);
            intent.putExtra("arg.junk_size", bigDecimal.longValue() + "");
            intent.putExtra("arg.junk_paths", d03.h(list));
            intent.putExtra("arg.package_name", str);
            intent.putExtra("clean_from", "notification_apk");
            intent.putExtra("title", context.getResources().getString(R$string.clean_outside_dialog_uninstalled_tittle, m));
            intent.putExtra("app_start_pos_new", "notification_residual");
            return intent;
        } catch (ClassNotFoundException e2) {
            e = e2;
            intent2 = intent;
            e.printStackTrace();
            return intent2;
        }
    }

    public static SpannableString i(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF4949")), 0, spannableString.length(), 33);
        return spannableString;
    }

    public static Intent j(Context context, BigDecimal bigDecimal, int i, List list, String str) {
        long longValue;
        String str2 = "";
        Intent intent = null;
        try {
            int i2 = ScanAppJunkFinishActivity.s;
            Intent intent2 = new Intent(context, ScanAppJunkFinishActivity.class);
            try {
                intent2.setFlags(268435456);
                intent2.putExtra("arg.junk_count", i + "");
                if (bigDecimal != null) {
                    str2 = bigDecimal.longValue() + "";
                }
                intent2.putExtra("arg.junk_size", str2);
                if (bigDecimal == null) {
                    longValue = 0;
                } else {
                    longValue = bigDecimal.longValue();
                }
                GlobalConfig.setUninstallJunkSize(longValue);
                intent2.putExtra("arg.junk_paths", d03.h(list));
                intent2.putExtra("arg.package_name", str);
                intent2.putExtra("clean_from", "notification_residual");
                intent2.putExtra("app_start_pos_new", "notification_residual");
                return intent2;
            } catch (ClassNotFoundException e) {
                e = e;
                intent = intent2;
                e.printStackTrace();
                return intent;
            }
        } catch (ClassNotFoundException e2) {
            e = e2;
        }
    }

    public static Intent[] k(String str) {
        Intent a = is0.a.a("notification_residual");
        Intent a2 = sa4.a("notification_residual");
        a2.putExtra(CampaignEx.JSON_KEY_PACKAGE_NAME, str);
        a.putExtra("app_start_pos_new", "notification_residual");
        a2.putExtra("app_start_pos_new", "notification_residual");
        return new Intent[]{a2, a};
    }

    public static boolean l() {
        if (Build.VERSION.SDK_INT >= 22) {
            return AppUtil.V(GlobalConfig.getAppContext());
        }
        return true;
    }

    public static boolean m(long j) {
        if (CleanNotification.CLEAN_JUNK.canNotify() && j > GlobalConfig.getCleanNotifyJunkSizeLimit() && CleanModule.SCAN_JUNK.isCacheValid()) {
            return true;
        }
        return false;
    }

    public static boolean n(long j) {
        if (CleanNotification.CLEAN_LARGE_FILE.canNotify() && j >= di2.k(GlobalConfig.getCleanNotifyLargeFileSizeLimit()) && di2.y(Environment.getDataDirectory().getAbsolutePath()) < di2.k(GlobalConfig.getCleanNotifyLargeFilePhoneStorageSizeLimit()) && o() && CleanModule.SCAN_JUNK.isCacheValid()) {
            return true;
        }
        return false;
    }

    public static boolean o() {
        if (xp0.p() > 0 && xp0.x() + TimeUnit.SECONDS.toMillis(GlobalConfig.getShowLargeFileNotifyInterval()) >= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    public static boolean p() {
        boolean z;
        float c = f46.b().c();
        if (CleanNotification.PHONE_BOOST.canNotify() && c > (GlobalConfig.getNotifyBoosUpShowLimit() * 1.0f) / 100.0f && c - f46.b().d() > (GlobalConfig.getBoosUpMemoryPercentDiff() * 1.0f) / 100.0f && System.currentTimeMillis() - GlobalConfig.getLastBoostUpTime() > TimeUnit.MINUTES.toMillis(br0.d())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f46.b().i(c);
        }
        return z;
    }

    public static boolean q() {
        if (CleanNotification.SELDOM_APP_CLEAN.canNotify() && l() && System.currentTimeMillis() - xp0.m() > AppUtil.J().getEnterAppManagerInterval() * 3600000) {
            return true;
        }
        return false;
    }

    public static void r(String str) {
        ReportPropertyBuilder.e().setEventName("Clean").setAction(str).reportEvent();
    }

    public static void s() {
        Context appContext = GlobalConfig.getAppContext();
        CleanNotification cleanNotification = CleanNotification.PHONE_BOOST;
        PendingIntent b = dr0.b(appContext, cleanNotification);
        Bitmap a = ib8.a(GlobalConfig.getAppContext(), ContextCompat.getDrawable(GlobalConfig.getAppContext(), R$drawable.ic_boost_notify));
        NotificationCompat.e builder = cleanNotification.builder(GlobalConfig.getAppContext());
        int i = R$string.memory_boost_hint1;
        cleanNotification.notify(GlobalConfig.getAppContext(), builder.p(AppUtil.M(i, ((int) ((f46.b().c() * 100.0f) + 0.5d)) + "%")).o(AppUtil.L(R$string.memory_boost_hint2)).x(a).n(b));
        r("boost_notification_show");
    }

    public static void t(long j) {
        Context appContext = GlobalConfig.getAppContext();
        CleanNotification cleanNotification = CleanNotification.CLEAN_JUNK;
        cleanNotification.notify(GlobalConfig.getAppContext(), cleanNotification.builder(GlobalConfig.getAppContext()).p(String.format(AppUtil.L(R$string.junk_info_found), i(lc5.a(j)))).o(AppUtil.L(R$string.clean_notification_junk_hint)).x(ib8.a(GlobalConfig.getAppContext(), ContextCompat.getDrawable(GlobalConfig.getAppContext(), R$drawable.ic_clean_notify))).n(dr0.a(appContext, cleanNotification)));
        r("clean_notification_show");
    }

    public static void u(BigDecimal bigDecimal, String str, String str2, String str3, Context context) {
        ir0.c("apk_notification_show");
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(str2);
        PendingIntent d = yn5.d(GlobalConfig.getAppContext(), 0, h(context, bigDecimal, arrayList, str3), 134217728);
        String string = GlobalConfig.getAppContext().getResources().getString(R$string.clean_notification_apk_tittle, AppUtil.v(bigDecimal.doubleValue()));
        String string2 = GlobalConfig.getAppContext().getResources().getString(R$string.clean_notification_apk_hint);
        CleanNotification cleanNotification = CleanNotification.INSTALL_RESIDUAL;
        cleanNotification.notify(GlobalConfig.getAppContext(), cleanNotification.builder(GlobalConfig.getAppContext()).p(string).o(string2).x(ib8.a(GlobalConfig.getAppContext(), ContextCompat.getDrawable(GlobalConfig.getAppContext(), R$drawable.ic_install_notify))).n(d));
    }

    public static void v(long j) {
        Context appContext = GlobalConfig.getAppContext();
        CleanNotification cleanNotification = CleanNotification.CLEAN_LARGE_FILE;
        cleanNotification.notify(GlobalConfig.getAppContext(), cleanNotification.builder(GlobalConfig.getAppContext()).p(String.format(AppUtil.L(R$string.large_files_found), i(lc5.a(j)))).o(AppUtil.L(R$string.large_files_flash)).x(ib8.a(GlobalConfig.getAppContext(), ContextCompat.getDrawable(GlobalConfig.getAppContext(), com.snaptube.ui.library.R$drawable.ic_largefiles_colored))).n(dr0.b(appContext, cleanNotification)));
        ir0.c("large_files_found_popup_show");
        xp0.F0();
    }

    public static void w(int i, String str) {
        ir0.c("seldom_used_notifcation_show");
        Context appContext = GlobalConfig.getAppContext();
        CleanNotification cleanNotification = CleanNotification.SELDOM_APP_CLEAN;
        cleanNotification.notify(GlobalConfig.getAppContext(), cleanNotification.builder(GlobalConfig.getAppContext()).p(AppUtil.M(R$string.clean_notification_apps_tittle, Integer.valueOf(i), str)).o(AppUtil.L(R$string.clean_notification_apps_hint)).x(ib8.a(GlobalConfig.getAppContext(), ln.b(GlobalConfig.getAppContext(), R$drawable.ic_app_manager))).n(dr0.b(appContext, cleanNotification)));
        xp0.a();
    }

    public static void x(List list) {
        w(list.size(), AppUtil.m(new BigDecimal(g(list))));
        xp0.c0(f(list));
    }

    public static void y(String str) {
        ir0.I("residual_notification_show", str, -1, 0L);
        A(k(str));
    }

    public static void z(BigDecimal bigDecimal, String str, List list, String str2, int i, Context context) {
        long longValue;
        if (bigDecimal == null) {
            longValue = 0;
        } else {
            longValue = bigDecimal.divide(AppUtil.c).longValue();
        }
        ir0.I("residual_notification_show", str2, i, longValue);
        A(new Intent[]{j(context, bigDecimal, i, list, str2)});
        r("clean_notification_show");
    }
}
