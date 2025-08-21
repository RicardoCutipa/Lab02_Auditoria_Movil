package o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public class q31 implements kx1, dn5, u40.b, hy3 {
    public final Paint a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final List h;
    public final LottieDrawable i;
    public List j;
    public u78 k;

    public q31(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, k67 k67Var) {
        this(lottieDrawable, aVar, k67Var.c(), k67Var.d(), g(lottieDrawable, aVar, k67Var.b()), i(k67Var.b()));
    }

    public static List g(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            p31 a = ((i41) list.get(i)).a(lottieDrawable, aVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    public static si i(List list) {
        for (int i = 0; i < list.size(); i++) {
            i41 i41Var = (i41) list.get(i);
            if (i41Var instanceof si) {
                return (si) i41Var;
            }
        }
        return null;
    }

    @Override // o.u40.b
    public void a() {
        this.i.invalidateSelf();
    }

    @Override // o.p31
    public void b(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.h.size());
        arrayList.addAll(list);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            p31 p31Var = (p31) this.h.get(size);
            p31Var.b(arrayList, this.h.subList(0, size));
            arrayList.add(p31Var);
        }
    }

    @Override // o.hy3
    public void c(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
        if (!gy3Var.g(getName(), i) && !"__container".equals(getName())) {
            return;
        }
        if (!"__container".equals(getName())) {
            gy3Var2 = gy3Var2.a(getName());
            if (gy3Var.c(getName(), i)) {
                list.add(gy3Var2.i(this));
            }
        }
        if (gy3Var.h(getName(), i)) {
            int e = i + gy3Var.e(getName(), i);
            for (int i2 = 0; i2 < this.h.size(); i2++) {
                p31 p31Var = (p31) this.h.get(i2);
                if (p31Var instanceof hy3) {
                    ((hy3) p31Var).c(gy3Var, e, list, gy3Var2);
                }
            }
        }
    }

    @Override // o.hy3
    public void d(Object obj, be4 be4Var) {
        u78 u78Var = this.k;
        if (u78Var != null) {
            u78Var.c(obj, be4Var);
        }
    }

    @Override // o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        this.c.set(matrix);
        u78 u78Var = this.k;
        if (u78Var != null) {
            this.c.preConcat(u78Var.f());
        }
        this.e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            p31 p31Var = (p31) this.h.get(size);
            if (p31Var instanceof kx1) {
                ((kx1) p31Var).f(this.e, this.c, z);
                rectF.union(this.e);
            }
        }
    }

    @Override // o.p31
    public String getName() {
        return this.f;
    }

    @Override // o.kx1
    public void h(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        int intValue;
        if (this.g) {
            return;
        }
        this.c.set(matrix);
        u78 u78Var = this.k;
        if (u78Var != null) {
            this.c.preConcat(u78Var.f());
            if (this.k.h() == null) {
                intValue = 100;
            } else {
                intValue = ((Integer) this.k.h().h()).intValue();
            }
            i = (int) ((((intValue / 100.0f) * i) / 255.0f) * 255.0f);
        }
        if (this.i.e0() && l() && i != 255) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            f(this.b, this.c, true);
            this.a.setAlpha(i);
            zi8.m(canvas, this.b, this.a);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            Object obj = this.h.get(size);
            if (obj instanceof kx1) {
                ((kx1) obj).h(canvas, this.c, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public List j() {
        if (this.j == null) {
            this.j = new ArrayList();
            for (int i = 0; i < this.h.size(); i++) {
                p31 p31Var = (p31) this.h.get(i);
                if (p31Var instanceof dn5) {
                    this.j.add((dn5) p31Var);
                }
            }
        }
        return this.j;
    }

    public Matrix k() {
        u78 u78Var = this.k;
        if (u78Var != null) {
            return u78Var.f();
        }
        this.c.reset();
        return this.c;
    }

    public final boolean l() {
        int i = 0;
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if ((this.h.get(i2) instanceof kx1) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // o.dn5
    public Path z() {
        this.c.reset();
        u78 u78Var = this.k;
        if (u78Var != null) {
            this.c.set(u78Var.f());
        }
        this.d.reset();
        if (this.g) {
            return this.d;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            p31 p31Var = (p31) this.h.get(size);
            if (p31Var instanceof dn5) {
                this.d.addPath(((dn5) p31Var).z(), this.c);
            }
        }
        return this.d;
    }

    public q31(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, String str, boolean z, List list, si siVar) {
        this.a = new cz3();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = lottieDrawable;
        this.g = z;
        this.h = list;
        if (siVar != null) {
            u78 b = siVar.b();
            this.k = b;
            b.a(aVar);
            this.k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            p31 p31Var = (p31) list.get(size);
            if (p31Var instanceof rz2) {
                arrayList.add((rz2) p31Var);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((rz2) arrayList.get(size2)).g(list.listIterator(list.size()));
        }
    }
}
