package o;

import o.kw1;
/* loaded from: classes.dex */
public final class yw1 extends g88 {
    public static yw1 j() {
        return new yw1().f();
    }

    public static yw1 k(int i) {
        return new yw1().g(i);
    }

    public static yw1 l(kw1.a aVar) {
        return new yw1().h(aVar);
    }

    @Override // o.g88
    public boolean equals(Object obj) {
        if ((obj instanceof yw1) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    public yw1 f() {
        return h(new kw1.a());
    }

    public yw1 g(int i) {
        return h(new kw1.a(i));
    }

    public yw1 h(kw1.a aVar) {
        return i(aVar.a());
    }

    @Override // o.g88
    public int hashCode() {
        return super.hashCode();
    }

    public yw1 i(kw1 kw1Var) {
        return (yw1) e(kw1Var);
    }
}
