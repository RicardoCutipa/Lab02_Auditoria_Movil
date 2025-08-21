package n1;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class c2 extends WeakReference<Throwable> {

    /* renamed from: a  reason: collision with root package name */
    public final int f2765a;

    public c2(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.f2765a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == c2.class) {
            if (this == obj) {
                return true;
            }
            c2 c2Var = (c2) obj;
            if (this.f2765a == c2Var.f2765a && get() == c2Var.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2765a;
    }
}
