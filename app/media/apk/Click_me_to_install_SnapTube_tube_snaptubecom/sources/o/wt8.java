package o;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
/* loaded from: classes2.dex */
public class wt8 implements yt8 {
    public final ViewOverlay a;

    public wt8(View view) {
        this.a = view.getOverlay();
    }

    @Override // o.yt8
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // o.yt8
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }
}
