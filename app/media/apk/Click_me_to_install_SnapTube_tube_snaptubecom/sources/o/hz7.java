package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.res.a;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$styleable;
/* loaded from: classes2.dex */
public class hz7 {
    public final ColorStateList a;
    public final ColorStateList b;
    public final ColorStateList c;
    public final ColorStateList d;
    public final String e;
    public final int f;
    public final int g;
    public final boolean h;
    public final float i;
    public final float j;
    public final float k;
    public final boolean l;
    public final float m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public final int f579o;
    public boolean p = false;
    public Typeface q;

    /* loaded from: classes2.dex */
    public class a extends a.e {
        public final /* synthetic */ jz7 a;

        public a(jz7 jz7Var) {
            this.a = jz7Var;
        }

        @Override // androidx.core.content.res.a.e
        public void h(int i) {
            hz7.this.p = true;
            this.a.a(i);
        }

        @Override // androidx.core.content.res.a.e
        public void i(Typeface typeface) {
            hz7 hz7Var = hz7.this;
            hz7Var.q = Typeface.create(typeface, hz7Var.f);
            hz7.this.p = true;
            this.a.b(hz7.this.q, false);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends jz7 {
        public final /* synthetic */ TextPaint a;
        public final /* synthetic */ jz7 b;

        public b(TextPaint textPaint, jz7 jz7Var) {
            this.a = textPaint;
            this.b = jz7Var;
        }

        @Override // o.jz7
        public void a(int i) {
            this.b.a(i);
        }

        @Override // o.jz7
        public void b(Typeface typeface, boolean z) {
            hz7.this.l(this.a, typeface);
            this.b.b(typeface, z);
        }
    }

    public hz7(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, R$styleable.TextAppearance);
        this.n = obtainStyledAttributes.getDimension(R$styleable.TextAppearance_android_textSize, 0.0f);
        this.a = xi4.a(context, obtainStyledAttributes, R$styleable.TextAppearance_android_textColor);
        this.b = xi4.a(context, obtainStyledAttributes, R$styleable.TextAppearance_android_textColorHint);
        this.c = xi4.a(context, obtainStyledAttributes, R$styleable.TextAppearance_android_textColorLink);
        this.f = obtainStyledAttributes.getInt(R$styleable.TextAppearance_android_textStyle, 0);
        this.g = obtainStyledAttributes.getInt(R$styleable.TextAppearance_android_typeface, 1);
        int e = xi4.e(obtainStyledAttributes, R$styleable.TextAppearance_fontFamily, R$styleable.TextAppearance_android_fontFamily);
        this.f579o = obtainStyledAttributes.getResourceId(e, 0);
        this.e = obtainStyledAttributes.getString(e);
        this.h = obtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
        this.d = xi4.a(context, obtainStyledAttributes, R$styleable.TextAppearance_android_shadowColor);
        this.i = obtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDx, 0.0f);
        this.j = obtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDy, 0.0f);
        this.k = obtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, R$styleable.MaterialTextAppearance);
        int i2 = R$styleable.MaterialTextAppearance_android_letterSpacing;
        this.l = obtainStyledAttributes2.hasValue(i2);
        this.m = obtainStyledAttributes2.getFloat(i2, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    public final void d() {
        String str;
        if (this.q == null && (str = this.e) != null) {
            this.q = Typeface.create(str, this.f);
        }
        if (this.q == null) {
            int i = this.g;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.q = Typeface.DEFAULT;
                    } else {
                        this.q = Typeface.MONOSPACE;
                    }
                } else {
                    this.q = Typeface.SERIF;
                }
            } else {
                this.q = Typeface.SANS_SERIF;
            }
            this.q = Typeface.create(this.q, this.f);
        }
    }

    public Typeface e() {
        d();
        return this.q;
    }

    public Typeface f(Context context) {
        if (this.p) {
            return this.q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface h = androidx.core.content.res.a.h(context, this.f579o);
                this.q = h;
                if (h != null) {
                    this.q = Typeface.create(h, this.f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.e, e);
            }
        }
        d();
        this.p = true;
        return this.q;
    }

    public void g(Context context, TextPaint textPaint, jz7 jz7Var) {
        l(textPaint, e());
        h(context, new b(textPaint, jz7Var));
    }

    public void h(Context context, jz7 jz7Var) {
        if (i(context)) {
            f(context);
        } else {
            d();
        }
        int i = this.f579o;
        if (i == 0) {
            this.p = true;
        }
        if (this.p) {
            jz7Var.b(this.q, true);
            return;
        }
        try {
            androidx.core.content.res.a.j(context, i, new a(jz7Var), null);
        } catch (Resources.NotFoundException unused) {
            this.p = true;
            jz7Var.a(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.e, e);
            this.p = true;
            jz7Var.a(-3);
        }
    }

    public final boolean i(Context context) {
        Typeface typeface;
        if (iz7.a()) {
            return true;
        }
        int i = this.f579o;
        if (i != 0) {
            typeface = androidx.core.content.res.a.c(context, i);
        } else {
            typeface = null;
        }
        if (typeface != null) {
            return true;
        }
        return false;
    }

    public void j(Context context, TextPaint textPaint, jz7 jz7Var) {
        int i;
        int i2;
        k(context, textPaint, jz7Var);
        ColorStateList colorStateList = this.a;
        if (colorStateList != null) {
            i = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            i = ViewCompat.MEASURED_STATE_MASK;
        }
        textPaint.setColor(i);
        float f = this.k;
        float f2 = this.i;
        float f3 = this.j;
        ColorStateList colorStateList2 = this.d;
        if (colorStateList2 != null) {
            i2 = colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor());
        } else {
            i2 = 0;
        }
        textPaint.setShadowLayer(f, f2, f3, i2);
    }

    public void k(Context context, TextPaint textPaint, jz7 jz7Var) {
        if (i(context)) {
            l(textPaint, f(context));
        } else {
            g(context, textPaint, jz7Var);
        }
    }

    public void l(TextPaint textPaint, Typeface typeface) {
        boolean z;
        float f;
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setFakeBoldText(z);
        if ((i & 2) != 0) {
            f = -0.25f;
        } else {
            f = 0.0f;
        }
        textPaint.setTextSkewX(f);
        textPaint.setTextSize(this.n);
        if (this.l) {
            textPaint.setLetterSpacing(this.m);
        }
    }
}
