package o;
/* loaded from: classes5.dex */
public final class nz0 extends fz0 {
    public final nu3 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz0(rw3 rw3Var, nu3 nu3Var) {
        super(rw3Var);
        cr3.f(rw3Var, "writer");
        cr3.f(nu3Var, "json");
        this.c = nu3Var;
    }

    @Override // o.fz0
    public void b() {
        n(true);
        this.d++;
    }

    @Override // o.fz0
    public void c() {
        n(false);
        j("\n");
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            j(this.c.e().i());
        }
    }

    @Override // o.fz0
    public void o() {
        e(' ');
    }

    @Override // o.fz0
    public void p() {
        this.d--;
    }
}
