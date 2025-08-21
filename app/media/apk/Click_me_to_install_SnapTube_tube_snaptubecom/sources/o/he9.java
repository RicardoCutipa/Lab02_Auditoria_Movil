package o;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes2.dex */
public final class he9 implements ViewPager2.k {
    private final ViewPager2 c(View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
    }

    @Override // androidx.viewpager2.widget.ViewPager2.k
    public void a(View view, float f) {
        int i;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        ViewPager2 c = c(view);
        ShapeableImageView b = b(view);
        i = ie9.a;
        float f2 = ((-view.getWidth()) * f) + (i * f);
        if (ViewCompat.getLayoutDirection(c) == 1) {
            view.setTranslationX(-f2);
        } else {
            view.setTranslationX(f2);
        }
        double d = f;
        if (0.0d <= d && d <= 0.001d) {
            if (b != null) {
                ie9.g(b, 12.0f);
            }
            float b2 = tb6.b(0.85f, 1 - Math.abs(f));
            view.setScaleX(b2);
            view.setScaleY(b2);
        } else if (f > -1.0f && f <= 1.0f) {
            float b3 = tb6.b(0.85f, 1 - Math.abs(f));
            if (b != null) {
                ie9.f(b, 12.0f);
            }
            view.setScaleX(b3);
            view.setScaleY(b3);
        } else {
            if (b != null) {
                ie9.f(b, 12.0f);
            }
            view.setScaleX(0.85f);
            view.setScaleY(0.85f);
        }
    }

    public final ShapeableImageView b(View view) {
        ViewGroup viewGroup;
        int childCount;
        if ((view instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) view).getChildCount()) >= 0) {
            int i = 0;
            while (!(us8.a(viewGroup, i) instanceof ShapeableImageView)) {
                if (i != childCount) {
                    i++;
                }
            }
            View a = us8.a(viewGroup, i);
            cr3.d(a, "null cannot be cast to non-null type com.google.android.material.imageview.ShapeableImageView");
            return (ShapeableImageView) a;
        }
        return null;
    }
}
