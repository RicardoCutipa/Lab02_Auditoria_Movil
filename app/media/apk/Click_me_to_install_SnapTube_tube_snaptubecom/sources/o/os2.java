package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.snaptube.premium.R;
import com.snaptube.premium.guide.launch.LaunchGuideViewPager2Container;
/* loaded from: classes4.dex */
public final class os2 implements es8 {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final LinearLayout d;
    public final ViewPager2 e;
    public final LaunchGuideViewPager2Container f;

    public os2(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, LinearLayout linearLayout, ViewPager2 viewPager2, LaunchGuideViewPager2Container launchGuideViewPager2Container) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = imageView;
        this.d = linearLayout;
        this.e = viewPager2;
        this.f = launchGuideViewPager2Container;
    }

    public static os2 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.iv_close;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_close);
        if (imageView != null) {
            i = R.id.ll_indicator;
            LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_indicator);
            if (linearLayout != null) {
                i = R.id.view_pager;
                ViewPager2 viewPager2 = (ViewPager2) fs8.a(view, R.id.view_pager);
                if (viewPager2 != null) {
                    i = R.id.view_pager_container;
                    LaunchGuideViewPager2Container launchGuideViewPager2Container = (LaunchGuideViewPager2Container) fs8.a(view, R.id.view_pager_container);
                    if (launchGuideViewPager2Container != null) {
                        return new os2(constraintLayout, constraintLayout, imageView, linearLayout, viewPager2, launchGuideViewPager2Container);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static os2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static os2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_social_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
