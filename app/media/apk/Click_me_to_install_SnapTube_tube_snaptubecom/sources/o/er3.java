package o;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class er3 extends cx7 {
    public final pa0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er3(pa0 pa0Var) {
        super(null);
        cr3.f(pa0Var, "referenceCounter");
        this.a = pa0Var;
    }

    @Override // o.cx7
    public Object f(rs7 rs7Var, Continuation continuation) {
        BitmapDrawable bitmapDrawable;
        pa0 pa0Var = this.a;
        Drawable a = rs7Var.a();
        Bitmap bitmap = null;
        if (a instanceof BitmapDrawable) {
            bitmapDrawable = (BitmapDrawable) a;
        } else {
            bitmapDrawable = null;
        }
        if (bitmapDrawable != null) {
            bitmap = bitmapDrawable.getBitmap();
        }
        if (bitmap != null) {
            pa0Var.a(bitmap, false);
        }
        return dd8.a;
    }
}
