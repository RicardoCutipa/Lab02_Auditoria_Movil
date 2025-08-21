package o;

import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public class iq2 extends l38 {
    public l38 f;

    public iq2(l38 l38Var) {
        cr3.f(l38Var, "delegate");
        this.f = l38Var;
    }

    @Override // o.l38
    public l38 a() {
        return this.f.a();
    }

    @Override // o.l38
    public l38 b() {
        return this.f.b();
    }

    @Override // o.l38
    public long c() {
        return this.f.c();
    }

    @Override // o.l38
    public l38 d(long j) {
        return this.f.d(j);
    }

    @Override // o.l38
    public boolean e() {
        return this.f.e();
    }

    @Override // o.l38
    public void f() {
        this.f.f();
    }

    @Override // o.l38
    public l38 g(long j, TimeUnit timeUnit) {
        cr3.f(timeUnit, "unit");
        return this.f.g(j, timeUnit);
    }

    @Override // o.l38
    public long h() {
        return this.f.h();
    }

    public final l38 i() {
        return this.f;
    }

    public final iq2 j(l38 l38Var) {
        cr3.f(l38Var, "delegate");
        this.f = l38Var;
        return this;
    }
}
