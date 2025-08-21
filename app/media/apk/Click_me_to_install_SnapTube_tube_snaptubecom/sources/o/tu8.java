package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import com.snaptube.ad.tracker.TrackManager;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public final class tu8 extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu8(Looper looper) {
        super(looper);
        cr3.f(looper, "looper");
    }

    public final Message a(Message message, int i, Object obj) {
        message.what = i;
        message.obj = obj;
        return message;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        cr3.f(message, "msg");
        try {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ProductionEnv.w("ViewTracker", "handleMessage: unknown message:" + message);
                        return;
                    }
                    Object obj = message.obj;
                    cr3.d(obj, "null cannot be cast to non-null type com.snaptube.ad.tracker.view.ViewTrackModel");
                    ru8 ru8Var = (ru8) obj;
                    View view = (View) ru8Var.I().get();
                    if (view == null) {
                        return;
                    }
                    if (j78.b(view, ru8Var.f())) {
                        if (ru8Var.o()) {
                            return;
                        }
                        if (!ru8Var.q()) {
                            ru8Var.H(true);
                            ru8Var.D(SystemClock.elapsedRealtime());
                            Message obtain = Message.obtain();
                            cr3.e(obtain, "obtain()");
                            sendMessageDelayed(a(obtain, 3, ru8Var), ru8Var.h());
                            return;
                        } else if (SystemClock.elapsedRealtime() - ru8Var.n() > ru8Var.g()) {
                            TrackManager.a.l(ru8Var);
                            ru8Var.H(false);
                            return;
                        } else {
                            Message obtain2 = Message.obtain();
                            cr3.e(obtain2, "obtain()");
                            sendMessageDelayed(a(obtain2, 3, ru8Var), ru8Var.h());
                            return;
                        }
                    }
                    ru8Var.H(false);
                    ru8Var.F(false);
                    Message obtain3 = Message.obtain();
                    cr3.e(obtain3, "obtain()");
                    sendMessage(a(obtain3, 2, ru8Var));
                    return;
                }
                Object obj2 = message.obj;
                cr3.d(obj2, "null cannot be cast to non-null type com.snaptube.ad.tracker.view.ViewTrackModel");
                ru8 ru8Var2 = (ru8) obj2;
                View view2 = (View) ru8Var2.I().get();
                if (view2 == null) {
                    return;
                }
                if (j78.c(view2, 0.0f, 1, null)) {
                    TrackManager.a.b(ru8Var2);
                    if (j78.b(view2, ru8Var2.f())) {
                        Message obtain4 = Message.obtain();
                        cr3.e(obtain4, "obtain()");
                        sendMessage(a(obtain4, 3, ru8Var2));
                        return;
                    }
                    Message obtain5 = Message.obtain();
                    cr3.e(obtain5, "obtain()");
                    sendMessageDelayed(a(obtain5, 2, ru8Var2), ru8Var2.h());
                    return;
                }
                ru8Var2.B(false);
                removeMessages(3, ru8Var2);
                Message obtain6 = Message.obtain();
                cr3.e(obtain6, "obtain()");
                sendMessage(a(obtain6, 1, ru8Var2));
                return;
            }
            Object obj3 = message.obj;
            cr3.d(obj3, "null cannot be cast to non-null type com.snaptube.ad.tracker.view.ViewTrackModel");
            ru8 ru8Var3 = (ru8) obj3;
            View view3 = (View) ru8Var3.I().get();
            if (view3 == null || !view3.getViewTreeObserver().isAlive()) {
                return;
            }
            View view4 = (View) ru8Var3.I().get();
            if (view4 != null && j78.c(view4, 0.0f, 1, null) && ru8Var3.c()) {
                Message obtain7 = Message.obtain();
                cr3.e(obtain7, "obtain()");
                sendMessage(a(obtain7, 2, ru8Var3));
                return;
            }
            Message obtain8 = Message.obtain();
            cr3.e(obtain8, "obtain()");
            sendMessageDelayed(a(obtain8, 1, ru8Var3), ru8Var3.d());
        } catch (Exception e) {
            ProductionEnv.errorLog("ViewTracker", "handleMessage: error on handle message:" + message, e);
        }
    }
}
