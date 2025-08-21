package o;

import android.view.View;
import com.snaptube.premium.utils.ClickUtils;
/* loaded from: classes4.dex */
public abstract class zs0 {
    public static final void a(View view, float f) {
        cr3.f(view, "<this>");
        ClickUtils.a.a(view, f);
    }

    public static final void b(View view, float f) {
        cr3.f(view, "<this>");
        ClickUtils.a.b(view, f);
    }

    public static /* synthetic */ void c(View view, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = -0.1f;
        }
        b(view, f);
    }
}
