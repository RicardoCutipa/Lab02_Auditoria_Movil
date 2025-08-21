package o;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public class wc6 implements uu7 {
    public Context a;
    public NotificationManager b;

    public wc6(Context context) {
        this.a = context;
    }

    @Override // o.uu7
    public void a(int i) {
        try {
            if (this.b == null) {
                this.b = (NotificationManager) this.a.getSystemService("notification");
            }
            this.b.cancel(i);
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    @Override // o.uu7
    public void b(int i, Notification notification) {
        try {
            com.snaptube.premium.notification.a.a.d(i, notification);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", e);
        }
    }
}
