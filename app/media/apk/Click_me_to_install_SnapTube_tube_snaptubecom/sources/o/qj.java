package o;

import android.animation.Animator;
/* loaded from: classes3.dex */
public abstract class qj {
    public static final void a(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.cancel();
    }
}
