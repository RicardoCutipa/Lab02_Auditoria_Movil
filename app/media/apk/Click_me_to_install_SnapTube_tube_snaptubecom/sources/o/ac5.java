package o;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import androidx.core.app.NotificationCompat;
import com.snaptube.premium.notification.NotificationTimeoutReceiver;
import com.snaptube.premium.notification.STNotification;
import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class ac5 {
    public static boolean a() {
        long j = c(GlobalConfig.getAppContext()).getLong("key_toolbar_close_time", 0L);
        long millis = TimeUnit.MINUTES.toMillis(GlobalConfig.getFcmToolbarShowInterval());
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis <= millis && currentTimeMillis >= 0) {
            return false;
        }
        return true;
    }

    public static String b(String str) {
        if ("A_Channel_Id_Download_Progress".equals(str)) {
            return "setting_enable_download_channel";
        }
        return "setting_channel_enabled_" + str;
    }

    public static SharedPreferences c(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static int d() {
        return c(GlobalConfig.getAppContext()).getInt("key_toolbar_turn_off_count", 0);
    }

    public static boolean e(Context context, String str, boolean z) {
        return c(context).getBoolean(b(str), z);
    }

    public static boolean f(String str) {
        return e(GlobalConfig.getAppContext(), str, true);
    }

    public static boolean g() {
        return pb5.a();
    }

    public static boolean h() {
        return pb5.c();
    }

    public static boolean i() {
        return pb5.b();
    }

    public static boolean j() {
        return pb5.d();
    }

    public static boolean k(Context context) {
        if (m() && l(context) && GlobalConfig.isToolbarNotificationEnabled()) {
            return true;
        }
        return false;
    }

    public static boolean l(Context context) {
        boolean isToolbarNotificationDefaultShow;
        if (vv7.F().getInt("install_version_code", -1) != vv7.P(context)) {
            isToolbarNotificationDefaultShow = true;
        } else {
            isToolbarNotificationDefaultShow = GlobalConfig.isToolbarNotificationDefaultShow();
        }
        boolean e = e(context, "Channel_Id_Tools_Bar", isToolbarNotificationDefaultShow);
        n(context, "Channel_Id_Tools_Bar", e);
        return e;
    }

    public static boolean m() {
        return STNotification.TOOLS_BAR.isChannelEnabled();
    }

    public static void n(Context context, String str, boolean z) {
        c(context).edit().putBoolean(b(str), z).apply();
    }

    public static void o(Context context, NotificationCompat.e eVar, int i, long j) {
        eVar.K(j);
        if (Build.VERSION.SDK_INT >= 26) {
            return;
        }
        Intent intent = new Intent(context, NotificationTimeoutReceiver.class);
        intent.setAction("com.snaptube.premium.NOTIFICATION_TIMEOUT");
        intent.putExtra("notification_id", i);
        ((AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)).setExact(3, SystemClock.elapsedRealtime() + j, yn5.f(context, i, intent, 134217728));
    }

    public static void p() {
        c(GlobalConfig.getAppContext()).edit().putLong("key_toolbar_close_time", System.currentTimeMillis()).apply();
    }

    public static void q() {
        int d = d();
        if (d < 2) {
            c(GlobalConfig.getAppContext()).edit().putInt("key_toolbar_turn_off_count", d + 1).apply();
        }
    }
}
