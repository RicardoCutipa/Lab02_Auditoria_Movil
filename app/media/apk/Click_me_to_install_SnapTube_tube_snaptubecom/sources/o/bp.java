package o;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import o.lp2;
/* loaded from: classes4.dex */
public final class bp implements lp2.b {
    public static final bp a = new bp();
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final Runnable c = new Runnable() { // from class: o.ap
        @Override // java.lang.Runnable
        public final void run() {
            bp.d();
        }
    };

    public static final void d() {
        if (g6.e() == null) {
            com.snaptube.premium.minibar.c.k();
        }
    }

    public static final void e() {
        lp2.a aVar = lp2.f;
        Context y = PhoenixApplication.y();
        cr3.e(y, "getAppContext()");
        aVar.a(y).d(a);
        Config.I6(false);
    }

    @Override // o.lp2.b
    public void a() {
        b.removeCallbacks(c);
    }

    @Override // o.lp2.b
    public void b() {
        if (Build.VERSION.SDK_INT >= 26 && wk5.i) {
            if (!vv7.V()) {
                com.snaptube.premium.minibar.c.k();
                return;
            }
            Handler handler = b;
            Runnable runnable = c;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 1500L);
        }
        com.snaptube.premium.minibar.c.k();
    }
}
