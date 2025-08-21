package o;

import androidx.appcompat.widget.Toolbar;
/* loaded from: classes3.dex */
public abstract class k58 {
    public static final void a(Toolbar toolbar, int i, int i2) {
        cr3.f(toolbar, "<this>");
        if (i2 == 0) {
            toolbar.setNavigationIcon(i);
        } else {
            toolbar.setNavigationIcon(zw1.a(toolbar.getContext(), ln.b(toolbar.getContext(), i), i2));
        }
    }
}
