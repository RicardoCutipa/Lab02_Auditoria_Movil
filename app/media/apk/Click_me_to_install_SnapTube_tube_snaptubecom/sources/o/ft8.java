package o;

import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes4.dex */
public abstract class ft8 {

    /* loaded from: classes4.dex */
    public static final class a extends uf0 {
        public final /* synthetic */ View c;
        public final /* synthetic */ vu2 d;
        public final /* synthetic */ vu2 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, vu2 vu2Var, vu2 vu2Var2, int i, int i2) {
            super(i, i2);
            this.c = view;
            this.d = vu2Var;
            this.e = vu2Var2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.c.getWidth() != b()) {
                d(this.c.getWidth());
                vu2 vu2Var = this.d;
                if (vu2Var != null) {
                    vu2Var.invoke(Integer.valueOf(b()));
                }
            }
            if (this.c.getHeight() != a()) {
                c(this.c.getHeight());
                vu2 vu2Var2 = this.e;
                if (vu2Var2 != null) {
                    vu2Var2.invoke(Integer.valueOf(a()));
                }
            }
        }
    }

    public static final void a(View view, vu2 vu2Var, vu2 vu2Var2) {
        cr3.f(view, "<this>");
        view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, vu2Var, vu2Var2, view.getWidth(), view.getHeight()));
    }

    public static final void b(View view, vu2 vu2Var) {
        cr3.f(view, "<this>");
        cr3.f(vu2Var, "onWidthChange");
        a(view, vu2Var, null);
    }

    public static final void c(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        cr3.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static final void d(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        cr3.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(i);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static final void e(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        cr3.f(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(i);
            view.setLayoutParams(marginLayoutParams);
        }
    }
}
