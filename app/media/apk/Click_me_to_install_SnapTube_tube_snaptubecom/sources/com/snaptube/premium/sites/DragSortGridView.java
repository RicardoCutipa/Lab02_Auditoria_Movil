package com.snaptube.premium.sites;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.DragEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.GridView;
import androidx.core.view.ViewCompat;
import com.snaptube.premium.R;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.vv7;
/* loaded from: classes4.dex */
public class DragSortGridView extends GridView {
    public final int a;
    public final int b;
    public f c;
    public g d;
    public View e;
    public AdapterView.OnItemLongClickListener f;
    public d g;
    public int h;
    public boolean i;
    public boolean j;
    public Animation k;
    public View.OnDragListener l;
    public Runnable m;

    /* loaded from: classes4.dex */
    public class a implements AdapterView.OnItemLongClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
            g gVar = DragSortGridView.this.d;
            if (gVar != null && gVar.w2(adapterView, view, i, j)) {
                return true;
            }
            view.startDrag(null, new View.DragShadowBuilder(view), Integer.valueOf(i), 0);
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DragSortGridView.this.k();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements View.OnDragListener {
        public c() {
        }

        @Override // android.view.View.OnDragListener
        public boolean onDrag(View view, DragEvent dragEvent) {
            int b;
            DragSortGridView dragSortGridView;
            int i;
            int i2;
            int i3;
            int intValue;
            int action = dragEvent.getAction();
            int round = Math.round(dragEvent.getX());
            int round2 = Math.round(dragEvent.getY());
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 4) {
                            if (action == 6) {
                                DragSortGridView.this.j = true;
                            }
                        } else {
                            DragSortGridView dragSortGridView2 = DragSortGridView.this;
                            if (dragSortGridView2.j && (i2 = dragSortGridView2.h) != -1) {
                                if (dragSortGridView2.g != null) {
                                    View g = dragSortGridView2.g(i2);
                                    if (g != null) {
                                        g.clearAnimation();
                                    }
                                    DragSortGridView dragSortGridView3 = DragSortGridView.this;
                                    dragSortGridView3.postDelayed(dragSortGridView3.m, 150L);
                                    DragSortGridView dragSortGridView4 = DragSortGridView.this;
                                    if (dragSortGridView4.c != null && (i3 = dragSortGridView4.h) != (intValue = ((Integer) dragEvent.getLocalState()).intValue())) {
                                        DragSortGridView.this.c.C1(intValue, i3);
                                    }
                                } else {
                                    return false;
                                }
                            }
                        }
                    } else {
                        DragSortGridView dragSortGridView5 = DragSortGridView.this;
                        int i4 = dragSortGridView5.h;
                        if (dragSortGridView5.g != null) {
                            View g2 = dragSortGridView5.g(i4);
                            if (g2 != null) {
                                g2.clearAnimation();
                            }
                            DragSortGridView dragSortGridView6 = DragSortGridView.this;
                            dragSortGridView6.postDelayed(dragSortGridView6.m, 150L);
                            if (DragSortGridView.this.c != null) {
                                int intValue2 = ((Integer) dragEvent.getLocalState()).intValue();
                                if (i4 != -1 && i4 != intValue2) {
                                    DragSortGridView.this.c.C1(intValue2, i4);
                                }
                            }
                            DragSortGridView.this.j = false;
                        } else {
                            return false;
                        }
                    }
                } else {
                    DragSortGridView dragSortGridView7 = DragSortGridView.this;
                    if (!dragSortGridView7.i) {
                        int pointToPosition = dragSortGridView7.pointToPosition(round, round2);
                        if (pointToPosition == -1) {
                            b = -1;
                        } else {
                            b = DragSortGridView.this.g.b(pointToPosition);
                        }
                        if (-1 != b && (i = (dragSortGridView = DragSortGridView.this).h) != b) {
                            dragSortGridView.j(i, b);
                            DragSortGridView dragSortGridView8 = DragSortGridView.this;
                            dragSortGridView8.g.c(dragSortGridView8.h, b);
                            DragSortGridView dragSortGridView9 = DragSortGridView.this;
                            dragSortGridView9.h = b;
                            dragSortGridView9.i = true;
                        }
                    }
                }
            } else if (dragEvent.getLocalState() == null) {
                return false;
            } else {
                DragSortGridView dragSortGridView10 = DragSortGridView.this;
                dragSortGridView10.g = new d(dragSortGridView10.getAdapter().getCount());
                DragSortGridView.this.h = ((Integer) dragEvent.getLocalState()).intValue();
                if (DragSortGridView.this.k == null) {
                    DragSortGridView dragSortGridView11 = DragSortGridView.this;
                    dragSortGridView11.k = AnimationUtils.loadAnimation(dragSortGridView11.getContext(), R.anim.drag_sort_gridview_fade_out);
                }
                DragSortGridView dragSortGridView12 = DragSortGridView.this;
                View g3 = dragSortGridView12.g(dragSortGridView12.h);
                if (g3 == null) {
                    return false;
                }
                g3.startAnimation(DragSortGridView.this.k);
            }
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public class d {
        public int[] a;

        public d(int i) {
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = i2;
            }
            this.a = iArr;
        }

        public int a(int i) {
            return this.a[i];
        }

        public int b(int i) {
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i == iArr[i2]) {
                    return i2;
                }
            }
            return -1;
        }

        public void c(int i, int i2) {
            if (i == i2) {
                return;
            }
            int[] iArr = this.a;
            if (i < i2) {
                int i3 = iArr[i];
                while (i < i2) {
                    int i4 = i + 1;
                    iArr[i] = iArr[i4];
                    i = i4;
                }
                iArr[i2] = i3;
                return;
            }
            int i5 = iArr[i];
            while (i > i2) {
                iArr[i] = iArr[i - 1];
                i--;
            }
            iArr[i2] = i5;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (int i : this.a) {
                sb.append(Integer.toString(i));
                sb.append(RequestTimeModel.DELIMITER);
            }
            sb.append("]");
            return sb.toString();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Animation.AnimationListener {
        public View a;
        public int b;
        public int c;

        public e(View view, int i, int i2) {
            this.a = view;
            this.b = i;
            this.c = i2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            View view = this.a;
            int i = this.b;
            view.layout(i, this.c, view.getWidth() + i, this.c + this.a.getHeight());
            this.a.clearAnimation();
            DragSortGridView.this.i = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: classes4.dex */
    public interface f {
        void C1(int i, int i2);
    }

    /* loaded from: classes4.dex */
    public interface g {
        boolean w2(AdapterView adapterView, View view, int i, long j);
    }

    public DragSortGridView(Context context) {
        this(context, null);
    }

    public final void f(View view, Rect rect) {
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    public final View g(int i) {
        return getChildAt(this.g.a(i) - getFirstVisiblePosition());
    }

    public final void h() {
        this.m = new b();
        this.l = new c();
    }

    public final void i(int i, int i2) {
        View g2 = g(i);
        View g3 = g(i2);
        Rect rect = new Rect();
        f(g2, rect);
        Rect rect2 = new Rect();
        f(g3, rect2);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, rect2.left - rect.left, 0.0f, rect2.top - rect.top);
        translateAnimation.setDuration(100L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setFillBefore(true);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new e(g2, g3.getLeft(), g3.getTop()));
        g2.startAnimation(translateAnimation);
    }

    public void j(int i, int i2) {
        if (i == i2) {
            return;
        }
        View g2 = g(i);
        View g3 = g(i2);
        Rect rect = new Rect();
        if (i2 < i) {
            f(g3, rect);
            while (i2 < i) {
                int i3 = i2 + 1;
                i(i2, i3);
                i2 = i3;
            }
            g2.layout(rect.left, rect.top, rect.right, rect.bottom);
        } else {
            f(g3, rect);
            while (i2 > i) {
                i(i2, i2 - 1);
                i2--;
            }
            g2.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
        this.e = g2;
    }

    public final void k() {
        View view = this.e;
        if (view != null) {
            view.requestLayout();
        }
        this.e = null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ViewCompat.MEASURED_SIZE_MASK, Integer.MIN_VALUE));
    }

    public void setOnReorderingListener(f fVar) {
        this.c = fVar;
    }

    public void setOnStartDragListener(g gVar) {
        this.d = gVar;
    }

    public DragSortGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragSortGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 100;
        this.b = 150;
        this.f = new a();
        this.i = false;
        this.j = false;
        if (vv7.a(11)) {
            setOnItemLongClickListener(this.f);
            h();
            setOnDragListener(this.l);
        }
    }
}
