package o;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public abstract class g70 implements u40.b, iy3, kx1 {
    public final LottieDrawable e;
    public final com.airbnb.lottie.model.layer.a f;
    public final float[] h;
    public final Paint i;
    public final u40 j;
    public final u40 k;
    public final List l;
    public final u40 m;
    public u40 n;

    /* renamed from: o  reason: collision with root package name */
    public u40 f563o;
    public float p;
    public rx1 q;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final List g = new ArrayList();

    /* loaded from: classes.dex */
    public static final class b {
        public final List a;
        public final n98 b;

        public b(n98 n98Var) {
            this.a = new ArrayList();
            this.b = n98Var;
        }
    }

    public g70(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, Paint.Cap cap, Paint.Join join, float f, ii iiVar, gi giVar, List list, gi giVar2) {
        cz3 cz3Var = new cz3(1);
        this.i = cz3Var;
        this.p = 0.0f;
        this.e = lottieDrawable;
        this.f = aVar;
        cz3Var.setStyle(Paint.Style.STROKE);
        cz3Var.setStrokeCap(cap);
        cz3Var.setStrokeJoin(join);
        cz3Var.setStrokeMiter(f);
        this.k = iiVar.a();
        this.j = giVar.a();
        if (giVar2 == null) {
            this.m = null;
        } else {
            this.m = giVar2.a();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(((gi) list.get(i)).a());
        }
        aVar.i(this.k);
        aVar.i(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            aVar.i((u40) this.l.get(i2));
        }
        u40 u40Var = this.m;
        if (u40Var != null) {
            aVar.i(u40Var);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((u40) this.l.get(i3)).a(this);
        }
        u40 u40Var2 = this.m;
        if (u40Var2 != null) {
            u40Var2.a(this);
        }
        if (aVar.v() != null) {
            u40 a2 = aVar.v().a().a();
            this.f563o = a2;
            a2.a(this);
            aVar.i(this.f563o);
        }
        if (aVar.x() != null) {
            this.q = new rx1(this, aVar, aVar.x());
        }
    }

    @Override // o.u40.b
    public void a() {
        this.e.invalidateSelf();
    }

    @Override // o.p31
    public void b(List list, List list2) {
        n98 n98Var = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            p31 p31Var = (p31) list.get(size);
            if (p31Var instanceof n98) {
                n98 n98Var2 = (n98) p31Var;
                if (n98Var2.j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    n98Var = n98Var2;
                }
            }
        }
        if (n98Var != null) {
            n98Var.c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            p31 p31Var2 = (p31) list2.get(size2);
            if (p31Var2 instanceof n98) {
                n98 n98Var3 = (n98) p31Var2;
                if (n98Var3.j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.g.add(bVar);
                    }
                    bVar = new b(n98Var3);
                    n98Var3.c(this);
                }
            }
            if (p31Var2 instanceof dn5) {
                if (bVar == null) {
                    bVar = new b(n98Var);
                }
                bVar.a.add((dn5) p31Var2);
            }
        }
        if (bVar != null) {
            this.g.add(bVar);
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
            this.k.n(be4Var);
        } else if (obj == wd4.s) {
            this.j.n(be4Var);
        } else if (obj == wd4.K) {
            u40 u40Var = this.n;
            if (u40Var != null) {
                this.f.H(u40Var);
            }
            if (be4Var == null) {
                this.n = null;
                return;
            }
            xj8 xj8Var = new xj8(be4Var);
            this.n = xj8Var;
            xj8Var.a(this);
            this.f.i(this.n);
        } else if (obj == wd4.j) {
            u40 u40Var2 = this.f563o;
            if (u40Var2 != null) {
                u40Var2.n(be4Var);
                return;
            }
            xj8 xj8Var2 = new xj8(be4Var);
            this.f563o = xj8Var2;
            xj8Var2.a(this);
            this.f.i(this.f563o);
        } else if (obj == wd4.e && (rx1Var5 = this.q) != null) {
            rx1Var5.c(be4Var);
        } else if (obj == wd4.G && (rx1Var4 = this.q) != null) {
            rx1Var4.f(be4Var);
        } else if (obj == wd4.H && (rx1Var3 = this.q) != null) {
            rx1Var3.d(be4Var);
        } else if (obj == wd4.I && (rx1Var2 = this.q) != null) {
            rx1Var2.e(be4Var);
        } else if (obj == wd4.J && (rx1Var = this.q) != null) {
            rx1Var.g(be4Var);
        }
    }

    @Override // o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        yy3.a("StrokeContent#getBounds");
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            b bVar = (b) this.g.get(i);
            for (int i2 = 0; i2 < bVar.a.size(); i2++) {
                this.b.addPath(((dn5) bVar.a.get(i2)).z(), matrix);
            }
        }
        this.b.computeBounds(this.d, false);
        float p = ((on2) this.j).p();
        RectF rectF2 = this.d;
        float f = p / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        yy3.b("StrokeContent#getBounds");
    }

    public final void g(Matrix matrix) {
        float floatValue;
        yy3.a("StrokeContent#applyDashPattern");
        if (this.l.isEmpty()) {
            yy3.b("StrokeContent#applyDashPattern");
            return;
        }
        float g = zi8.g(matrix);
        for (int i = 0; i < this.l.size(); i++) {
            this.h[i] = ((Float) ((u40) this.l.get(i)).h()).floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.h;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.h;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.h;
            fArr3[i] = fArr3[i] * g;
        }
        u40 u40Var = this.m;
        if (u40Var == null) {
            floatValue = 0.0f;
        } else {
            floatValue = g * ((Float) u40Var.h()).floatValue();
        }
        this.i.setPathEffect(new DashPathEffect(this.h, floatValue));
        yy3.b("StrokeContent#applyDashPattern");
    }

    @Override // o.kx1
    public void h(Canvas canvas, Matrix matrix, int i) {
        yy3.a("StrokeContent#draw");
        if (zi8.h(matrix)) {
            yy3.b("StrokeContent#draw");
            return;
        }
        this.i.setAlpha(bu4.c((int) ((((i / 255.0f) * ((tp3) this.k).p()) / 100.0f) * 255.0f), 0, 255));
        this.i.setStrokeWidth(((on2) this.j).p() * zi8.g(matrix));
        if (this.i.getStrokeWidth() <= 0.0f) {
            yy3.b("StrokeContent#draw");
            return;
        }
        g(matrix);
        u40 u40Var = this.n;
        if (u40Var != null) {
            this.i.setColorFilter((ColorFilter) u40Var.h());
        }
        u40 u40Var2 = this.f563o;
        if (u40Var2 != null) {
            float floatValue = ((Float) u40Var2.h()).floatValue();
            if (floatValue == 0.0f) {
                this.i.setMaskFilter(null);
            } else if (floatValue != this.p) {
                this.i.setMaskFilter(this.f.w(floatValue));
            }
            this.p = floatValue;
        }
        rx1 rx1Var = this.q;
        if (rx1Var != null) {
            rx1Var.b(this.i);
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            b bVar = (b) this.g.get(i2);
            if (bVar.b != null) {
                i(canvas, bVar, matrix);
            } else {
                yy3.a("StrokeContent#buildPath");
                this.b.reset();
                for (int size = bVar.a.size() - 1; size >= 0; size--) {
                    this.b.addPath(((dn5) bVar.a.get(size)).z(), matrix);
                }
                yy3.b("StrokeContent#buildPath");
                yy3.a("StrokeContent#drawPath");
                canvas.drawPath(this.b, this.i);
                yy3.b("StrokeContent#drawPath");
            }
        }
        yy3.b("StrokeContent#draw");
    }

    public final void i(Canvas canvas, b bVar, Matrix matrix) {
        float f;
        float f2;
        float f3;
        yy3.a("StrokeContent#applyTrimPath");
        if (bVar.b == null) {
            yy3.b("StrokeContent#applyTrimPath");
            return;
        }
        this.b.reset();
        for (int size = bVar.a.size() - 1; size >= 0; size--) {
            this.b.addPath(((dn5) bVar.a.get(size)).z(), matrix);
        }
        float floatValue = ((Float) bVar.b.i().h()).floatValue() / 100.0f;
        float floatValue2 = ((Float) bVar.b.d().h()).floatValue() / 100.0f;
        float floatValue3 = ((Float) bVar.b.g().h()).floatValue() / 360.0f;
        if (floatValue < 0.01f && floatValue2 > 0.99f) {
            canvas.drawPath(this.b, this.i);
            yy3.b("StrokeContent#applyTrimPath");
            return;
        }
        this.a.setPath(this.b, false);
        float length = this.a.getLength();
        while (this.a.nextContour()) {
            length += this.a.getLength();
        }
        float f4 = floatValue3 * length;
        float f5 = (floatValue * length) + f4;
        float min = Math.min((floatValue2 * length) + f4, (f5 + length) - 1.0f);
        float f6 = 0.0f;
        for (int size2 = bVar.a.size() - 1; size2 >= 0; size2--) {
            this.c.set(((dn5) bVar.a.get(size2)).z());
            this.c.transform(matrix);
            this.a.setPath(this.c, false);
            float length2 = this.a.getLength();
            if (min > length) {
                float f7 = min - length;
                if (f7 < f6 + length2 && f6 < f7) {
                    if (f5 > length) {
                        f3 = (f5 - length) / length2;
                    } else {
                        f3 = 0.0f;
                    }
                    zi8.a(this.c, f3, Math.min(f7 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.c, this.i);
                    f6 += length2;
                }
            }
            float f8 = f6 + length2;
            if (f8 >= f5 && f6 <= min) {
                if (f8 <= min && f5 < f6) {
                    canvas.drawPath(this.c, this.i);
                } else {
                    if (f5 < f6) {
                        f = 0.0f;
                    } else {
                        f = (f5 - f6) / length2;
                    }
                    if (min > f8) {
                        f2 = 1.0f;
                    } else {
                        f2 = (min - f6) / length2;
                    }
                    zi8.a(this.c, f, f2, 0.0f);
                    canvas.drawPath(this.c, this.i);
                }
            }
            f6 += length2;
        }
        yy3.b("StrokeContent#applyTrimPath");
    }
}
