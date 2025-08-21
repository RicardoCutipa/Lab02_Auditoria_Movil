package o;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
/* loaded from: classes.dex */
public class vs8 implements ws8 {
    public final ViewGroupOverlay a;

    public vs8(ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // o.zt8
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // o.zt8
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // o.ws8
    public void c(View view) {
        this.a.add(view);
    }

    @Override // o.ws8
    public void d(View view) {
        this.a.remove(view);
    }
}
