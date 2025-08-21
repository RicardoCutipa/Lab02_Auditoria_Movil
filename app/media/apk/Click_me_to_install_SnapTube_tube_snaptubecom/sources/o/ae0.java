package o;

import kotlinx.serialization.internal.MapEntrySerializer;
import kotlinx.serialization.internal.PairSerializer;
import kotlinx.serialization.internal.TripleSerializer;
import o.bc8;
import o.lb8;
import o.qb8;
import o.xa8;
import o.zx1;
/* loaded from: classes5.dex */
public abstract class ae0 {
    public static final ux3 A(kp3 kp3Var) {
        cr3.f(kp3Var, "<this>");
        return qp3.a;
    }

    public static final ux3 B(yb4 yb4Var) {
        cr3.f(yb4Var, "<this>");
        return fc4.a;
    }

    public static final ux3 C(t87 t87Var) {
        cr3.f(t87Var, "<this>");
        return v87.a;
    }

    public static final ux3 D(zp7 zp7Var) {
        cr3.f(zp7Var, "<this>");
        return kq7.a;
    }

    public static final ux3 E(xa8.a aVar) {
        cr3.f(aVar, "<this>");
        return bb8.a;
    }

    public static final ux3 F(lb8.a aVar) {
        cr3.f(aVar, "<this>");
        return pb8.a;
    }

    public static final ux3 G(qb8.a aVar) {
        cr3.f(aVar, "<this>");
        return ub8.a;
    }

    public static final ux3 H(bc8.a aVar) {
        cr3.f(aVar, "<this>");
        return fc8.a;
    }

    public static final ux3 I(dd8 dd8Var) {
        cr3.f(dd8Var, "<this>");
        return hd8.b;
    }

    public static final ux3 a(ex3 ex3Var, ux3 ux3Var) {
        cr3.f(ex3Var, "kClass");
        cr3.f(ux3Var, "elementSerializer");
        return new le6(ex3Var, ux3Var);
    }

    public static final ux3 b() {
        return sb0.c;
    }

    public static final ux3 c() {
        return ke0.c;
    }

    public static final ux3 d() {
        return wk0.c;
    }

    public static final ux3 e() {
        return ip1.c;
    }

    public static final ux3 f() {
        return kn2.c;
    }

    public static final ux3 g() {
        return jp3.c;
    }

    public static final ux3 h(ux3 ux3Var) {
        cr3.f(ux3Var, "elementSerializer");
        return new lt(ux3Var);
    }

    public static final ux3 i() {
        return xb4.c;
    }

    public static final ux3 j(ux3 ux3Var, ux3 ux3Var2) {
        cr3.f(ux3Var, "keySerializer");
        cr3.f(ux3Var2, "valueSerializer");
        return new MapEntrySerializer(ux3Var, ux3Var2);
    }

    public static final ux3 k(ux3 ux3Var, ux3 ux3Var2) {
        cr3.f(ux3Var, "keySerializer");
        cr3.f(ux3Var2, "valueSerializer");
        return new h34(ux3Var, ux3Var2);
    }

    public static final ux3 l(ux3 ux3Var, ux3 ux3Var2) {
        cr3.f(ux3Var, "keySerializer");
        cr3.f(ux3Var2, "valueSerializer");
        return new PairSerializer(ux3Var, ux3Var2);
    }

    public static final ux3 m(ux3 ux3Var) {
        cr3.f(ux3Var, "elementSerializer");
        return new j34(ux3Var);
    }

    public static final ux3 n() {
        return s87.c;
    }

    public static final ux3 o(ux3 ux3Var, ux3 ux3Var2, ux3 ux3Var3) {
        cr3.f(ux3Var, "aSerializer");
        cr3.f(ux3Var2, "bSerializer");
        cr3.f(ux3Var3, "cSerializer");
        return new TripleSerializer(ux3Var, ux3Var2, ux3Var3);
    }

    public static final ux3 p() {
        return ab8.c;
    }

    public static final ux3 q() {
        return ob8.c;
    }

    public static final ux3 r() {
        return tb8.c;
    }

    public static final ux3 s() {
        return ec8.c;
    }

    public static final ux3 t(ux3 ux3Var) {
        cr3.f(ux3Var, "<this>");
        if (!ux3Var.getDescriptor().b()) {
            return new kc5(ux3Var);
        }
        return ux3Var;
    }

    public static final ux3 u(tb0 tb0Var) {
        cr3.f(tb0Var, "<this>");
        return vb0.a;
    }

    public static final ux3 v(ue0 ue0Var) {
        cr3.f(ue0Var, "<this>");
        return we0.a;
    }

    public static final ux3 w(xk0 xk0Var) {
        cr3.f(xk0Var, "<this>");
        return dl0.a;
    }

    public static final ux3 x(lp1 lp1Var) {
        cr3.f(lp1Var, "<this>");
        return mp1.a;
    }

    public static final ux3 y(zx1.a aVar) {
        cr3.f(aVar, "<this>");
        return ey1.a;
    }

    public static final ux3 z(ln2 ln2Var) {
        cr3.f(ln2Var, "<this>");
        return tn2.a;
    }
}
