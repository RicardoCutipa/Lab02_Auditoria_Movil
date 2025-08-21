package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class i6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f3631a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f3632b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e7 f3633c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c6 f3634d;

    public i6(c6 c6Var, boolean z5, k kVar, e7 e7Var, String str) {
        this.f3634d = c6Var;
        this.f3631a = z5;
        this.f3632b = kVar;
        this.f3633c = e7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar;
        c6 c6Var = this.f3634d;
        e3 e3Var = c6Var.e;
        if (e3Var == null) {
            c6Var.k().f3767g.b("Discarding data. Failed to send event to service");
            return;
        }
        if (this.f3631a) {
            kVar = null;
        } else {
            kVar = this.f3632b;
        }
        c6Var.C(e3Var, kVar, this.f3633c);
        this.f3634d.H();
    }
}
