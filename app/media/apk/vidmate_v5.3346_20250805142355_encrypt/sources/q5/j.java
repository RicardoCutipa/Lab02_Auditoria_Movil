package q5;

import java.util.concurrent.TimeUnit;
/* compiled from: ForwardingTimeout.java */
/* loaded from: classes.dex */
public final class j extends x {
    public x e;

    public j(x xVar) {
        if (xVar != null) {
            this.e = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // q5.x
    public final x a() {
        return this.e.a();
    }

    @Override // q5.x
    public final x b() {
        return this.e.b();
    }

    @Override // q5.x
    public final long c() {
        return this.e.c();
    }

    @Override // q5.x
    public final x d(long j6) {
        return this.e.d(j6);
    }

    @Override // q5.x
    public final boolean e() {
        return this.e.e();
    }

    @Override // q5.x
    public final void f() {
        this.e.f();
    }

    @Override // q5.x
    public final x g(long j6, TimeUnit timeUnit) {
        return this.e.g(j6, timeUnit);
    }
}
