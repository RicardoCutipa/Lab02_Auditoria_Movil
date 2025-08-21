package o;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public class td6 implements u40.b, iy3, dn5 {
    public final String c;
    public final boolean d;
    public final LottieDrawable e;
    public final u40 f;
    public final u40 g;
    public final u40 h;
    public boolean k;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public final zz0 i = new zz0();
    public u40 j = null;

    public td6(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, ud6 ud6Var) {
        this.c = ud6Var.c();
        this.d = ud6Var.f();
        this.e = lottieDrawable;
        u40 a = ud6Var.d().a();
        this.f = a;
        u40 a2 = ud6Var.e().a();
        this.g = a2;
        u40 a3 = ud6Var.b().a();
        this.h = a3;
        aVar.i(a);
        aVar.i(a2);
        aVar.i(a3);
        a.a(this);
        a2.a(this);
        a3.a(this);
    }

    private void g() {
        this.k = false;
        this.e.invalidateSelf();
    }

    @Override // o.u40.b
    public void a() {
        g();
    }

    @Override // o.p31
    public void b(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            p31 p31Var = (p31) list.get(i);
            if (p31Var instanceof n98) {
                n98 n98Var = (n98) p31Var;
                if (n98Var.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.i.a(n98Var);
                    n98Var.c(this);
                }
            }
            if (p31Var instanceof zl6) {
                this.j = ((zl6) p31Var).g();
            }
        }
    }

    @Override // o.hy3
    public void c(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
        bu4.k(gy3Var, i, list, gy3Var2, this);
    }

    @Override // o.hy3
    public void d(Object obj, be4 be4Var) {
        if (obj == wd4.l) {
            this.g.n(be4Var);
        } else if (obj == wd4.n) {
            this.f.n(be4Var);
        } else if (obj == wd4.m) {
            this.h.n(be4Var);
        }
    }

    @Override // o.p31
    public String getName() {
        return this.c;
    }

    @Override // o.dn5
    public Path z() {
        float p;
        u40 u40Var;
        if (this.k) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.k = true;
            return this.a;
        }
        PointF pointF = (PointF) this.g.h();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        u40 u40Var2 = this.h;
        if (u40Var2 == null) {
            p = 0.0f;
        } else {
            p = ((on2) u40Var2).p();
        }
        if (p == 0.0f && (u40Var = this.j) != null) {
            p = Math.min(((Float) u40Var.h()).floatValue(), Math.min(f, f2));
        }
        float min = Math.min(f, f2);
        if (p > min) {
            p = min;
        }
        PointF pointF2 = (PointF) this.f.h();
        this.a.moveTo(pointF2.x + f, (pointF2.y - f2) + p);
        this.a.lineTo(pointF2.x + f, (pointF2.y + f2) - p);
        int i = (p > 0.0f ? 1 : (p == 0.0f ? 0 : -1));
        if (i > 0) {
            RectF rectF = this.b;
            float f3 = pointF2.x;
            float f4 = p * 2.0f;
            float f5 = pointF2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointF2.x - f) + p, pointF2.y + f2);
        if (i > 0) {
            RectF rectF2 = this.b;
            float f6 = pointF2.x;
            float f7 = pointF2.y;
            float f8 = p * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointF2.x - f, (pointF2.y - f2) + p);
        if (i > 0) {
            RectF rectF3 = this.b;
            float f9 = pointF2.x;
            float f10 = pointF2.y;
            float f11 = p * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointF2.x + f) - p, pointF2.y - f2);
        if (i > 0) {
            RectF rectF4 = this.b;
            float f12 = pointF2.x;
            float f13 = p * 2.0f;
            float f14 = pointF2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.b(this.a);
        this.k = true;
        return this.a;
    }
}
