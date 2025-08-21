package o;

import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.ViewPager;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.premium.R;
import com.snaptube.premium.navigation.NavigationBarItemViewV2;
import com.snaptube.premium.shorts.ShortsPlayFragment;
import com.snaptube.util.ViewExtKt;
/* loaded from: classes3.dex */
public final class hc0 {
    public static final a f = new a(null);
    public final Fragment a;
    public PagerSlidingTabStrip b;
    public View c;
    public int d;
    public final c e;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void i(boolean z);
    }

    /* loaded from: classes3.dex */
    public static final class c extends ViewPager.l {
        public c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.l, androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            if (i != 0) {
                if (i == 1 || i == 2) {
                    hc0.this.d(0);
                }
            } else if (hc0.this.f()) {
                hc0.this.d(1);
            } else {
                hc0.this.d(0);
            }
        }
    }

    public hc0(Fragment fragment) {
        cr3.f(fragment, "fragment");
        this.a = fragment;
        this.e = new c();
    }

    public final void c(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.b = (PagerSlidingTabStrip) view.findViewById(R.id.main_tab_strip);
        this.c = view.findViewById(R.id.view_divider);
        g();
    }

    public final void d(int i) {
        boolean b2;
        int color;
        LinearLayout tabsContainer;
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            if (i == 1) {
                b2 = true;
            } else {
                b2 = v45.b(activity);
            }
            View view = this.c;
            if (view != null) {
                ViewExtKt.g(view, !b2);
            }
            if (this.d == i) {
                return;
            }
            this.d = i;
            if (i == 1) {
                color = ContextCompat.getColor(activity, R.color.v5_main_dark_1_color);
            } else {
                color = ContextCompat.getColor(activity, R.color.background_bottom_bar_color);
            }
            PagerSlidingTabStrip pagerSlidingTabStrip = this.b;
            if (pagerSlidingTabStrip != null) {
                pagerSlidingTabStrip.setBackgroundColor(color);
            }
            PagerSlidingTabStrip pagerSlidingTabStrip2 = this.b;
            if (pagerSlidingTabStrip2 != null && (tabsContainer = pagerSlidingTabStrip2.getTabsContainer()) != null) {
                cr3.e(tabsContainer, "tabsContainer");
                int childCount = tabsContainer.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = tabsContainer.getChildAt(i2);
                    cr3.e(childAt, "getChildAt(index)");
                    if (childAt instanceof NavigationBarItemViewV2) {
                        ((NavigationBarItemViewV2) childAt).B0(b2);
                    }
                }
            }
        }
    }

    public final void e(boolean z) {
        d(z ? 1 : 0);
    }

    public final boolean f() {
        FragmentActivity activity = this.a.getActivity();
        if (activity != null && !activity.isFinishing() && activity.getLifecycle().b() != Lifecycle.State.DESTROYED) {
            return ShortsPlayFragment.y0.a();
        }
        return false;
    }

    public final void g() {
        PagerSlidingTabStrip pagerSlidingTabStrip = this.b;
        if (pagerSlidingTabStrip != null) {
            pagerSlidingTabStrip.c(this.e);
        }
    }
}
