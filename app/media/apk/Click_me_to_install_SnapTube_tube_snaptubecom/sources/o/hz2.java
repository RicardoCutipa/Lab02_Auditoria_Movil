package o;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public class hz2 implements kx1, u40.b, iy3 {
    public final String a;
    public final boolean b;
    public final com.airbnb.lottie.model.layer.a c;
    public final gc4 d = new gc4();
    public final gc4 e = new gc4();
    public final Path f;
    public final Paint g;
    public final RectF h;
    public final List i;
    public final GradientType j;
    public final u40 k;
    public final u40 l;
    public final u40 m;
    public final u40 n;

    /* renamed from: o  reason: collision with root package name */
    public u40 f578o;
    public xj8 p;
    public final LottieDrawable q;
    public final int r;
    public u40 s;
    public float t;
    public rx1 u;

    public hz2(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, gz2 gz2Var) {
        Path path = new Path();
        this.f = path;
        this.g = new cz3(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = aVar;
        this.a = gz2Var.f();
        this.b = gz2Var.i();
        this.q = lottieDrawable;
        this.j = gz2Var.e();
        path.setFillType(gz2Var.c());
        this.r = (int) (lottieDrawable.J().d() / 32.0f);
        u40 a = gz2Var.d().a();
        this.k = a;
        a.a(this);
        aVar.i(a);
        u40 a2 = gz2Var.g().a();
        this.l = a2;
        a2.a(this);
        aVar.i(a2);
        u40 a3 = gz2Var.h().a();
        this.m = a3;
        a3.a(this);
        aVar.i(a3);
        u40 a4 = gz2Var.b().a();
        this.n = a4;
        a4.a(this);
        aVar.i(a4);
        if (aVar.v() != null) {
            u40 a5 = aVar.v().a().a();
            this.s = a5;
            a5.a(this);
            aVar.i(this.s);
        }
        if (aVar.x() != null) {
            this.u = new rx1(this, aVar, aVar.x());
        }
    }

    private int[] g(int[] iArr) {
        xj8 xj8Var = this.p;
        if (xj8Var != null) {
            Integer[] numArr = (Integer[]) xj8Var.h();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    private int i() {
        int i;
        int round = Math.round(this.m.f() * this.r);
        int round2 = Math.round(this.n.f() * this.r);
        int round3 = Math.round(this.k.f() * this.r);
        if (round != 0) {
            i = 527 * round;
        } else {
            i = 17;
        }
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        if (round3 != 0) {
            return i * 31 * round3;
        }
        return i;
    }

    private LinearGradient j() {
        long i = i();
        LinearGradient linearGradient = (LinearGradient) this.d.g(i);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.m.h();
        PointF pointF2 = (PointF) this.n.h();
        cz2 cz2Var = (cz2) this.k.h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, g(cz2Var.a()), cz2Var.b(), Shader.TileMode.CLAMP);
        this.d.l(i, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient k() {
        float f;
        long i = i();
        RadialGradient radialGradient = (RadialGradient) this.e.g(i);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.m.h();
        PointF pointF2 = (PointF) this.n.h();
        cz2 cz2Var = (cz2) this.k.h();
        int[] g = g(cz2Var.a());
        float[] b = cz2Var.b();
        float f2 = pointF.x;
        float f3 = pointF.y;
        float hypot = (float) Math.hypot(pointF2.x - f2, pointF2.y - f3);
        if (hypot <= 0.0f) {
            f = 0.001f;
        } else {
            f = hypot;
        }
        RadialGradient radialGradient2 = new RadialGradient(f2, f3, f, g, b, Shader.TileMode.CLAMP);
        this.e.l(i, radialGradient2);
        return radialGradient2;
    }

    @Override // o.u40.b
    public void a() {
        this.q.invalidateSelf();
    }

    @Override // o.p31
    public void b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            p31 p31Var = (p31) list2.get(i);
            if (p31Var instanceof dn5) {
                this.i.add((dn5) p31Var);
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
        if (obj == wd4.d) {
            this.l.n(be4Var);
        } else if (obj == wd4.K) {
            u40 u40Var = this.f578o;
            if (u40Var != null) {
                this.c.H(u40Var);
            }
            if (be4Var == null) {
                this.f578o = null;
                return;
            }
            xj8 xj8Var = new xj8(be4Var);
            this.f578o = xj8Var;
            xj8Var.a(this);
            this.c.i(this.f578o);
        } else if (obj == wd4.L) {
            xj8 xj8Var2 = this.p;
            if (xj8Var2 != null) {
                this.c.H(xj8Var2);
            }
            if (be4Var == null) {
                this.p = null;
                return;
            }
            this.d.b();
            this.e.b();
            xj8 xj8Var3 = new xj8(be4Var);
            this.p = xj8Var3;
            xj8Var3.a(this);
            this.c.i(this.p);
        } else if (obj == wd4.j) {
            u40 u40Var2 = this.s;
            if (u40Var2 != null) {
                u40Var2.n(be4Var);
                return;
            }
            xj8 xj8Var4 = new xj8(be4Var);
            this.s = xj8Var4;
            xj8Var4.a(this);
            this.c.i(this.s);
        } else if (obj == wd4.e && (rx1Var5 = this.u) != null) {
            rx1Var5.c(be4Var);
        } else if (obj == wd4.G && (rx1Var4 = this.u) != null) {
            rx1Var4.f(be4Var);
        } else if (obj == wd4.H && (rx1Var3 = this.u) != null) {
            rx1Var3.d(be4Var);
        } else if (obj == wd4.I && (rx1Var2 = this.u) != null) {
            rx1Var2.e(be4Var);
        } else if (obj == wd4.J && (rx1Var = this.u) != null) {
            rx1Var.g(be4Var);
        }
    }

    @Override // o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(((dn5) this.i.get(i)).z(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // o.p31
    public String getName() {
        return this.a;
    }

    @Override // o.kx1
    public void h(Canvas canvas, Matrix matrix, int i) {
        Shader k;
        if (this.b) {
            return;
        }
        yy3.a("GradientFillContent#draw");
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(((dn5) this.i.get(i2)).z(), matrix);
        }
        this.f.computeBounds(this.h, false);
        if (this.j == GradientType.LINEAR) {
            k = j();
        } else {
            k = k();
        }
        k.setLocalMatrix(matrix);
        this.g.setShader(k);
        u40 u40Var = this.f578o;
        if (u40Var != null) {
            this.g.setColorFilter((ColorFilter) u40Var.h());
        }
        u40 u40Var2 = this.s;
        if (u40Var2 != null) {
            float floatValue = ((Float) u40Var2.h()).floatValue();
            if (floatValue == 0.0f) {
                this.g.setMaskFilter(null);
            } else if (floatValue != this.t) {
                this.g.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = floatValue;
        }
        rx1 rx1Var = this.u;
        if (rx1Var != null) {
            rx1Var.b(this.g);
        }
        this.g.setAlpha(bu4.c((int) ((((i / 255.0f) * ((Integer) this.l.h()).intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f, this.g);
        yy3.b("GradientFillContent#draw");
    }
}
