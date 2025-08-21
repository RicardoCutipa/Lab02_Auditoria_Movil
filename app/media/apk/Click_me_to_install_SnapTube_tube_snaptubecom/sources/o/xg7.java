package o;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.search.HomeSearchTextViewSwitcher;
import com.snaptube.premium.search.HomeSearchView;
/* loaded from: classes4.dex */
public final class xg7 {
    public static final xg7 a = new xg7();

    public final void a(ls2 ls2Var) {
        cr3.f(ls2Var, "layoutBinding");
        if (!c()) {
            b(ls2Var);
        }
    }

    public final void b(ls2 ls2Var) {
        HomeSearchView homeSearchView = ls2Var.f;
        cr3.e(homeSearchView, "applyOriginHomePageUI$lambda$2");
        ViewGroup.LayoutParams layoutParams = homeSearchView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int a2 = pn2.a(24.0f);
            marginLayoutParams.height = pn2.a(72.0f);
            marginLayoutParams.setMarginEnd(a2);
            marginLayoutParams.setMarginStart(a2);
            homeSearchView.setLayoutParams(marginLayoutParams);
            HomeSearchTextViewSwitcher homeSearchTextViewSwitcher = homeSearchView.getBinding().e;
            cr3.e(homeSearchTextViewSwitcher, "binding.searchBoxEdit");
            ft8.d(homeSearchTextViewSwitcher, pn2.a(50.0f));
            HomeSearchTextViewSwitcher homeSearchTextViewSwitcher2 = homeSearchView.getBinding().e;
            cr3.e(homeSearchTextViewSwitcher2, "binding.searchBoxEdit");
            ft8.e(homeSearchTextViewSwitcher2, pn2.a(4.0f));
            homeSearchView.setBackgroundResource(R.drawable.bg_home_search_edit);
            ImageView imageView = homeSearchView.getBinding().b;
            cr3.e(imageView, "binding.icLeftIcon");
            imageView.setVisibility(0);
            hk3.c(homeSearchView.getBinding().b, ln.a(homeSearchView.getBinding().b.getContext(), R.color.content_weak));
            homeSearchView.setTranslationY(0.0f);
            ImageView imageView2 = ls2Var.c;
            imageView2.setTranslationY(0.0f);
            cr3.e(imageView2, "applyOriginHomePageUI$lambda$3");
            ft8.c(imageView2, pn2.a(32.0f));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public final boolean c() {
        return Config.r4();
    }
}
