package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import coil.size.Size;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class qz2 implements x78 {
    public static final a a = new a(null);
    public static final ColorMatrixColorFilter b;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        dd8 dd8Var = dd8.a;
        b = new ColorMatrixColorFilter(colorMatrix);
    }

    @Override // o.x78
    public Object a(ma0 ma0Var, Bitmap bitmap, Size size, Continuation continuation) {
        Paint paint = new Paint(3);
        paint.setColorFilter(b);
        Bitmap bitmap2 = ma0Var.get(bitmap.getWidth(), bitmap.getHeight(), b.c(bitmap));
        new Canvas(bitmap2).drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmap2;
    }

    public boolean equals(Object obj) {
        return obj instanceof qz2;
    }

    public int hashCode() {
        return qz2.class.hashCode();
    }

    @Override // o.x78
    public String key() {
        String name = qz2.class.getName();
        cr3.e(name, "GrayscaleTransformation::class.java.name");
        return name;
    }

    public String toString() {
        return "GrayscaleTransformation()";
    }
}
