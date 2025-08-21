package com.snaptube.mixed_list.view.list;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.mixed_list.R$styleable;
import java.util.ArrayList;
import o.ib8;
import o.wv6;
/* loaded from: classes3.dex */
public class FlowLayout extends ViewGroup {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public boolean g;

    public FlowLayout(Context context) {
        super(context);
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = 0;
        this.g = false;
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
        if (aVar.g()) {
            return aVar.c;
        }
        return this.a;
    }

    public final int g(a aVar) {
        if (aVar.j()) {
            return aVar.d;
        }
        return this.b;
    }

    public final void h(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlowLayout);
        try {
            this.a = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FlowLayout_horizontalSpacing, 0);
            this.b = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FlowLayout_verticalSpacing, 0);
            this.c = obtainStyledAttributes.getInteger(R$styleable.FlowLayout_orientation, 0);
            this.d = obtainStyledAttributes.getInteger(R$styleable.FlowLayout_maxLines, 0);
            this.e = obtainStyledAttributes.getBoolean(R$styleable.FlowLayout_debugDraw, false);
            int integer = obtainStyledAttributes.getInteger(R$styleable.FlowLayout_layoutDirection, 0);
            this.f = integer;
            if (integer == 3) {
                this.f = ib8.g() ? 1 : 0;
            }
            this.g = obtainStyledAttributes.getBoolean(R$styleable.FlowLayout_centerHorizontal, false);
            obtainStyledAttributes.recycle();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int h = wv6.h(getContext());
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            a aVar = (a) childAt.getLayoutParams();
            if (this.f == 0) {
                childAt.layout(aVar.a, aVar.b, aVar.a + childAt.getMeasuredWidth(), aVar.b + childAt.getMeasuredHeight());
            } else {
                childAt.layout((h - aVar.a) - childAt.getMeasuredWidth(), aVar.b, h - aVar.a, aVar.b + childAt.getMeasuredHeight());
            }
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
        int paddingTop;
        int i15;
        int i16;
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
        int i17 = 1;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i18 < childCount) {
            View childAt = getChildAt(i18);
            int i25 = i20;
            if (childAt.getVisibility() == 8) {
                i7 = size;
                i8 = size2;
                i5 = mode;
                i11 = mode2;
                i20 = i25;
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
                int i26 = ((ViewGroup.LayoutParams) aVar).width;
                i8 = size2;
                if (i26 != -1 && i26 != -2) {
                    i9 = View.MeasureSpec.makeMeasureSpec(i26, 1073741824);
                } else {
                    i9 = makeMeasureSpec;
                }
                int i27 = ((ViewGroup.LayoutParams) aVar).height;
                if (i27 != -1 && i27 != -2) {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i27, 1073741824);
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
                int i28 = i21 + measuredWidth;
                int i29 = i28 + f;
                if (!aVar.e && (i4 == 0 || i28 <= i3)) {
                    z = false;
                } else {
                    z = true;
                }
                i11 = mode2;
                if (z && ((i16 = this.d) == 0 || i17 < i16)) {
                    i24 += i22;
                    i17++;
                    i28 = measuredWidth;
                    i12 = i10 + g;
                    i14 = f + measuredWidth;
                    i13 = i10;
                } else if (z) {
                    aVar.i(Integer.MAX_VALUE, Integer.MAX_VALUE);
                    i20 = i25;
                    i21 = i29;
                } else {
                    i12 = i22;
                    i13 = i23;
                    i14 = i29;
                }
                int max = Math.max(i12, g + i10);
                i23 = Math.max(i13, i10);
                if (this.c == 0) {
                    i15 = (getPaddingLeft() + i28) - measuredWidth;
                    paddingTop = getPaddingTop() + i24;
                } else {
                    int paddingLeft = getPaddingLeft() + i24;
                    paddingTop = (getPaddingTop() + i28) - measuredHeight;
                    i15 = paddingLeft;
                }
                aVar.i(i15, paddingTop);
                i19 = Math.max(i19, i28);
                i20 = i24 + i23;
                i21 = i14;
                i22 = max;
            }
            i18++;
            mode = i5;
            size = i7;
            size2 = i8;
            mode2 = i11;
        }
        int i30 = i20;
        if (this.c == 0 && this.g) {
            ArrayList arrayList = new ArrayList();
            int i31 = 0;
            for (int i32 = 0; i32 < childCount; i32++) {
                View childAt2 = getChildAt(i32);
                if (childAt2.getVisibility() != 8) {
                    int f2 = f((a) childAt2.getLayoutParams());
                    int i33 = i31 + f2;
                    if (childAt2.getMeasuredWidth() + i33 > i3) {
                        int paddingLeft2 = ((i3 - i31) / 2) + getPaddingLeft();
                        for (int i34 = 0; i34 < arrayList.size(); i34++) {
                            View view = (View) arrayList.get(i34);
                            ((a) view.getLayoutParams()).a = paddingLeft2;
                            paddingLeft2 = paddingLeft2 + view.getMeasuredWidth() + f2;
                        }
                        arrayList.clear();
                    }
                    arrayList.add(childAt2);
                    if (arrayList.size() == 1) {
                        i31 = childAt2.getMeasuredWidth();
                    } else {
                        i31 = childAt2.getMeasuredWidth() + i33;
                    }
                }
            }
        }
        if (this.c == 0) {
            setMeasuredDimension(View.resolveSize(i19, i), View.resolveSize(i30, i2));
        } else {
            setMeasuredDimension(View.resolveSize(i30, i), View.resolveSize(i19, i2));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.f = i;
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
            h(context, attributeSet);
        }

        public boolean g() {
            if (this.c != f) {
                return true;
            }
            return false;
        }

        public final void h(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlowLayout_LayoutParams);
            try {
                this.c = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FlowLayout_LayoutParams_layout_horizontalSpacing, f);
                this.d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FlowLayout_LayoutParams_layout_verticalSpacing, f);
                this.e = obtainStyledAttributes.getBoolean(R$styleable.FlowLayout_LayoutParams_layout_newLine, false);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        public void i(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public boolean j() {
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
        this.f = 0;
        this.g = false;
        h(context, attributeSet);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = 0;
        this.g = false;
        h(context, attributeSet);
    }
}
