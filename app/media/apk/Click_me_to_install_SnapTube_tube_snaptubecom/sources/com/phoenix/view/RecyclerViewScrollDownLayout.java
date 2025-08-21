package com.phoenix.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes3.dex */
public class RecyclerViewScrollDownLayout extends FrameLayout {
    public final GestureDetector.OnGestureListener a;
    public final RecyclerView.q b;
    public float c;
    public float d;
    public Scroller e;
    public GestureDetector f;
    public boolean g;
    public boolean h;
    public InnerStatus i;
    public int j;
    public int k;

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
                RecyclerViewScrollDownLayout.this.g();
                return true;
            } else if (f2 < 10.0f) {
                RecyclerViewScrollDownLayout.this.f();
                return true;
            } else {
                return false;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b extends RecyclerView.q {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            RecyclerViewScrollDownLayout.this.h(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            RecyclerViewScrollDownLayout.this.h(recyclerView);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class c {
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
    public interface d {
    }

    public RecyclerViewScrollDownLayout(Context context) {
        super(context);
        this.a = new a();
        this.b = new b();
        this.g = true;
        this.h = true;
        this.i = InnerStatus.OPENED;
        this.j = 0;
        this.k = 0;
        c();
    }

    private void setDraggable(boolean z) {
        this.h = z;
    }

    public final void b() {
        if (getScrollY() > (-((this.j - this.k) * 0.5f))) {
            f();
        } else {
            g();
        }
    }

    public final void c() {
        this.e = new Scroller(getContext(), null, true);
        this.f = new GestureDetector(getContext(), this.a);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.e.isFinished() && this.e.computeScrollOffset()) {
            int currY = this.e.getCurrY();
            scrollTo(0, currY);
            if (currY != (-this.k) && currY != (-this.j)) {
                invalidate();
            } else {
                this.e.abortAnimation();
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
        if (this.i == InnerStatus.CLOSED || this.j == this.k || (i2 = (-getScrollY()) - (i = this.k)) == 0) {
            return;
        }
        this.i = InnerStatus.SCROLLING;
        this.e.startScroll(0, getScrollY(), 0, i2, Math.abs((i2 * 200) / (this.j - i)) + 100);
        invalidate();
    }

    public void g() {
        int i;
        int i2;
        if (this.i == InnerStatus.OPENED || this.j == this.k || (i2 = (-getScrollY()) - (i = this.j)) == 0) {
            return;
        }
        this.i = InnerStatus.SCROLLING;
        this.e.startScroll(0, getScrollY(), 0, i2, Math.abs((i2 * 200) / (i - this.k)) + 100);
        invalidate();
    }

    public Status getCurrentStatus() {
        int i = c.a[this.i.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return Status.OPENED;
            }
            return Status.OPENED;
        }
        return Status.CLOSED;
    }

    public final void h(RecyclerView recyclerView) {
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            if (recyclerView.canScrollVertically(-1)) {
                setDraggable(false);
                return;
            } else {
                setDraggable(true);
                return;
            }
        }
        setDraggable(true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.g && this.h && this.i != InnerStatus.CLOSED) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            return false;
                        }
                    } else {
                        int y = (int) (motionEvent.getY() - this.d);
                        if (Math.abs(y) < 10) {
                            return false;
                        }
                        if (this.i == InnerStatus.OPENED && y < 0) {
                            return false;
                        }
                        return true;
                    }
                }
                if (this.i == InnerStatus.MOVING) {
                    return true;
                }
            } else {
                float y2 = motionEvent.getY();
                this.c = y2;
                this.d = y2;
                if (!this.e.isFinished()) {
                    this.e.forceFinished(true);
                    this.i = InnerStatus.MOVING;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMinOffset(0);
        setMaxOffset(getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    int y = (int) ((motionEvent.getY() - this.c) * 1.0f);
                    int signum = ((int) Math.signum(y)) * Math.min(Math.abs(y), 30);
                    if (signum <= 0 && getScrollY() >= (-this.k)) {
                        return true;
                    }
                    if (signum >= 0 && getScrollY() <= (-this.j)) {
                        return true;
                    }
                    this.i = InnerStatus.MOVING;
                    int scrollY = getScrollY() - signum;
                    int i = this.k;
                    if (scrollY >= (-i)) {
                        scrollTo(0, -i);
                    } else {
                        int i2 = this.j;
                        if (scrollY <= (-i2)) {
                            scrollTo(0, -i2);
                        } else {
                            scrollTo(0, scrollY);
                        }
                    }
                    this.c = motionEvent.getY();
                    return true;
                }
            }
            if (this.i != InnerStatus.MOVING) {
                return false;
            }
            b();
            return true;
        }
        this.c = motionEvent.getY();
        return true;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        int i3 = this.j;
        int i4 = this.k;
        if (i3 == i4) {
            return;
        }
        e(((-i2) - i4) / (i3 - i4));
        if (i2 == (-this.j)) {
            InnerStatus innerStatus = this.i;
            InnerStatus innerStatus2 = InnerStatus.CLOSED;
            if (innerStatus != innerStatus2) {
                this.i = innerStatus2;
                d(Status.CLOSED);
            }
        } else if (i2 == (-this.k)) {
            InnerStatus innerStatus3 = this.i;
            InnerStatus innerStatus4 = InnerStatus.OPENED;
            if (innerStatus3 != innerStatus4) {
                this.i = innerStatus4;
                d(Status.OPENED);
            }
        }
    }

    public void setAssociatedListView(RecyclerView recyclerView) {
        h(recyclerView);
        recyclerView.addOnScrollListener(this.b);
    }

    public void setEnable(boolean z) {
        this.g = z;
    }

    public void setMaxOffset(int i) {
        this.j = i;
    }

    public void setMinOffset(int i) {
        this.k = i;
    }

    public void setOnScrollChangedListener(d dVar) {
    }

    public void setToClosed() {
        scrollTo(0, -this.k);
        this.i = InnerStatus.CLOSED;
    }

    public void setToOpen() {
        scrollTo(0, -this.j);
        this.i = InnerStatus.OPENED;
    }

    public RecyclerViewScrollDownLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new a();
        this.b = new b();
        this.g = true;
        this.h = true;
        this.i = InnerStatus.OPENED;
        this.j = 0;
        this.k = 0;
        c();
    }

    public RecyclerViewScrollDownLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new a();
        this.b = new b();
        this.g = true;
        this.h = true;
        this.i = InnerStatus.OPENED;
        this.j = 0;
        this.k = 0;
        c();
    }
}
