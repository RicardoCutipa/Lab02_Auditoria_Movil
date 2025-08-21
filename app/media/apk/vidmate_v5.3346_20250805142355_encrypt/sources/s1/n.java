package s1;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class n<TResult> implements r<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f4379a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4380b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    public b f4381c;

    public n(Executor executor, b bVar) {
        this.f4379a = executor;
        this.f4381c = bVar;
    }

    @Override // s1.r
    public final void a(h<TResult> hVar) {
        if (hVar.l()) {
            synchronized (this.f4380b) {
                if (this.f4381c == null) {
                    return;
                }
                this.f4379a.execute(new z0.j(4, this));
            }
        }
    }
}
