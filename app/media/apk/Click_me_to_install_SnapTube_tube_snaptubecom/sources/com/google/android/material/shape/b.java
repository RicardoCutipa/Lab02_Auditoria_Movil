package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import o.x02;
import o.x51;
import o.y51;
/* loaded from: classes2.dex */
public class b {
    public final com.google.android.material.shape.c[] a = new com.google.android.material.shape.c[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final com.google.android.material.shape.c g = new com.google.android.material.shape.c();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public boolean l = true;

    /* loaded from: classes2.dex */
    public static class a {
        public static final b a = new b();
    }

    /* renamed from: com.google.android.material.shape.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0237b {
        void a(com.google.android.material.shape.c cVar, Matrix matrix, int i);

        void b(com.google.android.material.shape.c cVar, Matrix matrix, int i);
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public final com.google.android.material.shape.a a;
        public final Path b;
        public final RectF c;
        public final InterfaceC0237b d;
        public final float e;

        public c(com.google.android.material.shape.a aVar, float f, RectF rectF, InterfaceC0237b interfaceC0237b, Path path) {
            this.d = interfaceC0237b;
            this.a = aVar;
            this.e = f;
            this.c = rectF;
            this.b = path;
        }
    }

    public b() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new com.google.android.material.shape.c();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    public static b k() {
        return a.a;
    }

    public final float a(int i) {
        return (i + 1) * 90;
    }

    public final void b(c cVar, int i) {
        this.h[0] = this.a[i].k();
        this.h[1] = this.a[i].l();
        this.b[i].mapPoints(this.h);
        if (i == 0) {
            Path path = cVar.b;
            float[] fArr = this.h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.b;
            float[] fArr2 = this.h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.a[i].d(this.b[i], cVar.b);
        InterfaceC0237b interfaceC0237b = cVar.d;
        if (interfaceC0237b != null) {
            interfaceC0237b.a(this.a[i], this.b[i], i);
        }
    }

    public final void c(c cVar, int i) {
        int i2 = (i + 1) % 4;
        this.h[0] = this.a[i].i();
        this.h[1] = this.a[i].j();
        this.b[i].mapPoints(this.h);
        this.i[0] = this.a[i2].k();
        this.i[1] = this.a[i2].l();
        this.b[i2].mapPoints(this.i);
        float[] fArr = this.h;
        float f = fArr[0];
        float[] fArr2 = this.i;
        float max = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float i3 = i(cVar.c, i);
        this.g.n(0.0f, 0.0f);
        x02 j = j(i, cVar.a);
        j.b(max, i3, cVar.e, this.g);
        this.j.reset();
        this.g.d(this.c[i], this.j);
        if (this.l && (j.a() || l(this.j, i) || l(this.j, i2))) {
            Path path = this.j;
            path.op(path, this.f, Path.Op.DIFFERENCE);
            this.h[0] = this.g.k();
            this.h[1] = this.g.l();
            this.c[i].mapPoints(this.h);
            Path path2 = this.e;
            float[] fArr3 = this.h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.g.d(this.c[i], this.e);
        } else {
            this.g.d(this.c[i], cVar.b);
        }
        InterfaceC0237b interfaceC0237b = cVar.d;
        if (interfaceC0237b != null) {
            interfaceC0237b.b(this.g, this.c[i], i);
        }
    }

    public void d(com.google.android.material.shape.a aVar, float f, RectF rectF, Path path) {
        e(aVar, f, rectF, null, path);
    }

    public void e(com.google.android.material.shape.a aVar, float f, RectF rectF, InterfaceC0237b interfaceC0237b, Path path) {
        path.rewind();
        this.e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(aVar, f, rectF, interfaceC0237b, path);
        for (int i = 0; i < 4; i++) {
            m(cVar, i);
            n(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            b(cVar, i2);
            c(cVar, i2);
        }
        path.close();
        this.e.close();
        if (!this.e.isEmpty()) {
            path.op(this.e, Path.Op.UNION);
        }
    }

    public final void f(int i, RectF rectF, PointF pointF) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    pointF.set(rectF.right, rectF.top);
                    return;
                } else {
                    pointF.set(rectF.left, rectF.top);
                    return;
                }
            }
            pointF.set(rectF.left, rectF.bottom);
            return;
        }
        pointF.set(rectF.right, rectF.bottom);
    }

    public final x51 g(int i, com.google.android.material.shape.a aVar) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return aVar.t();
                }
                return aVar.r();
            }
            return aVar.j();
        }
        return aVar.l();
    }

    public final y51 h(int i, com.google.android.material.shape.a aVar) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return aVar.s();
                }
                return aVar.q();
            }
            return aVar.i();
        }
        return aVar.k();
    }

    public final float i(RectF rectF, int i) {
        float[] fArr = this.h;
        com.google.android.material.shape.c cVar = this.a[i];
        fArr[0] = cVar.c;
        fArr[1] = cVar.d;
        this.b[i].mapPoints(fArr);
        if (i != 1 && i != 3) {
            return Math.abs(rectF.centerY() - this.h[1]);
        }
        return Math.abs(rectF.centerX() - this.h[0]);
    }

    public final x02 j(int i, com.google.android.material.shape.a aVar) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return aVar.o();
                }
                return aVar.p();
            }
            return aVar.n();
        }
        return aVar.h();
    }

    public final boolean l(Path path, int i) {
        this.k.reset();
        this.a[i].d(this.b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (!rectF.isEmpty()) {
            return true;
        }
        if (rectF.width() > 1.0f && rectF.height() > 1.0f) {
            return true;
        }
        return false;
    }

    public final void m(c cVar, int i) {
        h(i, cVar.a).c(this.a[i], 90.0f, cVar.e, cVar.c, g(i, cVar.a));
        float a2 = a(i);
        this.b[i].reset();
        f(i, cVar.c, this.d);
        Matrix matrix = this.b[i];
        PointF pointF = this.d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.b[i].preRotate(a2);
    }

    public final void n(int i) {
        this.h[0] = this.a[i].i();
        this.h[1] = this.a[i].j();
        this.b[i].mapPoints(this.h);
        float a2 = a(i);
        this.c[i].reset();
        Matrix matrix = this.c[i];
        float[] fArr = this.h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.c[i].preRotate(a2);
    }
}
