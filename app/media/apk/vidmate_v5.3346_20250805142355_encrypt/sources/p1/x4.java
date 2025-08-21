package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public abstract class x4 extends a2.c {

    /* renamed from: c  reason: collision with root package name */
    public boolean f4054c;

    public x4(m4 m4Var) {
        super(m4Var);
        ((m4) this.f98b).D++;
    }

    public final void s() {
        if (this.f4054c) {
            return;
        }
        throw new IllegalStateException("Not initialized");
    }

    public final void t() {
        if (!this.f4054c) {
            if (!u()) {
                ((m4) this.f98b).E.incrementAndGet();
                this.f4054c = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract boolean u();
}
