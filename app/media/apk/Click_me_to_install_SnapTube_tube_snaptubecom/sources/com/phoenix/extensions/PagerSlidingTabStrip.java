package com.phoenix.extensions;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.phoenix.view.BadgeTabView;
import com.wandoujia.base.R$bool;
import com.wandoujia.base.R$styleable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import o.q43;
/* loaded from: classes3.dex */
public class PagerSlidingTabStrip extends HorizontalScrollView {
    public static final int[] z0 = {16842901, 16842904};
    public int A;
    public int B;
    public ColorStateList C;
    public Typeface D;
    public int E;
    public int F;
    public int G;
    public Locale H;
    public c I;
    public d J;
    public boolean K;
    public float L;
    public float M;
    public float N;
    public float O;
    public int P;
    public int Q;
    public float R;
    public float S;
    public RectF T;
    public float U;
    public float V;
    public float W;
    public final e a;
    public final Map b;
    public LinearLayout.LayoutParams c;
    public LinearLayout.LayoutParams d;
    public LinearLayout e;
    public ViewPager f;
    public boolean f0;
    public int g;
    public int h;
    public float i;
    public int j;
    public Paint k;
    public Paint l;
    public boolean m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f353o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public int v0;
    public int w;
    public boolean w0;
    public int x;
    public q43 x0;
    public int y;
    public int y0;
    public int z;

    /* loaded from: classes3.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;

        /* loaded from: classes3.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
        }
    }

    /* loaded from: classes3.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PagerSlidingTabStrip.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.h = pagerSlidingTabStrip.f.getCurrentItem();
            PagerSlidingTabStrip pagerSlidingTabStrip2 = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip2.i = 0.0f;
            pagerSlidingTabStrip2.i(pagerSlidingTabStrip2.h, 0);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.i(pagerSlidingTabStrip.j, 0);
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        boolean m2(int i);
    }

    /* loaded from: classes3.dex */
    public interface d {
        void h1(int i);
    }

    /* loaded from: classes3.dex */
    public class e implements ViewPager.i {
        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                int currentItem = PagerSlidingTabStrip.this.f.getCurrentItem();
                PagerSlidingTabStrip.this.i(currentItem, 0);
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                if (pagerSlidingTabStrip.h != currentItem) {
                    pagerSlidingTabStrip.h = currentItem;
                    pagerSlidingTabStrip.invalidate();
                }
                PagerSlidingTabStrip.this.setTabMode(0);
            }
            for (ViewPager.i iVar : PagerSlidingTabStrip.this.b.values()) {
                iVar.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrolled(int i, float f, int i2) {
            if (i < 0 || i >= PagerSlidingTabStrip.this.e.getChildCount() || PagerSlidingTabStrip.this.e.getChildAt(i) == null) {
                return;
            }
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.i = f;
            pagerSlidingTabStrip.i(i, (int) (pagerSlidingTabStrip.e.getChildAt(i).getWidth() * f));
            for (ViewPager.i iVar : PagerSlidingTabStrip.this.b.values()) {
                iVar.onPageScrolled(i, f, i2);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            if (PagerSlidingTabStrip.this.f.getAdapter().getCount() <= i) {
                return;
            }
            PagerSlidingTabStrip.this.j(i);
            PagerSlidingTabStrip.this.invalidate();
            for (ViewPager.i iVar : PagerSlidingTabStrip.this.b.values()) {
                iVar.onPageSelected(i);
            }
        }

        public e() {
        }
    }

    /* loaded from: classes3.dex */
    public static class f {
        public CharSequence a;
        public View b;
        public View c;
        public int d;
        public c e;

        /* loaded from: classes3.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ int a;
            public final /* synthetic */ ViewPager b;
            public final /* synthetic */ q43 c;

            public a(int i, ViewPager viewPager, q43 q43Var) {
                this.a = i;
                this.b = viewPager;
                this.c = q43Var;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (f.this.e != null && f.this.e.m2(this.a)) {
                    return;
                }
                this.b.setCurrentItem(this.a, ((Boolean) this.c.a()).booleanValue());
            }
        }

        public f() {
        }

        public View b(Context context, int i, ViewPager viewPager, q43 q43Var) {
            this.d = i;
            View view = this.b;
            if (view != null) {
                this.c = view;
            } else {
                BadgeTabView badgeTabView = new BadgeTabView(context);
                this.c = badgeTabView;
                BadgeTabView badgeTabView2 = badgeTabView;
                badgeTabView2.setText(this.a);
                badgeTabView2.setFocusable(true);
            }
            this.c.setOnClickListener(new a(i, viewPager, q43Var));
            return this.c;
        }

        public View c() {
            return this.b;
        }

        public View d() {
            return this.c;
        }

        public void e() {
            View view = this.c;
            if (view != null && (view instanceof BadgeTabView)) {
                ((BadgeTabView) view).g(false);
            }
        }

        public boolean f() {
            View view = this.c;
            if (view != null && (view instanceof BadgeTabView) && ((BadgeTabView) view).f()) {
                return true;
            }
            return false;
        }

        public void g(c cVar) {
            this.e = cVar;
        }

        public void h() {
            View view = this.c;
            if (view != null && (view instanceof BadgeTabView)) {
                ((BadgeTabView) view).g(true);
            }
        }

        public f(CharSequence charSequence) {
            this.a = charSequence;
        }

        public f(View view) {
            this.b = view;
        }
    }

