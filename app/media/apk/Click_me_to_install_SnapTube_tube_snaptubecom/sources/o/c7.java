package o;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.snaptube.ad.tracker.TrackManager;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
/* loaded from: classes3.dex */
public final class c7 extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(Looper looper) {
        super(looper);
        cr3.f(looper, "looper");
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        cr3.f(message, "msg");
        try {
            int i = message.what;
            Activity activity = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ProductionEnv.w("ActivityTracker", "handleMessage: unknown message:" + message);
                        return;
                    }
                    Object obj = message.obj;
                    cr3.d(obj, "null cannot be cast to non-null type com.snaptube.ad.tracker.activity.ActivityTrackModel");
                    a7 a7Var = (a7) obj;
                    WeakReference a = f78.a.a();
                    if (a != null) {
                        activity = (Activity) a.get();
                    }
                    if (activity != null && a7Var.J(activity)) {
                        if (a7Var.o()) {
                            return;
                        }
                        if (!a7Var.q()) {
                            a7Var.H(true);
                            a7Var.D(SystemClock.elapsedRealtime());
                            Message obtain = Message.obtain();
                            cr3.e(obtain, "obtain()");
                            sendMessageDelayed(j78.e(obtain, 3, a7Var), a7Var.h());
                            return;
                        } else if (SystemClock.elapsedRealtime() - a7Var.n() > a7Var.g()) {
                            TrackManager.a.l(a7Var);
                            a7Var.H(false);
                            return;
                        } else {
                            Message obtain2 = Message.obtain();
                            cr3.e(obtain2, "obtain()");
                            sendMessageDelayed(j78.e(obtain2, 3, a7Var), a7Var.h());
                            return;
                        }
                    }
                    a7Var.H(false);
                    a7Var.F(false);
                    Message obtain3 = Message.obtain();
                    cr3.e(obtain3, "obtain()");
                    sendMessage(j78.e(obtain3, 2, a7Var));
                    return;
                }
                Object obj2 = message.obj;
                cr3.d(obj2, "null cannot be cast to non-null type com.snaptube.ad.tracker.activity.ActivityTrackModel");
                a7 a7Var2 = (a7) obj2;
                WeakReference a2 = f78.a.a();
                if (a2 != null) {
                    activity = (Activity) a2.get();
                }
                if (activity != null && a7Var2.J(activity)) {
                    TrackManager.a.b(a7Var2);
                    Message obtain4 = Message.obtain();
                    cr3.e(obtain4, "obtain()");
                    sendMessage(j78.e(obtain4, 3, a7Var2));
                    return;
                }
                Message obtain5 = Message.obtain();
                cr3.e(obtain5, "obtain()");
                sendMessage(j78.e(obtain5, 1, a7Var2));
                return;
            }
            Object obj3 = message.obj;
            cr3.d(obj3, "null cannot be cast to non-null type com.snaptube.ad.tracker.activity.ActivityTrackModel");
            a7 a7Var3 = (a7) obj3;
            if (!a7Var3.r()) {
                return;
            }
            WeakReference a3 = f78.a.a();
            if (a3 != null) {
                activity = (Activity) a3.get();
            }
            if (activity != null && a7Var3.J(activity)) {
                Message obtain6 = Message.obtain();
                cr3.e(obtain6, "obtain()");
                sendMessage(j78.e(obtain6, 2, a7Var3));
                return;
            }
            Message obtain7 = Message.obtain();
            cr3.e(obtain7, "obtain()");
            sendMessageDelayed(j78.e(obtain7, 1, a7Var3), a7Var3.d());
        } catch (Exception e) {
            ProductionEnv.errorLog("ActivityTracker", "handleMessage: error on handle message:" + message, e);
        }
    }
}
