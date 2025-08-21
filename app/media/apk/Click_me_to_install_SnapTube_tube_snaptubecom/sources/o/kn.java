package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R$styleable;
import androidx.core.view.ViewCompat;
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class kn {
    @NonNull
    private final ImageView a;
    private v38 b;
    private v38 c;
    private v38 d;
    private int e = 0;

    public kn(@NonNull ImageView imageView) {
        this.a = imageView;
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.d == null) {
            this.d = new v38();
        }
        v38 v38Var = this.d;
        v38Var.a();
        ColorStateList a = hk3.a(this.a);
        if (a != null) {
            v38Var.d = true;
            v38Var.a = a;
        }
        PorterDuff.Mode b = hk3.b(this.a);
        if (b != null) {
            v38Var.c = true;
            v38Var.b = b;
        }
        if (!v38Var.d && !v38Var.c) {
            return false;
        }
        jn.i(drawable, v38Var, this.a.getDrawableState());
        return true;
    }

    private boolean l() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            if (this.b == null) {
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
        if (this.a.getDrawable() != null) {
            this.a.getDrawable().setLevel(this.e);
        }
    }

    public void c() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            fx1.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            v38 v38Var = this.c;
            if (v38Var != null) {
                jn.i(drawable, v38Var, this.a.getDrawableState());
                return;
            }
            v38 v38Var2 = this.b;
            if (v38Var2 != null) {
                jn.i(drawable, v38Var2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList d() {
        v38 v38Var = this.c;
        if (v38Var != null) {
            return v38Var.a;
        }
        return null;
    }

    public PorterDuff.Mode e() {
        v38 v38Var = this.c;
        if (v38Var != null) {
            return v38Var.b;
        }
        return null;
    }

    public boolean f() {
        if (this.a.getBackground() instanceof RippleDrawable) {
            return false;
        }
        return true;
    }

    public void g(AttributeSet attributeSet, int i) {
        int n;
        Context context = this.a.getContext();
        int[] iArr = R$styleable.AppCompatImageView;
        x38 v = x38.v(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.a;
        ViewCompat.saveAttributeDataForStyleable(imageView, imageView.getContext(), iArr, attributeSet, v.r(), i, 0);
        try {
            Drawable drawable = this.a.getDrawable();
            if (drawable == null && (n = v.n(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = ln.b(this.a.getContext(), n)) != null) {
                this.a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                fx1.b(drawable);
            }
            int i2 = R$styleable.AppCompatImageView_tint;
            if (v.s(i2)) {
                hk3.c(this.a, v.c(i2));
            }
            int i3 = R$styleable.AppCompatImageView_tintMode;
            if (v.s(i3)) {
                hk3.d(this.a, fx1.e(v.k(i3, -1), null));
            }
            v.w();
        } catch (Throwable th) {
            v.w();
            throw th;
        }
    }

    public void h(@NonNull Drawable drawable) {
        this.e = drawable.getLevel();
    }

    public void i(int i) {
        if (i != 0) {
            Drawable b = ln.b(this.a.getContext(), i);
            if (b != null) {
                fx1.b(b);
            }
            this.a.setImageDrawable(b);
        } else {
            this.a.setImageDrawable(null);
        }
        c();
    }

    public void j(ColorStateList colorStateList) {
        if (this.c == null) {
            this.c = new v38();
        }
        v38 v38Var = this.c;
        v38Var.a = colorStateList;
        v38Var.d = true;
        c();
    }

    public void k(PorterDuff.Mode mode) {
        if (this.c == null) {
            this.c = new v38();
        }
        v38 v38Var = this.c;
        v38Var.b = mode;
        v38Var.c = true;
        c();
    }
}
