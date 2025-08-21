package o;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
/* loaded from: classes4.dex */
public final class n90 {
    public static Object a(View view) {
        CoordinatorLayout.c f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.e) || (f = ((CoordinatorLayout.e) layoutParams).f()) == null) {
            return null;
        }
        return f;
    }
}
