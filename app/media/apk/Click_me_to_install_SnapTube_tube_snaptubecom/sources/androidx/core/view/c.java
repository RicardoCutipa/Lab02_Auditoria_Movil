package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.c;
import androidx.fragment.app.FragmentTransaction;
import o.xa7;
/* loaded from: classes.dex */
public final class c {
    private final e a;

    @RequiresApi(20)
    /* loaded from: classes.dex */
    public static class a extends e {
        @NonNull
        protected final Window a;
        @NonNull
        private final View b;

        public a(@NonNull Window window, @NonNull View view) {
            this.a = window;
            this.b = view;
        }

        private void g(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 8) {
                        ((InputMethodManager) this.a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.a.getDecorView().getWindowToken(), 0);
                        return;
                    }
                    return;
                }
                i(2);
                return;
            }
            i(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void h(View view) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }

        private void k(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 8) {
                        final View view = this.b;
                        if (!view.isInEditMode() && !view.onCheckIsTextEditor()) {
                            view = this.a.getCurrentFocus();
                        } else {
                            view.requestFocus();
                        }
                        if (view == null) {
                            view = this.a.findViewById(16908290);
                        }
                        if (view != null && view.hasWindowFocus()) {
                            view.post(new Runnable() { // from class: androidx.core.view.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    c.a.h(view);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                l(2);
                return;
            }
            l(4);
            m(1024);
        }

        @Override // androidx.core.view.c.e
        public void a(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    g(i2);
                }
            }
        }

        @Override // androidx.core.view.c.e
        public void d(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        l(2048);
                        i(4096);
                        return;
                    }
                    return;
                }
                l(4096);
                i(2048);
                return;
            }
            l(6144);
        }

        @Override // androidx.core.view.c.e
        public void e(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    k(i2);
                }
            }
        }

        public void i(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public void j(int i) {
            this.a.addFlags(i);
        }

        public void l(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        public void m(int i) {
            this.a.clearFlags(i);
        }
    }

    @RequiresApi(23)
    /* loaded from: classes.dex */
    public static class b extends a {
        public b(@NonNull Window window, @Nullable View view) {
            super(window, view);
        }

        @Override // androidx.core.view.c.e
        public void c(boolean z) {
            if (z) {
                m(67108864);
                j(Integer.MIN_VALUE);
                i(FragmentTransaction.TRANSIT_EXIT_MASK);
                return;
            }
            l(FragmentTransaction.TRANSIT_EXIT_MASK);
        }
    }

    @RequiresApi(26)
    /* renamed from: androidx.core.view.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0018c extends b {
        public C0018c(@NonNull Window window, @Nullable View view) {
            super(window, view);
        }

        @Override // androidx.core.view.c.e
        public void b(boolean z) {
            if (z) {
                m(134217728);
                j(Integer.MIN_VALUE);
                i(16);
                return;
            }
            l(16);
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        public void a(int i) {
        }

        public void b(boolean z) {
        }

        public void c(boolean z) {
        }

        public void d(int i) {
        }

        public void e(int i) {
        }
    }

    @RequiresApi(30)
    @Deprecated
    private c(@NonNull WindowInsetsController windowInsetsController) {
        this.a = new d(windowInsetsController, this);
    }

    @NonNull
    @RequiresApi(30)
    @Deprecated
    public static c f(@NonNull WindowInsetsController windowInsetsController) {
        return new c(windowInsetsController);
    }

    public void a(int i) {
        this.a.a(i);
    }

    public void b(boolean z) {
        this.a.b(z);
    }

    public void c(boolean z) {
        this.a.c(z);
    }

    public void d(int i) {
        this.a.d(i);
    }

    public void e(int i) {
        this.a.e(i);
    }

    @RequiresApi(30)
    /* loaded from: classes.dex */
    public static class d extends e {
        final c a;
        final WindowInsetsController b;
        private final xa7 c;
        protected Window d;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public d(@androidx.annotation.NonNull android.view.Window r2, @androidx.annotation.NonNull androidx.core.view.c r3) {
            /*
                r1 = this;
                android.view.WindowInsetsController r0 = o.s39.a(r2)
                r1.<init>(r0, r3)
                r1.d = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.c.d.<init>(android.view.Window, androidx.core.view.c):void");
        }

        @Override // androidx.core.view.c.e
        public void a(int i) {
            this.b.hide(i);
        }

        @Override // androidx.core.view.c.e
        public void b(boolean z) {
            if (z) {
                if (this.d != null) {
                    f(16);
                }
                this.b.setSystemBarsAppearance(16, 16);
                return;
            }
            if (this.d != null) {
                g(16);
            }
            this.b.setSystemBarsAppearance(0, 16);
        }

        @Override // androidx.core.view.c.e
        public void c(boolean z) {
            if (z) {
                if (this.d != null) {
                    f(FragmentTransaction.TRANSIT_EXIT_MASK);
                }
                this.b.setSystemBarsAppearance(8, 8);
                return;
            }
            if (this.d != null) {
                g(FragmentTransaction.TRANSIT_EXIT_MASK);
            }
            this.b.setSystemBarsAppearance(0, 8);
        }

        @Override // androidx.core.view.c.e
        public void d(int i) {
            this.b.setSystemBarsBehavior(i);
        }

        @Override // androidx.core.view.c.e
        public void e(int i) {
            Window window = this.d;
            if (window != null && (i & 8) != 0 && Build.VERSION.SDK_INT < 32) {
                ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
            }
            this.b.show(i);
        }

        public void f(int i) {
            View decorView = this.d.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public void g(int i) {
            View decorView = this.d.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        public d(@NonNull WindowInsetsController windowInsetsController, @NonNull c cVar) {
            this.c = new xa7();
            this.b = windowInsetsController;
            this.a = cVar;
        }
    }

    public c(@NonNull Window window, @NonNull View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.a = new d(window, this);
        } else if (i >= 26) {
            this.a = new C0018c(window, view);
        } else if (i >= 23) {
            this.a = new b(window, view);
        } else {
            this.a = new a(window, view);
        }
    }
}
