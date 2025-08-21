package o;

import android.content.Context;
import com.snaptube.NotificationChannelManager;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
/* loaded from: classes4.dex */
public final class c85 {
    public static final c85 a = new c85();

    public static final void d(Context context) {
        NotificationChannelManager notificationChannelManager = NotificationChannelManager.a;
        cr3.e(context, "context");
        notificationChannelManager.b(context);
    }

    public final void b() {
        if (GlobalConfig.c.a() < 0) {
            c();
            GlobalConfig.c.c(0);
        }
    }

    public final void c() {
        final Context appContext = GlobalConfig.getAppContext();
        p75.a.g();
        ThreadPool.a(new Runnable() { // from class: o.b85
            @Override // java.lang.Runnable
            public final void run() {
                c85.d(appContext);
            }
        });
    }
}
