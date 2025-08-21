package com.phoenix.stickylistheaders;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.reflect.Field;
/* loaded from: classes3.dex */
public class StickyListHeadersListViewWrapper extends FrameLayout {
    public static final boolean m = true;
    public static Field n;

    /* renamed from: o  reason: collision with root package name */
    public static Field f355o;
    public View a;
    public int b;
    public Drawable c;
    public final ViewConfiguration d;
    public boolean e;
    public boolean f;
    public final Rect g;
    public final GestureDetector h;
    public final View.OnTouchListener i;
    public final ViewTreeObserver.OnGlobalLayoutListener j;
    public boolean k;
    public boolean l;

    /* loaded from: classes3.dex */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            StickyListHeadersListViewWrapper.this.e = true;
            StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper = StickyListHeadersListViewWrapper.this;
            stickyListHeadersListViewWrapper.invalidate(stickyListHeadersListViewWrapper.getRefreshedSelectorBounds());
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnTouchListener {
        public float a;

        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            boolean z = true;
            if (motionEvent.getAction() == 0) {
                this.a = motionEvent.getY();
            } else if (motionEvent.getAction() == 1) {
                StickyListHeadersListViewWrapper.this.e = false;
                StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper = StickyListHeadersListViewWrapper.this;
                stickyListHeadersListViewWrapper.invalidate(stickyListHeadersListViewWrapper.getRefreshedSelectorBounds());
            }
            if (Math.abs(this.a - motionEvent.getY()) <= StickyListHeadersListViewWrapper.this.d.getScaledTouchSlop()) {
                z = false;
            }
            if (z) {
                StickyListHeadersListViewWrapper.this.e = false;
                StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper2 = StickyListHeadersListViewWrapper.this;
                stickyListHeadersListViewWrapper2.invalidate(stickyListHeadersListViewWrapper2.getRefreshedSelectorBounds());
            }
            StickyListHeadersListViewWrapper.this.h.onTouchEvent(motionEvent);
            return z;
        }
    }

    /* loaded from: classes3.dex */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (StickyListHeadersListViewWrapper.this.l) {
                if (StickyListHeadersListViewWrapper.this.getChildCount() > 1) {
                    StickyListHeadersListViewWrapper.this.removeViewAt(1);
                }
                if (StickyListHeadersListViewWrapper.this.a != null) {
                    StickyListHeadersListViewWrapper stickyListHeadersListViewWrapper = StickyListHeadersListViewWrapper.this;
                    stickyListHeadersListViewWrapper.addView(stickyListHeadersListViewWrapper.a);
                }
            }
            StickyListHeadersListViewWrapper.this.l = false;
        }
    }

    public StickyListHeadersListViewWrapper(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getRefreshedSelectorBounds() {
        this.g.left = this.a.getLeft();
        this.g.top = this.b - this.a.getHeight();
        this.g.right = this.a.getRight();
        Rect rect = this.g;
        rect.bottom = this.b;
        return rect;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.c != null && this.e && !this.f) {
            h(canvas);
        }
        super.dispatchDraw(canvas);
        if (this.c != null && this.e && this.f) {
            h(canvas);
        }
    }

    public int getHeaderBottomPosition() {
        return this.b;
    }

    public int getHeaderHeight() {
        View view = this.a;
        int i = 0;
        if (view == null) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int measuredWidth = getMeasuredWidth();
        if (marginLayoutParams != null) {
            i = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
        measureChild(this.a, View.MeasureSpec.makeMeasureSpec(measuredWidth - i, 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        return this.a.getMeasuredHeight();
    }

    public final void h(Canvas canvas) {
        this.c.setBounds(getRefreshedSelectorBounds());
        int[] state = this.c.getState();
        this.c.setState(this.a.getDrawableState());
        this.c.draw(canvas);
        this.c.setState(state);
    }

    public boolean i() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public boolean j(View view) {
        if (this.a == view) {
            return true;
        }
        return false;
    }

    public View k() {
        View view = this.a;
        if (view != null) {
            if (this.k) {
                this.l = true;
            } else {
                removeView(view);
            }
            this.a.setOnTouchListener(null);
        }
        View view2 = this.a;
        this.a = null;
        return view2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.k = true;
        super.onLayout(z, i, i2, i3, i4);
        setHeaderBottomPosition(this.b);
        this.k = false;
    }

    public void setDrawSelectorOnTop(boolean z) {
        this.f = z;
    }

    public void setHeader(View view) {
        View view2 = this.a;
        if (view == view2) {
            return;
        }
        if (view2 == null) {
            this.a = view;
            if (view != null) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.leftMargin = childAt.getPaddingLeft();
                layoutParams.rightMargin = childAt.getPaddingRight();
                layoutParams.gravity = 48;
                view.setLayoutParams(layoutParams);
                view.setOnTouchListener(this.i);
                if (this.k) {
                    this.l = true;
                    return;
                } else {
                    addView(view);
                    return;
                }
            }
            return;
        }
        throw new IllegalStateException("You must first remove the old header first");
    }

    @SuppressLint({"NewApi"})
    public void setHeaderBottomPosition(int i) {
        View view = this.a;
        if (view != null) {
            if (m) {
                view.setTranslationY(i - view.getMeasuredHeight());
            } else {
                try {
                    n.set(view, Integer.valueOf(i - view.getMeasuredHeight()));
                    f355o.set(this.a, Integer.valueOf(i));
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (IllegalArgumentException e2) {
                    e2.printStackTrace();
                }
            }
        }
        this.b = i;
    }

    public void setSelector(Drawable drawable) {
        this.c = drawable;
    }

    public StickyListHeadersListViewWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StickyListHeadersListViewWrapper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = null;
        this.b = -1;
        this.f = false;
        this.g = new Rect();
        this.h = new GestureDetector(getContext(), new a());
        this.i = new b();
        this.j = new c();
        if (!m) {
            try {
                n = View.class.getDeclaredField("mTop");
                f355o = View.class.getDeclaredField("mBottom");
                n.setAccessible(true);
                f355o.setAccessible(true);
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
            }
        }
        this.d = ViewConfiguration.get(context);
        getViewTreeObserver().addOnGlobalLayoutListener(this.j);
    }
}
