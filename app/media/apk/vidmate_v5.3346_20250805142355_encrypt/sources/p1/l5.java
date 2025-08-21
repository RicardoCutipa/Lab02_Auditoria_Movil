package p1;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;
import n1.f8;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class l5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3703a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f3704b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ o4 f3705c;

    public /* synthetic */ l5(o4 o4Var, long j6, int i6) {
        this.f3703a = i6;
        this.f3705c = o4Var;
        this.f3704b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p6 p6Var;
        switch (this.f3703a) {
            case 0:
                e5 e5Var = (e5) this.f3705c;
                long j6 = this.f3704b;
                e5Var.n();
                e5Var.d();
                e5Var.y();
                e5Var.k().f3774n.b("Resetting analytics data (FE)");
                n6 x5 = e5Var.x();
                x5.n();
                q6 q6Var = x5.f3827f;
                q6Var.f3889c.c();
                q6Var.f3887a = 0L;
                q6Var.f3888b = 0L;
                boolean b6 = ((m4) e5Var.f98b).b();
                w3 q6 = e5Var.q();
                q6.f4023k.b(j6);
                if (!TextUtils.isEmpty(q6.q().B.a())) {
                    q6.B.b(null);
                }
                f8.b();
                if (q6.r().x(null, m.f3755w0)) {
                    q6.f4035w.b(0L);
                }
                if (!q6.r().C()) {
                    q6.z(!b6);
                }
                q6.C.b(null);
                q6.D.b(0L);
                q6.E.b(null);
                c6 u5 = e5Var.u();
                u5.n();
                u5.d();
                u5.y();
                e7 B = u5.B(false);
                u5.h();
                u5.w().D();
                u5.a(new z0.k(3, u5, B));
                f8.b();
                if (e5Var.r().x(null, m.f3755w0)) {
                    e5Var.x().e.a();
                }
                e5Var.f3513j = !b6;
                c6 u6 = ((e5) this.f3705c).u();
                AtomicReference atomicReference = new AtomicReference();
                u6.n();
                u6.y();
                u6.a(new t4(u6, atomicReference, u6.B(false), 1));
                return;
            default:
                n6 n6Var = (n6) this.f3705c;
                long j7 = this.f3704b;
                n6Var.n();
                n6Var.B();
                n6Var.k().f3775o.a(Long.valueOf(j7), "Activity resumed, time");
                p.f fVar = n6Var.f3828g;
                ((n6) fVar.f3348c).n();
                if (((n6) fVar.f3348c).r().x(null, m.f3741p0) && (p6Var = (p6) fVar.f3347b) != null) {
                    ((n6) fVar.f3348c).f3826d.removeCallbacks(p6Var);
                }
                if (((n6) fVar.f3348c).r().x(null, m.D0)) {
                    ((n6) fVar.f3348c).q().f4037y.a(false);
                }
                if (n6Var.r().D().booleanValue()) {
                    q6 q6Var2 = n6Var.f3827f;
                    q6Var2.f3890d.n();
                    q6Var2.f3889c.c();
                    q6Var2.f3887a = j7;
                    q6Var2.f3888b = j7;
                }
                r6 r6Var = n6Var.e;
                r6Var.f3900a.n();
                if (((m4) r6Var.f3900a.f98b).b()) {
                    if (!r6Var.f3900a.r().x(null, m.D0)) {
                        r6Var.f3900a.q().f4037y.a(false);
                    }
                    ((u1.a) r6Var.f3900a.j()).getClass();
                    r6Var.b(false, System.currentTimeMillis());
                    return;
                }
                return;
        }
    }
}
