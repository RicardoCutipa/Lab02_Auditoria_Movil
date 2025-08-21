package o;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;
/* loaded from: classes.dex */
public class jz2 extends g70 {
    public final u40 A;
    public xj8 B;
    public final String r;
    public final boolean s;
    public final gc4 t;
    public final gc4 u;
    public final RectF v;
    public final GradientType w;
    public final int x;
    public final u40 y;
    public final u40 z;

    public jz2(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.a aVar2) {
        super(lottieDrawable, aVar, aVar2.b().toPaintCap(), aVar2.g().toPaintJoin(), aVar2.i(), aVar2.k(), aVar2.m(), aVar2.h(), aVar2.c());
        this.t = new gc4();
        this.u = new gc4();
        this.v = new RectF();
        this.r = aVar2.j();
        this.w = aVar2.f();
        this.s = aVar2.n();
        this.x = (int) (lottieDrawable.J().d() / 32.0f);
        u40 a = aVar2.e().a();
        this.y = a;
        a.a(this);
        aVar.i(a);
        u40 a2 = aVar2.l().a();
        this.z = a2;
        a2.a(this);
        aVar.i(a2);
        u40 a3 = aVar2.d().a();
        this.A = a3;
        a3.a(this);
        aVar.i(a3);
    }

    @Override // o.g70, o.hy3
    public void d(Object obj, be4 be4Var) {
        super.d(obj, be4Var);
        if (obj == wd4.L) {
            xj8 xj8Var = this.B;
            if (xj8Var != null) {
                this.f.H(xj8Var);
            }
            if (be4Var == null) {
                this.B = null;
                return;
            }
            xj8 xj8Var2 = new xj8(be4Var);
            this.B = xj8Var2;
            xj8Var2.a(this);
            this.f.i(this.B);
        }
    }

    @Override // o.p31
    public String getName() {
        return this.r;
    }

    @Override // o.g70, o.kx1
    public void h(Canvas canvas, Matrix matrix, int i) {
        Shader m;
        if (this.s) {
            return;
        }
        f(this.v, matrix, false);
        if (this.w == GradientType.LINEAR) {
            m = l();
        } else {
            m = m();
        }
        m.setLocalMatrix(matrix);
        this.i.setShader(m);
        super.h(canvas, matrix, i);
    }

    public final int[] j(int[] iArr) {
        xj8 xj8Var = this.B;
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

    public final int k() {
        int i;
        int round = Math.round(this.z.f() * this.x);
        int round2 = Math.round(this.A.f() * this.x);
        int round3 = Math.round(this.y.f() * this.x);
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

    public final LinearGradient l() {
        long k = k();
        LinearGradient linearGradient = (LinearGradient) this.t.g(k);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.z.h();
        PointF pointF2 = (PointF) this.A.h();
        cz2 cz2Var = (cz2) this.y.h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, j(cz2Var.a()), cz2Var.b(), Shader.TileMode.CLAMP);
        this.t.l(k, linearGradient2);
        return linearGradient2;
    }

    public final RadialGradient m() {
        float f;
        float f2;
        long k = k();
        RadialGradient radialGradient = (RadialGradient) this.u.g(k);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.z.h();
        PointF pointF2 = (PointF) this.A.h();
        cz2 cz2Var = (cz2) this.y.h();
        int[] j = j(cz2Var.a());
        float[] b = cz2Var.b();
        RadialGradient radialGradient2 = new RadialGradient(pointF.x, pointF.y, (float) Math.hypot(pointF2.x - f, pointF2.y - f2), j, b, Shader.TileMode.CLAMP);
        this.u.l(k, radialGradient2);
        return radialGradient2;
    }
}
