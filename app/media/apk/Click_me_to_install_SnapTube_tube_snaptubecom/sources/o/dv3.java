package o;

import java.util.List;
import o.j37;
/* loaded from: classes5.dex */
public abstract class dv3 {

    /* loaded from: classes5.dex */
    public static final class a implements j37 {
        public final i14 a;

        public a(tu2 tu2Var) {
            this.a = kotlin.b.b(tu2Var);
        }

        public final j37 a() {
            return (j37) this.a.getValue();
        }

        @Override // o.j37
        public boolean b() {
            return j37.a.c(this);
        }

        @Override // o.j37
        public int c(String str) {
            cr3.f(str, "name");
            return a().c(str);
        }

        @Override // o.j37
        public o37 d() {
            return a().d();
        }

        @Override // o.j37
        public int e() {
            return a().e();
        }

        @Override // o.j37
        public String f(int i) {
            return a().f(i);
        }

        @Override // o.j37
        public List g(int i) {
            return a().g(i);
        }

        @Override // o.j37
        public List getAnnotations() {
            return j37.a.a(this);
        }

        @Override // o.j37
        public j37 h(int i) {
            return a().h(i);
        }

        @Override // o.j37
        public String i() {
            return a().i();
        }

        @Override // o.j37
        public boolean isInline() {
            return j37.a.b(this);
        }

        @Override // o.j37
        public boolean j(int i) {
            return a().j(i);
        }
    }

    public static final /* synthetic */ void c(g32 g32Var) {
        h(g32Var);
    }

    public static final wu3 d(le1 le1Var) {
        wu3 wu3Var;
        cr3.f(le1Var, "<this>");
        if (le1Var instanceof wu3) {
            wu3Var = (wu3) le1Var;
        } else {
            wu3Var = null;
        }
        if (wu3Var != null) {
            return wu3Var;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + ve6.b(le1Var.getClass()));
    }

    public static final ev3 e(g32 g32Var) {
        ev3 ev3Var;
        cr3.f(g32Var, "<this>");
        if (g32Var instanceof ev3) {
            ev3Var = (ev3) g32Var;
        } else {
            ev3Var = null;
        }
        if (ev3Var != null) {
            return ev3Var;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + ve6.b(g32Var.getClass()));
    }

    public static final j37 f(tu2 tu2Var) {
        return new a(tu2Var);
    }

    public static final void g(le1 le1Var) {
        d(le1Var);
    }

    public static final void h(g32 g32Var) {
        e(g32Var);
    }
}
