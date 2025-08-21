package com.snaptube.search;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.mixed_list.NavigableMultiTabFragment;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.premium.R;
import com.snaptube.search.MixedSearchFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Tab;
import com.wandoujia.em.common.protomodel.TabResponse;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import o.b07;
import o.cr3;
import o.dd8;
import o.ee1;
import o.ef5;
import o.f07;
import o.jf5;
import o.k93;
import o.nf1;
import o.pu2;
import o.vu2;
import o.w3;
import o.xa3;
import o.y83;
import rx.Emitter;
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 M2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001NB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0005J\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u001eH\u0016¢\u0006\u0004\b+\u0010,J\u001b\u0010.\u001a\u0004\u0018\u00010\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b.\u0010/J+\u00103\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001022\b\u0010-\u001a\u0004\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u000100H\u0014¢\u0006\u0004\b3\u00104J#\u00109\u001a\b\u0012\u0004\u0012\u000206082\f\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\u00020\u001e2\f\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0002¢\u0006\u0004\b;\u0010<J\u001d\u0010=\u001a\u00020\u00162\f\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0002¢\u0006\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010@R\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006O"}, d2 = {"Lcom/snaptube/search/MixedSearchFragment;", "Lcom/snaptube/mixed_list/NavigableMultiTabFragment;", "Lo/jf5;", "Lo/k93;", "<init>", "()V", "", "query", "Lo/dd8;", "T3", "(Ljava/lang/String;)V", "searchType", "U3", "w3", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lcom/wandoujia/em/common/protomodel/TabResponse;", "response", "o3", "(Lcom/wandoujia/em/common/protomodel/TabResponse;)Lcom/wandoujia/em/common/protomodel/TabResponse;", "", "position", "onPageSelected", "(I)V", "", "throwable", "n3", "(Ljava/lang/Throwable;)V", "", "onBackPressed", "()Z", "a1", "d1", "Landroid/view/View;", "getAnchorView", "()Landroid/view/View;", "Landroid/view/MenuItem$OnMenuItemClickListener;", "clickListener", "l1", "(Landroid/view/MenuItem$OnMenuItemClickListener;)V", "isHighlight", "H1", "(Z)V", "url", "h3", "(Ljava/lang/String;)Lcom/wandoujia/em/common/protomodel/TabResponse;", "Lcom/snaptube/mixed_list/data/CacheControl;", "cacheControl", "Lrx/c;", "k3", "(Ljava/lang/String;Lcom/snaptube/mixed_list/data/CacheControl;)Lrx/c;", "", "Lcom/wandoujia/em/common/protomodel/Tab;", "tabs", "", "N3", "(Ljava/util/List;)Ljava/util/List;", "O3", "(Ljava/util/List;)Z", "P3", "(Ljava/util/List;)I", "H", "Ljava/lang/String;", "movieAction", "I", "Lcom/wandoujia/em/common/protomodel/Tab;", "movieTab", "J", "Ljava/lang/ref/WeakReference;", "K", "Ljava/lang/ref/WeakReference;", "filterCallback", "L", "Ljava/lang/Boolean;", "showFilter", "M", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMixedSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixedSearchFragment.kt\ncom/snaptube/search/MixedSearchFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,224:1\n288#2,2:225\n8#3:227\n*S KotlinDebug\n*F\n+ 1 MixedSearchFragment.kt\ncom/snaptube/search/MixedSearchFragment\n*L\n88#1:225,2\n169#1:227\n*E\n"})
/* loaded from: classes4.dex */
public final class MixedSearchFragment extends NavigableMultiTabFragment implements jf5, k93 {
    public static final a M = new a(null);
    public String H;
    public Tab I;
    public String J;
    public WeakReference K;
    public Boolean L;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void Q3(MixedSearchFragment mixedSearchFragment, String str, Emitter emitter) {
        cr3.f(mixedSearchFragment, "this$0");
        TabResponse e = f07.a.e(mixedSearchFragment.getContext(), str);
        if (e != null) {
            emitter.onNext(e);
        }
        emitter.onCompleted();
    }

