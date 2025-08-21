package o;

import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes5.dex */
public final class om6 {
    public static final om6 b = new om6();
    public final AtomicReference a = new AtomicReference();

    public static om6 a() {
        return b;
    }

    public qm6 b() {
        if (this.a.get() == null) {
            f24.a(this.a, null, qm6.a());
        }
        return (qm6) this.a.get();
    }
}
