package o;

import o.hd2;
/* loaded from: classes.dex */
public final class z94 implements jj6, hd2.f {
    public static final g06 e = hd2.d(20, new a());
    public final ln7 a = ln7.a();
    public jj6 b;
    public boolean c;
    public boolean d;

    /* loaded from: classes.dex */
    public class a implements hd2.d {
        @Override // o.hd2.d
        /* renamed from: a */
        public z94 create() {
            return new z94();
        }
    }

    public static z94 f(jj6 jj6Var) {
        z94 z94Var = (z94) w16.d((z94) e.a());
        z94Var.b(jj6Var);
        return z94Var;
    }

    private void g() {
        this.b = null;
        e.b(this);
    }

    @Override // o.jj6
    public int a() {
        return this.b.a();
    }

    public final void b(jj6 jj6Var) {
        this.d = false;
        this.c = true;
        this.b = jj6Var;
    }

    @Override // o.jj6
    public synchronized void c() {
        this.a.c();
        this.d = true;
        if (!this.c) {
            this.b.c();
            g();
        }
    }

    @Override // o.hd2.f
    public ln7 d() {
        return this.a;
    }

    @Override // o.jj6
    public Class e() {
        return this.b.e();
    }

    @Override // o.jj6
    public Object get() {
        return this.b.get();
    }

    public synchronized void h() {
        this.a.c();
        if (this.c) {
            this.c = false;
            if (this.d) {
                c();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }
}
