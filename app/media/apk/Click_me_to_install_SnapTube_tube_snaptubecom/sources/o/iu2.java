package o;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
/* loaded from: classes4.dex */
public final class iu2 {
    public static final a e = new a(null);
    public ViewGroup a;
    public ViewGroup.LayoutParams b;
    public View c;
    public int d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final FrameLayout.LayoutParams a() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void b(View view, boolean z) {
        Context context;
        int i;
        if (this.d == 1) {
            return;
        }
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        Activity a2 = yv7.a(context);
        if (a2 != null) {
            this.d = 1;
            this.c = view;
            if (z) {
                i = 11;
            } else {
                i = -1;
            }
            z5.b(a2, i);
            f(a2);
        }
    }

    public final void c(View view, boolean z) {
        Context context;
        int i;
        if (this.d == 2) {
            return;
        }
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        Activity a2 = yv7.a(context);
        if (a2 != null) {
            this.d = 2;
            this.c = view;
            if (z) {
                i = 12;
            } else {
                i = -1;
            }
            z5.b(a2, i);
            f(a2);
        }
    }

    public final void d(boolean z) {
        Context context;
        int i;
        if (this.d == 0) {
            return;
        }
        View view = this.c;
        ViewParent viewParent = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        Activity a2 = yv7.a(context);
        if (a2 != null) {
            this.d = 0;
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            z5.b(a2, i);
        }
        View view2 = this.c;
        if (view2 != null) {
            viewParent = view2.getParent();
        }
        cr3.d(viewParent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) viewParent).removeView(this.c);
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.addView(this.c, this.b);
        }
    }

    public final void e() {
        Context context;
        View view = this.c;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        Activity a2 = yv7.a(context);
        if (a2 != null) {
            z5.b(a2, 2);
        }
    }

    public final void f(Activity activity) {
        ViewParent viewParent;
        ViewParent viewParent2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup b = yv7.b(activity);
        if (b != null) {
            View view = this.c;
            ViewParent viewParent3 = null;
            if (view != null) {
                viewParent = view.getParent();
            } else {
                viewParent = null;
            }
            if (!cr3.a(viewParent, b)) {
                View view2 = this.c;
                if (view2 != null) {
                    viewParent2 = view2.getParent();
                } else {
                    viewParent2 = null;
                }
                this.a = (ViewGroup) viewParent2;
                View view3 = this.c;
                if (view3 != null) {
                    layoutParams = view3.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                this.b = layoutParams;
            }
            View view4 = this.c;
            if (view4 != null) {
                viewParent3 = view4.getParent();
            }
            cr3.d(viewParent3, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) viewParent3).removeView(this.c);
            b.addView(this.c, a());
        }
    }
}
