package p1;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class j5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3659a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f3660b = false;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e5 f3661c;

    public j5(e5 e5Var, AtomicReference atomicReference) {
        this.f3661c = e5Var;
        this.f3659a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c6 u5 = this.f3661c.u();
        AtomicReference atomicReference = this.f3659a;
        boolean z5 = this.f3660b;
        u5.n();
        u5.y();
        u5.a(new d6(u5, atomicReference, u5.B(false), z5));
    }
}
