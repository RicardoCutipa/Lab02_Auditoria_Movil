package m1;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class h extends WeakReference<Throwable> {

    /* renamed from: a  reason: collision with root package name */
    public final int f2475a;

    public h(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.f2475a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == h.class) {
            if (this == obj) {
                return true;
            }
            h hVar = (h) obj;
            if (this.f2475a == hVar.f2475a && get() == hVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2475a;
    }
}
