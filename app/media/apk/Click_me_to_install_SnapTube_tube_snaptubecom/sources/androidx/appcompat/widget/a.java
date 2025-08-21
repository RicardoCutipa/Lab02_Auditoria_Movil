package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R$styleable;
import androidx.core.view.ViewCompat;
import o.fx1;
import o.jn;
import o.v38;
import o.x38;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {
    @NonNull
    private final View a;
    private v38 d;
    private v38 e;
    private v38 f;
    private int c = -1;
    private final jn b = jn.b();

    public a(@NonNull View view) {
        this.a = view;
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.f == null) {
            this.f = new v38();
        }
        v38 v38Var = this.f;
        v38Var.a();
        ColorStateList backgroundTintList = ViewCompat.getBackgroundTintList(this.a);
        if (backgroundTintList != null) {
            v38Var.d = true;
            v38Var.a = backgroundTintList;
        }
        PorterDuff.Mode backgroundTintMode = ViewCompat.getBackgroundTintMode(this.a);
        if (backgroundTintMode != null) {
            v38Var.c = true;
            v38Var.b = backgroundTintMode;
        }
        if (!v38Var.d && !v38Var.c) {
            return false;
        }
        jn.i(drawable, v38Var, this.a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            if (this.d == null) {
                return false;
            }
            return true;
        } else if (i != 21) {
            return false;
        } else {
            return true;
        }
    }

    public void b() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            v38 v38Var = this.e;
            if (v38Var != null) {
                jn.i(background, v38Var, this.a.getDrawableState());
                return;
            }
            v38 v38Var2 = this.d;
            if (v38Var2 != null) {
                jn.i(background, v38Var2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList c() {
        v38 v38Var = this.e;
        if (v38Var != null) {
            return v38Var.a;
        }
        return null;
    }

    public PorterDuff.Mode d() {
        v38 v38Var = this.e;
        if (v38Var != null) {
            return v38Var.b;
        }
        return null;
    }

    public void e(@Nullable AttributeSet attributeSet, int i) {
        Context context = this.a.getContext();
        int[] iArr = R$styleable.ViewBackgroundHelper;
        x38 v = x38.v(context, attributeSet, iArr, i, 0);
        View view = this.a;
        ViewCompat.saveAttributeDataForStyleable(view, view.getContext(), iArr, attributeSet, v.r(), i, 0);
        try {
            int i2 = R$styleable.ViewBackgroundHelper_android_background;
            if (v.s(i2)) {
                this.c = v.n(i2, -1);
                ColorStateList f = this.b.f(this.a.getContext(), this.c);
                if (f != null) {
                    h(f);
                }
            }
            int i3 = R$styleable.ViewBackgroundHelper_backgroundTint;
            if (v.s(i3)) {
                ViewCompat.setBackgroundTintList(this.a, v.c(i3));
            }
            int i4 = R$styleable.ViewBackgroundHelper_backgroundTintMode;
            if (v.s(i4)) {
                ViewCompat.setBackgroundTintMode(this.a, fx1.e(v.k(i4, -1), null));
            }
            v.w();
        } catch (Throwable th) {
            v.w();
            throw th;
        }
    }

    public void f(Drawable drawable) {
        this.c = -1;
        h(null);
        b();
    }

    public void g(int i) {
        ColorStateList colorStateList;
        this.c = i;
        jn jnVar = this.b;
        if (jnVar != null) {
            colorStateList = jnVar.f(this.a.getContext(), i);
        } else {
            colorStateList = null;
        }
        h(colorStateList);
        b();
    }

    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new v38();
            }
            v38 v38Var = this.d;
            v38Var.a = colorStateList;
            v38Var.d = true;
        } else {
            this.d = null;
        }
        b();
    }

    public void i(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new v38();
        }
        v38 v38Var = this.e;
        v38Var.a = colorStateList;
        v38Var.d = true;
        b();
    }

    public void j(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new v38();
        }
        v38 v38Var = this.e;
        v38Var.b = mode;
        v38Var.c = true;
        b();
    }
}
