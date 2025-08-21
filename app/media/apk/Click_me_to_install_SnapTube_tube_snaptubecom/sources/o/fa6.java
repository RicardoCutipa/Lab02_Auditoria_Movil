package o;

import android.animation.ObjectAnimator;
import android.view.View;
/* loaded from: classes3.dex */
public class fa6 extends t70 {
    @Override // o.t70
    public void d(View view) {
        c().playTogether(ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.5f, 1.0f), ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.5f, 1.0f));
    }
}
