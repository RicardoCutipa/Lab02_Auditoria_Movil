package com.snaptube.mixed_list.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.snaptube.mixed_list.widget.LimitedFlowLayout;
import java.util.List;
import o.jk1;
import o.ps8;
/* loaded from: classes3.dex */
public class AdaptiveViewPager extends ViewPager implements Runnable {
    public float a;
    public float b;
    public int[] c;
    public int d;
    public boolean e;
    public c f;
    public ps8 g;

    /* loaded from: classes3.dex */
    public class a extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            if (AdaptiveViewPager.this.c == null || AdaptiveViewPager.this.c.length <= 1) {
                return 1;
            }
            if (AdaptiveViewPager.this.e) {
                return AdaptiveViewPager.this.c.length + 2;
            }
            return AdaptiveViewPager.this.c.length;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            LimitedFlowLayout limitedFlowLayout = new LimitedFlowLayout(viewGroup.getContext());
            limitedFlowLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            int b = jk1.b(viewGroup.getContext(), 10);
            int b2 = jk1.b(viewGroup.getContext(), 5);
            int b3 = jk1.b(viewGroup.getContext(), 20);
            limitedFlowLayout.setVerticalSpacing(b);
            limitedFlowLayout.setHorizontalSpacing(b2);
            limitedFlowLayout.setMaxHorizontalSpacing(b3);
            int b4 = jk1.b(viewGroup.getContext(), 16);
            limitedFlowLayout.setPadding(b4, b4, b4, b4);
            limitedFlowLayout.setClickable(true);
            limitedFlowLayout.setFocusable(true);
            limitedFlowLayout.setMaxLines(3);
            int i2 = 0;
            if (AdaptiveViewPager.this.c != null && AdaptiveViewPager.this.c.length != 0) {
                int f = AdaptiveViewPager.this.f(i);
                int i3 = 0;
                for (int i4 = 0; i4 < f; i4++) {
                    i3 += AdaptiveViewPager.this.c[i4];
                }
                while (i2 < AdaptiveViewPager.this.c[f]) {
                    limitedFlowLayout.addView(AdaptiveViewPager.this.f.n(limitedFlowLayout, i3 + i2));
                    i2++;
                }
            } else {
                while (i2 < AdaptiveViewPager.this.d) {
                    limitedFlowLayout.addView(AdaptiveViewPager.this.f.n(limitedFlowLayout, i2));
                    i2++;
                }
                limitedFlowLayout.getViewTreeObserver().addOnGlobalLayoutListener(new b(limitedFlowLayout));
            }
            viewGroup.addView(limitedFlowLayout);
            return limitedFlowLayout;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public a() {
        }
    }

    /* loaded from: classes3.dex */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public LimitedFlowLayout a;

        public b(LimitedFlowLayout limitedFlowLayout) {
            this.a = limitedFlowLayout;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this);
            }
            int count = AdaptiveViewPager.this.getAdapter().getCount();
            List<LimitedFlowLayout.a> flowLines = this.a.getFlowLines();
            AdaptiveViewPager.this.c = new int[(int) Math.ceil(flowLines.size() / 3.0f)];
            for (int i = 0; i < flowLines.size(); i++) {
                int[] iArr = AdaptiveViewPager.this.c;
                int i2 = i / 3;
                iArr[i2] = iArr[i2] + flowLines.get(i).c().size();
            }
            if (count != AdaptiveViewPager.this.getAdapter().getCount()) {
                AdaptiveViewPager.this.getAdapter().notifyDataSetChanged();
            }
            if (AdaptiveViewPager.this.c.length > 1) {
                if (AdaptiveViewPager.this.e) {
                    AdaptiveViewPager.this.setCurrentItem(1);
                    AdaptiveViewPager adaptiveViewPager = AdaptiveViewPager.this;
                    adaptiveViewPager.setOffscreenPageLimit(adaptiveViewPager.c.length + 2);
                } else {
                    AdaptiveViewPager.this.setCurrentItem(0);
                }
            }
            if (AdaptiveViewPager.this.f != null) {
                AdaptiveViewPager.this.f.p(AdaptiveViewPager.this.c.length);
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        View n(ViewGroup viewGroup, int i);

        void p(int i);
    }

    public AdaptiveViewPager(Context context) {
        this(context, null);
    }

    public int f(int i) {
        int[] iArr = this.c;
        if (iArr != null && iArr.length > 1) {
            if (!this.e) {
                return i;
            }
            if (i == 0) {
                return iArr.length - 1;
            }
            if (i == iArr.length + 1) {
                return 0;
            }
            return i - 1;
        }
        return i;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.g.c(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float abs = Math.abs(x - this.a);
                float abs2 = Math.abs(y - this.b);
                this.a = x;
                this.b = y;
                if (abs2 > abs) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            this.a = motionEvent.getX();
            this.b = motionEvent.getY();
            if (!this.g.b() && getAdapter().getCount() > 1) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            childAt.measure(ViewGroup.getChildMeasureSpec(i, paddingLeft + paddingRight, layoutParams.width), ViewGroup.getChildMeasureSpec(i2, paddingTop + paddingBottom, layoutParams.height));
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (measuredWidth > i3) {
                i3 = measuredWidth + paddingLeft + paddingRight;
            }
            if (measuredHeight > i4) {
                i4 = measuredHeight + paddingTop + paddingBottom;
            }
        }
        setMeasuredDimension(View.resolveSize(i3, i), View.resolveSize(i4, i2));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i3 != 0 && i != i3) {
            removeCallbacks(this);
            postDelayed(this, 16L);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.d > 0 && this.f != null && getAdapter() != null) {
            this.c = null;
            getAdapter().notifyDataSetChanged();
        }
    }

    public void setChildren(int i, c cVar) {
        if (i > 0 && cVar != null) {
            if (cVar == this.f && this.d == i && getAdapter() != null) {
                getAdapter().notifyDataSetChanged();
                return;
            }
            this.d = i;
            this.f = cVar;
            this.c = null;
            setAdapter(new a());
        }
    }

    public void setSupportUnlimitedSliding(boolean z) {
        this.e = z;
    }

    public AdaptiveViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0.0f;
        this.b = 0.0f;
        this.e = false;
        this.g = ps8.a(this);
    }
}
