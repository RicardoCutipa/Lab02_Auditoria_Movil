package o;

import android.view.View;
/* loaded from: classes4.dex */
public abstract class uj {
    public static final void a(View view) {
        cr3.f(view, "<this>");
        c(view, 0L, 0.0f, 3, null);
    }

    public static final void b(View view, long j, float f) {
        cr3.f(view, "<this>");
        view.setVisibility(0);
        view.setAlpha(0.0f);
        if (f != 0.0f) {
            view.setTranslationY(jk1.a(view.getContext(), 15.0f));
        }
        view.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(new td2()).start();
    }

    public static /* synthetic */ void c(View view, long j, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        if ((i & 2) != 0) {
            f = 15.0f;
        }
        b(view, j, f);
    }
}
