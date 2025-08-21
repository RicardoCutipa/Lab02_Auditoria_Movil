package o;

import o.aq4;
/* loaded from: classes.dex */
public class le4 extends ie4 implements aq4 {
    public aq4.a e;

    public le4(long j) {
        super(j);
    }

    @Override // o.aq4
    public void a(int i) {
        if (i >= 40) {
            c();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // o.aq4
    public /* bridge */ /* synthetic */ jj6 b(yx3 yx3Var, jj6 jj6Var) {
        return (jj6) super.k(yx3Var, jj6Var);
    }

    @Override // o.aq4
    public void d(aq4.a aVar) {
        this.e = aVar;
    }

    @Override // o.aq4
    public /* bridge */ /* synthetic */ jj6 e(yx3 yx3Var) {
        return (jj6) super.l(yx3Var);
    }

    @Override // o.ie4
    /* renamed from: n */
    public int i(jj6 jj6Var) {
        if (jj6Var == null) {
            return super.i(null);
        }
        return jj6Var.a();
    }

    @Override // o.ie4
    /* renamed from: o */
    public void j(yx3 yx3Var, jj6 jj6Var) {
        aq4.a aVar = this.e;
        if (aVar != null && jj6Var != null) {
            aVar.a(jj6Var);
        }
    }
}
