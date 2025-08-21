package o;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public abstract class uw1 implements jj6, zl3 {
    public final Drawable a;

    public uw1(Drawable drawable) {
        this.a = (Drawable) w16.d(drawable);
    }

    public void b() {
        Drawable drawable = this.a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof ix2) {
            ((ix2) drawable).e().prepareToDraw();
        }
    }

    @Override // o.jj6
    /* renamed from: d */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.a.getConstantState();
        if (constantState == null) {
            return this.a;
        }
        return constantState.newDrawable();
    }
}
