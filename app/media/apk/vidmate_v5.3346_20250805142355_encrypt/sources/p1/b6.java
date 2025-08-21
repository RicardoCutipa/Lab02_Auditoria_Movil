package p1;

import android.os.SystemClock;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class b6 extends f {
    public final /* synthetic */ int e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3455f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b6(Object obj, y4 y4Var, int i6) {
        super(y4Var);
        this.e = i6;
        this.f3455f = obj;
    }

    @Override // p1.f
    public final void a() {
        switch (this.e) {
            case 0:
                c6 c6Var = (c6) this.f3455f;
                c6Var.n();
                if (c6Var.E()) {
                    c6Var.k().f3775o.b("Inactivity, disconnecting from the service");
                    c6Var.G();
                    return;
                }
                return;
            case 1:
                ((c6) this.f3455f).k().f3770j.b("Tasks have been queued for a long time");
                return;
            default:
                q6 q6Var = (q6) this.f3455f;
                q6Var.f3890d.n();
                ((u1.a) q6Var.f3890d.j()).getClass();
                q6Var.a(false, false, SystemClock.elapsedRealtime());
                a u5 = ((m4) q6Var.f3890d.f98b).u();
                ((u1.a) q6Var.f3890d.j()).getClass();
                u5.y(SystemClock.elapsedRealtime());
                return;
        }
    }
}
