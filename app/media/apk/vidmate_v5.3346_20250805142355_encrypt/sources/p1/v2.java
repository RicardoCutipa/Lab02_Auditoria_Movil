package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class v2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f3972b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u1 f3973c;

    public /* synthetic */ v2(u1 u1Var, long j6, int i6) {
        this.f3971a = i6;
        this.f3973c = u1Var;
        this.f3972b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3971a) {
            case 0:
                ((a) this.f3973c).C(this.f3972b);
                return;
            default:
                n6 n6Var = (n6) this.f3973c;
                long j6 = this.f3972b;
                n6Var.n();
                n6Var.B();
                n6Var.k().f3775o.a(Long.valueOf(j6), "Activity paused, time");
                p.f fVar = n6Var.f3828g;
                if (((n6) fVar.f3348c).r().x(null, m.f3741p0)) {
                    ((u1.a) ((n6) fVar.f3348c).j()).getClass();
                    p6 p6Var = new p6(fVar, System.currentTimeMillis(), j6);
                    fVar.f3347b = p6Var;
                    ((n6) fVar.f3348c).f3826d.postDelayed(p6Var, 2000L);
                }
                if (n6Var.r().D().booleanValue()) {
                    n6Var.f3827f.f3889c.c();
                }
                r6 r6Var = n6Var.e;
                if (!r6Var.f3900a.r().x(null, m.D0)) {
                    r6Var.f3900a.q().f4037y.a(true);
                    return;
                }
                return;
        }
    }
}
