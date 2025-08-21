package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.snaptube.premium.R;
import com.snaptube.premium.search.HomeSearchView;
/* loaded from: classes4.dex */
public final class ls2 implements es8 {
    public final RelativeLayout a;
    public final ImageView b;
    public final ImageView c;
    public final LottieAnimationView d;
    public final LottieAnimationView e;
    public final HomeSearchView f;
    public final ViewStub g;

    public ls2(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, HomeSearchView homeSearchView, ViewStub viewStub) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = lottieAnimationView;
        this.e = lottieAnimationView2;
        this.f = homeSearchView;
        this.g = viewStub;
    }

    public static ls2 a(View view) {
        int i = R.id.iv_bg;
        ImageView imageView = (ImageView) fs8.a(view, R.id.iv_bg);
        if (imageView != null) {
            i = R.id.iv_logo;
            ImageView imageView2 = (ImageView) fs8.a(view, R.id.iv_logo);
            if (imageView2 != null) {
                i = R.id.lottie_bg;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) fs8.a(view, R.id.lottie_bg);
                if (lottieAnimationView != null) {
                    i = R.id.lottie_logo;
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) fs8.a(view, R.id.lottie_logo);
                    if (lottieAnimationView2 != null) {
                        i = R.id.search_view;
                        HomeSearchView homeSearchView = (HomeSearchView) fs8.a(view, R.id.search_view);
                        if (homeSearchView != null) {
                            i = R.id.stub_social_list;
                            ViewStub viewStub = (ViewStub) fs8.a(view, R.id.stub_social_list);
                            if (viewStub != null) {
                                return new ls2((RelativeLayout) view, imageView, imageView2, lottieAnimationView, lottieAnimationView2, homeSearchView, viewStub);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ls2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ls2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_search_home, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public RelativeLayout b() {
        return this.a;
    }
}
