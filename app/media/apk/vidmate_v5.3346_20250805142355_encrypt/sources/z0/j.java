package z0;

import android.os.Bundle;
import p1.c6;
import p1.l6;
import p1.n6;
import p1.p6;
import s1.n;
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4834a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4835b;

    public /* synthetic */ j(int i6, Object obj) {
        this.f4834a = i6;
        this.f4835b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4834a) {
            case 0:
                ((i) this.f4835b).getClass();
                new x0.b(4);
                throw null;
            case 1:
                c6 c6Var = ((l6) this.f4835b).f3708c;
                c6Var.e = null;
                c6Var.J();
                return;
            case 2:
                p6 p6Var = (p6) this.f4835b;
                p.f fVar = p6Var.f3876c;
                long j6 = p6Var.f3874a;
                long j7 = p6Var.f3875b;
                ((n6) fVar.f3348c).n();
                ((n6) fVar.f3348c).k().f3774n.b("Application going to the background");
                if (((n6) fVar.f3348c).r().x(null, p1.m.D0)) {
                    ((n6) fVar.f3348c).q().f4037y.a(true);
                }
                if (!((n6) fVar.f3348c).r().D().booleanValue()) {
                    ((n6) fVar.f3348c).f3827f.f3889c.c();
                    ((n6) fVar.f3348c).f3827f.a(false, false, j7);
                }
                ((n6) fVar.f3348c).s().J(j6, new Bundle(), "_ab");
                return;
            case 3:
                ((r1.a) this.f4835b).d();
                return;
            case 4:
                synchronized (((n) this.f4835b).f4380b) {
                    Object obj = this.f4835b;
                    if (((n) obj).f4381c != null) {
                        ((n) obj).f4381c.b();
                    }
                }
                return;
            default:
                ((j2.e) this.f4835b).a(2, "Service disconnected");
                return;
        }
    }
}
