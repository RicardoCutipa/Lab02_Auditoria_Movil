package o;

import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
/* loaded from: classes4.dex */
public abstract class ts {
    public static boolean a = false;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            pf7.b().d("initApplication");
            bh5.i().j(PhoenixApplication.y());
            zf6.e();
            Config.X4();
            yn7.a();
            if (Config.V() == 0) {
                Config.A5(System.currentTimeMillis());
            }
        }
    }

    public static synchronized void a() {
        synchronized (ts.class) {
            if (a) {
                return;
            }
            a = true;
            o18.h(new a());
        }
    }
}
