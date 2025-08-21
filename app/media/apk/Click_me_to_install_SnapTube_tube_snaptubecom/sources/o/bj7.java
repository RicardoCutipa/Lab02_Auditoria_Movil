package o;

import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.notification.CleanNotification;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public final class bj7 {
    public static final bj7 a = new bj7();
    public static Float b = Float.valueOf(0.1f);
    public static Long c = 0L;

    public final boolean a(long j) {
        boolean z = false;
        if (j <= 0 || !CleanModule.SPECIAL_APP.isCacheValid()) {
            return false;
        }
        float d = d();
        b = Float.valueOf(((float) j) / d);
        c = Long.valueOf(j);
        if (!i(d, j)) {
            return false;
        }
        Float f = b;
        cr3.c(f);
        if (f.floatValue() > GlobalConfig.getNotifyWhatsAppFilePercent()) {
            z = true;
        }
        k(c(), z);
        return true;
    }

    public final String b(float f) {
        String format = new DecimalFormat("0.0").format(f * 100.0d);
        return format + "%";
    }

    public final String c() {
        String str;
        Float f = b;
        cr3.c(f);
        if (f.floatValue() > GlobalConfig.getNotifyWhatsAppFilePercent()) {
            String string = GlobalConfig.getAppContext().getResources().getString(R$string.myfiles_wacleaner_hint1);
            cr3.e(string, "getAppContext().resource….myfiles_wacleaner_hint1)");
            zp7 zp7Var = zp7.a;
            Float f2 = b;
            cr3.c(f2);
            String format = String.format(string, Arrays.copyOf(new Object[]{b(f2.floatValue())}, 1));
            cr3.e(format, "format(...)");
            return format;
        }
        String string2 = GlobalConfig.getAppContext().getResources().getString(R$string.myfiles_wacleaner_hint2);
        cr3.e(string2, "getAppContext().resource….myfiles_wacleaner_hint2)");
        zp7 zp7Var2 = zp7.a;
        Long l = c;
        if (l != null) {
            str = qm.a(l.longValue());
        } else {
            str = null;
        }
        String format2 = String.format(string2, Arrays.copyOf(new Object[]{str}, 1));
        cr3.e(format2, "format(...)");
        return format2;
    }

    public final float d() {
        return (float) vv7.J();
    }

    public final boolean e(float f, long j) {
        if (f == 0.0f || !h("com.whatsapp")) {
            return false;
        }
        if ((((float) j) / f <= GlobalConfig.getNotifyWhatsAppFilePercent() && j <= GlobalConfig.getNotifyWhatsAppFileSize()) || !CleanModule.SPECIAL_APP.isCacheValid()) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        long z = xp0.z();
        long currentTimeMillis = System.currentTimeMillis();
        if (z <= 0 || currentTimeMillis - z >= TimeUnit.DAYS.toMillis(5L)) {
            return false;
        }
        return true;
    }

    public final boolean g() {
        if (!CleanNotification.WHATSAPP_CLEAN.canNotify()) {
            return false;
        }
        if (GlobalConfig.getWhatsAppNotificationShowTime() != 0 && (xp0.z() == 0 || GlobalConfig.getWhatsAppNotificationShowTime() > xp0.z())) {
            return false;
        }
        return true;
    }

    public final boolean h(String str) {
        cr3.f(str, "pkg");
        return h27.k(GlobalConfig.getAppContext(), str);
    }

    public final boolean i(float f, long j) {
        if (g() && e(f, j) && !f()) {
            return true;
        }
        return false;
    }

    public final void j(String str, boolean z) {
        String str2;
        nf3 eventName = ReportPropertyBuilder.e().setEventName("Clean");
        if (z) {
            str2 = "storage_percent";
        } else {
            str2 = "junk_size";
        }
        nf3 action = eventName.setProperty("type", str2).setAction(str);
        ProductionEnv.debugLog("SpecialClean", action.toString());
        action.reportEvent();
    }

    public final void k(String str, boolean z) {
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        CleanNotification cleanNotification = CleanNotification.WHATSAPP_CLEAN;
        PendingIntent b2 = dr0.b(appContext, cleanNotification);
        String string = GlobalConfig.getAppContext().getResources().getString(R$string.wacleaner_notification_hint2);
        cr3.e(string, "getAppContext().resource…eaner_notification_hint2)");
        Context appContext2 = GlobalConfig.getAppContext();
        cr3.e(appContext2, "getAppContext()");
        NotificationCompat.e n = cleanNotification.builder(appContext2).p(str).o(string).x(ib8.a(GlobalConfig.getAppContext(), ContextCompat.getDrawable(GlobalConfig.getAppContext(), R$drawable.ic_clean_whats_app))).n(b2);
        cr3.e(n, "WHATSAPP_CLEAN.builder(G…tentIntent(pendingIntent)");
        Context appContext3 = GlobalConfig.getAppContext();
        cr3.e(appContext3, "getAppContext()");
        cleanNotification.notify(appContext3, n);
        GlobalConfig.setWhatsAppNotificationShowTime(System.currentTimeMillis());
        j("whatsapp_cleaner_notification_show", z);
    }
}
