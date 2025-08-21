package o;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.Transition;
import java.util.Map;
/* loaded from: classes2.dex */
public class d08 extends Transition {

    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ TextView a;

        public a(TextView textView) {
            this.a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.a.setScaleX(floatValue);
            this.a.setScaleY(floatValue);
        }
    }

    private void c0(l88 l88Var) {
        View view = l88Var.b;
        if (view instanceof TextView) {
            l88Var.a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    public void g(l88 l88Var) {
        c0(l88Var);
    }

    @Override // androidx.transition.Transition
    public void j(l88 l88Var) {
        c0(l88Var);
    }

    @Override // androidx.transition.Transition
    public Animator n(ViewGroup viewGroup, l88 l88Var, l88 l88Var2) {
        float f;
        if (l88Var == null || l88Var2 == null || !(l88Var.b instanceof TextView)) {
            return null;
        }
        View view = l88Var2.b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map map = l88Var.a;
        Map map2 = l88Var2.a;
        float f2 = 1.0f;
        if (map.get("android:textscale:scale") != null) {
            f = ((Float) map.get("android:textscale:scale")).floatValue();
        } else {
            f = 1.0f;
        }
        if (map2.get("android:textscale:scale") != null) {
            f2 = ((Float) map2.get("android:textscale:scale")).floatValue();
        }
        if (f == f2) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new a(textView));
        return ofFloat;
    }
}
