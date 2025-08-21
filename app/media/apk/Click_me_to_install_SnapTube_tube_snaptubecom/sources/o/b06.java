package o;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public class b06 implements dn5, u40.b, iy3 {
    public final String b;
    public final LottieDrawable c;
    public final PolystarShape.Type d;
    public final boolean e;
    public final boolean f;
    public final u40 g;
    public final u40 h;
    public final u40 i;
    public final u40 j;
    public final u40 k;
    public final u40 l;
    public final u40 m;

    /* renamed from: o  reason: collision with root package name */
    public boolean f529o;
    public final Path a = new Path();
    public final zz0 n = new zz0();

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b06(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, PolystarShape polystarShape) {
        this.c = lottieDrawable;
        this.b = polystarShape.d();
        PolystarShape.Type j = polystarShape.j();
        this.d = j;
        this.e = polystarShape.k();
        this.f = polystarShape.l();
        u40 a2 = polystarShape.g().a();
        this.g = a2;
        u40 a3 = polystarShape.h().a();
        this.h = a3;
        u40 a4 = polystarShape.i().a();
        this.i = a4;
        u40 a5 = polystarShape.e().a();
        this.k = a5;
        u40 a6 = polystarShape.f().a();
        this.m = a6;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (j == type) {
            this.j = polystarShape.b().a();
            this.l = polystarShape.c().a();
        } else {
            this.j = null;
            this.l = null;
        }
        aVar.i(a2);
        aVar.i(a3);
        aVar.i(a4);
        aVar.i(a5);
        aVar.i(a6);
        if (j == type) {
            aVar.i(this.j);
            aVar.i(this.l);
        }
        a2.a(this);
        a3.a(this);
        a4.a(this);
        a5.a(this);
        a6.a(this);
        if (j == type) {
            this.j.a(this);
            this.l.a(this);
        }
    }

    private void j() {
        this.f529o = false;
        this.c.invalidateSelf();
    }

    @Override // o.u40.b
    public void a() {
        j();
    }

    @Override // o.p31
    public void b(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            p31 p31Var = (p31) list.get(i);
            if (p31Var instanceof n98) {
                n98 n98Var = (n98) p31Var;
                if (n98Var.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.n.a(n98Var);
                    n98Var.c(this);
                }
            }
        }
    }

    @Override // o.hy3
    public void c(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
        bu4.k(gy3Var, i, list, gy3Var2, this);
    }

    @Override // o.hy3
    public void d(Object obj, be4 be4Var) {
        u40 u40Var;
        u40 u40Var2;
        if (obj == wd4.w) {
            this.g.n(be4Var);
        } else if (obj == wd4.x) {
            this.i.n(be4Var);
        } else if (obj == wd4.n) {
            this.h.n(be4Var);
        } else if (obj == wd4.y && (u40Var2 = this.j) != null) {
            u40Var2.n(be4Var);
        } else if (obj == wd4.z) {
            this.k.n(be4Var);
        } else if (obj == wd4.A && (u40Var = this.l) != null) {
            u40Var.n(be4Var);
        } else if (obj == wd4.B) {
            this.m.n(be4Var);
        }
    }

    public final void g() {
        double floatValue;
        int i;
        double d;
        double d2;
        double d3;
        int floor = (int) Math.floor(((Float) this.g.h()).floatValue());
        u40 u40Var = this.i;
        if (u40Var == null) {
            floatValue = 0.0d;
        } else {
            floatValue = ((Float) u40Var.h()).floatValue();
        }
        double radians = Math.toRadians(floatValue - 90.0d);
        double d4 = floor;
        float floatValue2 = ((Float) this.m.h()).floatValue() / 100.0f;
        float floatValue3 = ((Float) this.k.h()).floatValue();
        double d5 = floatValue3;
        float cos = (float) (Math.cos(radians) * d5);
        float sin = (float) (Math.sin(radians) * d5);
        this.a.moveTo(cos, sin);
        double d6 = (float) (6.283185307179586d / d4);
        double d7 = radians + d6;
        double ceil = Math.ceil(d4);
        int i2 = 0;
        while (i2 < ceil) {
            float cos2 = (float) (Math.cos(d7) * d5);
            double d8 = ceil;
            float sin2 = (float) (d5 * Math.sin(d7));
            if (floatValue2 != 0.0f) {
                d2 = d5;
                i = i2;
                d = d7;
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                d3 = d6;
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float f = floatValue3 * floatValue2 * 0.25f;
                this.a.cubicTo(cos - (cos3 * f), sin - (((float) Math.sin(atan2)) * f), cos2 + (((float) Math.cos(atan22)) * f), sin2 + (f * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                i = i2;
                d = d7;
                d2 = d5;
                d3 = d6;
                this.a.lineTo(cos2, sin2);
            }
            d7 = d + d3;
            i2 = i + 1;
            sin = sin2;
            cos = cos2;
            ceil = d8;
            d5 = d2;
            d6 = d3;
        }
        PointF pointF = (PointF) this.h.h();
        this.a.offset(pointF.x, pointF.y);
        this.a.close();
    }

    @Override // o.p31
    public String getName() {
        return this.b;
    }

    public final void i() {
        double floatValue;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        double d;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        double d2;
        float f10;
        float f11;
        float f12;
        double d3;
        float f13;
        float f14;
        float f15;
        float f16;
        float floatValue2 = ((Float) this.g.h()).floatValue();
        u40 u40Var = this.i;
        if (u40Var == null) {
            floatValue = 0.0d;
        } else {
            floatValue = ((Float) u40Var.h()).floatValue();
        }
        double radians = Math.toRadians(floatValue - 90.0d);
        double d4 = floatValue2;
        float f17 = (float) (6.283185307179586d / d4);
        if (this.f) {
            f17 *= -1.0f;
        }
        float f18 = f17 / 2.0f;
        float f19 = floatValue2 - ((int) floatValue2);
        int i2 = (f19 > 0.0f ? 1 : (f19 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (1.0f - f19) * f18;
        }
        float floatValue3 = ((Float) this.k.h()).floatValue();
        float floatValue4 = ((Float) this.j.h()).floatValue();
        u40 u40Var2 = this.l;
        if (u40Var2 != null) {
            f = ((Float) u40Var2.h()).floatValue() / 100.0f;
        } else {
            f = 0.0f;
        }
        u40 u40Var3 = this.m;
        if (u40Var3 != null) {
            f2 = ((Float) u40Var3.h()).floatValue() / 100.0f;
        } else {
            f2 = 0.0f;
        }
        if (i2 != 0) {
            f6 = ((floatValue3 - floatValue4) * f19) + floatValue4;
            i = i2;
            double d5 = f6;
            float cos = (float) (d5 * Math.cos(radians));
            f5 = (float) (d5 * Math.sin(radians));
            this.a.moveTo(cos, f5);
            d = radians + ((f17 * f19) / 2.0f);
            f3 = cos;
            f4 = f18;
        } else {
            i = i2;
            double d6 = floatValue3;
            float cos2 = (float) (Math.cos(radians) * d6);
            float sin = (float) (d6 * Math.sin(radians));
            this.a.moveTo(cos2, sin);
            f3 = cos2;
            f4 = f18;
            d = radians + f4;
            f5 = sin;
            f6 = 0.0f;
        }
        double ceil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f20 = f4;
        float f21 = f3;
        boolean z = false;
        while (true) {
            double d7 = i3;
            if (d7 < ceil) {
                if (z) {
                    f7 = floatValue3;
                } else {
                    f7 = floatValue4;
                }
                int i4 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
                if (i4 != 0 && d7 == ceil - 2.0d) {
                    f8 = f17;
                    f9 = (f17 * f19) / 2.0f;
                } else {
                    f8 = f17;
                    f9 = f20;
                }
                if (i4 != 0 && d7 == ceil - 1.0d) {
                    d2 = d7;
                    f10 = f6;
                } else {
                    d2 = d7;
                    f10 = f6;
                    f6 = f7;
                }
                double d8 = f6;
                double d9 = ceil;
                float cos3 = (float) (d8 * Math.cos(d));
                float sin2 = (float) (d8 * Math.sin(d));
                if (f == 0.0f && f2 == 0.0f) {
                    this.a.lineTo(cos3, sin2);
                    d3 = d;
                    f11 = f;
                    f12 = f2;
                } else {
                    f11 = f;
                    double atan2 = (float) (Math.atan2(f5, f21) - 1.5707963267948966d);
                    float cos4 = (float) Math.cos(atan2);
                    float sin3 = (float) Math.sin(atan2);
                    f12 = f2;
                    d3 = d;
                    double atan22 = (float) (Math.atan2(sin2, cos3) - 1.5707963267948966d);
                    float cos5 = (float) Math.cos(atan22);
                    float sin4 = (float) Math.sin(atan22);
                    if (z) {
                        f13 = f11;
                    } else {
                        f13 = f12;
                    }
                    if (z) {
                        f14 = f12;
                    } else {
                        f14 = f11;
                    }
                    if (z) {
                        f15 = floatValue4;
                    } else {
                        f15 = floatValue3;
                    }
                    if (z) {
                        f16 = floatValue3;
                    } else {
                        f16 = floatValue4;
                    }
                    float f22 = f15 * f13 * 0.47829f;
                    float f23 = cos4 * f22;
                    float f24 = f22 * sin3;
                    float f25 = f16 * f14 * 0.47829f;
                    float f26 = cos5 * f25;
                    float f27 = f25 * sin4;
                    if (i != 0) {
                        if (i3 == 0) {
                            f23 *= f19;
                            f24 *= f19;
                        } else if (d2 == d9 - 1.0d) {
                            f26 *= f19;
                            f27 *= f19;
                        }
                    }
                    this.a.cubicTo(f21 - f23, f5 - f24, cos3 + f26, sin2 + f27, cos3, sin2);
                }
                d = d3 + f9;
                z = !z;
                i3++;
                f21 = cos3;
                f5 = sin2;
                f2 = f12;
                f = f11;
                f6 = f10;
                f17 = f8;
                ceil = d9;
            } else {
                PointF pointF = (PointF) this.h.h();
                this.a.offset(pointF.x, pointF.y);
                this.a.close();
                return;
            }
        }
    }

    @Override // o.dn5
    public Path z() {
        if (this.f529o) {
            return this.a;
        }
        this.a.reset();
        if (this.e) {
            this.f529o = true;
            return this.a;
        }
        int i = a.a[this.d.ordinal()];
        if (i != 1) {
            if (i == 2) {
                g();
            }
        } else {
            i();
        }
        this.a.close();
        this.n.b(this.a);
        this.f529o = true;
        return this.a;
    }
}
