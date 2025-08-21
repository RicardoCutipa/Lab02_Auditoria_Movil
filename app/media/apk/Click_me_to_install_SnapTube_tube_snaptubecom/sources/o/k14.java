package o;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
/* loaded from: classes.dex */
public final class k14 implements jj6, zl3 {
    public final Resources a;
    public final jj6 b;

    public k14(Resources resources, jj6 jj6Var) {
        this.a = (Resources) w16.d(resources);
        this.b = (jj6) w16.d(jj6Var);
    }

    public static jj6 f(Resources resources, jj6 jj6Var) {
        if (jj6Var == null) {
            return null;
        }
        return new k14(resources, jj6Var);
    }

    @Override // o.jj6
    public int a() {
        return this.b.a();
    }

    @Override // o.zl3
    public void b() {
        jj6 jj6Var = this.b;
        if (jj6Var instanceof zl3) {
            ((zl3) jj6Var).b();
        }
    }

    @Override // o.jj6
    public void c() {
        this.b.c();
    }

    @Override // o.jj6
    /* renamed from: d */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.a, (Bitmap) this.b.get());
    }

    @Override // o.jj6
    public Class e() {
        return BitmapDrawable.class;
    }
}
