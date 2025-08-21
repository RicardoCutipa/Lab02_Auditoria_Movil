package o;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public class zi2 implements kx1, u40.b, iy3 {
    public final Path a;
    public final Paint b;
    public final com.airbnb.lottie.model.layer.a c;
    public final String d;
    public final boolean e;
    public final List f;
    public final u40 g;
    public final u40 h;
    public u40 i;
    public final LottieDrawable j;
    public u40 k;
    public float l;
    public rx1 m;

    public zi2(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, i67 i67Var) {
        Path path = new Path();
        this.a = path;
        this.b = new cz3(1);
        this.f = new ArrayList();
        this.c = aVar;
        this.d = i67Var.d();
        this.e = i67Var.f();
        this.j = lottieDrawable;
        if (aVar.v() != null) {
            u40 a = aVar.v().a().a();
            this.k = a;
            a.a(this);
            aVar.i(this.k);
        }
        if (aVar.x() != null) {
            this.m = new rx1(this, aVar, aVar.x());
        }
        if (i67Var.b() != null && i67Var.e() != null) {
            path.setFillType(i67Var.c());
            u40 a2 = i67Var.b().a();
            this.g = a2;
            a2.a(this);
            aVar.i(a2);
            u40 a3 = i67Var.e().a();
            this.h = a3;
            a3.a(this);
            aVar.i(a3);
            return;
        }
        this.g = null;
        this.h = null;
    }

    @Override // o.u40.b
    public void a() {
        this.j.invalidateSelf();
    }

    @Override // o.p31
    public void b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            p31 p31Var = (p31) list2.get(i);
            if (p31Var instanceof dn5) {
                this.f.add((dn5) p31Var);
            }
        }
    }

    @Override // o.hy3
    public void c(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
        bu4.k(gy3Var, i, list, gy3Var2, this);
    }

    @Override // o.hy3
    public void d(Object obj, be4 be4Var) {
        rx1 rx1Var;
        rx1 rx1Var2;
        rx1 rx1Var3;
        rx1 rx1Var4;
        rx1 rx1Var5;
        if (obj == wd4.a) {
            this.g.n(be4Var);
        } else if (obj == wd4.d) {
            this.h.n(be4Var);
        } else if (obj == wd4.K) {
            u40 u40Var = this.i;
            if (u40Var != null) {
                this.c.H(u40Var);
            }
            if (be4Var == null) {
                this.i = null;
                return;
            }
            xj8 xj8Var = new xj8(be4Var);
            this.i = xj8Var;
            xj8Var.a(this);
            this.c.i(this.i);
        } else if (obj == wd4.j) {
            u40 u40Var2 = this.k;
            if (u40Var2 != null) {
                u40Var2.n(be4Var);
                return;
            }
            xj8 xj8Var2 = new xj8(be4Var);
            this.k = xj8Var2;
            xj8Var2.a(this);
            this.c.i(this.k);
        } else if (obj == wd4.e && (rx1Var5 = this.m) != null) {
            rx1Var5.c(be4Var);
        } else if (obj == wd4.G && (rx1Var4 = this.m) != null) {
            rx1Var4.f(be4Var);
        } else if (obj == wd4.H && (rx1Var3 = this.m) != null) {
            rx1Var3.d(be4Var);
        } else if (obj == wd4.I && (rx1Var2 = this.m) != null) {
            rx1Var2.e(be4Var);
        } else if (obj == wd4.J && (rx1Var = this.m) != null) {
            rx1Var.g(be4Var);
        }
    }

    @Override // o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(((dn5) this.f.get(i)).z(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // o.p31
    public String getName() {
        return this.d;
    }

    @Override // o.kx1
    public void h(Canvas canvas, Matrix matrix, int i) {
        if (this.e) {
            return;
        }
        yy3.a("FillContent#draw");
        this.b.setColor((bu4.c((int) ((((i / 255.0f) * ((Integer) this.h.h()).intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((ev0) this.g).p() & ViewCompat.MEASURED_SIZE_MASK));
        u40 u40Var = this.i;
        if (u40Var != null) {
            this.b.setColorFilter((ColorFilter) u40Var.h());
        }
        u40 u40Var2 = this.k;
        if (u40Var2 != null) {
            float floatValue = ((Float) u40Var2.h()).floatValue();
            if (floatValue == 0.0f) {
                this.b.setMaskFilter(null);
            } else if (floatValue != this.l) {
                this.b.setMaskFilter(this.c.w(floatValue));
            }
            this.l = floatValue;
        }
        rx1 rx1Var = this.m;
        if (rx1Var != null) {
            rx1Var.b(this.b);
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.a.addPath(((dn5) this.f.get(i2)).z(), matrix);
        }
        canvas.drawPath(this.a, this.b);
        yy3.b("FillContent#draw");
    }
}
