package o;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes5.dex */
public final class yh {
    public static final AtomicReference b = new AtomicReference();
    public final rx.d a;

    public yh() {
        rx.d b2 = om6.a().b().b();
        if (b2 != null) {
            this.a = b2;
        } else {
            this.a = new ic4(Looper.getMainLooper());
        }
    }

    public static rx.d a(Looper looper) {
        if (looper != null) {
            return new ic4(looper);
        }
        throw new NullPointerException("looper == null");
    }

    public static yh b() {
        AtomicReference atomicReference;
        yh yhVar;
        do {
            atomicReference = b;
            yh yhVar2 = (yh) atomicReference.get();
            if (yhVar2 != null) {
                return yhVar2;
            }
            yhVar = new yh();
        } while (!f24.a(atomicReference, null, yhVar));
        return yhVar;
    }

    public static rx.d c() {
        return b().a;
    }
}