    public static final void R3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final TabResponse S3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (TabResponse) vu2Var.invoke(obj);
    }

    @Override // o.jf5
    public void H1(boolean z) {
        jf5 jf5Var;
        WeakReference weakReference = this.K;
        if (weakReference != null && (jf5Var = (jf5) weakReference.get()) != null) {
            jf5Var.H1(z);
        }
    }

    public final List N3(List list) {
        Tab tab;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        boolean z = false;
        while (true) {
            tab = null;
            if (!it2.hasNext()) {
                break;
            }
            Tab tab2 = (Tab) it2.next();
            String str = tab2.action;
            cr3.e(str, "tab.action");
            if (StringsKt__StringsKt.R(str, "/search/movie", false, 2, null)) {
                if (!tab2.selected.booleanValue() && cr3.a(this.J, "search_movies")) {
                    arrayList.add(new Tab(tab2.name, tab2.action, Boolean.TRUE));
                } else {
                    arrayList.add(tab2);
                }
                z = true;
            } else {
                b07 b07Var = b07.a;
                if (b07Var.d()) {
                    String str2 = tab2.action;
                    cr3.e(str2, "tab.action");
                    if (!StringsKt__StringsKt.R(str2, "client_channel", false, 2, null)) {
                        String str3 = tab2.action;
                        cr3.e(str3, "tab.action");
                        if (!StringsKt__StringsKt.R(str3, "client_playlist", false, 2, null)) {
                            arrayList.add(tab2);
                        }
                    }
                }
                if (!b07Var.d()) {
                    arrayList.add(tab2);
                }
            }
        }
        if (!z && O3(list)) {
            int P3 = P3(list);
            Tab tab3 = this.I;
            if (tab3 == null) {
                cr3.w("movieTab");
            } else {
                tab = tab3;
            }
            arrayList.add(P3, tab);
        }
        return arrayList;
    }

    public final boolean O3(List list) {
        if (!b07.a.a() || list.isEmpty()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = ((Tab) it2.next()).action;
            cr3.e(str, "tab.action");
            if (StringsKt__StringsKt.R(str, "/search/movie", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    public final int P3(List list) {
        int b = b07.a.b();
        if (b < 0 || b >= list.size()) {
            return list.size();
        }
        return b;
    }

    public final void T3(String str) {
        Bundle arguments;
        cr3.f(str, "query");
        if (getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = getArguments();
        }
        if (arguments != null) {
            arguments.putString("q", str);
        }
        setArguments(arguments);
    }

    public final void U3(String str) {
        Bundle arguments;
        if (getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = getArguments();
        }
        if (arguments != null) {
            if (str == null) {
                str = "";
            }
            arguments.putString("phoenix.intent.extra.SEARCH_TYPE", str);
        }
        setArguments(arguments);
    }

    @Override // o.jf5
    public void a1() {
        jf5 jf5Var;
        this.L = Boolean.TRUE;
        WeakReference weakReference = this.K;
        if (weakReference != null && (jf5Var = (jf5) weakReference.get()) != null) {
            jf5Var.a1();
        }
    }

    @Override // o.jf5
    public void d1() {
        jf5 jf5Var;
        this.L = Boolean.FALSE;
        WeakReference weakReference = this.K;
        if (weakReference != null && (jf5Var = (jf5) weakReference.get()) != null) {
            jf5Var.d1();
        }
    }

    @Override // o.jf5
    public View getAnchorView() {
        jf5 jf5Var;
        WeakReference weakReference = this.K;
        if (weakReference != null && (jf5Var = (jf5) weakReference.get()) != null) {
            return jf5Var.getAnchorView();
        }
        return null;
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment
    public TabResponse h3(String str) {
        return f07.a.b(getContext(), str);
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment
    public rx.c k3(final String str, CacheControl cacheControl) {
        rx.c cVar;
        rx.c l = rx.c.l(new w3() { // from class: o.qu4
            @Override // o.w3
            public final void call(Object obj) {
                MixedSearchFragment.Q3(MixedSearchFragment.this, str, (Emitter) obj);
            }
        }, Emitter.BackpressureMode.LATEST);
        rx.c k3 = super.k3(str, cacheControl);
        if (k3 != null) {
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.search.MixedSearchFragment$getTabResponse$2
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((TabResponse) obj);
                    return dd8.a;
                }

                public final void invoke(TabResponse tabResponse) {
                    f07 f07Var = f07.a;
                    Context context = MixedSearchFragment.this.getContext();
                    cr3.e(tabResponse, "it");
                    f07Var.j(context, tabResponse);
                }
            };
            rx.c w = k3.w(new w3() { // from class: o.ru4
                @Override // o.w3
                public final void call(Object obj) {
                    MixedSearchFragment.R3(vu2.this, obj);
                }
            });
            if (w != null) {
                final MixedSearchFragment$getTabResponse$3 mixedSearchFragment$getTabResponse$3 = new vu2() { // from class: com.snaptube.search.MixedSearchFragment$getTabResponse$3
                    @Override // o.vu2
                    public final TabResponse invoke(TabResponse tabResponse) {
                        f07 f07Var = f07.a;
                        cr3.e(tabResponse, "it");
                        return f07Var.f(tabResponse);
                    }
                };
                cVar = w.S(new pu2() { // from class: o.su4
                    @Override // o.pu2
                    public final Object call(Object obj) {
                        TabResponse S3;
                        S3 = MixedSearchFragment.S3(vu2.this, obj);
                        return S3;
                    }
                });
                return rx.c.j(l, cVar).I0(5L, TimeUnit.SECONDS).D();
            }
        }
        cVar = null;
        return rx.c.j(l, cVar).I0(5L, TimeUnit.SECONDS).D();
    }

    @Override // o.jf5
    public void l1(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        jf5 jf5Var;
        WeakReference weakReference = this.K;
        if (weakReference != null && (jf5Var = (jf5) weakReference.get()) != null) {
            jf5Var.l1(onMenuItemClickListener);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment
    public void n3(Throwable th) {
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment
    public TabResponse o3(TabResponse tabResponse) {
        if (tabResponse == null) {
            return tabResponse;
        }
        List<Tab> list = tabResponse.tab;
        cr3.e(list, "response.tab");
        List<Tab> N3 = N3(list);
        TabResponse.Builder newBuilder = tabResponse.newBuilder();
        if (ee1.c()) {
            List<Tab> list2 = tabResponse.tab;
            Object obj = null;
            if (list2 != null) {
                cr3.e(list2, "tab");
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    String str = ((Tab) next).action;
                    if (str != null) {
                        cr3.e(str, "action");
                        if (StringsKt__StringsKt.R(str, "search/web", false, 2, null)) {
                            obj = next;
                            break;
                        }
                    }
                }
                obj = (Tab) obj;
            }
            if (obj == null) {
                Bundle arguments = getArguments();
                String str2 = (arguments == null || (str2 = arguments.getString("q")) == null) ? "" : "";
                cr3.e(str2, "arguments?.getString(QUERY) ?: \"\"");
                N3.add(new Tab("Google", "intent://snaptubeapp.com/search/web?q=" + str2 + "#Intent;scheme=http;S.pos=youtube_search_manual;end", Boolean.FALSE));
            }
        }
        return newBuilder.tab(N3).build();
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        jf5 jf5Var;
        String string;
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        String str = "";
        String str2 = (arguments == null || (str2 = arguments.getString("q")) == null) ? "" : "";
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("phoenix.intent.extra.SEARCH_TYPE")) != null) {
            str = string;
        }
        this.J = str;
        this.H = "intent://snaptubeapp.com/search/movie?q=" + str2 + "#Intent;scheme=http;S.pos=youtube_search_manual;end";
        String string2 = GlobalConfig.getAppContext().getString(R.string.movie);
        String str3 = this.H;
        jf5 jf5Var2 = null;
        if (str3 == null) {
            cr3.w("movieAction");
            str3 = null;
        }
        this.I = new Tab(string2, str3, Boolean.valueOf(cr3.a(this.J, "search_movies")));
        FragmentActivity activity = getActivity();
        if (activity instanceof jf5) {
            jf5Var = (jf5) activity;
        } else {
            jf5Var = null;
        }
        WeakReference weakReference = new WeakReference(jf5Var);
        this.K = weakReference;
        cr3.c(weakReference);
        if (weakReference.get() == null) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof jf5) {
                jf5Var2 = (jf5) parentFragment;
            }
            this.K = new WeakReference(jf5Var2);
        }
        Y2(6);
        PagerSlidingTabStrip pagerSlidingTabStrip = this.f;
        pagerSlidingTabStrip.setExpandedTabSameTextSpacingStyle();
        pagerSlidingTabStrip.setUnderlineColor(0);
        pagerSlidingTabStrip.setUnderlineHeight(0);
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, o.ef5
    public boolean onBackPressed() {
        Fragment N2 = N2();
        ef5 ef5Var = null;
        if (N2 != null) {
            if (!(N2 instanceof y83)) {
                N2 = null;
            }
            y83 y83Var = (y83) N2;
            if (y83Var != null && y83Var.n2()) {
                this.g.setCurrentItem(0, true);
                return true;
            }
        }
        if (getParentFragment() instanceof ef5) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof ef5) {
                ef5Var = (ef5) parentFragment;
            }
            if (ef5Var == null || !ef5Var.onBackPressed()) {
                return false;
            }
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, androidx.viewpager.widget.ViewPager.i
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        Fragment Q2 = Q2(i);
        if ((Q2 instanceof xa3) && ((xa3) Q2).u1()) {
            a1();
        } else {
            d1();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment
    public void w3() {
        super.w3();
        com.snaptube.premium.minibar.c.d(com.snaptube.premium.minibar.c.a, getActivity(), 0.0f, 2, null);
    }
}
