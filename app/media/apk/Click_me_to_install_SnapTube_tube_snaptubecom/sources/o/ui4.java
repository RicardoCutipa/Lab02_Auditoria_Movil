package o;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.a;
/* loaded from: classes2.dex */
public class ui4 {
    public static final int[] t = {16842912};
    public static final double u = Math.cos(Math.toRadians(45.0d));
    public final MaterialCardView a;
    public final MaterialShapeDrawable c;
    public final MaterialShapeDrawable d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public Drawable i;
    public ColorStateList j;
    public ColorStateList k;
    public com.google.android.material.shape.a l;
    public ColorStateList m;
    public Drawable n;

    /* renamed from: o  reason: collision with root package name */
    public LayerDrawable f662o;
    public MaterialShapeDrawable p;
    public MaterialShapeDrawable q;
    public boolean s;
    public final Rect b = new Rect();
    public boolean r = false;

    /* loaded from: classes2.dex */
    public class a extends InsetDrawable {
        public a(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    public ui4(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.a = materialCardView;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(materialCardView.getContext(), attributeSet, i, i2);
        this.c = materialShapeDrawable;
        materialShapeDrawable.P(materialCardView.getContext());
        materialShapeDrawable.g0(-12303292);
        a.b v = materialShapeDrawable.D().v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R$styleable.CardView, i, R$style.CardView);
        int i3 = R$styleable.CardView_cardCornerRadius;
        if (obtainStyledAttributes.hasValue(i3)) {
            v.o(obtainStyledAttributes.getDimension(i3, 0.0f));
        }
        this.d = new MaterialShapeDrawable();
        R(v.m());
        obtainStyledAttributes.recycle();
    }

    public Rect A() {
        return this.b;
    }

    public final Drawable B(Drawable drawable) {
        int i;
        int i2;
        if (this.a.getUseCompatPadding()) {
            i2 = (int) Math.ceil(d());
            i = (int) Math.ceil(c());
        } else {
            i = 0;
            i2 = 0;
        }
        return new a(drawable, i, i2, i, i2);
    }

    public boolean C() {
        return this.r;
    }

    public boolean D() {
        return this.s;
    }

