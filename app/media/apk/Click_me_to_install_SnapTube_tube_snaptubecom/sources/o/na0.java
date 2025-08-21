package o;

import android.graphics.Bitmap;
/* loaded from: classes.dex */
public class na0 implements la0 {
    @Override // o.la0
    public void b(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // o.la0
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return get(i, i2, config);
    }

    @Override // o.la0
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // o.la0
    public void c() {
    }

    @Override // o.la0
    public void a(int i) {
    }
}