    /* loaded from: classes3.dex */
    public interface g {
        f a(int i);
    }

    public PagerSlidingTabStrip(Context context) {
        this(context, null);
    }

    public void c(ViewPager.i iVar) {
        if (!this.b.containsKey(Integer.valueOf(iVar.hashCode()))) {
            this.b.put(Integer.valueOf(iVar.hashCode()), iVar);
        }
    }

    public final void d(int i, f fVar) {
        fVar.g(this.I);
        this.e.addView(fVar.b(getContext(), i, this.f, this.x0), i);
    }

    public final void e() {
        View childAt = this.e.getChildAt(this.h);
        if (!(childAt instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) childAt;
        float measuredWidth = (textView.getMeasuredWidth() - textView.getPaint().measureText(textView.getText().toString())) / 2.0f;
        this.L = textView.getLeft() + measuredWidth + this.P;
        float right = (textView.getRight() - measuredWidth) - this.P;
        this.M = right;
        if (right - this.L < this.S) {
            this.L = textView.getLeft() + ((textView.getMeasuredWidth() - this.S) / 2.0f);
            this.M = textView.getRight() - ((textView.getMeasuredWidth() - this.S) / 2.0f);
        }
    }

    public final void f() {
        int i = this.h;
        if (i < this.g - 1) {
            View childAt = this.e.getChildAt(i);
            if (!(childAt instanceof TextView)) {
                return;
            }
            TextView textView = (TextView) childAt;
            float measuredWidth = (textView.getMeasuredWidth() - textView.getPaint().measureText(textView.getText().toString())) / 2.0f;
            this.N = textView.getLeft() + measuredWidth + this.P;
            float right = (textView.getRight() - measuredWidth) - this.P;
            this.O = right;
            if (right - this.N < this.S) {
                this.N = textView.getLeft() + ((textView.getMeasuredWidth() - this.S) / 2.0f);
                this.O = textView.getRight() - ((textView.getMeasuredWidth() - this.S) / 2.0f);
            }
        }
    }

    public void g(boolean z) {
        this.x0.b(Boolean.valueOf(!z));
    }

    public int getDividerColor() {
        return this.p;
    }

    public int getDividerPadding() {
        return this.x;
    }

    public int getIndicatorColor() {
        return this.n;
    }

    public int getIndicatorHeight() {
        return this.u;
    }

    public int getScrollOffset() {
        return this.t;
    }

    public boolean getShouldExpand() {
        return this.q;
    }

    public int getTabBackground() {
        return this.G;
    }

    public int getTabMode() {
        return this.y0;
    }

    public int getTabPaddingLeftRight() {
        return this.y;
    }

    public LinearLayout getTabsContainer() {
        return this.e;
    }

    public int getTextColor() {
        return this.B;
    }

    public int getTextSize() {
        return this.A;
    }

    public int getUnderlineColor() {
        return this.f353o;
    }

    public int getUnderlineHeight() {
        return this.w;
    }

    public void h() {
        this.j = -1;
        this.e.removeAllViews();
        this.g = this.f.getAdapter().getCount();
        for (int i = 0; i < this.g; i++) {
            if (this.f.getAdapter() instanceof g) {
                d(i, ((g) this.f.getAdapter()).a(i));
            } else {
                d(i, new f(this.f.getAdapter().getPageTitle(i)));
            }
        }
        k();
        j(this.f.getCurrentItem());
        this.m = false;
    }

    public void i(int i, int i2) {
        int left;
        int i3;
        if (this.g == 0) {
            return;
        }
        View childAt = this.e.getChildAt(i);
        if (this.K && this.y0 != 1) {
            left = (childAt.getRight() - getWidth()) - i2;
        } else {
            left = childAt.getLeft() + i2;
        }
        if (i > 0 || i2 > 0) {
            if (this.K) {
                i3 = -this.t;
            } else {
                i3 = this.t;
            }
            left -= i3;
        }
        if (left != this.F) {
            this.F = left;
            scrollTo(left, 0);
        }
    }

    public void j(int i) {
        int i2 = this.j;
        if (i2 != i && i < this.g && i >= 0) {
            View childAt = this.e.getChildAt(i2);
            if (childAt != null) {
                childAt.setSelected(false);
            }
            this.j = i;
            this.h = i;
            View childAt2 = this.e.getChildAt(i);
            if (childAt2 != null) {
                childAt2.setSelected(true);
            }
            d dVar = this.J;
            if (dVar != null) {
                dVar.h1(i);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.g; i++) {
            View childAt = this.e.getChildAt(i);
            childAt.setLayoutParams(this.c);
            childAt.setBackgroundResource(this.G);
            int i2 = this.y;
            childAt.setPadding(i2, 0, i2, 0);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                textView.setTextSize(0, this.A);
                textView.setTypeface(this.D, this.E);
                ColorStateList colorStateList = this.C;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                } else {
                    textView.setTextColor(this.B);
                }
                if (this.s) {
                    textView.setAllCaps(true);
                }
                if (this.f0) {
                    textView.setShadowLayer(this.W, this.U, this.V, this.v0);
                }
            }
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        k();
        this.m = false;
        post(new b());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.g != 0) {
            int height = getHeight();
            this.k.setColor(this.f353o);
            canvas.drawRect(0.0f, height - this.w, this.e.getWidth(), height, this.k);
            this.k.setColor(this.n);
            e();
            if (this.i > 0.0f && this.h < this.g - 1) {
                f();
                float f2 = this.i;
                this.L = (this.N * f2) + ((1.0f - f2) * this.L);
                this.M = (this.O * f2) + ((1.0f - f2) * this.M);
            }
            RectF rectF = this.T;
            float f3 = this.L;
            int i = this.Q;
            rectF.set(f3, (height - this.u) - i, this.M, height - i);
            RectF rectF2 = this.T;
            int i2 = this.v;
            canvas.drawRoundRect(rectF2, i2, i2, this.k);
            this.l.setColor(this.p);
            for (int i3 = 0; i3 < this.g - 1; i3++) {
                View childAt = this.e.getChildAt(i3);
                canvas.drawLine(childAt.getRight(), this.x, childAt.getRight(), height - this.x, this.l);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.q && !this.m && View.MeasureSpec.getMode(i) != 0) {
            if (!this.m) {
                super.onMeasure(i, i2);
            }
            int measuredWidth = getMeasuredWidth();
            int i3 = 0;
            for (int i4 = 0; i4 < this.g; i4++) {
                i3 += this.e.getChildAt(i4).getMeasuredWidth();
            }
            if (i3 > 0 && measuredWidth > 0) {
                this.t = this.e.getChildAt(0).getMeasuredWidth();
                if ((i3 <= measuredWidth || this.w0) && this.r) {
                    for (int i5 = 0; i5 < this.g; i5++) {
                        View childAt = this.e.getChildAt(i5);
                        childAt.setLayoutParams(this.d);
                        childAt.setPadding(0, 0, 0, 0);
                    }
                }
                this.m = true;
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.h = savedState.a;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.h;
        return savedState;
    }

    public void setAllCaps(boolean z) {
        this.s = z;
    }

    public void setAllTabEnabled(boolean z) {
        for (int i = 0; i < this.e.getChildCount(); i++) {
            this.e.getChildAt(i).setEnabled(z);
        }
    }

    public void setDividerColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setDividerColorResource(int i) {
        this.p = getResources().getColor(i);
        invalidate();
    }

    public void setDividerPadding(int i) {
        this.x = i;
        invalidate();
    }

    public void setExpandedTabLayoutParams(LinearLayout.LayoutParams layoutParams) {
        this.d = layoutParams;
    }

    public void setExpandedTabSameTextSpacingStyle() {
        this.d = new LinearLayout.LayoutParams(-2, -1, 1.0f);
    }

    public void setFixed(boolean z) {
        this.w0 = z;
    }

    public void setIndicatorColor(int i) {
        this.n = i;
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.n = getResources().getColor(i);
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.u = i;
        invalidate();
    }

    public void setOnTabClickedListener(c cVar) {
        this.I = cVar;
    }

    public void setOnTabSelectListener(d dVar) {
        this.J = dVar;
    }

    public void setScrollOffset(int i) {
        this.t = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.q = z;
        requestLayout();
    }

    public void setTabBackground(int i) {
        this.G = i;
    }

    public void setTabMode(int i) {
        this.y0 = i;
    }

    public void setTabPaddingLeftRight(int i) {
        this.y = i;
        k();
    }

    public void setTextColor(int i) {
        this.B = i;
        k();
    }

    public void setTextColorResource(int i) {
        this.B = getResources().getColor(i);
        k();
    }

    public void setTextSize(int i) {
        this.A = i;
        k();
    }

    public void setTypeface(Typeface typeface, int i) {
        this.D = typeface;
        this.E = i;
        k();
    }

    public void setUnderlineColor(int i) {
        this.f353o = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.f353o = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.w = i;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f = viewPager;
        if (viewPager.getAdapter() != null) {
            this.f.setOnPageChangeListener(this.a);
            getViewTreeObserver().addOnGlobalLayoutListener(new a());
            h();
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new e();
        this.b = new HashMap();
        this.h = 0;
        this.i = 0.0f;
        this.j = -1;
        this.m = false;
        this.n = -10066330;
        this.f353o = 436207616;
        this.p = 436207616;
        this.q = false;
        this.r = true;
        this.s = true;
        this.t = 52;
        this.u = 8;
        this.v = 2;
        this.w = 2;
        this.x = 12;
        this.y = 24;
        this.z = 1;
        this.A = 12;
        this.B = -10066330;
        this.D = null;
        this.E = 1;
        this.F = 0;
        this.G = 0;
        this.K = false;
        this.v0 = 855638016;
        this.w0 = false;
        this.x0 = new q43(Boolean.TRUE);
        setFillViewport(true);
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.t = (int) TypedValue.applyDimension(1, this.t, displayMetrics);
        this.u = (int) TypedValue.applyDimension(1, this.u, displayMetrics);
        this.v = (int) TypedValue.applyDimension(1, this.v, displayMetrics);
        this.w = (int) TypedValue.applyDimension(1, this.w, displayMetrics);
        this.x = (int) TypedValue.applyDimension(1, this.x, displayMetrics);
        this.y = (int) TypedValue.applyDimension(1, this.y, displayMetrics);
        this.z = (int) TypedValue.applyDimension(1, this.z, displayMetrics);
        this.A = (int) TypedValue.applyDimension(2, this.A, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z0);
        this.A = obtainStyledAttributes.getDimensionPixelSize(0, this.A);
        this.B = obtainStyledAttributes.getColor(1, this.B);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.PagerSlidingTabStrip);
        int i2 = R$styleable.PagerSlidingTabStrip_pstsIndicatorColor;
        if (obtainStyledAttributes2.hasValue(i2)) {
            this.n = obtainStyledAttributes2.getColor(i2, this.n);
        }
        int i3 = R$styleable.PagerSlidingTabStrip_pstsUnderlineColor;
        if (obtainStyledAttributes2.hasValue(i3)) {
            this.f353o = obtainStyledAttributes2.getColor(i3, this.f353o);
        }
        int i4 = R$styleable.PagerSlidingTabStrip_pstsDividerColor;
        if (obtainStyledAttributes2.hasValue(i4)) {
            this.p = obtainStyledAttributes2.getColor(i4, this.p);
        }
        this.u = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsIndicatorHeight, this.u);
        this.v = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsIndicatorCorner, this.v);
        this.w = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsUnderlineHeight, this.w);
        this.x = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsDividerPadding, this.x);
        this.y = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsTabPaddingLeftRight, this.y);
        this.G = obtainStyledAttributes2.getResourceId(R$styleable.PagerSlidingTabStrip_pstsTabBackground, this.G);
        this.q = obtainStyledAttributes2.getBoolean(R$styleable.PagerSlidingTabStrip_pstsShouldExpand, this.q);
        this.r = obtainStyledAttributes2.getBoolean(R$styleable.PagerSlidingTabStrip_pstsShouldDivision, this.r);
        this.t = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsScrollOffset, this.t);
        this.s = obtainStyledAttributes2.getBoolean(R$styleable.PagerSlidingTabStrip_pstsTextAllCaps, this.s);
        this.C = obtainStyledAttributes2.getColorStateList(R$styleable.PagerSlidingTabStrip_pstsTabTextColor);
        this.A = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsTabTextSize, this.A);
        this.P = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsTabIndicatorHorizontalMargin, 0);
        this.Q = obtainStyledAttributes2.getDimensionPixelSize(R$styleable.PagerSlidingTabStrip_pstsTabIndicatorVerticalMargin, 0);
        int i5 = R$styleable.PagerSlidingTabStrip_pstsTabTextShadowColor;
        if (obtainStyledAttributes2.hasValue(i5)) {
            this.f0 = true;
            this.v0 = obtainStyledAttributes2.getColor(i5, this.v0);
            this.U = obtainStyledAttributes2.getDimension(R$styleable.PagerSlidingTabStrip_pstsTabTextShadowDx, 0.0f);
            this.V = obtainStyledAttributes2.getDimension(R$styleable.PagerSlidingTabStrip_pstsTabTextShadowDy, 0.0f);
            this.W = obtainStyledAttributes2.getDimension(R$styleable.PagerSlidingTabStrip_pstsTabTextShadowRadius, 0.0f);
        }
        obtainStyledAttributes2.recycle();
        Paint paint = new Paint();
        this.k = paint;
        paint.setAntiAlias(true);
        this.k.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.l = paint2;
        paint2.setAntiAlias(true);
        this.l.setStrokeWidth(this.z);
        this.c = new LinearLayout.LayoutParams(-2, -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.H == null) {
            this.H = getResources().getConfiguration().locale;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.e = linearLayout;
        linearLayout.setOrientation(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.bottomMargin = Math.max(this.w, this.u);
        this.e.setLayoutParams(layoutParams);
        addView(this.e);
        this.K = getResources().getBoolean(R$bool.is_right_to_left);
        this.R = getResources().getDisplayMetrics().density * 0.0f;
        this.S = getResources().getDisplayMetrics().density * 24.0f;
        this.T = new RectF();
    }
}
