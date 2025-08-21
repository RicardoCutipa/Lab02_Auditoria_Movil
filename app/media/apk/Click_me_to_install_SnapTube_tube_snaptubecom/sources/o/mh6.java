package o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import o.u40;
/* loaded from: classes.dex */
public class mh6 implements kx1, dn5, rz2, u40.b, iy3 {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final LottieDrawable c;
    public final com.airbnb.lottie.model.layer.a d;
    public final String e;
    public final boolean f;
    public final u40 g;
    public final u40 h;
    public final u78 i;
    public q31 j;

    public mh6(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, lh6 lh6Var) {
        this.c = lottieDrawable;
        this.d = aVar;
        this.e = lh6Var.c();
        this.f = lh6Var.f();
        u40 a = lh6Var.b().a();
        this.g = a;
        aVar.i(a);
        a.a(this);
        u40 a2 = lh6Var.d().a();
        this.h = a2;
        aVar.i(a2);
        a2.a(this);
        u78 b = lh6Var.e().b();
        this.i = b;
        b.a(aVar);
        b.b(this);
    }

    @Override // o.u40.b
    public void a() {
        this.c.invalidateSelf();
    }

    @Override // o.p31
    public void b(List list, List list2) {
        this.j.b(list, list2);
    }

    @Override // o.hy3
    public void c(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
        bu4.k(gy3Var, i, list, gy3Var2, this);
    }

    @Override // o.hy3
    public void d(Object obj, be4 be4Var) {
        if (this.i.c(obj, be4Var)) {
            return;
        }
        if (obj == wd4.u) {
            this.g.n(be4Var);
        } else if (obj == wd4.v) {
            this.h.n(be4Var);
        }
    }

    @Override // o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        this.j.f(rectF, matrix, z);
    }

    @Override // o.rz2
    public void g(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((p31) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new q31(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // o.p31
    public String getName() {
        return this.e;
    }

    @Override // o.kx1
    public void h(Canvas canvas, Matrix matrix, int i) {
        float floatValue = ((Float) this.g.h()).floatValue();
        float floatValue2 = ((Float) this.h.h()).floatValue();
        float floatValue3 = ((Float) this.i.i().h()).floatValue() / 100.0f;
        float floatValue4 = ((Float) this.i.e().h()).floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.g(f + floatValue2));
            this.j.h(canvas, this.a, (int) (i * bu4.i(floatValue3, floatValue4, f / floatValue)));
        }
    }

    @Override // o.dn5
    public Path z() {
        Path z = this.j.z();
        this.b.reset();
        float floatValue = ((Float) this.g.h()).floatValue();
        float floatValue2 = ((Float) this.h.h()).floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            this.a.set(this.i.g(i + floatValue2));
            this.b.addPath(z, this.a);
        }
        return this.b;
    }
}
