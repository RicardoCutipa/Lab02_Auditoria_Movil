package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class h6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f3608a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n7 f3609b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e7 f3610c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c6 f3611d;

    public h6(c6 c6Var, boolean z5, n7 n7Var, e7 e7Var, n7 n7Var2) {
        this.f3611d = c6Var;
        this.f3608a = z5;
        this.f3609b = n7Var;
        this.f3610c = e7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n7 n7Var;
        c6 c6Var = this.f3611d;
        e3 e3Var = c6Var.e;
        if (e3Var == null) {
            c6Var.k().f3767g.b("Discarding data. Failed to send conditional user property to service");
            return;
        }
        if (this.f3608a) {
            n7Var = null;
        } else {
            n7Var = this.f3609b;
        }
        c6Var.C(e3Var, n7Var, this.f3610c);
        this.f3611d.H();
    }
}
