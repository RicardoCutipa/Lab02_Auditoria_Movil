package p1;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class m5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3801a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3802b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e5 f3803c;

    public /* synthetic */ m5(e5 e5Var, AtomicReference atomicReference, int i6) {
        this.f3801a = i6;
        this.f3803c = e5Var;
        this.f3802b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String a6;
        switch (this.f3801a) {
            case 0:
                synchronized (this.f3802b) {
                    AtomicReference atomicReference = this.f3802b;
                    o7 r6 = this.f3803c.r();
                    j3 t6 = this.f3803c.t();
                    t6.y();
                    String str = t6.f3641d;
                    r6.getClass();
                    f3<String> f3Var = m.L;
                    if (str == null) {
                        a6 = f3Var.a(null);
                    } else {
                        a6 = f3Var.a(r6.f3856d.g(str, f3Var.f3547a));
                    }
                    atomicReference.set(a6);
                    this.f3802b.notify();
                }
                return;
            default:
                synchronized (this.f3802b) {
                    AtomicReference atomicReference2 = this.f3802b;
                    o7 r7 = this.f3803c.r();
                    j3 t7 = this.f3803c.t();
                    t7.y();
                    atomicReference2.set(Integer.valueOf(r7.u(t7.f3641d, m.N)));
                    this.f3802b.notify();
                }
                return;
        }
    }
}
