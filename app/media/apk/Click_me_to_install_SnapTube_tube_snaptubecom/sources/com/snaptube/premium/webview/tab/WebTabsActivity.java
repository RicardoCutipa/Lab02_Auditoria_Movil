package com.snaptube.premium.webview.tab;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.e;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BaseSwipeBackActivity;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.snaptube.premium.views.a;
import com.snaptube.premium.webview.tab.WebTabsActivity;
import com.snaptube.premium.webview.tab.a;
import com.wandoujia.base.view.EventListPopupWindow;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.i70;
import o.k6;
import o.nf1;
import o.qq4;
import o.tu2;
import o.tw7;
import o.vv7;
import o.xq4;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001e\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/snaptube/premium/webview/tab/WebTabsActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "<init>", "()V", "Lo/dd8;", "X0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "o0", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "init", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "T0", "Q0", "Lcom/snaptube/premium/webview/tab/a;", "P0", "()Lcom/snaptube/premium/webview/tab/a;", "Landroid/view/View;", "actionView", "Z0", "(Landroid/view/View;)V", "", "id", "O0", "(I)V", "Landroidx/viewpager/widget/ViewPager;", h.a, "Landroidx/viewpager/widget/ViewPager;", "viewPager", "Landroidx/viewpager/widget/PagerAdapter;", "i", "Landroidx/viewpager/widget/PagerAdapter;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lcom/phoenix/extensions/PagerSlidingTabStrip;", "j", "Lcom/phoenix/extensions/PagerSlidingTabStrip;", "tabs", "", CampaignEx.JSON_KEY_AD_K, "[Lcom/snaptube/premium/webview/tab/a;", "views", "", "l", "[Ljava/lang/String;", "titles", "m", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class WebTabsActivity extends BaseSwipeBackActivity {
    public static final a m = new a(null);
    public ViewPager h;
    public PagerAdapter i;
    public PagerSlidingTabStrip j;
    public com.snaptube.premium.webview.tab.a[] k = new com.snaptube.premium.webview.tab.a[2];
    public String[] l = new String[2];

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Activity activity) {
            if (!vv7.U(activity)) {
                return;
            }
            cr3.c(activity);
            View findViewById = activity.findViewById(R.id.fragment);
            Intent intent = new Intent(activity, WebTabsActivity.class);
            if (findViewById != null) {
                k6 b = k6.b(activity, findViewById, activity.getString(R.string.transition_web_tab));
                cr3.e(b, "makeSceneTransitionAnima…sition_web_tab)\n        )");
                ContextCompat.startActivity(activity, intent, b.c());
                return;
            }
            activity.startActivity(intent);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends PagerAdapter {
        public b() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            cr3.f(viewGroup, "container");
            cr3.f(obj, "any");
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return WebTabsActivity.this.k.length;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            if (i >= 0 && i < WebTabsActivity.this.l.length) {
                return WebTabsActivity.this.l[i];
            }
            return "";
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "container");
            com.snaptube.premium.webview.tab.a aVar = WebTabsActivity.this.k[i];
            cr3.c(aVar);
            aVar.k();
            viewGroup.addView(aVar.j());
            return aVar.j();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(obj, "item");
            return cr3.a(view, obj);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends e {
        public c() {
        }

        @Override // androidx.core.app.e
        public void d(List list, Map map) {
            View view;
            com.snaptube.premium.webview.tab.a P0 = WebTabsActivity.this.P0();
            if (P0 != null) {
                view = P0.h();
            } else {
                view = null;
            }
            if (view != null) {
                if (list != null) {
                    list.clear();
                }
                if (list != null) {
                    String string = WebTabsActivity.this.getString(R.string.transition_web_tab);
                    cr3.e(string, "getString(com.wandoujia.…tring.transition_web_tab)");
                    list.add(string);
                }
                if (map != null) {
                    map.clear();
                }
                if (map != null) {
                    String string2 = WebTabsActivity.this.getString(R.string.transition_web_tab);
                    cr3.e(string2, "getString(com.wandoujia.…tring.transition_web_tab)");
                    View findViewById = view.findViewById(R.id.thumbnail);
                    cr3.e(findViewById, "view.findViewById(R.id.thumbnail)");
                    View view2 = (View) map.put(string2, findViewById);
                    return;
                }
                return;
            }
            if (list != null) {
                list.clear();
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    public static final void W0(WebTabsActivity webTabsActivity, Ref$ObjectRef ref$ObjectRef, View view) {
        cr3.f(webTabsActivity, "this$0");
        cr3.f(ref$ObjectRef, "$moreActionView");
        T t = ref$ObjectRef.element;
        cr3.c(t);
        webTabsActivity.Z0((View) t);
    }

    private final void X0() {
        setSupportActionBar((Toolbar) findViewById(R.id.toolbar));
        ActionBar supportActionBar = getSupportActionBar();
        cr3.c(supportActionBar);
        supportActionBar.setDisplayShowHomeEnabled(true);
        supportActionBar.setDisplayHomeAsUpEnabled(true);
        supportActionBar.setDisplayShowTitleEnabled(false);
    }

    public static final void a1(EventListPopupWindow eventListPopupWindow, WebTabsActivity webTabsActivity, AdapterView adapterView, View view, int i, long j) {
        cr3.f(eventListPopupWindow, "$popupWindow");
        cr3.f(webTabsActivity, "this$0");
        eventListPopupWindow.dismiss();
        webTabsActivity.O0((int) j);
    }

    public final void O0(int i) {
        switch (i) {
            case R.id.menu_close_tab /* 2131298044 */:
                com.snaptube.premium.webview.tab.a P0 = P0();
                if (P0 != null) {
                    P0.g();
                    return;
                }
                return;
            case R.id.menu_new_incognito_tab /* 2131298064 */:
                com.snaptube.premium.webview.tab.a aVar = this.k[1];
                if (aVar != null) {
                    aVar.f();
                    return;
                }
                return;
            case R.id.menu_new_tab /* 2131298065 */:
                com.snaptube.premium.webview.tab.a aVar2 = this.k[0];
                if (aVar2 != null) {
                    aVar2.f();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final com.snaptube.premium.webview.tab.a P0() {
        ViewPager viewPager = this.h;
        if (viewPager == null) {
            cr3.w("viewPager");
            viewPager = null;
        }
        int currentItem = viewPager.getCurrentItem();
        if (currentItem < 0) {
            return null;
        }
        com.snaptube.premium.webview.tab.a[] aVarArr = this.k;
        if (currentItem >= aVarArr.length) {
            return null;
        }
        return aVarArr[currentItem];
    }

    public final void Q0() {
        setEnterSharedElementCallback(new c());
    }

    public final void T0() {
        this.l[0] = getString(R.string.browser_tab_normal);
        this.l[1] = getString(R.string.browser_tab_incognito);
        com.snaptube.premium.webview.tab.a[] aVarArr = this.k;
        a.C0447a c0447a = com.snaptube.premium.webview.tab.a.g;
        aVarArr[0] = c0447a.a(this, 1);
        this.k[1] = c0447a.a(this, 2);
    }

    public final void Z0(View view) {
        String string;
        String str;
        ArrayList arrayList = new ArrayList();
        String string2 = getString(R.string.new_tab);
        cr3.e(string2, "getString(com.wandoujia.base.R.string.new_tab)");
        arrayList.add(new a.c(R.id.menu_new_tab, string2, 0, false, false, 24, null));
        String string3 = getString(R.string.new_incognito_tab);
        cr3.e(string3, "getString(com.wandoujia.…string.new_incognito_tab)");
        arrayList.add(new a.c(R.id.menu_new_incognito_tab, string3, 0, false, false, 24, null));
        com.snaptube.premium.webview.tab.a P0 = P0();
        if (P0 != null && P0.i() == 2) {
            string = getString(R.string.close_incognito_tabs);
            str = "getString(com.wandoujia.…ing.close_incognito_tabs)";
        } else {
            string = getString(R.string.close_all_tabs);
            str = "getString(\n        com.w….R.string.close_all_tabs)";
        }
        cr3.e(string, str);
        arrayList.add(new a.c(R.id.menu_close_tab, string, 0, false, false, 24, null));
        final EventListPopupWindow a2 = com.snaptube.premium.views.a.a.a(this, arrayList);
        a2.k0(view);
        a2.t0(new AdapterView.OnItemClickListener() { // from class: o.ez8
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i, long j) {
                WebTabsActivity.a1(EventListPopupWindow.this, this, adapterView, view2, i, j);
            }
        });
        a2.a();
    }

    public final void init() {
        X0();
        View findViewById = findViewById(R.id.tab_content_viewpager);
        cr3.e(findViewById, "findViewById(R.id.tab_content_viewpager)");
        this.h = (ViewPager) findViewById;
        View findViewById2 = findViewById(R.id.browser_tabs);
        cr3.e(findViewById2, "findViewById(R.id.browser_tabs)");
        this.j = (PagerSlidingTabStrip) findViewById2;
        T0();
        this.i = new b();
        ViewPager viewPager = this.h;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            cr3.w("viewPager");
            viewPager = null;
        }
        PagerAdapter pagerAdapter = this.i;
        if (pagerAdapter == null) {
            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
            pagerAdapter = null;
        }
        viewPager.setAdapter(pagerAdapter);
        PagerSlidingTabStrip pagerSlidingTabStrip = this.j;
        if (pagerSlidingTabStrip == null) {
            cr3.w("tabs");
            pagerSlidingTabStrip = null;
        }
        ViewPager viewPager3 = this.h;
        if (viewPager3 == null) {
            cr3.w("viewPager");
            viewPager3 = null;
        }
        pagerSlidingTabStrip.setViewPager(viewPager3);
        tw7 m2 = i70.a.m();
        if (m2 != null && m2.D1()) {
            ViewPager viewPager4 = this.h;
            if (viewPager4 == null) {
                cr3.w("viewPager");
            } else {
                viewPager2 = viewPager4;
            }
            viewPager2.setCurrentItem(1);
        }
        Q0();
    }

    @Override // com.snaptube.base.BaseActivity
    public UiDarkConfig o0() {
        return new UiDarkConfig(null, null, new tu2() { // from class: com.snaptube.premium.webview.tab.WebTabsActivity$getDefaultUiDarkConfig$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(WebTabsActivity.this.getResources().getColor(R.color.bg));
            }
        }, new tu2() { // from class: com.snaptube.premium.webview.tab.WebTabsActivity$getDefaultUiDarkConfig$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(WebTabsActivity.this.getResources().getColor(R.color.bg));
            }
        }, 3, null);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        i70 i70Var = i70.a;
        if (i70Var.m() == null) {
            i70Var.n(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.layout_web_tabs);
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, android.view.View] */
    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        cr3.f(menu, "menu");
        MenuItem icon = menu.add(0, R.id.menu_new_tab, 0, R.string.new_tab).setIcon(R.drawable.ic_add);
        cr3.e(icon, "menu.add(Menu.NONE, R.id…ibrary.R.drawable.ic_add)");
        qq4.h(icon, 2);
        MenuItem add = menu.add(0, R.id.menu_more, 0, R.string.more);
        cr3.e(add, "menu.add(Menu.NONE, R.id…oujia.base.R.string.more)");
        MenuItem c2 = xq4.c(add, R.drawable.ic_more_vertical, R.color.content_main);
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? inflate = View.inflate(this, R.layout.item_donwload_more_action, null);
        ref$ObjectRef.element = inflate;
        c2.setActionView((View) inflate);
        View view = (View) ref$ObjectRef.element;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.dz8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WebTabsActivity.W0(WebTabsActivity.this, ref$ObjectRef, view2);
                }
            });
        }
        qq4.h(c2, 2);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        com.snaptube.premium.webview.tab.a P0;
        cr3.f(menuItem, "item");
        if (menuItem.getItemId() == R.id.menu_new_tab && (P0 = P0()) != null) {
            P0.f();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
