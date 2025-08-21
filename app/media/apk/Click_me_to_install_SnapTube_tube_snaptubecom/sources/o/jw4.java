package o;

import android.content.Context;
import android.graphics.Rect;
/* loaded from: classes3.dex */
public class jw4 {
    public final Context a;
    public final Rect b = new Rect();
    public final Rect c = new Rect();
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final Rect g = new Rect();
    public final Rect h = new Rect();
    public final Rect i = new Rect();
    public final float j;

    public jw4(Context context, float f) {
        this.a = context.getApplicationContext();
        this.j = f;
    }

    public final void a(Rect rect, Rect rect2) {
        rect2.set(nm1.g(rect.left, this.a), nm1.g(rect.top, this.a), nm1.g(rect.right, this.a), nm1.g(rect.bottom, this.a));
    }

    public Rect b() {
        return this.g;
    }

    public Rect c() {
        return this.h;
    }

    public Rect d() {
        return this.i;
    }

    public Rect e() {
        return this.d;
    }

    public Rect f() {
        return this.e;
    }

    public Rect g() {
        return this.c;
    }

    public void h(int i, int i2, int i3, int i4) {
        this.f.set(i, i2, i3 + i, i4 + i2);
        a(this.f, this.g);
    }

    public void i(int i, int i2, int i3, int i4) {
        this.h.set(i, i2, i3 + i, i4 + i2);
        a(this.h, this.i);
    }

    public void j(int i, int i2, int i3, int i4) {
        this.d.set(i, i2, i3 + i, i4 + i2);
        a(this.d, this.e);
    }

    public void k(int i, int i2) {
        this.b.set(0, 0, i, i2);
        a(this.b, this.c);
    }
}
