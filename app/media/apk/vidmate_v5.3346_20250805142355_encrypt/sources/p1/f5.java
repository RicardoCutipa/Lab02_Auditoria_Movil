package p1;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class f5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3553a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3554b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e5 f3555c;

    public /* synthetic */ f5(e5 e5Var, AtomicReference atomicReference, int i6) {
        this.f3553a = i6;
        this.f3555c = e5Var;
        this.f3554b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3553a) {
            case 0:
                synchronized (this.f3554b) {
                    AtomicReference atomicReference = this.f3554b;
                    o7 r6 = this.f3555c.r();
                    j3 t6 = this.f3555c.t();
                    t6.y();
                    String str = t6.f3641d;
                    r6.getClass();
                    atomicReference.set(Boolean.valueOf(r6.x(str, m.K)));
                    this.f3554b.notify();
                }
                return;
            case 1:
                synchronized (this.f3554b) {
                    AtomicReference atomicReference2 = this.f3554b;
                    o7 r7 = this.f3555c.r();
                    j3 t7 = this.f3555c.t();
                    t7.y();
                    atomicReference2.set(Long.valueOf(r7.s(t7.f3641d, m.M)));
                    this.f3554b.notify();
                }
                return;
            default:
                synchronized (this.f3554b) {
                    AtomicReference atomicReference3 = this.f3554b;
                    o7 r8 = this.f3555c.r();
                    j3 t8 = this.f3555c.t();
                    t8.y();
                    atomicReference3.set(Double.valueOf(r8.v(t8.f3641d, m.O)));
                    this.f3554b.notify();
                }
                return;
        }
    }
}
