package o;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import o.u40;
/* loaded from: classes.dex */
public class u78 {
    public final Matrix a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public u40 f;
    public u40 g;
    public u40 h;
    public u40 i;
    public u40 j;
    public on2 k;
    public on2 l;
    public u40 m;
    public u40 n;

    public u78(si siVar) {
        u40 a;
        u40 a2;
        u40 a3;
        u40 a4;
        on2 on2Var;
        on2 on2Var2;
        if (siVar.c() == null) {
            a = null;
        } else {
            a = siVar.c().a();
        }
        this.f = a;
        if (siVar.f() == null) {
            a2 = null;
        } else {
            a2 = siVar.f().a();
        }
        this.g = a2;
        if (siVar.h() == null) {
            a3 = null;
        } else {
            a3 = siVar.h().a();
        }
        this.h = a3;
        if (siVar.g() == null) {
            a4 = null;
        } else {
            a4 = siVar.g().a();
        }
        this.i = a4;
        if (siVar.i() == null) {
            on2Var = null;
        } else {
            on2Var = (on2) siVar.i().a();
        }
        this.k = on2Var;
        if (on2Var != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        if (siVar.j() == null) {
            on2Var2 = null;
        } else {
            on2Var2 = (on2) siVar.j().a();
        }
        this.l = on2Var2;
        if (siVar.e() != null) {
            this.j = siVar.e().a();
        }
        if (siVar.k() != null) {
            this.m = siVar.k().a();
        } else {
            this.m = null;
        }
        if (siVar.d() != null) {
            this.n = siVar.d().a();
        } else {
            this.n = null;
        }
    }

    public void a(com.airbnb.lottie.model.layer.a aVar) {
        aVar.i(this.j);
        aVar.i(this.m);
        aVar.i(this.n);
        aVar.i(this.f);
        aVar.i(this.g);
        aVar.i(this.h);
        aVar.i(this.i);
        aVar.i(this.k);
        aVar.i(this.l);
    }

    public void b(u40.b bVar) {
        u40 u40Var = this.j;
        if (u40Var != null) {
            u40Var.a(bVar);
        }
        u40 u40Var2 = this.m;
        if (u40Var2 != null) {
            u40Var2.a(bVar);
        }
        u40 u40Var3 = this.n;
        if (u40Var3 != null) {
            u40Var3.a(bVar);
        }
        u40 u40Var4 = this.f;
        if (u40Var4 != null) {
            u40Var4.a(bVar);
        }
        u40 u40Var5 = this.g;
        if (u40Var5 != null) {
            u40Var5.a(bVar);
        }
        u40 u40Var6 = this.h;
        if (u40Var6 != null) {
            u40Var6.a(bVar);
        }
        u40 u40Var7 = this.i;
        if (u40Var7 != null) {
            u40Var7.a(bVar);
        }
        on2 on2Var = this.k;
        if (on2Var != null) {
            on2Var.a(bVar);
        }
        on2 on2Var2 = this.l;
        if (on2Var2 != null) {
            on2Var2.a(bVar);
        }
    }

    public boolean c(Object obj, be4 be4Var) {
        if (obj == wd4.f) {
            u40 u40Var = this.f;
            if (u40Var == null) {
                this.f = new xj8(be4Var, new PointF());
                return true;
            }
            u40Var.n(be4Var);
            return true;
        } else if (obj == wd4.g) {
            u40 u40Var2 = this.g;
            if (u40Var2 == null) {
                this.g = new xj8(be4Var, new PointF());
                return true;
            }
            u40Var2.n(be4Var);
            return true;
        } else {
            if (obj == wd4.h) {
                u40 u40Var3 = this.g;
                if (u40Var3 instanceof yk7) {
                    ((yk7) u40Var3).r(be4Var);
                    return true;
                }
            }
            if (obj == wd4.i) {
                u40 u40Var4 = this.g;
                if (u40Var4 instanceof yk7) {
                    ((yk7) u40Var4).s(be4Var);
                    return true;
                }
            }
            if (obj == wd4.f674o) {
                u40 u40Var5 = this.h;
                if (u40Var5 == null) {
                    this.h = new xj8(be4Var, new nr6());
                    return true;
                }
                u40Var5.n(be4Var);
                return true;
            } else if (obj == wd4.p) {
                u40 u40Var6 = this.i;
                if (u40Var6 == null) {
                    this.i = new xj8(be4Var, Float.valueOf(0.0f));
                    return true;
                }
                u40Var6.n(be4Var);
                return true;
            } else if (obj == wd4.c) {
                u40 u40Var7 = this.j;
                if (u40Var7 == null) {
                    this.j = new xj8(be4Var, 100);
                    return true;
                }
                u40Var7.n(be4Var);
                return true;
            } else if (obj == wd4.C) {
                u40 u40Var8 = this.m;
                if (u40Var8 == null) {
                    this.m = new xj8(be4Var, Float.valueOf(100.0f));
                    return true;
                }
                u40Var8.n(be4Var);
                return true;
            } else if (obj == wd4.D) {
                u40 u40Var9 = this.n;
                if (u40Var9 == null) {
                    this.n = new xj8(be4Var, Float.valueOf(100.0f));
                    return true;
                }
                u40Var9.n(be4Var);
                return true;
            } else if (obj == wd4.q) {
                if (this.k == null) {
                    this.k = new on2(Collections.singletonList(new oy3(Float.valueOf(0.0f))));
                }
                this.k.n(be4Var);
                return true;
            } else if (obj == wd4.r) {
                if (this.l == null) {
                    this.l = new on2(Collections.singletonList(new oy3(Float.valueOf(0.0f))));
                }
                this.l.n(be4Var);
                return true;
            } else {
                return false;
            }
        }
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public u40 e() {
        return this.n;
    }

    public Matrix f() {
        float cos;
        float sin;
        float p;
        PointF pointF;
        this.a.reset();
        u40 u40Var = this.g;
        if (u40Var != null && (pointF = (PointF) u40Var.h()) != null) {
            float f = pointF.x;
            if (f != 0.0f || pointF.y != 0.0f) {
                this.a.preTranslate(f, pointF.y);
            }
        }
        u40 u40Var2 = this.i;
        if (u40Var2 != null) {
            if (u40Var2 instanceof xj8) {
                p = ((Float) u40Var2.h()).floatValue();
            } else {
                p = ((on2) u40Var2).p();
            }
            if (p != 0.0f) {
                this.a.preRotate(p);
            }
        }
        on2 on2Var = this.k;
        if (on2Var != null) {
            on2 on2Var2 = this.l;
            if (on2Var2 == null) {
                cos = 0.0f;
            } else {
                cos = (float) Math.cos(Math.toRadians((-on2Var2.p()) + 90.0f));
            }
            on2 on2Var3 = this.l;
            if (on2Var3 == null) {
                sin = 1.0f;
            } else {
                sin = (float) Math.sin(Math.toRadians((-on2Var3.p()) + 90.0f));
            }
            float tan = (float) Math.tan(Math.toRadians(on2Var.p()));
            d();
            float[] fArr = this.e;
            fArr[0] = cos;
            fArr[1] = sin;
            float f2 = -sin;
            fArr[3] = f2;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.b.setValues(fArr);
            d();
            float[] fArr2 = this.e;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.c.setValues(fArr2);
            d();
            float[] fArr3 = this.e;
            fArr3[0] = cos;
            fArr3[1] = f2;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.d.setValues(fArr3);
            this.c.preConcat(this.b);
            this.d.preConcat(this.c);
            this.a.preConcat(this.d);
        }
        u40 u40Var3 = this.h;
        if (u40Var3 != null) {
            nr6 nr6Var = (nr6) u40Var3.h();
            if (nr6Var.b() != 1.0f || nr6Var.c() != 1.0f) {
                this.a.preScale(nr6Var.b(), nr6Var.c());
            }
        }
        u40 u40Var4 = this.f;
        if (u40Var4 != null) {
            PointF pointF2 = (PointF) u40Var4.h();
            float f3 = pointF2.x;
            if (f3 != 0.0f || pointF2.y != 0.0f) {
                this.a.preTranslate(-f3, -pointF2.y);
            }
        }
        return this.a;
    }

    public Matrix g(float f) {
        PointF pointF;
        nr6 nr6Var;
        float f2;
        u40 u40Var = this.g;
        PointF pointF2 = null;
        if (u40Var == null) {
            pointF = null;
        } else {
            pointF = (PointF) u40Var.h();
        }
        u40 u40Var2 = this.h;
        if (u40Var2 == null) {
            nr6Var = null;
        } else {
            nr6Var = (nr6) u40Var2.h();
        }
        this.a.reset();
        if (pointF != null) {
            this.a.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (nr6Var != null) {
            double d = f;
            this.a.preScale((float) Math.pow(nr6Var.b(), d), (float) Math.pow(nr6Var.c(), d));
        }
        u40 u40Var3 = this.i;
        if (u40Var3 != null) {
            float floatValue = ((Float) u40Var3.h()).floatValue();
            u40 u40Var4 = this.f;
            if (u40Var4 != null) {
                pointF2 = (PointF) u40Var4.h();
            }
            Matrix matrix = this.a;
            float f3 = floatValue * f;
            float f4 = 0.0f;
            if (pointF2 == null) {
                f2 = 0.0f;
            } else {
                f2 = pointF2.x;
            }
            if (pointF2 != null) {
                f4 = pointF2.y;
            }
            matrix.preRotate(f3, f2, f4);
        }
        return this.a;
    }

    public u40 h() {
        return this.j;
    }

    public u40 i() {
        return this.m;
    }

    public void j(float f) {
        u40 u40Var = this.j;
        if (u40Var != null) {
            u40Var.m(f);
        }
        u40 u40Var2 = this.m;
        if (u40Var2 != null) {
            u40Var2.m(f);
        }
        u40 u40Var3 = this.n;
        if (u40Var3 != null) {
            u40Var3.m(f);
        }
        u40 u40Var4 = this.f;
        if (u40Var4 != null) {
            u40Var4.m(f);
        }
        u40 u40Var5 = this.g;
        if (u40Var5 != null) {
            u40Var5.m(f);
        }
        u40 u40Var6 = this.h;
        if (u40Var6 != null) {
            u40Var6.m(f);
        }
        u40 u40Var7 = this.i;
        if (u40Var7 != null) {
            u40Var7.m(f);
        }
        on2 on2Var = this.k;
        if (on2Var != null) {
            on2Var.m(f);
        }
        on2 on2Var2 = this.l;
        if (on2Var2 != null) {
            on2Var2.m(f);
        }
    }
}
