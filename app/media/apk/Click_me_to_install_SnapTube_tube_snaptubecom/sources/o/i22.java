package o;

import android.graphics.Bitmap;
/* loaded from: classes.dex */
public final class i22 implements ma0 {
    @Override // o.ma0
    public void b(Bitmap bitmap) {
        cr3.f(bitmap, "bitmap");
        bitmap.recycle();
    }

    public final void c(Bitmap.Config config) {
        if (!b.d(config)) {
            return;
        }
        throw new IllegalArgumentException("Cannot create a mutable hardware bitmap.".toString());
    }

    @Override // o.ma0
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        cr3.f(config, "config");
        c(config);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        cr3.e(createBitmap, "createBitmap(width, height, config)");
        return createBitmap;
    }

    @Override // o.ma0
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        cr3.f(config, "config");
        return d(i, i2, config);
    }

    @Override // o.ma0
    public void a(int i) {
    }
}
