package o;
/* loaded from: classes.dex */
public class lx2 extends uw1 implements zl3 {
    public lx2(ix2 ix2Var) {
        super(ix2Var);
    }

    @Override // o.jj6
    public int a() {
        return ((ix2) this.a).i();
    }

    @Override // o.uw1, o.zl3
    public void b() {
        ((ix2) this.a).e().prepareToDraw();
    }

    @Override // o.jj6
    public void c() {
        ((ix2) this.a).stop();
        ((ix2) this.a).k();
    }

    @Override // o.jj6
    public Class e() {
        return ix2.class;
    }
}
