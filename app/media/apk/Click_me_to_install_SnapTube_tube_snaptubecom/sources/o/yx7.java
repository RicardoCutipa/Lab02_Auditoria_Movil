package o;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
/* loaded from: classes4.dex */
public final class yx7 {
    public static final yx7 a = new yx7();
    public static boolean b;
    public static Handler c;
    public static rx.d d;
    public static iu6 e;

    public static final void a(Runnable runnable) {
        cr3.f(runnable, "runnable");
        if (c()) {
            runnable.run();
        } else {
            a.b().post(runnable);
        }
    }

    public static final boolean c() {
        return cr3.a(Looper.myLooper(), a.b().getLooper());
    }

    public static final Looper d() {
        Looper looper = a.b().getLooper();
        cr3.e(looper, "handler.looper");
        return looper;
    }

    public static final void f(Handler.Callback callback) {
        cr3.f(callback, "callback");
        if (b) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("task_manager");
        handlerThread.start();
        yx7 yx7Var = a;
        yx7Var.e(new Handler(handlerThread.getLooper(), callback));
        rx.d a2 = yh.a(yx7Var.b().getLooper());
        cr3.e(a2, "from(handler.looper)");
        d = a2;
        iu6 a3 = xh.a(yx7Var.b().getLooper());
        cr3.e(a3, "from(handler.looper)");
        e = a3;
        b = true;
    }

    public final Handler b() {
        Handler handler = c;
        if (handler != null) {
            return handler;
        }
        cr3.w("handler");
        return null;
    }

    public final void e(Handler handler) {
        cr3.f(handler, "<set-?>");
        c = handler;
    }
}
