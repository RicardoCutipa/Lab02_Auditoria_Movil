package o;
/* loaded from: classes5.dex */
public final class qu3 {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String g;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;
    public boolean l;
    public e47 m;

    public qu3(nu3 nu3Var) {
        cr3.f(nu3Var, "json");
        this.a = nu3Var.e().e();
        this.b = nu3Var.e().f();
        this.c = nu3Var.e().g();
        this.d = nu3Var.e().l();
        this.e = nu3Var.e().b();
        this.f = nu3Var.e().h();
        this.g = nu3Var.e().i();
        this.h = nu3Var.e().d();
        this.i = nu3Var.e().k();
        this.j = nu3Var.e().c();
        this.k = nu3Var.e().a();
        this.l = nu3Var.e().j();
        this.m = nu3Var.a();
    }

    public final ru3 a() {
        if (this.i && !cr3.a(this.j, "type")) {
            throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified".toString());
        }
        if (!this.f) {
            if (!cr3.a(this.g, "    ")) {
                throw new IllegalArgumentException("Indent should not be specified when default printing mode is used".toString());
            }
        } else if (!cr3.a(this.g, "    ")) {
            String str = this.g;
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                    throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.g).toString());
                }
            }
        }
        return new ru3(this.a, this.c, this.d, this.e, this.f, this.b, this.g, this.h, this.i, this.j, this.k, this.l);
    }

    public final e47 b() {
        return this.m;
    }

    public final void c(boolean z) {
        this.e = z;
    }

    public final void d(boolean z) {
        this.a = z;
    }

    public final void e(boolean z) {
        this.b = z;
    }

    public final void f(boolean z) {
        this.c = z;
    }

    public final void g(boolean z) {
        this.d = z;
    }
}
