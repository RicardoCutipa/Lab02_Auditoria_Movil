package s1;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class o<TResult> implements r<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f4382a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4383b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    public c<TResult> f4384c;

    public o(Executor executor, c<TResult> cVar) {
        this.f4382a = executor;
        this.f4384c = cVar;
    }

    @Override // s1.r
    public final void a(h<TResult> hVar) {
        synchronized (this.f4383b) {
            if (this.f4384c == null) {
                return;
            }
            this.f4382a.execute(new z0.k(8, this, hVar));
        }
    }
}
