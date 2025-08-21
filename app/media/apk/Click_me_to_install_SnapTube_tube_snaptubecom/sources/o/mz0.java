package o;
/* loaded from: classes5.dex */
public final class mz0 extends fz0 {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz0(rw3 rw3Var, boolean z) {
        super(rw3Var);
        cr3.f(rw3Var, "writer");
        this.c = z;
    }

    @Override // o.fz0
    public void d(byte b) {
        boolean z = this.c;
        String f = xa8.f(xa8.b(b));
        if (z) {
            m(f);
        } else {
            j(f);
        }
    }

    @Override // o.fz0
    public void h(int i) {
        boolean z = this.c;
        int b = lb8.b(i);
        if (z) {
            m(iz0.a(b));
        } else {
            j(jz0.a(b));
        }
    }

    @Override // o.fz0
    public void i(long j) {
        String a;
        String a2;
        boolean z = this.c;
        long b = qb8.b(j);
        if (z) {
            a2 = kz0.a(b, 10);
            m(a2);
            return;
        }
        a = lz0.a(b, 10);
        j(a);
    }

    @Override // o.fz0
    public void k(short s) {
        boolean z = this.c;
        String f = bc8.f(bc8.b(s));
        if (z) {
            m(f);
        } else {
            j(f);
        }
    }
}
