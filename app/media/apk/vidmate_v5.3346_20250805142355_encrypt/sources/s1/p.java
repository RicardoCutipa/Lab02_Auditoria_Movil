package s1;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class p<TResult> implements r<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f4385a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4386b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    public d f4387c;

    public p(Executor executor, d dVar) {
        this.f4385a = executor;
        this.f4387c = dVar;
    }

    @Override // s1.r
    public final void a(h<TResult> hVar) {
        if (!hVar.n() && !hVar.l()) {
            synchronized (this.f4386b) {
                if (this.f4387c == null) {
                    return;
                }
                this.f4385a.execute(new r0.e(this, hVar, 8));
            }
        }
    }
}
