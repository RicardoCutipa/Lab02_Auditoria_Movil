package com.google.android.material.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.e;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.shape.MaterialShapeDrawable;
import o.bt7;
import o.d51;
import o.l25;
import o.ln;
import o.m25;
import o.x38;
import o.xi4;
import o.yi4;
/* loaded from: classes2.dex */
public class NavigationView extends ScrimInsetsFrameLayout {
    public static final int[] l = {16842912};
    public static final int[] m = {-16842910};
    public static final int n = R$style.Widget_Design_NavigationView;
    public final l25 f;
    public final m25 g;
    public final int h;
    public final int[] i;
    public MenuInflater j;
    public ViewTreeObserver.OnGlobalLayoutListener k;

    /* loaded from: classes2.dex */
    public class a implements MenuBuilder.a {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.a
        public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.a
        public void onMenuModeChange(MenuBuilder menuBuilder) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean z;
            boolean z2;
            boolean z3;
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.i);
            boolean z4 = true;
            if (NavigationView.this.i[1] == 0) {
                z = true;
            } else {
                z = false;
            }
            NavigationView.this.g.x(z);
            NavigationView.this.setDrawTopInsetForeground(z);
            Activity a = d51.a(NavigationView.this.getContext());
            if (a != null) {
                if (a.findViewById(16908290).getHeight() == NavigationView.this.getHeight()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (Color.alpha(a.getWindow().getNavigationBarColor()) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                NavigationView.this.setDrawBottomInsetForeground((z2 && z3) ? false : false);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
    }

    public NavigationView(@NonNull Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.j == null) {
            this.j = new bt7(getContext());
        }
        return this.j;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    public void a(WindowInsetsCompat windowInsetsCompat) {
        this.g.m(windowInsetsCompat);
    }

    public final ColorStateList d(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList a2 = ln.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(R$attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = a2.getDefaultColor();
        int[] iArr = m;
        return new ColorStateList(new int[][]{iArr, l, FrameLayout.EMPTY_STATE_SET}, new int[]{a2.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    public final Drawable e(x38 x38Var) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(com.google.android.material.shape.a.b(getContext(), x38Var.n(R$styleable.NavigationView_itemShapeAppearance, 0), x38Var.n(R$styleable.NavigationView_itemShapeAppearanceOverlay, 0)).m());
        materialShapeDrawable.a0(xi4.b(getContext(), x38Var, R$styleable.NavigationView_itemShapeFillColor));
        return new InsetDrawable((Drawable) materialShapeDrawable, x38Var.f(R$styleable.NavigationView_itemShapeInsetStart, 0), x38Var.f(R$styleable.NavigationView_itemShapeInsetTop, 0), x38Var.f(R$styleable.NavigationView_itemShapeInsetEnd, 0), x38Var.f(R$styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    public final boolean f(x38 x38Var) {
        if (!x38Var.s(R$styleable.NavigationView_itemShapeAppearance) && !x38Var.s(R$styleable.NavigationView_itemShapeAppearanceOverlay)) {
            return false;
        }
        return true;
    }

    public View g(int i) {
        return this.g.w(i);
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.g.n();
    }

    public int getHeaderCount() {
        return this.g.o();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.g.p();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.g.q();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.g.r();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.g.u();
    }

    public int getItemMaxLines() {
        return this.g.s();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.g.t();
    }

    @NonNull
    public Menu getMenu() {
        return this.f;
    }

    public void h(int i) {
        this.g.J(true);
        getMenuInflater().inflate(i, this.f);
        this.g.J(false);
        this.g.i(false);
    }

    public final void i() {
        this.k = new b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.k);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        yi4.e(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.k);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i = View.MeasureSpec.makeMeasureSpec(this.h, 1073741824);
            }
        } else {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.h), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.f.S(savedState.c);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.c = bundle;
        this.f.U(bundle);
        return savedState;
    }

    public void setCheckedItem(@IdRes int i) {
        MenuItem findItem = this.f.findItem(i);
        if (findItem != null) {
            this.g.y((e) findItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        yi4.d(this, f);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.g.A(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        setItemBackground(ContextCompat.getDrawable(getContext(), i));
    }

    public void setItemHorizontalPadding(@Dimension int i) {
        this.g.B(i);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i) {
        this.g.B(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(@Dimension int i) {
        this.g.C(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.g.C(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(@Dimension int i) {
        this.g.D(i);
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.g.E(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.g.F(i);
    }

    public void setItemTextAppearance(@StyleRes int i) {
        this.g.G(i);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.g.H(colorStateList);
    }

    public void setNavigationItemSelectedListener(@Nullable c cVar) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        m25 m25Var = this.g;
        if (m25Var != null) {
            m25Var.I(i);
        }
    }

    /* loaded from: classes2.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public Bundle c;

        /* loaded from: classes2.dex */
        public static class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.c);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R$attr.navigationViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NavigationView(@androidx.annotation.NonNull android.content.Context r11, @androidx.annotation.Nullable android.util.AttributeSet r12, int r13) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem findItem = this.f.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.g.y((e) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
