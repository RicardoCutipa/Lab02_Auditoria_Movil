package o;

import android.content.Context;
import com.snaptube.premium.clean.ToolNotificationHelper;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public final class u48 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context) {
            cr3.f(context, "context");
            if (GlobalConfig.isFcmToolNotificationEnable()) {
                ToolNotificationHelper.a.q();
            }
            NotificationToolBarHelper.Companion companion = NotificationToolBarHelper.a;
            if (!companion.I() && ac5.a()) {
                if (ai.b()) {
                    companion.Q(context);
                } else {
                    companion.X(context, true);
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void a(Context context) {
        a.a(context);
    }
}
