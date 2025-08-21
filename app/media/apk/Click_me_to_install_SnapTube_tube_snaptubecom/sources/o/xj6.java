package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
/* loaded from: classes.dex */
public class xj6 {
    public boolean a;
    public final Handler b = new Handler(Looper.getMainLooper(), new a());

    /* loaded from: classes.dex */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((jj6) message.obj).c();
                return true;
            }
            return false;
        }
    }

    public synchronized void a(jj6 jj6Var, boolean z) {
        try {
            if (!this.a && !z) {
                this.a = true;
                jj6Var.c();
                this.a = false;
            }
            this.b.obtainMessage(1, jj6Var).sendToTarget();
        } catch (Throwable th) {
            throw th;
        }
    }
}
