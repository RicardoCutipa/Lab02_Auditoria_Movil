package o;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.dayuwuxian.clean.notification.CleanNotification;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.snaptube.premium.activity.CleanActivity;
import com.snaptube.premium.activity.InsideScanActivity;
/* loaded from: classes2.dex */
public abstract class dr0 {

    /* loaded from: classes2.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CleanNotification.values().length];
            try {
                iArr[CleanNotification.CHARGING_BATTERY_SAVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CleanNotification.CLEAN_JUNK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CleanNotification.PHONE_BOOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CleanNotification.BATTERY_DRAINING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CleanNotification.APP_MANAGER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CleanNotification.SELDOM_APP_CLEAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CleanNotification.WHATSAPP_CLEAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CleanNotification.CLEAN_LARGE_FILE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    public static final PendingIntent a(Context context, CleanNotification cleanNotification) {
        cr3.f(context, "context");
        cr3.f(cleanNotification, "notification");
        int i = InsideScanActivity.v;
        Intent intent = new Intent(context, InsideScanActivity.class);
        intent.putExtra("clean_from", d(cleanNotification));
        intent.setPackage(context.getPackageName());
        intent.putExtra("fragment_name", c(cleanNotification));
        intent.putExtra("is_back_to_business_home", true);
        intent.putExtra("is_from_notify", true);
        intent.putExtra("app_start_pos_new", e(cleanNotification));
        return yn5.d(context, cleanNotification.getNotificationId(), intent, 134217728);
    }

    public static final PendingIntent b(Context context, CleanNotification cleanNotification) {
        cr3.f(context, "context");
        cr3.f(cleanNotification, "notification");
        int i = CleanActivity.u;
        Intent intent = new Intent(context, CleanActivity.class);
        intent.putExtra("clean_from", d(cleanNotification));
        intent.setPackage(context.getPackageName());
        intent.putExtra("fragment_name", c(cleanNotification));
        intent.putExtra("is_back_to_business_home", true);
        intent.putExtra("is_from_notify", true);
        intent.putExtra("app_start_pos_new", e(cleanNotification));
        return yn5.d(context, cleanNotification.getNotificationId(), intent, 134217728);
    }

    public static final String c(CleanNotification cleanNotification) {
        cr3.f(cleanNotification, "notification");
        switch (a.a[cleanNotification.ordinal()]) {
            case 1:
            case 4:
                return "BatteryListOrEnd";
            case 2:
                String str = CleanBaseActivity.d;
                cr3.e(str, "TARGET_SCAN");
                return str;
            case 3:
                String str2 = CleanBaseActivity.f;
                cr3.e(str2, "TARGET_BOOST");
                return str2;
            case 5:
                String str3 = CleanBaseActivity.h;
                cr3.e(str3, "TARGET_APP_MANAGER");
                return str3;
            case 6:
                String str4 = CleanBaseActivity.h;
                cr3.e(str4, "TARGET_APP_MANAGER");
                return str4;
            case 7:
                return "WhatsAppListOrEnd";
            case 8:
                String str5 = CleanBaseActivity.k;
                cr3.e(str5, "TARGET_LARGE_FILES");
                return str5;
            default:
                return "";
        }
    }

    public static final String d(CleanNotification cleanNotification) {
        cr3.f(cleanNotification, "notification");
        switch (a.a[cleanNotification.ordinal()]) {
            case 1:
                return "recharge_notification_entrance";
            case 2:
                return "clean_from_notify";
            case 3:
                return "boost_from_notify";
            case 4:
                return "run_out_notification_entrance";
            case 5:
                return "app_manager_notification_entrance";
            case 6:
                return "low_frequency_notification_entrance";
            case 7:
                return "notification";
            case 8:
                return "large_files_found_notification_entrance";
            default:
                return "";
        }
    }

    public static final String e(CleanNotification cleanNotification) {
        cr3.f(cleanNotification, "notification");
        switch (a.a[cleanNotification.ordinal()]) {
            case 1:
                return "notification_battery_saver_recharge";
            case 2:
                return "notification_clean";
            case 3:
                return "notification_boost";
            case 4:
                return "notification_battery_saver_run_out";
            case 5:
                return "notification_app_manager";
            case 6:
                return "notification_seldom_used";
            case 7:
                return "notification_whatsapp_cleaner";
            case 8:
                return "notification_large_files";
            default:
                return "notification_clean_default";
        }
    }
}
