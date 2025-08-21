package o;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class u40 {
    public final d c;
    public be4 e;
    public final List a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* loaded from: classes.dex */
    public static final class c implements d {
        public c() {
        }

        @Override // o.u40.d
        public boolean a(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // o.u40.d
        public oy3 b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // o.u40.d
        public boolean c(float f) {
            return false;
        }

        @Override // o.u40.d
        public float d() {
            return 0.0f;
        }

        @Override // o.u40.d
        public float e() {
            return 1.0f;
        }

        @Override // o.u40.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        boolean a(float f);

        oy3 b();

        boolean c(float f);

        float d();

        float e();

        boolean isEmpty();
    }

    /* loaded from: classes.dex */
    public static final class e implements d {
        public final List a;
        public oy3 c = null;
        public float d = -1.0f;
        public oy3 b = f(0.0f);

        public e(List list) {
            this.a = list;
        }

        @Override // o.u40.d
        public boolean a(float f) {
            oy3 oy3Var = this.c;
            oy3 oy3Var2 = this.b;
            if (oy3Var == oy3Var2 && this.d == f) {
                return true;
            }
            this.c = oy3Var2;
            this.d = f;
            return false;
        }

        @Override // o.u40.d
        public oy3 b() {
            return this.b;
        }

        @Override // o.u40.d
        public boolean c(float f) {
            if (this.b.a(f)) {
                return !this.b.h();
            }
            this.b = f(f);
            return true;
        }

        @Override // o.u40.d
        public float d() {
            return ((oy3) this.a.get(0)).e();
        }

        @Override // o.u40.d
        public float e() {
            List list = this.a;
            return ((oy3) list.get(list.size() - 1)).b();
        }

        public final oy3 f(float f) {
            List list = this.a;
            oy3 oy3Var = (oy3) list.get(list.size() - 1);
            if (f >= oy3Var.e()) {
                return oy3Var;
            }
            for (int size = this.a.size() - 2; size >= 1; size--) {
                oy3 oy3Var2 = (oy3) this.a.get(size);
                if (this.b != oy3Var2 && oy3Var2.a(f)) {
                    return oy3Var2;
                }
            }
            return (oy3) this.a.get(0);
        }

        @Override // o.u40.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static final class f implements d {
        public final oy3 a;
        public float b = -1.0f;

        public f(List list) {
            this.a = (oy3) list.get(0);
        }

        @Override // o.u40.d
        public boolean a(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // o.u40.d
        public oy3 b() {
            return this.a;
        }

        @Override // o.u40.d
        public boolean c(float f) {
            return !this.a.h();
        }

        @Override // o.u40.d
        public float d() {
            return this.a.e();
        }

        @Override // o.u40.d
        public float e() {
            return this.a.b();
        }

        @Override // o.u40.d
        public boolean isEmpty() {
            return false;
        }
    }

    public u40(List list) {
        this.c = o(list);
    }

    public static d o(List list) {
        if (list.isEmpty()) {
            return new c();
        }
        if (list.size() == 1) {
            return new f(list);
        }
        return new e(list);
    }

    public void a(b bVar) {
        this.a.add(bVar);
    }

    public oy3 b() {
        yy3.a("BaseKeyframeAnimation#getCurrentKeyframe");
        oy3 b2 = this.c.b();
        yy3.b("BaseKeyframeAnimation#getCurrentKeyframe");
        return b2;
    }

    public float c() {
        if (this.h == -1.0f) {
            this.h = this.c.e();
        }
        return this.h;
    }

    public float d() {
        oy3 b2 = b();
        if (b2 != null && !b2.h()) {
            return b2.d.getInterpolation(e());
        }
        return 0.0f;
    }

    public float e() {
        if (this.b) {
            return 0.0f;
        }
        oy3 b2 = b();
        if (b2.h()) {
            return 0.0f;
        }
        return (this.d - b2.e()) / (b2.b() - b2.e());
    }

    public float f() {
        return this.d;
    }

    public final float g() {
        if (this.g == -1.0f) {
            this.g = this.c.d();
        }
        return this.g;
    }

    public Object h() {
        Object i;
        float e2 = e();
        if (this.e == null && this.c.a(e2)) {
            return this.f;
        }
        oy3 b2 = b();
        Interpolator interpolator = b2.e;
        if (interpolator != null && b2.f != null) {
            i = j(b2, e2, interpolator.getInterpolation(e2), b2.f.getInterpolation(e2));
        } else {
            i = i(b2, d());
        }
        this.f = i;
        return i;
    }

    public abstract Object i(oy3 oy3Var, float f2);

    public Object j(oy3 oy3Var, float f2, float f3, float f4) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void k() {
        for (int i = 0; i < this.a.size(); i++) {
            ((b) this.a.get(i)).a();
        }
    }

    public void l() {
        this.b = true;
    }

    public void m(float f2) {
        if (this.c.isEmpty()) {
            return;
        }
        if (f2 < g()) {
            f2 = g();
        } else if (f2 > c()) {
            f2 = c();
        }
        if (f2 == this.d) {
            return;
        }
        this.d = f2;
        if (this.c.c(f2)) {
            k();
        }
    }

    public void n(be4 be4Var) {
        be4 be4Var2 = this.e;
        if (be4Var2 != null) {
            be4Var2.c(null);
        }
        this.e = be4Var;
        if (be4Var != null) {
            be4Var.c(this);
        }
    }
}
