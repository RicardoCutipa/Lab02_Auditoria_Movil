package com.phoenix.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.phoenix.view.ContentScrollView;
import com.snaptube.premium.R$styleable;
import o.vv7;
/* loaded from: classes3.dex */
public class ScrollDownLayout extends FrameLayout {
    public final GestureDetector.OnGestureListener a;
    public final AbsListView.OnScrollListener b;
    public float c;
    public float d;
    public float e;
    public float f;
    public Scroller g;
    public GestureDetector h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public InnerStatus n;

    /* renamed from: o  reason: collision with root package name */
    public int f357o;
    public int p;

    /* loaded from: classes3.dex */
    public enum InnerStatus {
        OPENED,
        CLOSED,
        MOVING,
        SCROLLING
    }

    /* loaded from: classes3.dex */
    public enum Status {
        OPENED,
        CLOSED
    }

    /* loaded from: classes3.dex */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (f2 > 10.0f) {
                ScrollDownLayout.this.g();
                return true;
            } else if (f2 < 10.0f) {
                ScrollDownLayout.this.f();
                return true;
            } else {
                return false;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements AbsListView.OnScrollListener {
        public b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            ScrollDownLayout.this.h(absListView);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            ScrollDownLayout.this.h(absListView);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements ContentScrollView.a {
        public final /* synthetic */ ContentScrollView a;

        public c(ContentScrollView contentScrollView) {
            this.a = contentScrollView;
        }

        @Override // com.phoenix.view.ContentScrollView.a
        public void a(int i, int i2, int i3, int i4) {
            if (this.a.getScrollY() == 0) {
                ScrollDownLayout.this.setDraggable(true);
            } else {
                ScrollDownLayout.this.setDraggable(false);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InnerStatus.values().length];
            a = iArr;
            try {
                iArr[InnerStatus.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[InnerStatus.OPENED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
    }

    public ScrollDownLayout(Context context) {
        super(context);
        a aVar = new a();
        this.a = aVar;
        this.b = new b();
        this.i = true;
        this.j = true;
        this.k = true;
        this.l = true;
        this.m = false;
        this.n = InnerStatus.OPENED;
        this.f357o = 0;
        this.p = 0;
        if (vv7.a(11)) {
            this.g = new Scroller(getContext(), null, true);
        } else {
            this.g = new Scroller(getContext());
        }
        this.h = new GestureDetector(getContext(), aVar);
    }

    public final void b() {
        if (getScrollY() > (-((this.f357o - this.p) * 0.8f))) {
            f();
        } else {
            g();
        }
    }

    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollDownLayout, 0, 0);
        this.f357o = obtainStyledAttributes.getDimensionPixelOffset(0, this.f357o);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.g.isFinished() && this.g.computeScrollOffset()) {
            int currY = this.g.getCurrY();
            scrollTo(0, currY);
            if (currY != (-this.p) && currY != (-this.f357o)) {
                invalidate();
            } else {
                this.g.abortAnimation();
            }
        }
    }

    public final void d(Status status) {
    }

    public final void e(float f) {
    }

    public void f() {
        int i;
        int i2;
        if (this.n == InnerStatus.CLOSED || this.f357o == this.p || (i2 = (-getScrollY()) - (i = this.p)) == 0) {
            return;
        }
        this.n = InnerStatus.SCROLLING;
        this.g.startScroll(0, getScrollY(), 0, i2, Math.abs((i2 * 300) / (this.f357o - i)) + 100);
        invalidate();
    }

    public void g() {
        int i;
        int i2;
        if (this.n == InnerStatus.OPENED || this.f357o == this.p || (i2 = (-getScrollY()) - (i = this.f357o)) == 0) {
            return;
        }
        this.n = InnerStatus.SCROLLING;
        this.g.startScroll(0, getScrollY(), 0, i2, Math.abs((i2 * 300) / (i - this.p)) + 100);
        invalidate();
    }

    public Status getCurrentStatus() {
        int i = d.a[this.n.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return Status.OPENED;
            }
            return Status.OPENED;
        }
        return Status.CLOSED;
    }

    public final void h(AbsListView absListView) {
        if (absListView.getChildCount() == 0) {
            setDraggable(true);
        } else if (absListView.getFirstVisiblePosition() == 0 && absListView.getChildAt(0).getTop() == absListView.getPaddingTop()) {
            setDraggable(true);
        } else {
            setDraggable(false);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.i) {
            return false;
        }
        if (!this.k && this.n == InnerStatus.CLOSED) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else if (!this.l) {
                    return false;
                } else {
                    if (this.m) {
                        return true;
                    }
                    int y = (int) (motionEvent.getY() - this.f);
                    int x = (int) (motionEvent.getX() - this.e);
                    if (Math.abs(y) < 10) {
                        return false;
                    }
                    if (Math.abs(y) < Math.abs(x) && this.j) {
                        this.l = false;
                        this.m = false;
                        return false;
                    }
                    InnerStatus innerStatus = this.n;
                    if (innerStatus == InnerStatus.CLOSED) {
                        if (y < 0) {
                            return false;
                        }
                    } else if (innerStatus == InnerStatus.OPENED && y > 0) {
                        return false;
                    }
                    this.m = true;
                    return true;
                }
            }
            this.l = true;
            this.m = false;
            if (this.n == InnerStatus.MOVING) {
                return true;
            }
        } else {
            this.c = motionEvent.getX();
            float y2 = motionEvent.getY();
            this.d = y2;
            this.e = this.c;
            this.f = y2;
            this.l = true;
            this.m = false;
            if (!this.g.isFinished()) {
                this.g.forceFinished(true);
                this.n = InnerStatus.MOVING;
                this.m = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.m) {
            return false;
        }
        this.h.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    int y = (int) ((motionEvent.getY() - this.d) * 1.0f);
                    int signum = ((int) Math.signum(y)) * Math.min(Math.abs(y), 30);
                    if (signum <= 0 && getScrollY() >= (-this.p)) {
                        return true;
                    }
                    if (signum >= 0 && getScrollY() <= (-this.f357o)) {
                        return true;
                    }
                    this.n = InnerStatus.MOVING;
                    int scrollY = getScrollY() - signum;
                    int i = this.p;
                    if (scrollY >= (-i)) {
                        scrollTo(0, -i);
                    } else {
                        int i2 = this.f357o;
                        if (scrollY <= (-i2)) {
                            scrollTo(0, -i2);
                        } else {
                            scrollTo(0, scrollY);
                        }
                    }
                    this.d = motionEvent.getY();
                    return true;
                }
            }
            if (this.n != InnerStatus.MOVING) {
                return false;
            }
            b();
            return true;
        }
        this.d = motionEvent.getY();
        return true;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        int i3 = this.f357o;
        int i4 = this.p;
        if (i3 == i4) {
            return;
        }
        e(((-i2) - i4) / (i3 - i4));
        if (i2 == (-this.p)) {
            InnerStatus innerStatus = this.n;
            InnerStatus innerStatus2 = InnerStatus.CLOSED;
            if (innerStatus != innerStatus2) {
                this.n = innerStatus2;
                d(Status.CLOSED);
            }
        } else if (i2 == (-this.f357o)) {
            InnerStatus innerStatus3 = this.n;
            InnerStatus innerStatus4 = InnerStatus.OPENED;
            if (innerStatus3 != innerStatus4) {
                this.n = innerStatus4;
                d(Status.OPENED);
            }
        }
    }

    public void setAllowHorizontalScroll(boolean z) {
        this.j = z;
    }

    public void setAssociatedListView(AbsListView absListView) {
        absListView.setOnScrollListener(this.b);
        h(absListView);
    }

    public void setAssociatedScrollView(ContentScrollView contentScrollView) {
        contentScrollView.setOnScrollChangeListener(new c(contentScrollView));
    }

    public void setDraggable(boolean z) {
        this.k = z;
    }

    public void setEnable(boolean z) {
        this.i = z;
    }

    public void setMaxOffset(int i) {
        this.f357o = i;
    }

    public void setMinOffset(int i) {
        this.p = i;
    }

    public void setOnScrollChangedListener(e eVar) {
    }

    public void setToClosed() {
        scrollTo(0, -this.p);
        this.n = InnerStatus.CLOSED;
    }

    public void setToOpen() {
        scrollTo(0, -this.f357o);
        this.n = InnerStatus.OPENED;
    }

    public ScrollDownLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        this.a = aVar;
        this.b = new b();
        this.i = true;
        this.j = true;
        this.k = true;
        this.l = true;
        this.m = false;
        this.n = InnerStatus.OPENED;
        this.f357o = 0;
        this.p = 0;
        if (vv7.a(11)) {
            this.g = new Scroller(getContext(), null, true);
        } else {
            this.g = new Scroller(getContext());
        }
        this.h = new GestureDetector(getContext(), aVar);
        c(context, attributeSet);
    }

    public ScrollDownLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a aVar = new a();
        this.a = aVar;
        this.b = new b();
        this.i = true;
        this.j = true;
        this.k = true;
        this.l = true;
        this.m = false;
        this.n = InnerStatus.OPENED;
        this.f357o = 0;
        this.p = 0;
        if (vv7.a(11)) {
            this.g = new Scroller(getContext(), null, true);
        } else {
            this.g = new Scroller(getContext());
        }
        this.h = new GestureDetector(getContext(), aVar);
        c(context, attributeSet);
    }
}
