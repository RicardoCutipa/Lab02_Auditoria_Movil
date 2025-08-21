package o;

import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
/* loaded from: classes3.dex */
public class me7 implements Interpolator {
    public static int b = 0;
    public static int c = 1;
    public static float d = Resources.getSystem().getDisplayMetrics().density;
    public static final float e;
    public static final float f;
    public int a;

    static {
        float l = 1.0f / l(1.0f);
        e = l;
        f = 1.0f - (l * l(1.0f));
    }

    public me7(int i) {
        this.a = i;
    }

    public static boolean a(View view, PointF pointF, boolean z) {
        if (c(view, 1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !g(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (h(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(childAt.getTag()) || "fixed-top".equals(childAt.getTag())) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean a = a(childAt, pointF, z);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return a;
                }
            }
        }
        if (z || c(view, -1)) {
            return true;
        }
        return false;
    }

    public static boolean b(View view, PointF pointF) {
        if (c(view, -1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (h(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(childAt.getTag()) || "fixed-bottom".equals(childAt.getTag())) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean b2 = b(childAt, pointF);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return b2;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean c(View view, int i) {
        return view.canScrollVertically(i);
    }

    public static int d(float f2) {
        return (int) ((f2 * d) + 0.5f);
    }

    public static void e(View view, int i) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i);
        } else if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i);
        } else if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).s(i);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i);
        }
    }

    public static boolean f(View view) {
        if (!g(view) && !(view instanceof ViewPager) && !(view instanceof z25)) {
            return false;
        }
        return true;
    }

    public static boolean g(View view) {
        if (!(view instanceof AbsListView) && !(view instanceof ScrollView) && !(view instanceof fw6) && !(view instanceof WebView) && !(view instanceof v25)) {
            return false;
        }
        return true;
    }

    public static boolean h(View view, View view2, float f2, float f3, PointF pointF) {
        boolean z;
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f2, f3};
        fArr[0] = (view.getScrollX() - view2.getLeft()) + f2;
        float scrollY = fArr[1] + (view.getScrollY() - view2.getTop());
        fArr[1] = scrollY;
        float f4 = fArr[0];
        if (f4 >= 0.0f && scrollY >= 0.0f && f4 < view2.getWidth() && fArr[1] < view2.getHeight()) {
            z = true;
        } else {
            z = false;
        }
        if (z && pointF != null) {
            pointF.set(fArr[0] - f2, fArr[1] - f3);
        }
        return z;
    }

    public static int i(View view) {
        int makeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i = layoutParams.height;
        if (i > 0) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, makeMeasureSpec);
        return view.getMeasuredHeight();
    }

    public static float j(int i) {
        return i / d;
    }

    public static void k(AbsListView absListView, int i) {
        absListView.scrollListBy(i);
    }

    public static float l(float f2) {
        float f3 = f2 * 8.0f;
        if (f3 < 1.0f) {
            return f3 - (1.0f - ((float) Math.exp(-f3)));
        }
        return 0.36787945f + ((1.0f - ((float) Math.exp(1.0f - f3))) * 0.63212055f);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f2) {
        if (this.a == c) {
            float f3 = 1.0f - f2;
            return 1.0f - (f3 * f3);
        }
        float l = e * l(f2);
        if (l > 0.0f) {
            return l + f;
        }
        return l;
    }
}
