package o;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toolbar;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ui.library.R$color;
/* loaded from: classes4.dex */
public abstract class io7 {
    public static final void e(final View view, final boolean z, final boolean z2, final boolean z3) {
        cr3.f(view, "<this>");
        if (!z && !z2) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new ze5() { // from class: o.go7
            @Override // o.ze5
            public final WindowInsetsCompat a(View view2, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat g;
                g = io7.g(z3, view, z, z2, view2, windowInsetsCompat);
                return g;
            }
        });
    }

    public static /* synthetic */ void f(View view, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = view instanceof Toolbar;
        }
        e(view, z, z2, z3);
    }

    public static final WindowInsetsCompat g(boolean z, View view, boolean z2, boolean z3, View view2, WindowInsetsCompat windowInsetsCompat) {
        int paddingTop;
        int paddingBottom;
        int i;
        int i2;
        cr3.f(view, "$this_applyWindowInsets");
        cr3.f(view2, "<anonymous parameter 0>");
        cr3.f(windowInsetsCompat, "insets");
        qn3 f = windowInsetsCompat.f(WindowInsetsCompat.Type.c());
        cr3.e(f, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        if (z) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z2) {
                    i = f.b;
                } else {
                    i = marginLayoutParams.topMargin;
                }
                if (z3) {
                    i2 = f.d;
                } else {
                    i2 = marginLayoutParams.bottomMargin;
                }
                marginLayoutParams.topMargin = i;
                marginLayoutParams.bottomMargin = i2;
                view.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        } else {
            if (z2) {
                paddingTop = f.b;
            } else {
                paddingTop = view.getPaddingTop();
            }
            if (z3) {
                paddingBottom = f.d;
            } else {
                paddingBottom = view.getPaddingBottom();
            }
            view.setPadding(view.getPaddingLeft(), paddingTop, view.getPaddingRight(), paddingBottom);
        }
        return windowInsetsCompat;
    }

    public static final void h(AppCompatActivity appCompatActivity, boolean z, boolean z2, int i, int i2, boolean z3, boolean z4) {
        SystemBarStyle d;
        SystemBarStyle d2;
        int i3;
        cr3.f(appCompatActivity, "<this>");
        if (z3) {
            if (z2) {
                i2 = appCompatActivity.getResources().getColor(R$color.bg_dark);
            } else {
                i2 = appCompatActivity.getResources().getColor(R$color.bg_light);
            }
        }
        if (z) {
            d = SystemBarStyle.e.c(i);
        } else {
            d = SystemBarStyle.e.d(i, i);
        }
        if (z2) {
            d2 = SystemBarStyle.e.c(i2);
        } else {
            d2 = SystemBarStyle.e.d(i2, i2);
        }
        androidx.activity.a.a(appCompatActivity, d, d2);
        if (!z3 && ((i3 = Build.VERSION.SDK_INT) == 21 || i3 == 22)) {
            do7.e(appCompatActivity);
        }
        if (z4 && Build.VERSION.SDK_INT >= 28) {
            Window window = appCompatActivity.getWindow();
            WindowManager.LayoutParams attributes = appCompatActivity.getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    public static /* synthetic */ void i(AppCompatActivity appCompatActivity, boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, int i3, Object obj) {
        boolean z5;
        int i4;
        int i5;
        boolean z6;
        if ((i3 & 1) != 0) {
            z = v45.b(appCompatActivity);
        }
        if ((i3 & 2) != 0) {
            z5 = z;
        } else {
            z5 = z2;
        }
        boolean z7 = false;
        if ((i3 & 4) != 0) {
            i4 = 0;
        } else {
            i4 = i;
        }
        if ((i3 & 8) != 0) {
            i5 = 0;
        } else {
            i5 = i2;
        }
        if ((i3 & 16) != 0) {
            z6 = false;
        } else {
            z6 = z3;
        }
        if ((i3 & 32) == 0) {
            z7 = z4;
        }
        h(appCompatActivity, z, z5, i4, i5, z6, z7);
    }

    public static final void j(View view, final int i) {
        cr3.f(view, "<this>");
        ViewCompat.setOnApplyWindowInsetsListener(view, new ze5() { // from class: o.eo7
            @Override // o.ze5
            public final WindowInsetsCompat a(View view2, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat k;
                k = io7.k(i, view2, windowInsetsCompat);
                return k;
            }
        });
    }

    public static final WindowInsetsCompat k(int i, View view, WindowInsetsCompat windowInsetsCompat) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(windowInsetsCompat, "insets");
        qn3 f = windowInsetsCompat.f(WindowInsetsCompat.Type.c());
        cr3.e(f, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = f.d + i;
        view.setLayoutParams(layoutParams);
        return windowInsetsCompat;
    }

    public static final void l(View view, final int i) {
        cr3.f(view, "<this>");
        ViewCompat.setOnApplyWindowInsetsListener(view, new ze5() { // from class: o.fo7
            @Override // o.ze5
            public final WindowInsetsCompat a(View view2, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat n;
                n = io7.n(i, view2, windowInsetsCompat);
                return n;
            }
        });
    }

    public static /* synthetic */ void m(View view, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pn2.a(24.0f);
        }
        l(view, i);
    }

    public static final WindowInsetsCompat n(int i, View view, WindowInsetsCompat windowInsetsCompat) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(windowInsetsCompat, "insets");
        qn3 f = windowInsetsCompat.f(WindowInsetsCompat.Type.c());
        cr3.e(f, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i2 = f.b;
        if (i2 != 0) {
            i = i2;
        }
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
        return windowInsetsCompat;
    }

    public static final void o(Window window, int i) {
        cr3.f(window, "<this>");
        androidx.core.view.c a = n29.a(window, window.getDecorView());
        cr3.e(a, "getInsetsController(this, this.decorView)");
        a.d(2);
        a.a(i);
    }

    public static /* synthetic */ void p(Window window, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = WindowInsetsCompat.Type.c();
        }
        o(window, i);
    }

    public static final void q(Window window, int i, int i2, boolean z, boolean z2) {
        cr3.f(window, "<this>");
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
        window.setNavigationBarColor(i2);
        androidx.core.view.c cVar = new androidx.core.view.c(window, window.getDecorView());
        cVar.c(z);
        cVar.b(z2);
    }

    public static /* synthetic */ void r(Window window, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = i;
        }
        if ((i3 & 8) != 0) {
            z2 = z;
        }
        q(window, i, i2, z, z2);
    }

    public static final void s(Window window, int i) {
        cr3.f(window, "<this>");
        androidx.core.view.c a = n29.a(window, window.getDecorView());
        cr3.e(a, "getInsetsController(this, this.decorView)");
        a.e(i);
    }

    public static /* synthetic */ void t(Window window, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = WindowInsetsCompat.Type.c();
        }
        s(window, i);
    }

    public static final void u(final View view, final int i, final boolean z, boolean z2, final boolean z3) {
        cr3.f(view, "<this>");
        if (!z && !z2) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new ze5() { // from class: o.ho7
            @Override // o.ze5
            public final WindowInsetsCompat a(View view2, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat v;
                v = io7.v(z3, view, z, i, view2, windowInsetsCompat);
                return v;
            }
        });
    }

    public static final WindowInsetsCompat v(boolean z, View view, boolean z2, int i, View view2, WindowInsetsCompat windowInsetsCompat) {
        cr3.f(view, "$this_updateMarginOrPaddingVertical");
        cr3.f(view2, "<anonymous parameter 0>");
        cr3.f(windowInsetsCompat, "insets");
        if (z) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z2) {
                    marginLayoutParams.topMargin = i;
                } else {
                    marginLayoutParams.bottomMargin = i;
                }
                view.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        } else if (z2) {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), view.getPaddingBottom());
        } else {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
        }
        return windowInsetsCompat;
    }
}
