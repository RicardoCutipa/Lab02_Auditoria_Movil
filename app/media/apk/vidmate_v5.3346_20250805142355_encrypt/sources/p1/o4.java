package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public abstract class o4 extends u1 {

    /* renamed from: c  reason: collision with root package name */
    public boolean f3849c;

    public o4(m4 m4Var) {
        super(m4Var);
        ((m4) this.f98b).D++;
    }

    public abstract boolean A();

    public final void y() {
        if (this.f3849c) {
            return;
        }
        throw new IllegalStateException("Not initialized");
    }

    public final void z() {
        if (!this.f3849c) {
            if (!A()) {
                ((m4) this.f98b).E.incrementAndGet();
                this.f3849c = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }
}
