package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class e6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f3514a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y6 f3515b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e7 f3516c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c6 f3517d;

    public e6(c6 c6Var, boolean z5, y6 y6Var, e7 e7Var) {
        this.f3517d = c6Var;
        this.f3514a = z5;
        this.f3515b = y6Var;
        this.f3516c = e7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y6 y6Var;
        c6 c6Var = this.f3517d;
        e3 e3Var = c6Var.e;
        if (e3Var == null) {
            c6Var.k().f3767g.b("Discarding data. Failed to set user property");
            return;
        }
        if (this.f3514a) {
            y6Var = null;
        } else {
            y6Var = this.f3515b;
        }
        c6Var.C(e3Var, y6Var, this.f3516c);
        this.f3517d.H();
    }
}
