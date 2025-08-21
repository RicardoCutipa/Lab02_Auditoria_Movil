package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewpager2.widget.ViewPager2;
import com.snaptube.premium.R;
import com.snaptube.premium.guide.launch.LaunchGuideViewPager2Container;
/* loaded from: classes4.dex */
public final class d6 implements es8 {
    public final ConstraintLayout a;
    public final Guideline b;
    public final ConstraintLayout c;
    public final ImageView d;
    public final ImageView e;
    public final LinearLayout f;
    public final LinearLayout g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final View k;
    public final ViewPager2 l;
    public final LaunchGuideViewPager2Container m;

    public d6(ConstraintLayout constraintLayout, Guideline guideline, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, View view, ViewPager2 viewPager2, LaunchGuideViewPager2Container launchGuideViewPager2Container) {
        this.a = constraintLayout;
        this.b = guideline;
        this.c = constraintLayout2;
        this.d = imageView;
        this.e = imageView2;
        this.f = linearLayout;
        this.g = linearLayout2;
        this.h = textView;
        this.i = textView2;
        this.j = textView3;
        this.k = view;
        this.l = viewPager2;
        this.m = launchGuideViewPager2Container;
    }

    public static d6 a(View view) {
        int i = R.id._guideline;
        Guideline guideline = (Guideline) fs8.a(view, R.id._guideline);
        if (guideline != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.iv_bottom_blur;
            ImageView imageView = (ImageView) fs8.a(view, R.id.iv_bottom_blur);
            if (imageView != null) {
                i = R.id.iv_bottom_cover;
                ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_bottom_cover);
                if (imageView2 != null) {
                    i = R.id.ll_indicator;
                    LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_indicator);
                    if (linearLayout != null) {
                        i = R.id.ll_title;
                        LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, R.id.ll_title);
                        if (linearLayout2 != null) {
                            i = R.id.tv_action_btn;
                            TextView textView = (TextView) fs8.a(view, R.id.tv_action_btn);
                            if (textView != null) {
                                i = R.id.tv_subtitle;
                                TextView textView2 = (TextView) fs8.a(view, R.id.tv_subtitle);
                                if (textView2 != null) {
                                    i = R.id.tv_title;
                                    TextView textView3 = (TextView) fs8.a(view, R.id.tv_title);
                                    if (textView3 != null) {
                                        i = R.id.v_bg;
                                        View a = fs8.a(view, R.id.v_bg);
                                        if (a != null) {
                                            i = R.id.view_pager;
                                            ViewPager2 viewPager2 = (ViewPager2) fs8.a(view, R.id.view_pager);
                                            if (viewPager2 != null) {
                                                i = R.id.view_pager_container;
                                                LaunchGuideViewPager2Container launchGuideViewPager2Container = (LaunchGuideViewPager2Container) fs8.a(view, R.id.view_pager_container);
                                                if (launchGuideViewPager2Container != null) {
                                                    return new d6(constraintLayout, guideline, constraintLayout, imageView, imageView2, linearLayout, linearLayout2, textView, textView2, textView3, a, viewPager2, launchGuideViewPager2Container);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static d6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static d6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_launch_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
