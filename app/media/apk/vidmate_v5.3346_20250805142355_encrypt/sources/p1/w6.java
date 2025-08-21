package p1;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public abstract class w6 extends a2.c {

    /* renamed from: c  reason: collision with root package name */
    public final v6 f4045c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4046d;

    public w6(v6 v6Var) {
        super(v6Var.f3994i);
        this.f4045c = v6Var;
        v6Var.f3999n++;
    }

    public final void s() {
        if (this.f4046d) {
            return;
        }
        throw new IllegalStateException("Not initialized");
    }

    public final void t() {
        if (!this.f4046d) {
            u();
            this.f4045c.f4000o++;
            this.f4046d = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract boolean u();

    public final z6 v() {
        return this.f4045c.F();
    }

    public final d w() {
        return this.f4045c.D();
    }
}
