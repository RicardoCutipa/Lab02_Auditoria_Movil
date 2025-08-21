package o;

import android.graphics.Bitmap;
/* loaded from: classes.dex */
public class qa0 implements jj6, zl3 {
    public final Bitmap a;
    public final la0 b;

    public qa0(Bitmap bitmap, la0 la0Var) {
        this.a = (Bitmap) w16.e(bitmap, "Bitmap must not be null");
        this.b = (la0) w16.e(la0Var, "BitmapPool must not be null");
    }

    public static qa0 f(Bitmap bitmap, la0 la0Var) {
        if (bitmap == null) {
            return null;
        }
        return new qa0(bitmap, la0Var);
    }

    @Override // o.jj6
    public int a() {
        return oi8.h(this.a);
    }

    @Override // o.zl3
    public void b() {
        this.a.prepareToDraw();
    }

    @Override // o.jj6
    public void c() {
        this.b.b(this.a);
    }

    @Override // o.jj6
    /* renamed from: d */
    public Bitmap get() {
        return this.a;
    }

    @Override // o.jj6
    public Class e() {
        return Bitmap.class;
    }
}
