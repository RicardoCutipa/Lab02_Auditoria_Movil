package com.recyclerview_fastscroll.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.recyclerview_fastscroll.views.FastScroller;
import com.wandoujia.base.R$styleable;
import o.hj8;
import o.if5;
/* loaded from: classes3.dex */
public class FastScrollRecyclerView extends RecyclerView implements RecyclerView.p {
    public FastScroller a;
    public boolean b;
    public b c;
    public int d;
    public int e;
    public int f;
    public SparseIntArray g;
    public a h;

    /* loaded from: classes3.dex */
    public class a extends RecyclerView.i {
        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i, int i2) {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i, int i2, Object obj) {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i, int i2, int i3) {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            h();
        }

        public final void h() {
            FastScrollRecyclerView.this.g.clear();
        }

        public a() {
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public int a;
        public int b;
        public int c;
    }

    public FastScrollRecyclerView(Context context) {
        this(context, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        j(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        return j(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.b) {
            l();
            this.a.g(canvas);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e(boolean z) {
    }

    public void f(boolean z) {
        this.a.h(z);
    }

    public final float g(float f) {
        getAdapter();
        return getAdapter().getItemCount() * f;
    }

    public int getAvailableScrollBarHeight() {
        return ((getHeight() - getPaddingTop()) - getPaddingBottom()) - this.a.i();
    }

    public int getScrollBarThumbHeight() {
        return this.a.i();
    }

    public int getScrollBarWidth() {
        return this.a.j();
    }

    public int h(int i, int i2) {
        return (((getPaddingTop() + i2) + i) + getPaddingBottom()) - getHeight();
    }

    public final void i(b bVar) {
        bVar.a = -1;
        bVar.b = -1;
        bVar.c = -1;
        if (getAdapter().getItemCount() != 0 && getChildCount() != 0) {
            View childAt = getChildAt(0);
            bVar.a = getChildAdapterPosition(childAt);
            if (getLayoutManager() instanceof GridLayoutManager) {
                bVar.a /= ((GridLayoutManager) getLayoutManager()).getSpanCount();
            }
            getAdapter();
            bVar.b = getLayoutManager().getDecoratedTop(childAt);
            bVar.c = childAt.getHeight() + getLayoutManager().getTopDecorationHeight(childAt) + getLayoutManager().getBottomDecorationHeight(childAt);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r1 != 3) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(android.view.MotionEvent r19) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r19.getAction()
            float r2 = r19.getX()
            int r5 = (int) r2
            float r2 = r19.getY()
            int r10 = (int) r2
            if (r1 == 0) goto L3d
            r2 = 1
            if (r1 == r2) goto L2b
            r2 = 2
            if (r1 == r2) goto L1c
            r2 = 3
            if (r1 == r2) goto L2b
            goto L4d
        L1c:
            r0.f = r10
            com.recyclerview_fastscroll.views.FastScroller r6 = r0.a
            int r8 = r0.d
            int r9 = r0.e
            r11 = 0
            r7 = r19
            r6.k(r7, r8, r9, r10, r11)
            goto L4d
        L2b:
            com.recyclerview_fastscroll.views.FastScroller r12 = r0.a
            int r14 = r0.d
            int r15 = r0.e
            int r1 = r0.f
            r17 = 0
            r13 = r19
            r16 = r1
            r12.k(r13, r14, r15, r16, r17)
            goto L4d
        L3d:
            r0.d = r5
            r0.f = r10
            r0.e = r10
            com.recyclerview_fastscroll.views.FastScroller r3 = r0.a
            r8 = 0
            r4 = r19
            r6 = r10
            r7 = r10
            r3.k(r4, r5, r6, r7, r8)
        L4d:
            com.recyclerview_fastscroll.views.FastScroller r1 = r0.a
            boolean r1 = r1.l()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.recyclerview_fastscroll.views.FastScrollRecyclerView.j(android.view.MotionEvent):boolean");
    }

    public boolean k() {
        if (getLayoutManager() instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) getLayoutManager()).getReverseLayout();
        }
        return false;
    }

    public void l() {
        if (getAdapter() == null) {
            return;
        }
        int itemCount = getAdapter().getItemCount();
        if (getLayoutManager() instanceof GridLayoutManager) {
            itemCount = (int) Math.ceil(itemCount / ((GridLayoutManager) getLayoutManager()).getSpanCount());
        }
        if (itemCount == 0) {
            this.a.z(-1, -1);
            return;
        }
        i(this.c);
        b bVar = this.c;
        if (bVar.a < 0) {
            this.a.z(-1, -1);
        } else {
            n(bVar, itemCount);
        }
    }

    public String m(float f) {
        int i;
        int itemCount = getAdapter().getItemCount();
        if (itemCount == 0) {
            return "";
        }
        int i2 = 1;
        if (getLayoutManager() instanceof GridLayoutManager) {
            i = ((GridLayoutManager) getLayoutManager()).getSpanCount();
            itemCount = (int) Math.ceil(itemCount / i);
        } else {
            i = 1;
        }
        stopScroll();
        i(this.c);
        getAdapter();
        g(f);
        int h = (int) (h(itemCount * this.c.c, 0) * f);
        int i3 = this.c.c;
        if (i3 > 0) {
            i2 = i3;
        }
        ((LinearLayoutManager) getLayoutManager()).scrollToPositionWithOffset((i * h) / i2, -(h % i2));
        getAdapter();
        return "";
    }

    public void n(b bVar, int i) {
        int i2;
        int paddingTop;
        getAdapter();
        int i3 = 0;
        int h = h(i * bVar.c, 0);
        int i4 = bVar.a * bVar.c;
        int availableScrollBarHeight = getAvailableScrollBarHeight();
        if (h <= 0) {
            this.a.z(-1, -1);
            return;
        }
        int min = Math.min(h, getPaddingTop() + i4);
        if (k()) {
            i2 = (min + bVar.b) - availableScrollBarHeight;
        } else {
            i2 = min - bVar.b;
        }
        int i5 = (int) ((i2 / h) * availableScrollBarHeight);
        if (k()) {
            paddingTop = (availableScrollBarHeight - i5) + getPaddingBottom();
        } else {
            paddingTop = i5 + getPaddingTop();
        }
        if (!hj8.a(getResources())) {
            i3 = getWidth() - this.a.j();
        }
        this.a.z(i3, paddingTop);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        addOnItemTouchListener(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (getAdapter() != null) {
            getAdapter().unregisterAdapterDataObserver(this.h);
        }
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.h);
        }
        super.setAdapter(adapter);
    }

    public void setAutoHideDelay(int i) {
        this.a.o(i);
    }

    public void setAutoHideEnabled(boolean z) {
        this.a.p(z);
    }

    public void setFastScrollEnabled(boolean z) {
        this.b = z;
    }

    public void setPopUpTypeface(Typeface typeface) {
        this.a.v(typeface);
    }

    public void setPopupBgColor(@ColorInt int i) {
        this.a.r(i);
    }

    public void setPopupPosition(@FastScroller.PopupPosition int i) {
        this.a.s(i);
    }

    public void setPopupTextColor(@ColorInt int i) {
        this.a.t(i);
    }

    public void setPopupTextSize(int i) {
        this.a.u(i);
    }

    @Deprecated
    public void setStateChangeListener(if5 if5Var) {
        setOnFastScrollStateChangeListener(if5Var);
    }

    public void setThumbColor(@ColorInt int i) {
        this.a.x(i);
    }

    @Deprecated
    public void setThumbEnabled(boolean z) {
        setFastScrollEnabled(z);
    }

    public void setThumbInactiveColor(@ColorInt int i) {
        this.a.y(i);
    }

    public void setTrackColor(@ColorInt int i) {
        this.a.A(i);
    }

    public FastScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Deprecated
    public void setThumbInactiveColor(boolean z) {
        f(z);
    }

    public FastScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = true;
        this.c = new b();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.FastScrollRecyclerView, 0, 0);
        try {
            this.b = obtainStyledAttributes.getBoolean(R$styleable.FastScrollRecyclerView_fastScrollThumbEnabled, true);
            obtainStyledAttributes.recycle();
            this.a = new FastScroller(context, this, attributeSet);
            this.h = new a();
            this.g = new SparseIntArray();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setOnFastScrollStateChangeListener(if5 if5Var) {
    }
}
