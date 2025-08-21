package me.imid.swipebacklayout.lib;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import me.imid.swipebacklayout.lib.a;
/* loaded from: classes5.dex */
public class SwipeBackLayout extends FrameLayout {
    public static final int[] w = {1, 2, 8, 4, 15};
    public int a;
    public float b;
    public Activity c;
    public boolean d;
    public View e;
    public me.imid.swipebacklayout.lib.a f;
    public float g;
    public int h;
    public int i;
    public List j;
    public Drawable k;
    public Drawable l;
    public Drawable m;
    public Drawable n;

    /* renamed from: o  reason: collision with root package name */
    public float f518o;
    public int p;
    public boolean q;
    public Rect r;
    public int s;
    public float t;
    public boolean u;
    public int v;

    /* loaded from: classes5.dex */
    public static class b implements c {
        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void a(int i, int i2, int i3) {
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void b(float f) {
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void c(int i, float f) {
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void d() {
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void e(int i) {
        }
    }

    /* loaded from: classes5.dex */
    public interface c {
        void a(int i, int i2, int i3);

        void b(float f);

        void c(int i, float f);

        void d();

        void e(int i);
    }

    /* loaded from: classes5.dex */
    public class d extends a.c {
        public boolean a;

        public d() {
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public int a(View view, int i, int i2) {
            if ((SwipeBackLayout.this.s & 1) != 0) {
                return Math.min(view.getWidth(), Math.max(i, 0));
            }
            if ((SwipeBackLayout.this.s & 2) == 0) {
                return 0;
            }
            return Math.min(0, Math.max(i, -view.getWidth()));
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public int b(View view, int i, int i2) {
            if ((SwipeBackLayout.this.s & 8) != 0) {
                return Math.min(0, Math.max(i, -view.getHeight()));
            }
            if ((SwipeBackLayout.this.s & 4) == 0) {
                return 0;
            }
            return Math.min(view.getHeight(), Math.max(i, 0));
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public int d(View view) {
            return SwipeBackLayout.this.a & 3;
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public int e(View view) {
            return SwipeBackLayout.this.a & 12;
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public void j(int i) {
            super.j(i);
            if (SwipeBackLayout.this.j != null && !SwipeBackLayout.this.j.isEmpty()) {
                for (c cVar : SwipeBackLayout.this.j) {
                    cVar.c(i, SwipeBackLayout.this.g);
                }
            }
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public void k(View view, int i, int i2, int i3, int i4) {
            super.k(view, i, i2, i3, i4);
            if ((SwipeBackLayout.this.s & 1) != 0) {
                SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
                swipeBackLayout.g = Math.abs(i / (swipeBackLayout.e.getWidth() + SwipeBackLayout.this.k.getIntrinsicWidth()));
            } else if ((SwipeBackLayout.this.s & 2) != 0) {
                SwipeBackLayout swipeBackLayout2 = SwipeBackLayout.this;
                swipeBackLayout2.g = Math.abs(i / (swipeBackLayout2.e.getWidth() + SwipeBackLayout.this.l.getIntrinsicWidth()));
            } else if ((SwipeBackLayout.this.s & 8) != 0) {
                SwipeBackLayout swipeBackLayout3 = SwipeBackLayout.this;
                swipeBackLayout3.g = Math.abs(i2 / (swipeBackLayout3.e.getHeight() + SwipeBackLayout.this.m.getIntrinsicHeight()));
            } else if ((SwipeBackLayout.this.s & 4) != 0) {
                SwipeBackLayout swipeBackLayout4 = SwipeBackLayout.this;
                swipeBackLayout4.g = Math.abs(i2 / ((swipeBackLayout4.e.getHeight() + SwipeBackLayout.this.n.getIntrinsicHeight()) - SwipeBackLayout.this.t));
            }
            SwipeBackLayout.this.h = i;
            SwipeBackLayout.this.i = i2;
            SwipeBackLayout.this.invalidate();
            if (SwipeBackLayout.this.g < SwipeBackLayout.this.b && !this.a) {
                this.a = true;
            }
            if (SwipeBackLayout.this.j != null && !SwipeBackLayout.this.j.isEmpty()) {
                for (c cVar : SwipeBackLayout.this.j) {
                    cVar.b(SwipeBackLayout.this.g);
                }
            }
            if (SwipeBackLayout.this.j != null && !SwipeBackLayout.this.j.isEmpty() && SwipeBackLayout.this.f.v() == 1 && SwipeBackLayout.this.g >= SwipeBackLayout.this.b && this.a) {
                this.a = false;
                for (c cVar2 : SwipeBackLayout.this.j) {
                    cVar2.d();
                }
            }
            if (SwipeBackLayout.this.j != null && !SwipeBackLayout.this.j.isEmpty()) {
                for (c cVar3 : SwipeBackLayout.this.j) {
                    cVar3.a(i2, i3, i4);
                }
            }
            if (SwipeBackLayout.this.g >= 1.0f && SwipeBackLayout.this.u && !SwipeBackLayout.this.c.isFinishing()) {
                SwipeBackLayout.this.c.finish();
                SwipeBackLayout.this.c.overridePendingTransition(0, 0);
            }
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public void l(View view, float f, float f2) {
            int intrinsicHeight;
            int i;
            int intrinsicWidth;
            int width = view.getWidth();
            int height = view.getHeight();
            int i2 = 0;
            if ((SwipeBackLayout.this.s & 1) != 0) {
                int i3 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i3 <= 0 && (i3 != 0 || SwipeBackLayout.this.g <= SwipeBackLayout.this.b)) {
                    intrinsicWidth = 0;
                } else {
                    intrinsicWidth = width + SwipeBackLayout.this.k.getIntrinsicWidth() + 10;
                }
                i = intrinsicWidth;
            } else {
                if ((SwipeBackLayout.this.s & 2) != 0) {
                    if (f < 0.0f || (f == 0.0f && SwipeBackLayout.this.g > SwipeBackLayout.this.b)) {
                        i = -(width + SwipeBackLayout.this.k.getIntrinsicWidth() + 10);
                    }
                } else if ((SwipeBackLayout.this.s & 8) != 0) {
                    if (f2 < 0.0f || (f2 == 0.0f && SwipeBackLayout.this.g > SwipeBackLayout.this.b)) {
                        intrinsicHeight = -(height + SwipeBackLayout.this.m.getIntrinsicHeight() + 10);
                        i2 = intrinsicHeight;
                    }
                    intrinsicHeight = 0;
                    i2 = intrinsicHeight;
                } else if ((SwipeBackLayout.this.s & 4) != 0) {
                    int i4 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
                    if (i4 > 0 || (i4 == 0 && SwipeBackLayout.this.g > SwipeBackLayout.this.b)) {
                        intrinsicHeight = height + SwipeBackLayout.this.n.getIntrinsicHeight() + 10;
                        i2 = intrinsicHeight;
                    }
                    intrinsicHeight = 0;
                    i2 = intrinsicHeight;
                }
                i = 0;
            }
            if (i2 > 0 && SwipeBackLayout.this.t > 0.0f) {
                i2 = (int) ((i2 - SwipeBackLayout.this.t) - 10.0f);
            }
            SwipeBackLayout.this.f.N(i, i2);
            SwipeBackLayout.this.invalidate();
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public boolean m(View view, int i) {
            boolean d;
            boolean x = SwipeBackLayout.this.f.x(SwipeBackLayout.this.a, i);
            boolean z = true;
            if (x) {
                if (SwipeBackLayout.this.f.x(1, i)) {
                    SwipeBackLayout.this.s = 1;
                } else if (SwipeBackLayout.this.f.x(2, i)) {
                    SwipeBackLayout.this.s = 2;
                } else if (SwipeBackLayout.this.f.x(8, i)) {
                    SwipeBackLayout.this.s = 8;
                } else if (SwipeBackLayout.this.f.x(4, i)) {
                    SwipeBackLayout.this.s = 4;
                }
                if (SwipeBackLayout.this.j != null && !SwipeBackLayout.this.j.isEmpty()) {
                    for (c cVar : SwipeBackLayout.this.j) {
                        cVar.e(SwipeBackLayout.this.s);
                    }
                }
                this.a = true;
            }
            if (SwipeBackLayout.this.a != 1 && SwipeBackLayout.this.a != 2) {
                if (SwipeBackLayout.this.a != 8 && SwipeBackLayout.this.a != 4) {
                    if (SwipeBackLayout.this.a != 15) {
                        z = false;
                    }
                    return x & z;
                }
                d = SwipeBackLayout.this.f.d(1, i);
            } else {
                d = SwipeBackLayout.this.f.d(2, i);
            }
            z = true ^ d;
            return x & z;
        }
    }

    public SwipeBackLayout(Context context) {
        this(context, null);
    }

    private void setContentView(View view) {
        this.e = view;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f518o = 1.0f - this.g;
        if (this.f.l(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (view == this.e) {
            z = true;
        } else {
            z = false;
        }
        u(canvas, z);
        try {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (this.f518o > 0.0f && z && this.f.v() != 0) {
                w(canvas, view);
                v(canvas, view);
            }
            return drawChild;
        } catch (Exception e) {
            ProductionEnv.logException("DrawChildException", e);
            return false;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Activity activity = this.c;
        if (activity == null || activity.isFinishing() || !this.d) {
            return false;
        }
        try {
            return this.f.O(motionEvent);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Activity activity = this.c;
        if (activity != null && !activity.isFinishing()) {
            this.q = true;
            View view = this.e;
            if (view != null) {
                try {
                    int i5 = this.h;
                    view.layout(i5, this.i, view.getMeasuredWidth() + i5, this.i + this.e.getMeasuredHeight());
                } catch (IllegalArgumentException | IllegalStateException e) {
                    Log.e("SwipeBackLayout", "Layout failed: " + e);
                    e.printStackTrace();
                }
            }
            this.q = false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Activity activity = this.c;
        if (activity == null || activity.isFinishing() || !this.d) {
            return false;
        }
        this.f.B(motionEvent);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.q) {
            super.requestLayout();
        }
    }

    public void s(c cVar) {
        if (this.j == null) {
            this.j = new ArrayList();
        }
        this.j.add(cVar);
    }

    public void setBottomPadding(float f) {
        this.t = f;
    }

    public void setDragging(MotionEvent motionEvent, int i) {
        this.s = i;
        this.f.H(motionEvent, i);
    }

    public void setEdgeSize(int i) {
        this.f.I(i);
    }

    public void setEdgeTrackingEnabled(int i) {
        this.a = i;
        this.f.J(i);
    }

    public void setEnableGesture(boolean z) {
        this.d = z;
    }

    public void setScrimColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setScrollThresHold(float f) {
        if (f < 1.0f && f > 0.0f) {
            this.b = f;
            return;
        }
        throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
    }

    public void setSensitivity(Context context, float f) {
        this.f.M(context, f);
    }

    public void setShadow(Drawable drawable, int i) {
        if ((i & 1) != 0) {
            this.k = drawable;
        } else if ((i & 2) != 0) {
            this.l = drawable;
        } else if ((i & 8) != 0) {
            this.m = drawable;
        } else if ((i & 4) != 0) {
            this.n = drawable;
        }
        invalidate();
    }

    public void setSwipeBackLayoutBgColor(int i) {
        this.v = i;
    }

    @Deprecated
    public void setSwipeListener(c cVar) {
        s(cVar);
    }

    public void setSwipeToFinish(boolean z) {
        this.u = z;
    }

    public void t(Activity activity) {
        this.c = activity;
        TypedArray obtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{16842836});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View childAt = viewGroup.getChildAt(0);
        childAt.setBackgroundResource(resourceId);
        viewGroup.removeView(childAt);
        addView(childAt);
        setContentView(childAt);
        viewGroup.addView(this);
    }

    public final void u(Canvas canvas, boolean z) {
        if (this.v != 0 && this.f518o > 0.0f && z && this.f.v() != 0) {
            int i = this.v;
            canvas.drawColor((i & ViewCompat.MEASURED_SIZE_MASK) | (((int) ((((-16777216) & i) >>> 24) * this.f518o)) << 24));
        }
    }

    public final void v(Canvas canvas, View view) {
        int i = this.p;
        int i2 = (i & ViewCompat.MEASURED_SIZE_MASK) | (((int) ((((-16777216) & i) >>> 24) * this.f518o)) << 24);
        int i3 = this.s;
        if ((i3 & 1) != 0) {
            canvas.clipRect(0, 0, view.getLeft(), getHeight());
        } else if ((i3 & 2) != 0) {
            canvas.clipRect(view.getRight(), 0, getRight(), getHeight());
        } else if ((i3 & 8) != 0) {
            canvas.clipRect(view.getLeft(), view.getBottom(), getRight(), getHeight());
        } else if ((i3 & 4) != 0) {
            canvas.clipRect(0, 0, view.getRight(), view.getTop());
        }
        canvas.drawColor(i2);
    }

    public final void w(Canvas canvas, View view) {
        Rect rect = this.r;
        view.getHitRect(rect);
        if ((this.a & 1) != 0) {
            Drawable drawable = this.k;
            drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
            this.k.setAlpha((int) (this.f518o * 255.0f));
            this.k.draw(canvas);
        }
        if ((this.a & 2) != 0) {
            Drawable drawable2 = this.l;
            int i = rect.right;
            drawable2.setBounds(i, rect.top, drawable2.getIntrinsicWidth() + i, rect.bottom);
            this.l.setAlpha((int) (this.f518o * 255.0f));
            this.l.draw(canvas);
        }
        if ((this.a & 8) != 0) {
            Drawable drawable3 = this.m;
            int i2 = rect.left;
            int i3 = rect.bottom;
            drawable3.setBounds(i2, i3, rect.right, drawable3.getIntrinsicHeight() + i3);
            this.m.setAlpha((int) (this.f518o * 255.0f));
            this.m.draw(canvas);
        }
        if ((this.a & 4) != 0) {
            Drawable drawable4 = this.n;
            drawable4.setBounds(rect.left, rect.top - drawable4.getIntrinsicHeight(), rect.right, rect.top);
            this.n.setAlpha((int) (this.f518o * 255.0f));
            this.n.draw(canvas);
        }
    }

    public void x(c cVar) {
        List list = this.j;
        if (list == null) {
            return;
        }
        list.remove(cVar);
    }

    public void y() {
        int intrinsicHeight;
        int intrinsicWidth;
        int width = this.e.getWidth();
        int height = this.e.getHeight();
        int i = this.a;
        int i2 = 0;
        if ((i & 1) != 0) {
            intrinsicWidth = width + this.k.getIntrinsicWidth() + 10;
            this.s = 1;
        } else if ((i & 2) != 0) {
            intrinsicWidth = ((-width) - this.l.getIntrinsicWidth()) - 10;
            this.s = 2;
        } else {
            if ((i & 8) != 0) {
                intrinsicHeight = ((-height) - this.m.getIntrinsicHeight()) - 10;
                this.s = 8;
            } else {
                if ((i & 4) != 0) {
                    this.s = 4;
                    intrinsicHeight = height + this.n.getIntrinsicHeight() + 10;
                }
                intrinsicHeight = 0;
            }
            this.f.P(this.e, i2, intrinsicHeight);
            invalidate();
        }
        i2 = intrinsicWidth;
        intrinsicHeight = 0;
        this.f.P(this.e, i2, intrinsicHeight);
        invalidate();
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.SwipeBackLayoutStyle);
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.b = 0.3f;
        this.d = true;
        this.p = -1728053248;
        this.r = new Rect();
        this.t = 0.0f;
        this.u = true;
        this.v = 0;
        this.f = me.imid.swipebacklayout.lib.a.m(this, new d());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SwipeBackLayout, i, R$style.SwipeBackLayout);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.SwipeBackLayout_edge_size, -1);
        if (dimensionPixelSize > 0) {
            setEdgeSize(dimensionPixelSize);
        }
        setEdgeTrackingEnabled(w[obtainStyledAttributes.getInt(R$styleable.SwipeBackLayout_edge_flag, 0)]);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.SwipeBackLayout_shadow_left, R$drawable.shadow_left);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.SwipeBackLayout_shadow_right, R$drawable.shadow_right);
        int resourceId3 = obtainStyledAttributes.getResourceId(R$styleable.SwipeBackLayout_shadow_bottom, R$drawable.shadow_bottom);
        int resourceId4 = obtainStyledAttributes.getResourceId(R$styleable.SwipeBackLayout_shadow_top, R$drawable.shadow_top);
        setShadow(resourceId, 1);
        setShadow(resourceId2, 2);
        setShadow(resourceId3, 8);
        setShadow(resourceId4, 4);
        obtainStyledAttributes.recycle();
        float f = getResources().getDisplayMetrics().density * 400.0f;
        this.f.L(f);
        this.f.K(f * 2.0f);
    }

    public void setShadow(int i, int i2) {
        setShadow(getResources().getDrawable(i), i2);
    }
}
