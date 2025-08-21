package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.snaptube.plugin.extension.ins.view.CircularProgressBar;
import com.snaptube.premium.R;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.util.ViewExtKt;
/* loaded from: classes3.dex */
public final class rn0 {
    public final FrameLayout a;
    public final Context b;
    public final View c;
    public View d;
    public CircularProgressBar e;
    public TextView f;
    public ju8 g;

    public rn0(FrameLayout frameLayout) {
        cr3.f(frameLayout, "parentView");
        this.a = frameLayout;
        this.b = frameLayout.getContext();
        ViewParent parent = frameLayout.getParent();
        cr3.d(parent, "null cannot be cast to non-null type android.view.View");
        this.c = (View) parent;
    }

    public static final void c(rn0 rn0Var) {
        cr3.f(rn0Var, "this$0");
        ju8 ju8Var = rn0Var.g;
        if (ju8Var != null) {
            ju8Var.b();
        }
        View view = rn0Var.d;
        if (view != null) {
            view.setVisibility(8);
        }
        rn0Var.a.setVisibility(8);
        rn0Var.c.setAlpha(1.0f);
    }

    public final void b(boolean z) {
        if (z) {
            ViewAnimator.i(this.c).b(1.0f, 0.0f).f(300L).m(new ij() { // from class: o.qn0
                @Override // o.ij
                public final void onStop() {
                    rn0.c(rn0.this);
                }
            }).r();
            return;
        }
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        ju8 ju8Var = this.g;
        if (ju8Var != null) {
            ju8Var.b();
        }
    }

    public final void d(String str) {
        cr3.f(str, "text");
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void e(boolean z) {
        if (z) {
            g();
        } else {
            f();
        }
    }

    public final void f() {
        TextView textView;
        if (this.d == null) {
            View inflate = LayoutInflater.from(this.b).inflate(R.layout.choose_format_loading, (ViewGroup) this.a, false);
            this.d = inflate;
            this.a.addView(inflate);
        }
        View view = this.d;
        CircularProgressBar circularProgressBar = null;
        if (view != null) {
            textView = (TextView) view.findViewById(R.id.text_loading);
        } else {
            textView = null;
        }
        this.f = textView;
        View view2 = this.d;
        if (view2 != null) {
            circularProgressBar = (CircularProgressBar) view2.findViewById(R.id.progress_loading);
        }
        this.e = circularProgressBar;
        if (circularProgressBar != null) {
            circularProgressBar.setIndeterminateMode(true);
        }
        CircularProgressBar circularProgressBar2 = this.e;
        if (circularProgressBar2 != null) {
            ViewExtKt.g(circularProgressBar2, true);
        }
        View view3 = this.d;
        if (view3 != null) {
            view3.setVisibility(0);
        }
    }

    public final void g() {
        ju8 ju8Var = this.g;
        if (ju8Var != null) {
            if (ju8Var != null) {
                ju8Var.a();
                return;
            }
            return;
        }
        this.g = yd7.a.d(this.a, R.layout.layout_choose_format_skeleton_loading);
    }
}
