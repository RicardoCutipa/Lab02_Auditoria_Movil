package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import o.dv8;
import o.l88;
/* loaded from: classes.dex */
public class b extends Visibility {

    /* loaded from: classes.dex */
    public class a extends d {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void d(Transition transition) {
            dv8.g(this.a, 1.0f);
            dv8.a(this.a);
            transition.P(this);
        }
    }

    /* renamed from: androidx.transition.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0051b extends AnimatorListenerAdapter {
        public final View a;
        public boolean b = false;

        public C0051b(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            dv8.g(this.a, 1.0f);
            if (this.b) {
                this.a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.hasOverlappingRendering(this.a) && this.a.getLayerType() == 0) {
                this.b = true;
                this.a.setLayerType(2, null);
            }
        }
    }

    public b(int i) {
        i0(i);
    }

    public static float k0(l88 l88Var, float f) {
        Float f2;
        if (l88Var != null && (f2 = (Float) l88Var.a.get("android:fade:transitionAlpha")) != null) {
            return f2.floatValue();
        }
        return f;
    }

    @Override // androidx.transition.Visibility
    public Animator e0(ViewGroup viewGroup, View view, l88 l88Var, l88 l88Var2) {
        float f = 0.0f;
        float k0 = k0(l88Var, 0.0f);
        if (k0 != 1.0f) {
            f = k0;
        }
        return j0(view, f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator g0(ViewGroup viewGroup, View view, l88 l88Var, l88 l88Var2) {
        dv8.e(view);
        return j0(view, k0(l88Var, 1.0f), 0.0f);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void j(l88 l88Var) {
        super.j(l88Var);
        l88Var.a.put("android:fade:transitionAlpha", Float.valueOf(dv8.c(l88Var.b)));
    }

    public final Animator j0(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        dv8.g(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, dv8.b, f2);
        ofFloat.addListener(new C0051b(view));
        a(new a(view));
        return ofFloat;
    }

    public b() {
    }
}
