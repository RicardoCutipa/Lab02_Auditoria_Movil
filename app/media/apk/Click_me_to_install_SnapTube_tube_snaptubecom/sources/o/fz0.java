package o;
/* loaded from: classes5.dex */
public class fz0 {
    public final rw3 a;
    public boolean b;

    public fz0(rw3 rw3Var) {
        cr3.f(rw3Var, "writer");
        this.a = rw3Var;
        this.b = true;
    }

    public final boolean a() {
        return this.b;
    }

    public void b() {
        this.b = true;
    }

    public void c() {
        this.b = false;
    }

    public void d(byte b) {
        this.a.writeLong(b);
    }

    public final void e(char c) {
        this.a.a(c);
    }

    public void f(double d) {
        this.a.c(String.valueOf(d));
    }

    public void g(float f) {
        this.a.c(String.valueOf(f));
    }

    public void h(int i) {
        this.a.writeLong(i);
    }

    public void i(long j) {
        this.a.writeLong(j);
    }

    public final void j(String str) {
        cr3.f(str, "v");
        this.a.c(str);
    }

    public void k(short s) {
        this.a.writeLong(s);
    }

    public void l(boolean z) {
        this.a.c(String.valueOf(z));
    }

    public final void m(String str) {
        cr3.f(str, "value");
        this.a.b(str);
    }

    public final void n(boolean z) {
        this.b = z;
    }

    public void o() {
    }

    public void p() {
    }
}
