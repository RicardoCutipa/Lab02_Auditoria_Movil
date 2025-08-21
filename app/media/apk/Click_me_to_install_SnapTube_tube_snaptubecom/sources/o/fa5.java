package o;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.util.ProductionEnv;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
/* loaded from: classes4.dex */
public final class fa5 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(Context context) {
            cr3.f(context, "context");
            try {
                return NotificationManagerCompat.from(context).areNotificationsEnabled();
            } catch (Exception unused) {
                return false;
            }
        }

        public final boolean b(Context context, String str) {
            Object systemService;
            NotificationChannel notificationChannel;
            cr3.f(context, "context");
            cr3.f(str, "channelId");
            if (Build.VERSION.SDK_INT >= 26) {
                systemService = context.getSystemService(NotificationManager.class);
                notificationChannel = ((NotificationManager) systemService).getNotificationChannel(str);
                if (notificationChannel != null) {
                    return true;
                }
                return false;
            }
            return true;
        }

        public final boolean c(Context context, STNotification sTNotification) {
            cr3.f(context, "context");
            cr3.f(sTNotification, "stNotification");
            if (!a(context) || !g(context)) {
                return false;
            }
            return e(context, sTNotification);
        }

        public final boolean d(Context context, String str) {
            cr3.f(context, "context");
            cr3.f(str, "channelId");
            STNotification a = STNotification.Companion.a(str);
            if (a != null) {
                return fa5.a.c(context, a);
            }
            return false;
        }

        public final boolean e(Context context, STNotification sTNotification) {
            cr3.f(context, "context");
            cr3.f(sTNotification, "stNotification");
            return f(context, sTNotification.getChannelId());
        }

        public final boolean f(Context context, String str) {
            int importance;
            cr3.f(context, "context");
            cr3.f(str, "channelId");
            if (Build.VERSION.SDK_INT < 26) {
                return true;
            }
            NotificationChannel notificationChannel = NotificationManagerCompat.from(context).getNotificationChannel(str);
            if (notificationChannel != null) {
                importance = notificationChannel.getImportance();
                if (importance > 0) {
                    return true;
                }
            } else if (!p75.a.d(str)) {
                return true;
            }
            return false;
        }

        public final boolean g(Context context) {
            NotificationChannelGroup notificationChannelGroup;
            boolean isBlocked;
            cr3.f(context, "context");
            try {
                notificationChannelGroup = NotificationManagerCompat.from(context).getNotificationChannelGroup(SnaptubeNativeAdModel.NETWORK_NAME);
            } catch (NullPointerException e) {
                ProductionEnv.throwExceptForDebugging("SystemInvokeException", e);
                notificationChannelGroup = null;
            }
            if (Build.VERSION.SDK_INT < 28) {
                return true;
            }
            boolean z = false;
            if (notificationChannelGroup != null) {
                isBlocked = notificationChannelGroup.isBlocked();
                if (isBlocked) {
                    z = true;
                }
            }
            return !z;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final boolean a(Context context, String str) {
        return a.d(context, str);
    }

    public static final boolean b(Context context, String str) {
        return a.f(context, str);
    }

    public static final boolean c(Context context) {
        return a.g(context);
    }
}
