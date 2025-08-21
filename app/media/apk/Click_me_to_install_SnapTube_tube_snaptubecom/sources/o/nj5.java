package o;

import o.pi1;
/* loaded from: classes2.dex */
public class nj5 implements b76, pi1 {
    public static final pi1.a c = new pi1.a() { // from class: o.kj5
        @Override // o.pi1.a
        public final void a(b76 b76Var) {
            nj5.f(b76Var);
        }
    };
    public static final b76 d = new b76() { // from class: o.lj5
        @Override // o.b76
        public final Object get() {
            Object g;
            g = nj5.g();
            return g;
        }
    };
    public pi1.a a;
    public volatile b76 b;

    public nj5(pi1.a aVar, b76 b76Var) {
        this.a = aVar;
        this.b = b76Var;
    }

    public static nj5 e() {
        return new nj5(c, d);
    }

    public static /* synthetic */ Object g() {
        return null;
    }

    public static /* synthetic */ void h(pi1.a aVar, pi1.a aVar2, b76 b76Var) {
        aVar.a(b76Var);
        aVar2.a(b76Var);
    }

    public static nj5 i(b76 b76Var) {
        return new nj5(null, b76Var);
    }

    @Override // o.pi1
    public void a(final pi1.a aVar) {
        b76 b76Var;
        b76 b76Var2;
        b76 b76Var3 = this.b;
        b76 b76Var4 = d;
        if (b76Var3 != b76Var4) {
            aVar.a(b76Var3);
            return;
        }
        synchronized (this) {
            b76Var = this.b;
            if (b76Var != b76Var4) {
                b76Var2 = b76Var;
            } else {
                final pi1.a aVar2 = this.a;
                this.a = new pi1.a() { // from class: o.mj5
                    @Override // o.pi1.a
                    public final void a(b76 b76Var5) {
                        nj5.h(pi1.a.this, aVar, b76Var5);
                    }
                };
                b76Var2 = null;
            }
        }
        if (b76Var2 != null) {
            aVar.a(b76Var);
        }
    }

    @Override // o.b76
    public Object get() {
        return this.b.get();
    }

    public void j(b76 b76Var) {
        pi1.a aVar;
        if (this.b == d) {
            synchronized (this) {
                aVar = this.a;
                this.a = null;
                this.b = b76Var;
            }
            aVar.a(b76Var);
            return;
        }
        throw new IllegalStateException("provide() can be called only once.");
    }

    public static /* synthetic */ void f(b76 b76Var) {
    }
}
