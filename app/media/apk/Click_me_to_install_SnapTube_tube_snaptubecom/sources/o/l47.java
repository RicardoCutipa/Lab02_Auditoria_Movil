package o;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class l47 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(String str) {
            ProductionEnv.d("ServiceHelper", str);
            p71.e("service:", str);
        }

        public final boolean b(Service service, int i, Notification notification) {
            String str;
            cr3.f(service, NotificationCompat.CATEGORY_SERVICE);
            if (Build.VERSION.SDK_INT >= 26) {
                String simpleName = service.getClass().getSimpleName();
                if (notification != null) {
                    str = notification.getChannelId();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "channel id empty";
                }
                a("startForeground: " + simpleName + " " + i + " " + str);
            }
            try {
                service.startForeground(i, notification);
                return true;
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("StartServiceException", e);
                return false;
            }
        }

        public final void c(Context context, Intent intent) {
            cr3.f(context, "context");
            cr3.f(intent, NotificationCompat.CATEGORY_SERVICE);
            String str = "startForegroundService intent: " + intent.toUri(1);
            if (str == null) {
                str = "empty";
            }
            a(str);
            ContextCompat.startForegroundService(context, intent);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final boolean a(Service service, int i, Notification notification) {
        return a.b(service, i, notification);
    }

    public static final void b(Context context, Intent intent) {
        a.c(context, intent);
    }
}
