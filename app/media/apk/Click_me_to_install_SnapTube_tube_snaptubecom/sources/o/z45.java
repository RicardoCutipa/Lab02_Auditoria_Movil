package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public abstract class z45 extends Handler {
    public final WeakReference a;

    public z45(Object obj, Looper looper) {
        super(looper);
        this.a = new WeakReference(obj);
    }

    public abstract void a(Object obj, Message message);

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object obj = this.a.get();
        if (obj == null) {
            return;
        }
        a(obj, message);
    }
}
