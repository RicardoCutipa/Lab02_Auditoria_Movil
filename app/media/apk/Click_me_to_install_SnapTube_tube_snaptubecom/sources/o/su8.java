package o;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes3.dex */
public final class su8 {
    public static final su8 a = new su8();
    public static final Handler b;
    public static final tu8 c;
    public static final Set d;

    /* loaded from: classes3.dex */
    public static final class a implements Runnable {
        public final /* synthetic */ ru8 a;

        public a(ru8 ru8Var) {
            this.a = ru8Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            if (!this.a.r() || (view = (View) this.a.I().get()) == null) {
                return;
            }
            try {
                if (view.getViewTreeObserver().isAlive()) {
                    su8.a.c(this.a);
                } else {
                    su8.b.postDelayed(this, this.a.d());
                }
            } catch (Exception e) {
                ProductionEnv.errorLog("ViewTracker", "waitForTreeObserverAlive: failed", e);
            }
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("view_tracker_thread");
        handlerThread.start();
        b = new Handler(handlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("view_tracker_thread");
        handlerThread2.start();
        Looper looper = handlerThread2.getLooper();
        cr3.e(looper, "HandlerThread(IMPRESSION….apply { start() }.looper");
        c = new tu8(looper);
        d = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public final boolean c(ru8 ru8Var) {
        tu8 tu8Var = c;
        Message obtain = Message.obtain(tu8Var);
        obtain.what = 1;
        obtain.obj = ru8Var;
        return tu8Var.sendMessage(obtain);
    }

    public final void d(ru8 ru8Var) {
        tu8 tu8Var = c;
        tu8Var.removeMessages(1, ru8Var);
        tu8Var.removeMessages(2, ru8Var);
        tu8Var.removeMessages(3, ru8Var);
        ru8Var.F(false);
        ru8Var.B(false);
        ru8Var.z(false);
        ru8Var.E(false);
        d.remove(ru8Var);
    }

    public final void e(View view, ru8 ru8Var) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(ru8Var, GuardianManager.MODEL);
        ProductionEnv.i("ViewTracker", "startTrackingImpression");
        Set<ru8> set = d;
        if (set.contains(ru8Var) && ru8Var.J() && cr3.a(ru8Var.I().get(), view) && ru8Var.r()) {
            return;
        }
        cr3.e(set, "trackingModelSet");
        for (ru8 ru8Var2 : set) {
            if (cr3.a(ru8Var2, ru8Var) || cr3.a(ru8Var2.I().get(), view)) {
                su8 su8Var = a;
                cr3.e(ru8Var2, "it");
                su8Var.d(ru8Var2);
            }
        }
        ru8Var.K(new WeakReference(view));
        d.add(ru8Var);
        ru8Var.E(true);
        g(ru8Var);
    }

    public final void f(ru8 ru8Var) {
        cr3.f(ru8Var, GuardianManager.MODEL);
        d(ru8Var);
    }

    public final void g(ru8 ru8Var) {
        ViewTreeObserver viewTreeObserver;
        View view = (View) ru8Var.I().get();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            c(ru8Var);
        } else {
            b.post(new a(ru8Var));
        }
    }
}
