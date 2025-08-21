package s1;

import java.util.ArrayDeque;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class s<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4391a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    public ArrayDeque f4392b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    public boolean f4393c;

    public final void a(h<TResult> hVar) {
        r rVar;
        synchronized (this.f4391a) {
            if (this.f4392b != null && !this.f4393c) {
                this.f4393c = true;
                while (true) {
                    synchronized (this.f4391a) {
                        rVar = (r) this.f4392b.poll();
                        if (rVar == null) {
                            this.f4393c = false;
                            return;
                        }
                    }
                    rVar.a(hVar);
                }
            }
        }
    }

    public final void b(r<TResult> rVar) {
        synchronized (this.f4391a) {
            if (this.f4392b == null) {
                this.f4392b = new ArrayDeque();
            }
            this.f4392b.add(rVar);
        }
    }
}
