package s1;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class q<TResult> implements r<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f4388a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4389b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    public e<? super TResult> f4390c;

    public q(Executor executor, e<? super TResult> eVar) {
        this.f4388a = executor;
        this.f4390c = eVar;
    }

    @Override // s1.r
    public final void a(h<TResult> hVar) {
        if (hVar.n()) {
            synchronized (this.f4389b) {
                if (this.f4390c == null) {
                    return;
                }
                this.f4388a.execute(new z0.k(9, this, hVar));
            }
        }
    }
}
