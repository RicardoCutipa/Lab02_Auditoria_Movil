package o;

import android.animation.ObjectAnimator;
import android.view.View;
/* loaded from: classes3.dex */
public class e67 extends t70 {
    @Override // o.t70
    public void d(View view) {
        c().playTogether(ObjectAnimator.ofFloat(view, "translationX", 0.0f, 25.0f, -25.0f, 25.0f, -25.0f, 20.0f, -20.0f, 15.0f, -15.0f, 6.0f, -6.0f, 0.0f));
    }
}
