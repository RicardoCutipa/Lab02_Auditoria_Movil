package o;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
/* loaded from: classes.dex */
public class xt8 implements zt8 {
    public final ViewOverlay a;

    public xt8(View view) {
        this.a = view.getOverlay();
    }

    @Override // o.zt8
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // o.zt8
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }
}
