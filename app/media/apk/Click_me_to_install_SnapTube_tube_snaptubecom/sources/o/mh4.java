package o;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes5.dex */
public abstract class mh4 implements qr7 {
    public final AtomicBoolean a = new AtomicBoolean();

    /* loaded from: classes5.dex */
    public class a implements v3 {
        public a() {
        }

        @Override // o.v3
        public void call() {
            mh4.this.a();
        }
    }

    public abstract void a();

    @Override // o.qr7
    public final boolean isUnsubscribed() {
        return this.a.get();
    }

    @Override // o.qr7
    public final void unsubscribe() {
        if (this.a.compareAndSet(false, true)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                a();
            } else {
                yh.c().a().b(new a());
            }
        }
    }
}
