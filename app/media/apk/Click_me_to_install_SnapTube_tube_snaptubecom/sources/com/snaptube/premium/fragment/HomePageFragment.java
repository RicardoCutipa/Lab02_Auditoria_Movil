package com.snaptube.premium.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.Pair;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.crash.TransactionTooLargeFix;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig;
import com.snaptube.premium.home.SearchTabNavigationFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.myfiles.FilesTabNavigationFragment;
import com.snaptube.premium.navigation.NavigationBarItemViewV2;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.premium.settings.SettingTabNavigationFragment;
import com.snaptube.premium.subscription.SubscriptionFragment;
import com.snaptube.premium.upgrade.CheckVersionAction;
import com.snaptube.premium.views.viewanimator.DestinationType;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import it.sephiroth.android.library.tooltip.Tooltip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import o.bo6;
import o.cb3;
import o.d1;
import o.dh3;
import o.ef5;
import o.fb1;
import o.hc0;
import o.ic0;
import o.io7;
import o.k31;
import o.kb8;
import o.of5;
import o.qr7;
import o.qt4;
import o.qw7;
import o.rw7;
import o.uo2;
import o.v45;
import o.vc3;
import o.w3;
import o.x43;
import o.xe5;
import o.xu;
import o.yh;
/* loaded from: classes4.dex */
public class HomePageFragment extends TabHostFragment implements vc3, ef5, xe5, uo2 {
    public static final Comparator x = new Comparator() { // from class: o.a53
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int N3;
            N3 = HomePageFragment.N3((BottomTabConfig) obj, (BottomTabConfig) obj2);
            return N3;
        }
    };
    public static volatile Map y = new TreeMap();
    public qr7 n;
    public Activity p;
    public View q;
    public Pair r;
    public dh3 s;
    public MessageQueue.IdleHandler t;
    public qr7 l = null;
    public androidx.appcompat.view.a m = null;

    /* renamed from: o  reason: collision with root package name */
    public volatile boolean f437o = false;
    public HashMap u = new HashMap();
    public final hc0 v = new hc0(this);
    public ViewPager.i w = new a();

    /* loaded from: classes4.dex */
    public class a implements ViewPager.i {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            HomePageFragment.this.s3();
            HomePageFragment.this.P3(i);
            HomePageFragment.this.O3(i);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            HomePageFragment.this.m = (androidx.appcompat.view.a) dVar.d;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.logException("RxjavaExecuteException", th);
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DestinationType.values().length];
            a = iArr;
            try {
                iArr[DestinationType.LOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DestinationType.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface e {
        void g(HomePageFragment homePageFragment);
    }

    public static void D3(Context context) {
        if (context == null) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        treeMap.put(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD, BottomTabConfig.valueOf(SearchTabNavigationFragment.class, context.getString(R.string.download), new Pair(Integer.valueOf((int) R.drawable.ic_search), Integer.valueOf((int) R.drawable.ic_search_filled)), BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD, true, 0));
        treeMap.put(BottomTabConfig.BOTTOM_TAB_TYPE_FILE, BottomTabConfig.valueOf(FilesTabNavigationFragment.class, context.getString(R.string.label_play), new Pair(Integer.valueOf((int) R.drawable.ic_files_play), Integer.valueOf((int) R.drawable.ic_files_play_filled)), BottomTabConfig.BOTTOM_TAB_TYPE_FILE, true, 1));
        treeMap.put(BottomTabConfig.BOTTOM_TAB_TYPE_ME, BottomTabConfig.valueOf(SettingTabNavigationFragment.class, context.getString(R.string.setting_label), new Pair(Integer.valueOf((int) R.drawable.ic_setting_general), Integer.valueOf((int) R.drawable.ic_setting_general_filled)), BottomTabConfig.BOTTOM_TAB_TYPE_ME, true, 2));
        y.clear();
        y = treeMap;
    }

    public static /* synthetic */ int J3(BottomTabConfig bottomTabConfig, BottomTabConfig bottomTabConfig2) {
        return Integer.compare(bottomTabConfig.getPosition(), bottomTabConfig2.getPosition());
    }

    public static /* synthetic */ void M3(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    public static /* synthetic */ int N3(BottomTabConfig bottomTabConfig, BottomTabConfig bottomTabConfig2) {
        return Integer.compare(bottomTabConfig.getPosition(), bottomTabConfig2.getPosition());
    }

    public static void Q3(Context context, Map map) {
        if (y.isEmpty()) {
            D3(context);
        }
        ArrayList<BottomTabConfig> arrayList = new ArrayList(y.values());
        Collections.sort(arrayList, new Comparator() { // from class: o.d53
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int J3;
                J3 = HomePageFragment.J3((BottomTabConfig) obj, (BottomTabConfig) obj2);
                return J3;
            }
        });
        for (BottomTabConfig bottomTabConfig : arrayList) {
            map.put(bottomTabConfig.getBottomTabType(), p3(context));
        }
    }

    public static Bundle f4(Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("extra_intent_wrap", new Intent(intent));
        return bundle;
    }

    public static View p3(Context context) {
        return ic0.a(context);
    }

    public static BottomTabConfig z3(String str) {
        if (y.isEmpty()) {
            D3(PhoenixApplication.y());
        }
        return (BottomTabConfig) y.get(str);
    }

    public final List A3(FragmentManager fragmentManager, List list) {
        List<Fragment> fragments = fragmentManager.getFragments();
        list.addAll(fragments);
        for (Fragment fragment : fragments) {
            A3(fragment.getChildFragmentManager(), list);
        }
        return list;
    }

    public final void B3(int i) {
        qt4.j(getActivity());
    }

    public void C3() {
        NavigationBarItemViewV2 navigationBarItemViewV2;
        if (this.h == null || (navigationBarItemViewV2 = (NavigationBarItemViewV2) u3()) == null) {
            return;
        }
        navigationBarItemViewV2.p0();
    }

    public void E3() {
        D3(getContext());
        this.u.clear();
        this.u.put("home", (BottomTabConfig) y.get(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD));
        this.u.put("myfiles", (BottomTabConfig) y.get(BottomTabConfig.BOTTOM_TAB_TYPE_FILE));
        this.u.put("me", (BottomTabConfig) y.get(BottomTabConfig.BOTTOM_TAB_TYPE_ME));
    }

    public final void F3(Bundle bundle) {
        X3(bundle.getString("arg_init_tab"), bundle);
    }

    public final boolean G3(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra(IntentUtil.POS)) == null) {
            return false;
        }
        if (!stringExtra.startsWith("me_history") && !stringExtra.startsWith("me_playlist") && !stringExtra.startsWith("me_watchlater")) {
            return false;
        }
        return true;
    }

    public boolean H3() {
        if (this.g.getCurrentItem() == v3(z3(BottomTabConfig.BOTTOM_TAB_TYPE_FILE))) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ Object I3() {
        return p3(requireContext());
    }

    public final /* synthetic */ boolean K3() {
        new CheckVersionAction(this);
        return false;
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public d1 L2() {
        if (Config.a7()) {
            return new LazyLoadFragmentPagerAdapter(requireContext(), getChildFragmentManager(), true, true);
        }
        return new rw7(requireContext(), getChildFragmentManager(), true);
    }

    public final /* synthetic */ void L3(RxBus.d dVar) {
        a4();
    }

    @Override // o.xe5
    public void M(boolean z, Intent intent) {
        for (Fragment fragment : A3(getChildFragmentManager(), new ArrayList())) {
            if (fragment instanceof xe5) {
                ((xe5) fragment).M(z, intent);
            }
        }
    }

    public final void O3(int i) {
        String d2;
        List h = this.h.h();
        if (i >= 0 && i < h.size() && (d2 = ((qw7) h.get(i)).d()) != null) {
            new ReportPropertyBuilder().setEventName("Click").setAction("home_bottom_nav").setProperty("extra_info", d2).reportEvent();
        }
    }

    public final void P3(int i) {
        Fragment d2 = this.h.d(i);
        if (d2 instanceof cb3) {
            ((cb3) d2).g();
        }
        if (i == 1) {
            r3();
            this.s.c();
        }
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public int R2() {
        return R.layout.fragment_home_page;
    }

    public final void R3() {
        this.l = RxBus.d().c(17).W(yh.c()).s0(new b(), new c());
    }

    public final void S3() {
        if (getArguments() != null && getArguments().getString("arg_init_tab") == null) {
            bo6.K().h("/home/default", null);
        }
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public List T2() {
        ArrayList arrayList = new ArrayList(y.values());
        Collections.sort(arrayList, x);
        return o3(arrayList);
    }

    public final void T3() {
        this.t = new MessageQueue.IdleHandler() { // from class: o.y43
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                boolean K3;
                K3 = HomePageFragment.this.K3();
                return K3;
            }
        };
        Looper.myQueue().addIdleHandler(this.t);
    }

    public void U3() {
        int e2;
        d1 d1Var = this.h;
        if (d1Var != null && (e2 = d1Var.e(z3(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD).getTitle())) >= 0 && O2() != e2) {
            W2(e2, null);
        }
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public void V2() {
        this.p = getActivity();
        this.q = D2(R.id.view_divider);
        PagerSlidingTabStrip pagerSlidingTabStrip = (PagerSlidingTabStrip) D2(R.id.main_tab_strip);
        if (pagerSlidingTabStrip != null) {
            io7.j(pagerSlidingTabStrip, kb8.a(this.p, 56));
            this.f = pagerSlidingTabStrip;
            return;
        }
        throw new InflateException("MUST supply a PagerSlidingTabStrip, refactoring home page?");
    }

    public void V3() {
        int e2;
        d1 d1Var = this.h;
        if (d1Var == null || (e2 = d1Var.e(z3(BottomTabConfig.BOTTOM_TAB_TYPE_FILE).getTitle())) < 0) {
            return;
        }
        W2(e2, null);
        r3();
        this.s.c();
    }

    public void W3() {
        int e2;
        d1 d1Var = this.h;
        if (d1Var == null || (e2 = d1Var.e(z3(BottomTabConfig.BOTTOM_TAB_TYPE_ME).getTitle())) < 0) {
            return;
        }
        W2(e2, null);
        ((NavigationBarItemViewV2) this.h.a(e2).c()).p0();
    }

    public final boolean X3(String str, Bundle bundle) {
        int e2 = this.h.e(str);
        if (e2 >= 0) {
            W2(e2, bundle);
            return true;
        }
        return false;
    }

    public final void Y3() {
        if (!this.f437o) {
            this.n = RxBus.d().c(1101).g(RxBus.f).s0(new w3() { // from class: o.b53
                @Override // o.w3
                public final void call(Object obj) {
                    HomePageFragment.this.L3((RxBus.d) obj);
                }
            }, new w3() { // from class: o.c53
                @Override // o.w3
                public final void call(Object obj) {
                    HomePageFragment.M3((Throwable) obj);
                }
            });
        }
        if (this.f437o) {
            d4();
        }
    }

    public final void Z3() {
        if (getActivity() == null) {
            return;
        }
        r3();
        if (this.s.b()) {
            b4(this.s.a());
        } else {
            C3();
        }
    }

    public final void a4() {
        int e2 = this.h.e(z3(BottomTabConfig.BOTTOM_TAB_TYPE_ME).getTitle());
        if (e2 >= 0 && e2 != this.g.getCurrentItem() && (this.h.a(e2).c() instanceof NavigationBarItemViewV2)) {
            NavigationBarItemViewV2 navigationBarItemViewV2 = (NavigationBarItemViewV2) this.h.a(e2).c();
            if (!navigationBarItemViewV2.r0()) {
                navigationBarItemViewV2.x0();
            }
        }
    }

    public void b4(int i) {
        NavigationBarItemViewV2 navigationBarItemViewV2 = (NavigationBarItemViewV2) u3();
        if (navigationBarItemViewV2 == null) {
            return;
        }
        navigationBarItemViewV2.w0(i);
    }

    public final void c4() {
        FragmentActivity activity = getActivity();
        if (activity != null && (activity instanceof ExploreActivity) && ((ExploreActivity) activity).a1()) {
            com.snaptube.premium.minibar.c.a.c(getActivity(), qt4.d(getActivity()));
        }
    }

    public final void d4() {
        qr7 qr7Var = this.n;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.n.unsubscribe();
        }
    }

    @Override // o.uo2
    public View e1(DestinationType destinationType) {
        View x3;
        int i = d.a[destinationType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                x3 = null;
            } else {
                x3 = u3();
            }
        } else {
            x3 = x3();
        }
        if (!(x3 instanceof NavigationBarItemViewV2)) {
            return null;
        }
        return ((NavigationBarItemViewV2) x3).getIconView();
    }

    public final void e4() {
        qr7 qr7Var = this.l;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.l = null;
        }
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String action;
        String str = null;
        try {
            if (isResumed() && !(N2() instanceof SubscriptionFragment)) {
                if (intent == null) {
                    action = "";
                } else {
                    action = intent.getAction();
                }
                if (!"snaptube.intent.action.GET_SHARE_POS".equals(action) && !G3(intent)) {
                    X3(z3(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD).getTitle(), null);
                    Fragment N2 = N2();
                    if (N2 instanceof vc3) {
                        return ((vc3) N2).g0(context, card, intent);
                    }
                }
            }
            return false;
        } catch (NullPointerException e2) {
            try {
                intent.setExtrasClassLoader(PhoenixApplication.y().getClassLoader());
                str = intent.toUri(0);
            } catch (RuntimeException unused) {
            }
            throw new IllegalStateException("HomePageFragment#handleIntent card:" + card + " intent:" + str, e2);
        }
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, com.phoenix.extensions.PagerSlidingTabStrip.d
    public void h1(int i) {
        int i2;
        boolean b2 = v45.b(requireContext());
        View view = this.q;
        if (b2) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        view.setVisibility(i2);
    }

    public void l3(boolean z) {
        this.v.e(z);
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, com.phoenix.extensions.PagerSlidingTabStrip.c
    public boolean m2(int i) {
        List h = this.h.h();
        if (i >= 0 && i < h.size()) {
            PagerSlidingTabStrip.f c2 = ((qw7) h.get(i)).c();
            B3(i);
            if (i == this.h.e(z3(BottomTabConfig.BOTTOM_TAB_TYPE_ME).getTitle()) && (c2.c() instanceof NavigationBarItemViewV2)) {
                NavigationBarItemViewV2 navigationBarItemViewV2 = (NavigationBarItemViewV2) c2.c();
                if (!navigationBarItemViewV2.s0() && !navigationBarItemViewV2.r0()) {
                    k31.s(false);
                } else {
                    if (navigationBarItemViewV2.s0()) {
                        navigationBarItemViewV2.p0();
                    }
                    Config.z6(false);
                    k31.s(true);
                    UpgradeConfig G = CheckSelfUpgradeManager.G();
                    if (G != null) {
                        CheckSelfUpgradeManager.c0(G.getBigVersion());
                    }
                }
            }
            if (i == this.h.e(z3(BottomTabConfig.BOTTOM_TAB_TYPE_FILE).getTitle()) && (c2.c() instanceof NavigationBarItemViewV2)) {
                r3();
                this.s.d();
            }
            if (super.m2(i)) {
                return true;
            }
            if (O2() == i) {
                Fragment N2 = N2();
                if ((N2 instanceof of5) && N2.isAdded()) {
                    ((of5) N2).P();
                    return true;
                }
            }
            return false;
        }
        return super.m2(i);
    }

    public final void m3() {
        Looper.myQueue().removeIdleHandler(this.t);
    }

    public final void n3() {
        Pair pair = this.r;
        if (pair != null) {
            X3(((BottomTabConfig) pair.first).getTitle(), f4((Intent) pair.second));
            this.r = null;
        }
    }

    public final List o3(List list) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        int i = -1;
        while (it2.hasNext()) {
            BottomTabConfig bottomTabConfig = (BottomTabConfig) it2.next();
            if (bottomTabConfig.isVisible()) {
                Bundle bundle = new Bundle(getArguments());
                i++;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                bundle.putBoolean("show_banner", z);
                View view = (View) PhoenixApplication.B().I().d(bottomTabConfig.getBottomTabType(), new xu.c() { // from class: o.z43
                    @Override // o.xu.c
                    public final Object get() {
                        Object I3;
                        I3 = HomePageFragment.this.I3();
                        return I3;
                    }
                }, true);
                String title = bottomTabConfig.getTitle();
                if (view instanceof NavigationBarItemViewV2) {
                    NavigationBarItemViewV2 navigationBarItemViewV2 = (NavigationBarItemViewV2) view;
                    navigationBarItemViewV2.z0(bottomTabConfig.getIconDrawable(), bottomTabConfig.getTitle(), bottomTabConfig.getNormalIconUrl(v45.b(requireContext())), bottomTabConfig.getPressedIconUrl(v45.b(requireContext())));
                    ic0.c(requireContext(), navigationBarItemViewV2.getTitleView(), R.color.immersive_nav_text_color, false);
                    navigationBarItemViewV2.getTitleView().setText(title);
                }
                arrayList.add(new qw7(title, new PagerSlidingTabStrip.f(view), bottomTabConfig.getTargetClass(), bundle));
            }
        }
        return arrayList;
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.g.setOffscreenPageLimit(3);
        a3(false, true);
        x43.d(this.g);
        F3(new Bundle(getArguments()));
        S3();
        this.f.g(true);
        this.f.setFixed(true);
        Z3();
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        boolean z;
        Fragment Q2 = Q2(this.i);
        if ((Q2 instanceof ef5) && ((ef5) Q2).onBackPressed()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && this.i != 0) {
            W2(0, null);
            Tooltip.a(getContext(), R.id.tooltip_local_player);
            return true;
        }
        return z;
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x43.f();
        ((e) fb1.a(requireContext())).g(this);
        E3();
        Z2(this.w);
        Y3();
        T3();
        TransactionTooLargeFix.c(this);
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x43.e();
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dh3 dh3Var = this.s;
        if (dh3Var != null) {
            dh3Var.onDestroy();
            this.s = null;
        }
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m3();
        d4();
        this.f437o = true;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        e4();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        R3();
        n3();
        c4();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        x43.c();
        this.v.c(view);
    }

    public final void q3(BottomTabConfig bottomTabConfig, Intent intent) {
        this.r = new Pair(bottomTabConfig, intent);
    }

    public final void r3() {
        if (this.s == null) {
            this.s = new UnreadDownloadedFlag(this);
        }
    }

    public final void s3() {
        androidx.appcompat.view.a aVar = this.m;
        if (aVar != null) {
            aVar.finish();
            this.m = null;
        }
    }

    public final PagerSlidingTabStrip.f t3() {
        return this.h.a(v3(z3(BottomTabConfig.BOTTOM_TAB_TYPE_FILE)));
    }

    public final View u3() {
        PagerSlidingTabStrip.f t3 = t3();
        if (t3 == null) {
            return null;
        }
        return t3.c();
    }

    public final int v3(BottomTabConfig bottomTabConfig) {
        int e2 = this.h.e(bottomTabConfig.getTitle());
        if (e2 < 0) {
            return -1;
        }
        return e2;
    }

    public final PagerSlidingTabStrip.f w3() {
        return this.h.a(v3(z3(BottomTabConfig.BOTTOM_TAB_TYPE_ME)));
    }

    public final View x3() {
        PagerSlidingTabStrip.f w3 = w3();
        if (w3 == null) {
            return null;
        }
        return w3.c();
    }

    public void y3(BottomTabConfig bottomTabConfig, Intent intent) {
        if (isResumed()) {
            X3(bottomTabConfig.getTitle(), f4(intent));
        } else {
            q3(bottomTabConfig, intent);
        }
    }
}
