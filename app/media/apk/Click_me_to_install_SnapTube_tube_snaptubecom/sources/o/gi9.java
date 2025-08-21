package o;

import android.content.Context;
import android.os.Handler;
import o.vg9;
/* loaded from: classes2.dex */
public class gi9 implements vg9.a, kg9 {
    public static gi9 f;
    public float a = 0.0f;
    public final oh9 b;
    public final xf9 c;
    public eh9 d;
    public lg9 e;

    public gi9(oh9 oh9Var, xf9 xf9Var) {
        this.b = oh9Var;
        this.c = xf9Var;
    }

    public static gi9 d() {
        if (f == null) {
            f = new gi9(new oh9(), new xf9());
        }
        return f;
    }

    public final lg9 a() {
        if (this.e == null) {
            this.e = lg9.e();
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
        yf9.k().b(this);
        yf9.k().i();
        m98.p().q();
        this.d.d();
    }

    public void f() {
        m98.p().s();
        yf9.k().j();
        this.d.e();
    }

    @Override // o.kg9
    public void a(float f2) {
        this.a = f2;
        for (bf9 bf9Var : a().a()) {
            bf9Var.w().b(f2);
        }
    }

    @Override // o.vg9.a
    public void a(boolean z) {
        if (z) {
            m98.p().q();
        } else {
            m98.p().o();
        }
    }
}
