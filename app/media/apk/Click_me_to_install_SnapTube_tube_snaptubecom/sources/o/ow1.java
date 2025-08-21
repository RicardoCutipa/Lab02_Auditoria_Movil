package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.size.OriginalSize;
import coil.size.PixelSize;
import coil.size.Scale;
import coil.size.Size;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes.dex */
public final class ow1 {
    public static final a b = new a(null);
    public final ma0 a;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ow1(ma0 ma0Var) {
        cr3.f(ma0Var, "bitmapPool");
        this.a = ma0Var;
    }

    public final Bitmap a(Drawable drawable, Bitmap.Config config, Size size, Scale scale, boolean z) {
        cr3.f(drawable, "drawable");
        cr3.f(config, "config");
        cr3.f(size, Format.Fields.SIZE);
        cr3.f(scale, "scale");
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            cr3.e(bitmap, "bitmap");
            if (b(bitmap, config) && c(z, size, bitmap, scale)) {
                return bitmap;
            }
        }
        Drawable mutate = drawable.mutate();
        cr3.e(mutate, "drawable.mutate()");
        int i = f.i(mutate);
        int i2 = 512;
        if (i <= 0) {
            i = 512;
        }
        int d = f.d(mutate);
        if (d > 0) {
            i2 = d;
        }
        PixelSize b2 = je1.b(i, i2, size, scale);
        int a2 = b2.a();
        int b3 = b2.b();
        Bitmap bitmap2 = this.a.get(a2, b3, b.e(config));
        Rect bounds = mutate.getBounds();
        cr3.e(bounds, "bounds");
        int i3 = bounds.left;
        int i4 = bounds.top;
        int i5 = bounds.right;
        int i6 = bounds.bottom;
        mutate.setBounds(0, 0, a2, b3);
        mutate.draw(new Canvas(bitmap2));
        mutate.setBounds(i3, i4, i5, i6);
        return bitmap2;
    }

    public final boolean b(Bitmap bitmap, Bitmap.Config config) {
        if (bitmap.getConfig() == b.e(config)) {
            return true;
        }
        return false;
    }

    public final boolean c(boolean z, Size size, Bitmap bitmap, Scale scale) {
        if (!z && !(size instanceof OriginalSize) && !cr3.a(size, je1.b(bitmap.getWidth(), bitmap.getHeight(), size, scale))) {
            return false;
        }
        return true;
    }
}
