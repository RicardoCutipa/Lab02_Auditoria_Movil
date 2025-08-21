package com.phoenix.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.premium.R$styleable;
/* loaded from: classes3.dex */
public class FlowLayout extends ViewGroup {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;

    public FlowLayout(Context context) {
        super(context);
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = false;
        h(context, null);
    }

    public final Paint a(int i) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(2.0f);
        return paint;
    }

    public final void b(Canvas canvas, View view) {
        if (!this.e) {
            return;
        }
        Paint a2 = a(-256);
        Paint a3 = a(-16711936);
        Paint a4 = a(-65536);
        a aVar = (a) view.getLayoutParams();
        if (aVar.c > 0) {
            float right = view.getRight();
            float top = view.getTop() + (view.getHeight() / 2.0f);
            canvas.drawLine(right, top, right + aVar.c, top, a2);
            canvas.drawLine((aVar.c + right) - 4.0f, top - 4.0f, right + aVar.c, top, a2);
            canvas.drawLine((aVar.c + right) - 4.0f, top + 4.0f, right + aVar.c, top, a2);
        } else if (this.a > 0) {
            float right2 = view.getRight();
            float top2 = view.getTop() + (view.getHeight() / 2.0f);
            canvas.drawLine(right2, top2, right2 + this.a, top2, a3);
            int i = this.a;
            canvas.drawLine((i + right2) - 4.0f, top2 - 4.0f, right2 + i, top2, a3);
            int i2 = this.a;
            canvas.drawLine((i2 + right2) - 4.0f, top2 + 4.0f, right2 + i2, top2, a3);
        }
        if (aVar.d > 0) {
            float left = view.getLeft() + (view.getWidth() / 2.0f);
            float bottom = view.getBottom();
            canvas.drawLine(left, bottom, left, bottom + aVar.d, a2);
            canvas.drawLine(left - 4.0f, (aVar.d + bottom) - 4.0f, left, bottom + aVar.d, a2);
            canvas.drawLine(left + 4.0f, (aVar.d + bottom) - 4.0f, left, bottom + aVar.d, a2);
        } else if (this.b > 0) {
            float left2 = view.getLeft() + (view.getWidth() / 2.0f);
            float bottom2 = view.getBottom();
            canvas.drawLine(left2, bottom2, left2, bottom2 + this.b, a3);
            int i3 = this.b;
            canvas.drawLine(left2 - 4.0f, (i3 + bottom2) - 4.0f, left2, bottom2 + i3, a3);
            int i4 = this.b;
            canvas.drawLine(left2 + 4.0f, (i4 + bottom2) - 4.0f, left2, bottom2 + i4, a3);
        }
        if (aVar.e) {
            if (this.c == 0) {
                float left3 = view.getLeft();
                float top3 = view.getTop() + (view.getHeight() / 2.0f);
                canvas.drawLine(left3, top3 - 6.0f, left3, top3 + 6.0f, a4);
                return;
            }
            float left4 = view.getLeft() + (view.getWidth() / 2.0f);
            float top4 = view.getTop();
            canvas.drawLine(left4 - 6.0f, top4, left4 + 6.0f, top4, a4);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: c */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup
    /* renamed from: d */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSetPressed(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!z || (!childAt.isClickable() && !childAt.isLongClickable())) {
                childAt.setPressed(z);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        b(canvas, view);
        return drawChild;
    }

    @Override // android.view.ViewGroup
    /* renamed from: e */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public final int f(a aVar) {
        if (aVar.f()) {
            return aVar.c;
        }
        return this.a;
    }

    public final int g(a aVar) {
        if (aVar.i()) {
            return aVar.d;
        }
        return this.b;
    }

    public final void h(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlowLayout);
        try {
            this.a = obtainStyledAttributes.getDimensionPixelSize(2, 0);
            this.b = obtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.c = obtainStyledAttributes.getInteger(7, 0);
            this.d = obtainStyledAttributes.getInteger(6, 0);
            this.e = obtainStyledAttributes.getBoolean(1, false);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            a aVar = (a) childAt.getLayoutParams();
            childAt.layout(aVar.a, aVar.b, aVar.a + childAt.getMeasuredWidth(), aVar.b + childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        int i12;
        int i13;
        int i14;
        int paddingLeft;
        int paddingTop;
        int i15;
        int size = (View.MeasureSpec.getSize(i) - getPaddingRight()) - getPaddingLeft();
        int size2 = (View.MeasureSpec.getSize(i2) - getPaddingRight()) - getPaddingLeft();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.c == 0) {
            i3 = size;
            i4 = mode;
        } else {
            i3 = size2;
            i4 = mode2;
        }
        int childCount = getChildCount();
        int i16 = 1;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i17 < childCount) {
            View childAt = getChildAt(i17);
            int i24 = childCount;
            if (childAt.getVisibility() == 8) {
                i7 = size;
                i8 = size2;
                i5 = mode;
                i11 = mode2;
            } else {
                a aVar = (a) childAt.getLayoutParams();
                if (mode == 1073741824) {
                    i5 = mode;
                    mode = Integer.MIN_VALUE;
                } else {
                    i5 = mode;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, mode);
                if (mode2 == 1073741824) {
                    i6 = Integer.MIN_VALUE;
                } else {
                    i6 = mode2;
                }
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, i6);
                i7 = size;
                int i25 = ((ViewGroup.LayoutParams) aVar).width;
                i8 = size2;
                if (i25 != -1 && i25 != -2) {
                    i9 = View.MeasureSpec.makeMeasureSpec(i25, 1073741824);
                } else {
                    i9 = makeMeasureSpec;
                }
                int i26 = ((ViewGroup.LayoutParams) aVar).height;
                if (i26 != -1 && i26 != -2) {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i26, 1073741824);
                }
                childAt.measure(i9, makeMeasureSpec2);
                int f = f(aVar);
                int g = g(aVar);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (this.c == 0) {
                    i10 = measuredHeight;
                } else {
                    i10 = measuredWidth;
                    measuredWidth = measuredHeight;
                    g = f;
                    f = g;
                }
                int i27 = i20 + measuredWidth;
                int i28 = i27 + f;
                if (!aVar.e && (i4 == 0 || i27 <= i3)) {
                    z = false;
                } else {
                    z = true;
                }
                i11 = mode2;
                if (z && ((i15 = this.d) == 0 || i16 < i15)) {
                    i23 += i21;
                    i14 = f + measuredWidth;
                    i16++;
                    i27 = measuredWidth;
                    i13 = i10;
                    i12 = i10 + g;
                } else if (z) {
                    aVar.h(Integer.MAX_VALUE, Integer.MAX_VALUE);
                    i20 = i28;
                } else {
                    i12 = i21;
                    i13 = i22;
                    i14 = i28;
                }
                i21 = Math.max(i12, g + i10);
                i22 = Math.max(i13, i10);
                if (this.c == 0) {
                    paddingLeft = (getPaddingLeft() + i27) - measuredWidth;
                    paddingTop = getPaddingTop() + i23;
                } else {
                    paddingLeft = getPaddingLeft() + i23;
                    paddingTop = (getPaddingTop() + i27) - measuredHeight;
                }
                aVar.h(paddingLeft, paddingTop);
                i19 = Math.max(i19, i27);
                i18 = i23 + i22;
                i20 = i14;
            }
            i17++;
            childCount = i24;
            mode = i5;
            size = i7;
            size2 = i8;
            mode2 = i11;
        }
        if (this.c == 0) {
            setMeasuredDimension(View.resolveSize(i19, i), View.resolveSize(i18, i2));
        } else {
            setMeasuredDimension(View.resolveSize(i18, i), View.resolveSize(i19, i2));
        }
    }

    public void setMaxLines(int i) {
        this.d = i;
    }

    /* loaded from: classes3.dex */
    public static class a extends ViewGroup.LayoutParams {
        public static int f = -1;
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i = f;
            this.c = i;
            this.d = i;
            this.e = false;
            g(context, attributeSet);
        }

        public boolean f() {
            if (this.c != f) {
                return true;
            }
            return false;
        }

        public final void g(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlowLayout_LayoutParams);
            try {
                this.c = obtainStyledAttributes.getDimensionPixelSize(0, f);
                this.d = obtainStyledAttributes.getDimensionPixelSize(2, f);
                this.e = obtainStyledAttributes.getBoolean(1, false);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        public void h(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public boolean i() {
            if (this.d != f) {
                return true;
            }
            return false;
        }

        public a(int i, int i2) {
            super(i, i2);
            int i3 = f;
            this.c = i3;
            this.d = i3;
            this.e = false;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            int i = f;
            this.c = i;
            this.d = i;
            this.e = false;
        }
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = false;
        h(context, attributeSet);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = false;
        h(context, attributeSet);
    }
}
