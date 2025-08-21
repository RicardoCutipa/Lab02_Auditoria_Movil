package o;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.util.ProductionEnv;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes3.dex */
public final class b7 {
    public static final b7 a = new b7();
    public static final c7 b;
    public static final Set c;

    static {
        HandlerThread handlerThread = new HandlerThread("activity_tracker_thread");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        cr3.e(looper, "HandlerThread(IMPRESSION….apply { start() }.looper");
        b = new c7(looper);
        c = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public final void a(a7 a7Var) {
        c7 c7Var = b;
        c7Var.removeMessages(1, a7Var);
        c7Var.removeMessages(2, a7Var);
        c7Var.removeMessages(3, a7Var);
        a7Var.F(false);
        a7Var.B(false);
        a7Var.z(false);
        a7Var.E(false);
        c.remove(a7Var);
    }

    public final void b(a7 a7Var) {
        cr3.f(a7Var, GuardianManager.MODEL);
        ProductionEnv.i("ActivityTracker", "startTrackingImpression");
        Set set = c;
        if (set.contains(a7Var) && a7Var.r()) {
            return;
        }
        a(a7Var);
        set.add(a7Var);
        a7Var.E(true);
        d(a7Var);
    }

    public final void c(a7 a7Var) {
        cr3.f(a7Var, GuardianManager.MODEL);
        a(a7Var);
    }

    public final void d(a7 a7Var) {
        c7 c7Var = b;
        Message obtain = Message.obtain();
        cr3.e(obtain, "obtain()");
        c7Var.sendMessage(j78.e(obtain, 1, a7Var));
    }
}
