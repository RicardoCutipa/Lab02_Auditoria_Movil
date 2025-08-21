package o;

import android.view.View;
/* loaded from: classes.dex */
public class iv8 extends rv8 {
    public static boolean e = true;

    @Override // o.rv8
    public float c(View view) {
        float transitionAlpha;
        if (e) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // o.rv8
    public void f(View view, float f) {
        if (e) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                e = false;
            }
        }
        view.setAlpha(f);
    }

    @Override // o.rv8
    public void a(View view) {
    }

    @Override // o.rv8
    public void d(View view) {
    }
}