    public void E(TypedArray typedArray) {
        Drawable drawable;
        ColorStateList a2 = xi4.a(this.a.getContext(), typedArray, R$styleable.MaterialCardView_strokeColor);
        this.m = a2;
        if (a2 == null) {
            this.m = ColorStateList.valueOf(-1);
        }
        this.g = typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_strokeWidth, 0);
        boolean z = typedArray.getBoolean(R$styleable.MaterialCardView_android_checkable, false);
        this.s = z;
        this.a.setLongClickable(z);
        this.k = xi4.a(this.a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIconTint);
        K(xi4.d(this.a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIcon));
        M(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconSize, 0));
        L(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconMargin, 0));
        ColorStateList a3 = xi4.a(this.a.getContext(), typedArray, R$styleable.MaterialCardView_rippleColor);
        this.j = a3;
        if (a3 == null) {
            this.j = ColorStateList.valueOf(vi4.d(this.a, R$attr.colorControlHighlight));
        }
        I(xi4.a(this.a.getContext(), typedArray, R$styleable.MaterialCardView_cardForegroundColor));
        c0();
        Z();
        d0();
        this.a.setBackgroundInternal(B(this.c));
        if (this.a.isClickable()) {
            drawable = r();
        } else {
            drawable = this.d;
        }
        this.h = drawable;
        this.a.setForeground(B(drawable));
    }

    public void F(int i, int i2) {
        int i3;
        int i4;
        if (this.f662o != null) {
            int i5 = this.e;
            int i6 = this.f;
            int i7 = (i - i5) - i6;
            int i8 = (i2 - i5) - i6;
            if (this.a.getUseCompatPadding()) {
                i8 -= (int) Math.ceil(d() * 2.0f);
                i7 -= (int) Math.ceil(c() * 2.0f);
            }
            int i9 = i8;
            int i10 = this.e;
            if (ViewCompat.getLayoutDirection(this.a) == 1) {
                i4 = i7;
                i3 = i10;
            } else {
                i3 = i7;
                i4 = i10;
            }
            this.f662o.setLayerInset(2, i3, this.e, i4, i9);
        }
    }

    public void G(boolean z) {
        this.r = z;
    }

    public void H(ColorStateList colorStateList) {
        this.c.a0(colorStateList);
    }

    public void I(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        materialShapeDrawable.a0(colorStateList);
    }

    public void J(boolean z) {
        this.s = z;
    }

    public void K(Drawable drawable) {
        this.i = drawable;
        if (drawable != null) {
            Drawable r = hw1.r(drawable.mutate());
            this.i = r;
            hw1.o(r, this.k);
        }
        if (this.f662o != null) {
            this.f662o.setDrawableByLayerId(R$id.mtrl_card_checked_layer_id, f());
        }
    }

    public void L(int i) {
        this.e = i;
    }

    public void M(int i) {
        this.f = i;
    }

    public void N(ColorStateList colorStateList) {
        this.k = colorStateList;
        Drawable drawable = this.i;
        if (drawable != null) {
            hw1.o(drawable, colorStateList);
        }
    }

    public void O(float f) {
        R(this.l.w(f));
        this.h.invalidateSelf();
        if (W() || V()) {
            Y();
        }
        if (W()) {
            b0();
        }
    }

    public void P(float f) {
        this.c.b0(f);
        MaterialShapeDrawable materialShapeDrawable = this.d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.b0(f);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.q;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.b0(f);
        }
    }

    public void Q(ColorStateList colorStateList) {
        this.j = colorStateList;
        c0();
    }

    public void R(com.google.android.material.shape.a aVar) {
        this.l = aVar;
        this.c.setShapeAppearanceModel(aVar);
        MaterialShapeDrawable materialShapeDrawable = this.c;
        materialShapeDrawable.f0(!materialShapeDrawable.S());
        MaterialShapeDrawable materialShapeDrawable2 = this.d;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setShapeAppearanceModel(aVar);
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.q;
        if (materialShapeDrawable3 != null) {
            materialShapeDrawable3.setShapeAppearanceModel(aVar);
        }
        MaterialShapeDrawable materialShapeDrawable4 = this.p;
        if (materialShapeDrawable4 != null) {
            materialShapeDrawable4.setShapeAppearanceModel(aVar);
        }
    }

    public void S(ColorStateList colorStateList) {
        if (this.m == colorStateList) {
            return;
        }
        this.m = colorStateList;
        d0();
    }

    public void T(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        d0();
    }

    public void U(int i, int i2, int i3, int i4) {
        this.b.set(i, i2, i3, i4);
        Y();
    }

    public final boolean V() {
        if (this.a.getPreventCornerOverlap() && !e()) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        if (this.a.getPreventCornerOverlap() && e() && this.a.getUseCompatPadding()) {
            return true;
        }
        return false;
    }

    public void X() {
        Drawable drawable;
        Drawable drawable2 = this.h;
        if (this.a.isClickable()) {
            drawable = r();
        } else {
            drawable = this.d;
        }
        this.h = drawable;
        if (drawable2 != drawable) {
            a0(drawable);
        }
    }

    public void Y() {
        float a2;
        if (!V() && !W()) {
            a2 = 0.0f;
        } else {
            a2 = a();
        }
        int t2 = (int) (a2 - t());
        MaterialCardView materialCardView = this.a;
        Rect rect = this.b;
        materialCardView.r(rect.left + t2, rect.top + t2, rect.right + t2, rect.bottom + t2);
    }

    public void Z() {
        this.c.Z(this.a.getCardElevation());
    }

    public final float a() {
        return Math.max(Math.max(b(this.l.q(), this.c.I()), b(this.l.s(), this.c.J())), Math.max(b(this.l.k(), this.c.t()), b(this.l.i(), this.c.s())));
    }

    public final void a0(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23 && (this.a.getForeground() instanceof InsetDrawable)) {
            ((InsetDrawable) this.a.getForeground()).setDrawable(drawable);
        } else {
            this.a.setForeground(B(drawable));
        }
    }

    public final float b(y51 y51Var, float f) {
        if (y51Var instanceof wl6) {
            return (float) ((1.0d - u) * f);
        }
        if (y51Var instanceof aa1) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public void b0() {
        if (!C()) {
            this.a.setBackgroundInternal(B(this.c));
        }
        this.a.setForeground(B(this.h));
    }

    public final float c() {
        float f;
        float maxCardElevation = this.a.getMaxCardElevation();
        if (W()) {
            f = a();
        } else {
            f = 0.0f;
        }
        return maxCardElevation + f;
    }

    public final void c0() {
        Drawable drawable;
        if (nl6.a && (drawable = this.n) != null) {
            ((RippleDrawable) drawable).setColor(this.j);
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = this.p;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.a0(this.j);
        }
    }

    public final float d() {
        float f;
        float maxCardElevation = this.a.getMaxCardElevation() * 1.5f;
        if (W()) {
            f = a();
        } else {
            f = 0.0f;
        }
        return maxCardElevation + f;
    }

    public void d0() {
        this.d.j0(this.g, this.m);
    }

    public final boolean e() {
        return this.c.S();
    }

    public final Drawable f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable = this.i;
        if (drawable != null) {
            stateListDrawable.addState(t, drawable);
        }
        return stateListDrawable;
    }

    public final Drawable g() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        MaterialShapeDrawable i = i();
        this.p = i;
        i.a0(this.j);
        stateListDrawable.addState(new int[]{16842919}, this.p);
        return stateListDrawable;
    }

    public final Drawable h() {
        if (nl6.a) {
            this.q = i();
            return new RippleDrawable(this.j, null, this.q);
        }
        return g();
    }

    public final MaterialShapeDrawable i() {
        return new MaterialShapeDrawable(this.l);
    }

    public void j() {
        Drawable drawable = this.n;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.n.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.n.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    public MaterialShapeDrawable k() {
        return this.c;
    }

    public ColorStateList l() {
        return this.c.x();
    }

    public ColorStateList m() {
        return this.d.x();
    }

    public Drawable n() {
        return this.i;
    }

    public int o() {
        return this.e;
    }

    public int p() {
        return this.f;
    }

    public ColorStateList q() {
        return this.k;
    }

    public final Drawable r() {
        if (this.n == null) {
            this.n = h();
        }
        if (this.f662o == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.n, this.d, f()});
            this.f662o = layerDrawable;
            layerDrawable.setId(2, R$id.mtrl_card_checked_layer_id);
        }
        return this.f662o;
    }

    public float s() {
        return this.c.I();
    }

    public final float t() {
        if (this.a.getPreventCornerOverlap() && this.a.getUseCompatPadding()) {
            return (float) ((1.0d - u) * this.a.getCardViewRadius());
        }
        return 0.0f;
    }

    public float u() {
        return this.c.y();
    }

    public ColorStateList v() {
        return this.j;
    }

    public com.google.android.material.shape.a w() {
        return this.l;
    }

    public int x() {
        ColorStateList colorStateList = this.m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList y() {
        return this.m;
    }

    public int z() {
        return this.g;
    }
}
