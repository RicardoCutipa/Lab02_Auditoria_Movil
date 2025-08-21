package o;

import android.graphics.PointF;
import java.util.Collections;
import o.u40;
/* loaded from: classes.dex */
public class yk7 extends u40 {
    public final PointF i;
    public final PointF j;
    public final u40 k;
    public final u40 l;
    public be4 m;
    public be4 n;

    public yk7(u40 u40Var, u40 u40Var2) {
        super(Collections.emptyList());
        this.i = new PointF();
        this.j = new PointF();
        this.k = u40Var;
        this.l = u40Var2;
        m(f());
    }

    @Override // o.u40
    public void m(float f) {
        this.k.m(f);
        this.l.m(f);
        this.i.set(((Float) this.k.h()).floatValue(), ((Float) this.l.h()).floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            ((u40.b) this.a.get(i)).a();
        }
    }

    @Override // o.u40
    /* renamed from: p */
    public PointF h() {
        return i(null, 0.0f);
    }

    @Override // o.u40
    /* renamed from: q */
    public PointF i(oy3 oy3Var, float f) {
        Float f2;
        oy3 b;
        float floatValue;
        oy3 b2;
        float floatValue2;
        Float f3 = null;
        if (this.m != null && (b2 = this.k.b()) != null) {
            float d = this.k.d();
            Float f4 = b2.h;
            be4 be4Var = this.m;
            float f5 = b2.g;
            if (f4 == null) {
                floatValue2 = f5;
            } else {
                floatValue2 = f4.floatValue();
            }
            f2 = (Float) be4Var.b(f5, floatValue2, (Float) b2.b, (Float) b2.c, f, f, d);
        } else {
            f2 = null;
        }
        if (this.n != null && (b = this.l.b()) != null) {
            float d2 = this.l.d();
            Float f6 = b.h;
            be4 be4Var2 = this.n;
            float f7 = b.g;
            if (f6 == null) {
                floatValue = f7;
            } else {
                floatValue = f6.floatValue();
            }
            f3 = (Float) be4Var2.b(f7, floatValue, (Float) b.b, (Float) b.c, f, f, d2);
        }
        if (f2 == null) {
            this.j.set(this.i.x, 0.0f);
        } else {
            this.j.set(f2.floatValue(), 0.0f);
        }
        if (f3 == null) {
            PointF pointF = this.j;
            pointF.set(pointF.x, this.i.y);
        } else {
            PointF pointF2 = this.j;
            pointF2.set(pointF2.x, f3.floatValue());
        }
        return this.j;
    }

    public void r(be4 be4Var) {
        be4 be4Var2 = this.m;
        if (be4Var2 != null) {
            be4Var2.c(null);
        }
        this.m = be4Var;
        if (be4Var != null) {
            be4Var.c(this);
        }
    }

    public void s(be4 be4Var) {
        be4 be4Var2 = this.n;
        if (be4Var2 != null) {
            be4Var2.c(null);
        }
        this.n = be4Var;
        if (be4Var != null) {
            be4Var.c(this);
        }
    }
}
