package o;

import android.content.Context;
import android.os.Handler;
import o.ah9;
/* loaded from: classes2.dex */
public class ii9 implements ah9.a, pg9 {
    public static ii9 f;
    public float a = 0.0f;
    public final lh9 b;
    public final qf9 c;
    public zg9 d;
    public qg9 e;

    public ii9(lh9 lh9Var, qf9 qf9Var) {
        this.b = lh9Var;
        this.c = qf9Var;
    }

    public static ii9 d() {
        if (f == null) {
            f = new ii9(new lh9(), new qf9());
        }
        return f;
    }

    public final qg9 a() {
        if (this.e == null) {
            this.e = qg9.e();
        }
        return this.e;
    }

    public void b(Context context) {
        this.d = this.b.a(new Handler(), context, this.c.a(), this);
    }

    public float c() {
        return this.a;
    }

    public void e() {
        rf9.k().b(this);
        rf9.k().i();
        l98.p().q();
        this.d.d();
    }

    public void f() {
        l98.p().s();
        rf9.k().j();
        this.d.e();
    }

    @Override // o.pg9
    public void a(float f2) {
        this.a = f2;
        for (se9 se9Var : a().a()) {
            se9Var.p().b(f2);
        }
    }

    @Override // o.ah9.a
    public void a(boolean z) {
        if (z) {
            l98.p().q();
        } else {
            l98.p().o();
        }
    }
}
