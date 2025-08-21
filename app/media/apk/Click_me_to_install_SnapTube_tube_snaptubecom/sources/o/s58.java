package o;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class s58 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static s58 k;
    private static s58 l;
    private final View a;
    private final CharSequence b;
    private final int c;
    private final Runnable d = new Runnable() { // from class: o.q58
        @Override // java.lang.Runnable
        public final void run() {
            s58.this.e();
        }
    };
    private final Runnable e = new Runnable() { // from class: o.r58
        @Override // java.lang.Runnable
        public final void run() {
            s58.this.d();
        }
    };
    private int f;
    private int g;
    private u58 h;
    private boolean i;
    private boolean j;

    private s58(View view, CharSequence charSequence) {
        this.a = view;
        this.b = charSequence;
        this.c = ViewConfigurationCompat.getScaledHoverSlop(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.a.removeCallbacks(this.d);
    }

    private void c() {
        this.j = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        i(false);
    }

    private void f() {
        this.a.postDelayed(this.d, ViewConfiguration.getLongPressTimeout());
    }

    private static void g(s58 s58Var) {
        s58 s58Var2 = k;
        if (s58Var2 != null) {
            s58Var2.b();
        }
        k = s58Var;
        if (s58Var != null) {
            s58Var.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        s58 s58Var = k;
        if (s58Var != null && s58Var.a == view) {
            g(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            s58 s58Var2 = l;
            if (s58Var2 != null && s58Var2.a == view) {
                s58Var2.d();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new s58(view, charSequence);
    }

    private boolean j(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.j && Math.abs(x - this.f) <= this.c && Math.abs(y - this.g) <= this.c) {
            return false;
        }
        this.f = x;
        this.g = y;
        this.j = false;
        return true;
    }

    public void d() {
        if (l == this) {
            l = null;
            u58 u58Var = this.h;
            if (u58Var != null) {
                u58Var.c();
                this.h = null;
                c();
                this.a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (k == this) {
            g(null);
        }
        this.a.removeCallbacks(this.e);
    }

    public void i(boolean z) {
        long longPressTimeout;
        long j;
        long j2;
        if (!ViewCompat.isAttachedToWindow(this.a)) {
            return;
        }
        g(null);
        s58 s58Var = l;
        if (s58Var != null) {
            s58Var.d();
        }
        l = this;
        this.i = z;
        u58 u58Var = new u58(this.a.getContext());
        this.h = u58Var;
        u58Var.e(this.a, this.f, this.g, this.i, this.b);
        this.a.addOnAttachStateChangeListener(this);
        if (this.i) {
            j2 = 2500;
        } else {
            if ((ViewCompat.getWindowSystemUiVisibility(this.a) & 1) == 1) {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j = 3000;
            } else {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j = 15000;
            }
            j2 = j - longPressTimeout;
        }
        this.a.removeCallbacks(this.e);
        this.a.postDelayed(this.e, j2);
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.h != null && this.i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.a.isEnabled() && this.h == null && j(motionEvent)) {
            g(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f = view.getWidth() / 2;
        this.g = view.getHeight() / 2;
        i(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
