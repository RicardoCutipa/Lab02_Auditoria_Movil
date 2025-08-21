package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.transition.Transition;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.dv8;
import o.l88;
import o.ys8;
/* loaded from: classes.dex */
public abstract class Visibility extends Transition {
    public static final String[] K = {"android:visibility:visibility", "android:visibility:parent"};
    public int J = 3;

    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* loaded from: classes.dex */
    public class a extends d {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;

        public a(ViewGroup viewGroup, View view, View view2) {
            this.a = viewGroup;
            this.b = view;
            this.c = view2;
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void a(Transition transition) {
            if (this.b.getParent() == null) {
                ys8.a(this.a).c(this.b);
            } else {
                Visibility.this.cancel();
            }
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void c(Transition transition) {
            ys8.a(this.a).d(this.b);
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void d(Transition transition) {
            this.c.setTag(R$id.save_overlay_view, null);
            ys8.a(this.a).d(this.b);
            transition.P(this);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter implements Transition.f {
        public final View a;
        public final int b;
        public final ViewGroup c;
        public final boolean d;
        public boolean e;
        public boolean f = false;

        public b(View view, int i, boolean z) {
            this.a = view;
            this.b = i;
            this.c = (ViewGroup) view.getParent();
            this.d = z;
            g(true);
        }

        @Override // androidx.transition.Transition.f
        public void a(Transition transition) {
            g(true);
        }

        @Override // androidx.transition.Transition.f
        public void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void c(Transition transition) {
            g(false);
        }

        @Override // androidx.transition.Transition.f
        public void d(Transition transition) {
            f();
            transition.P(this);
        }

        @Override // androidx.transition.Transition.f
        public void e(Transition transition) {
        }

        public final void f() {
            if (!this.f) {
                dv8.h(this.a, this.b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        public final void g(boolean z) {
            ViewGroup viewGroup;
            if (this.d && this.e != z && (viewGroup = this.c) != null) {
                this.e = z;
                ys8.c(viewGroup, z);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (!this.f) {
                dv8.h(this.a, this.b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (!this.f) {
                dv8.h(this.a, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public boolean a;
        public boolean b;
        public int c;
        public int d;
        public ViewGroup e;
        public ViewGroup f;
    }

    private void c0(l88 l88Var) {
        l88Var.a.put("android:visibility:visibility", Integer.valueOf(l88Var.b.getVisibility()));
        l88Var.a.put("android:visibility:parent", l88Var.b.getParent());
        int[] iArr = new int[2];
        l88Var.b.getLocationOnScreen(iArr);
        l88Var.a.put("android:visibility:screenLocation", iArr);
    }

    @Override // androidx.transition.Transition
    public String[] D() {
        return K;
    }

    @Override // androidx.transition.Transition
    public boolean F(l88 l88Var, l88 l88Var2) {
        if (l88Var == null && l88Var2 == null) {
            return false;
        }
        if (l88Var != null && l88Var2 != null && l88Var2.a.containsKey("android:visibility:visibility") != l88Var.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c d0 = d0(l88Var, l88Var2);
        if (!d0.a) {
            return false;
        }
        if (d0.c != 0 && d0.d != 0) {
            return false;
        }
        return true;
    }

    public final c d0(l88 l88Var, l88 l88Var2) {
        c cVar = new c();
        cVar.a = false;
        cVar.b = false;
        if (l88Var != null && l88Var.a.containsKey("android:visibility:visibility")) {
            cVar.c = ((Integer) l88Var.a.get("android:visibility:visibility")).intValue();
            cVar.e = (ViewGroup) l88Var.a.get("android:visibility:parent");
        } else {
            cVar.c = -1;
            cVar.e = null;
        }
        if (l88Var2 != null && l88Var2.a.containsKey("android:visibility:visibility")) {
            cVar.d = ((Integer) l88Var2.a.get("android:visibility:visibility")).intValue();
            cVar.f = (ViewGroup) l88Var2.a.get("android:visibility:parent");
        } else {
            cVar.d = -1;
            cVar.f = null;
        }
        if (l88Var != null && l88Var2 != null) {
            int i = cVar.c;
            int i2 = cVar.d;
            if (i == i2 && cVar.e == cVar.f) {
                return cVar;
            }
            if (i != i2) {
                if (i == 0) {
                    cVar.b = false;
                    cVar.a = true;
                } else if (i2 == 0) {
                    cVar.b = true;
                    cVar.a = true;
                }
            } else if (cVar.f == null) {
                cVar.b = false;
                cVar.a = true;
            } else if (cVar.e == null) {
                cVar.b = true;
                cVar.a = true;
            }
        } else if (l88Var == null && cVar.d == 0) {
            cVar.b = true;
            cVar.a = true;
        } else if (l88Var2 == null && cVar.c == 0) {
            cVar.b = false;
            cVar.a = true;
        }
        return cVar;
    }

    public Animator e0(ViewGroup viewGroup, View view, l88 l88Var, l88 l88Var2) {
        return null;
    }

    public Animator f0(ViewGroup viewGroup, l88 l88Var, int i, l88 l88Var2, int i2) {
        if ((this.J & 1) != 1 || l88Var2 == null) {
            return null;
        }
        if (l88Var == null) {
            View view = (View) l88Var2.b.getParent();
            if (d0(t(view, false), E(view, false)).a) {
                return null;
            }
        }
        return e0(viewGroup, l88Var2.b, l88Var, l88Var2);
    }

    @Override // androidx.transition.Transition
    public void g(l88 l88Var) {
        c0(l88Var);
    }

    public Animator g0(ViewGroup viewGroup, View view, l88 l88Var, l88 l88Var2) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x008f, code lost:
        if (r17.v != false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.animation.Animator h0(android.view.ViewGroup r18, o.l88 r19, int r20, o.l88 r21, int r22) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.h0(android.view.ViewGroup, o.l88, int, o.l88, int):android.animation.Animator");
    }

    public void i0(int i) {
        if ((i & (-4)) == 0) {
            this.J = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // androidx.transition.Transition
    public void j(l88 l88Var) {
        c0(l88Var);
    }

    @Override // androidx.transition.Transition
    public Animator n(ViewGroup viewGroup, l88 l88Var, l88 l88Var2) {
        c d0 = d0(l88Var, l88Var2);
        if (d0.a) {
            if (d0.e != null || d0.f != null) {
                if (d0.b) {
                    return f0(viewGroup, l88Var, d0.c, l88Var2, d0.d);
                }
                return h0(viewGroup, l88Var, d0.c, l88Var2, d0.d);
            }
            return null;
        }
        return null;
    }
}
