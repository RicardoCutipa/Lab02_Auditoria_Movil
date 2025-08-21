package com.snaptube.premium.home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.viewpager.widget.ViewPager;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.fragment.AbstractMultiTabFragment;
import com.snaptube.mixed_list.fragment.ViewPagerMultiTabFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.youtube.YouTubeHomeFragment;
import com.snaptube.premium.fragment.youtube.YtbMusicFragment;
import com.snaptube.premium.home.SearchTabHomeFragment;
import com.snaptube.premium.subscription.SubscriptionFragment;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cd3;
import o.cr3;
import o.d1;
import o.dd8;
import o.ef5;
import o.el;
import o.i14;
import o.im6;
import o.j24;
import o.k93;
import o.mt8;
import o.mv2;
import o.nh4;
import o.of5;
import o.q18;
import o.qw7;
import o.rb7;
import o.rd5;
import o.rw7;
import o.tg8;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu0;
import o.vu2;
import o.yh;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0007J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0007J\u000f\u0010\u001e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\nJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010(J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020 0+H\u0016¢\u0006\u0004\b,\u0010\"J!\u00100\u001a\u00020\r2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b0\u00101J/\u00105\u001a\u00020\r2\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020&H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u0010\u0007J\u000f\u00108\u001a\u00020\rH\u0002¢\u0006\u0004\b8\u0010\u0007J\u000f\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010\u0007J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010:\u001a\u00020&H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\b2\u000e\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020>0=H\u0002¢\u0006\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010BR\u0016\u0010F\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020 0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010ER\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/snaptube/premium/home/SearchTabHomeFragment;", "Lcom/snaptube/mixed_list/fragment/ViewPagerMultiTabFragment;", "Lo/k93;", "Lo/cd3;", "Lo/of5;", "Lcom/snaptube/premium/home/a;", "<init>", "()V", "", "R2", "()I", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "V2", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "onViewStateRestored", "onDestroyView", "P2", "", "Lo/qw7;", "T2", "()Ljava/util/List;", "Lo/d1;", "L2", "()Lo/d1;", "", "F", "()Z", "onBackPressed", "P", "", "c2", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "args", "p1", "(Ljava/lang/String;Landroid/os/Bundle;)V", "delegates", "launchIndex", "recreateOldFragment", "X2", "(Ljava/util/List;IZ)V", "W3", "T3", "X3", "addDummy", "Q3", "(Z)Ljava/util/List;", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "clz", "R3", "(Ljava/lang/Class;)I", "I", "defaultTabPosition", "G", "Z", "isViewDestroyed", "H", "Ljava/util/List;", "tabs", "isDummyFragmentReplaced", "Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "J", "Lo/i14;", "S3", "()Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "viewModel", "K", "Ljava/lang/String;", "tabNameMore", "Landroidx/viewpager/widget/ViewPager$i;", "L", "Landroidx/viewpager/widget/ViewPager$i;", "onPageChangeListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSearchTabHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchTabHomeFragment.kt\ncom/snaptube/premium/home/SearchTabHomeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,325:1\n84#2,6:326\n8#3:332\n8#3:334\n1#4:333\n350#5,7:335\n350#5,7:342\n*S KotlinDebug\n*F\n+ 1 SearchTabHomeFragment.kt\ncom/snaptube/premium/home/SearchTabHomeFragment\n*L\n58#1:326,6\n150#1:332\n291#1:334\n321#1:335,7\n306#1:342,7\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchTabHomeFragment extends ViewPagerMultiTabFragment implements k93, cd3, of5, com.snaptube.premium.home.a {
    public int F;
    public boolean G;
    public boolean I;
    public String K;
    public List H = vu0.j();
    public final i14 J = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(YtbUserAccountViewModel.class), new tu2() { // from class: com.snaptube.premium.home.SearchTabHomeFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
            cr3.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new tu2() { // from class: com.snaptube.premium.home.SearchTabHomeFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });
    public final ViewPager.i L = new b();

    /* loaded from: classes4.dex */
    public static final class a extends rb7 {
        public a() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            Integer num;
            String str = AbstractMultiTabFragment.D;
            if (dVar != null) {
                num = Integer.valueOf(dVar.a);
            } else {
                num = null;
            }
            ProductionEnv.d(str, "monitorDummyFragmentReplaceEvent: splash ad " + num);
            SearchTabHomeFragment.this.X3();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ViewPager.l {
        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.l, androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            Fragment Q2;
            int R3 = SearchTabHomeFragment.this.R3(MoreFragment.class);
            if (R3 != -1 && i != R3 && (Q2 = SearchTabHomeFragment.this.Q2(R3)) != null) {
                if (!(Q2 instanceof MoreFragment)) {
                    Q2 = null;
                }
                MoreFragment moreFragment = (MoreFragment) Q2;
                if (moreFragment != null) {
                    moreFragment.S2();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public c(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public static final void U3(SearchTabHomeFragment searchTabHomeFragment) {
        cr3.f(searchTabHomeFragment, "this$0");
        searchTabHomeFragment.Y2(4);
    }

    public static final void V3(final SearchTabHomeFragment searchTabHomeFragment) {
        cr3.f(searchTabHomeFragment, "this$0");
        if (!FragmentKt.d(searchTabHomeFragment)) {
            return;
        }
        searchTabHomeFragment.S3().S().i(searchTabHomeFragment, new c(new vu2() { // from class: com.snaptube.premium.home.SearchTabHomeFragment$onCreate$1$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                if (num != null) {
                    SearchTabHomeFragment.this.W3();
                }
            }
        }));
    }

    public static final void Y3(SearchTabHomeFragment searchTabHomeFragment) {
        cr3.f(searchTabHomeFragment, "this$0");
        try {
            Result.a aVar = Result.Companion;
            if (!FragmentKt.d(searchTabHomeFragment)) {
                return;
            }
            Iterator it2 = searchTabHomeFragment.H.iterator();
            int i = 0;
            while (true) {
                if (it2.hasNext()) {
                    String d = ((qw7) it2.next()).d();
                    String str = searchTabHomeFragment.K;
                    if (str == null) {
                        cr3.w("tabNameMore");
                        str = null;
                    }
                    if (cr3.a(d, str)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0 && i < searchTabHomeFragment.H.size()) {
                View d2 = searchTabHomeFragment.h.a(i).d();
                if (d2 == null) {
                    return;
                }
                cr3.e(d2, "pagerAdapter.getTab(more…iew ?: return@postDelayed");
                d2.getLocationOnScreen(r3);
                int[] iArr = {iArr[0] + (d2.getWidth() / 2), iArr[1] + (d2.getHeight() / 2)};
                RxBus.d().g(1275, iArr);
            }
            Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Result.m508constructorimpl(kotlin.c.a(th));
        }
    }

    @Override // o.cd3
    public boolean F() {
        return this.G;
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public d1 L2() {
        return new rw7(requireContext(), getChildFragmentManager(), true);
    }

    @Override // o.of5
    public boolean P() {
        if (O2() == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("trigger_tag", "manual");
        dd8 dd8Var = dd8.a;
        W2(0, bundle);
        return true;
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment
    public int P2() {
        return this.F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List Q3(boolean z) {
        Bundle extras;
        Class cls;
        Class cls2;
        Bundle extras2;
        Class cls3;
        String string = getString(R.string.search);
        PagerSlidingTabStrip.f fVar = new PagerSlidingTabStrip.f(getString(R.string.search));
        im6 im6Var = im6.a;
        qw7 qw7Var = new qw7(string, fVar, SearchHomeFragment.class, im6Var.e().getExtras());
        int dimensionPixelSize = requireContext().getResources().getDimensionPixelSize(R.dimen.home_search_tab_height);
        Bundle bundle = null;
        if (z) {
            extras = null;
        } else {
            Intent i = im6Var.i(dimensionPixelSize);
            i.putExtra("url", el.a(i.getData()));
            extras = i.getExtras();
        }
        String string2 = getString(R.string.youtube);
        PagerSlidingTabStrip.f fVar2 = new PagerSlidingTabStrip.f(getString(R.string.youtube));
        Class cls4 = DummyFragment.class;
        if (z) {
            cls = cls4;
        } else {
            cls = YouTubeHomeFragment.class;
        }
        qw7 qw7Var2 = new qw7(string2, fVar2, cls, extras);
        String str = this.K;
        if (str == null) {
            cr3.w("tabNameMore");
            str = null;
        }
        String str2 = this.K;
        if (str2 == null) {
            cr3.w("tabNameMore");
            str2 = null;
        }
        PagerSlidingTabStrip.f fVar3 = new PagerSlidingTabStrip.f(str2);
        if (z) {
            cls2 = cls4;
        } else {
            cls2 = MoreFragment.class;
        }
        qw7 qw7Var3 = new qw7(str, fVar3, cls2, null);
        if (z) {
            extras2 = null;
        } else {
            String C2 = Config.C2();
            cr3.e(C2, "getYoutubeMusicChannelUrl()");
            Intent b2 = im6Var.b(dimensionPixelSize, C2);
            b2.putExtra("url", el.a(b2.getData()));
            extras2 = b2.getExtras();
        }
        String string3 = getString(R.string.audio);
        PagerSlidingTabStrip.f fVar4 = new PagerSlidingTabStrip.f(getString(R.string.audio));
        if (z) {
            cls3 = cls4;
        } else {
            cls3 = YtbMusicFragment.class;
        }
        List o2 = vu0.o(qw7Var, qw7Var2, new qw7(string3, fVar4, cls3, extras2), qw7Var3);
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        if (tg8.a(requireContext).d()) {
            if (!z) {
                bundle = im6Var.h(dimensionPixelSize).getExtras();
            }
            String string4 = getString(R.string.sub);
            PagerSlidingTabStrip.f fVar5 = new PagerSlidingTabStrip.f(getString(R.string.sub));
            Class cls5 = cls4;
            if (!z) {
                cls5 = SubscriptionFragment.class;
            }
            o2.add(new qw7(string4, fVar5, cls5, bundle));
        }
        this.H = o2;
        return o2;
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public int R2() {
        return R.layout.fragment_search_tab_home;
    }

    public final int R3(Class cls) {
        int i = 0;
        for (qw7 qw7Var : this.H) {
            if (!cr3.a(qw7Var.b(), cls)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final YtbUserAccountViewModel S3() {
        return (YtbUserAccountViewModel) this.J.getValue();
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment
    public List T2() {
        if (F()) {
            return new ArrayList();
        }
        return Q3(true);
    }

    public final void T3() {
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        nh4.a(viewLifecycleOwner, new c(new vu2() { // from class: com.snaptube.premium.home.SearchTabHomeFragment$monitorDummyFragmentReplaceEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                if (z) {
                    ProductionEnv.d(AbstractMultiTabFragment.D, "monitorDummyFragmentReplaceEvent: window focus");
                    SearchTabHomeFragment.this.X3();
                }
            }
        }));
        RxBus.d().c(1258).g(A2()).A0(1).W(yh.c()).v0(new a());
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public void V2() {
        PagerSlidingTabStrip pagerSlidingTabStrip;
        View view = getView();
        if (view != null) {
            pagerSlidingTabStrip = (PagerSlidingTabStrip) view.findViewById(R.id.tabs);
        } else {
            pagerSlidingTabStrip = null;
        }
        this.f = pagerSlidingTabStrip;
    }

    public final void W3() {
        X2(Q3(false), O2(), true);
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment
    public void X2(List list, int i, boolean z) {
        super.X2(list, i, z);
        q18.a.postDelayed(new Runnable() { // from class: o.d07
            @Override // java.lang.Runnable
            public final void run() {
                SearchTabHomeFragment.Y3(SearchTabHomeFragment.this);
            }
        }, 300L);
    }

    public final void X3() {
        if (this.I) {
            return;
        }
        this.I = true;
        X2(Q3(false), O2(), false);
    }

    @Override // o.cd3
    public List c2() {
        return this.H;
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        q18.a.post(new Runnable() { // from class: o.e07
            @Override // java.lang.Runnable
            public final void run() {
                SearchTabHomeFragment.U3(SearchTabHomeFragment.this);
            }
        });
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, o.ef5
    public boolean onBackPressed() {
        ef5 ef5Var;
        boolean z;
        Fragment Q2 = Q2(O2());
        if (Q2 instanceof ef5) {
            ef5Var = (ef5) Q2;
        } else {
            ef5Var = null;
        }
        if (ef5Var != null) {
            z = ef5Var.onBackPressed();
        } else {
            z = false;
        }
        if (!z && O2() != 0) {
            W2(0, null);
            return true;
        }
        return z;
    }

    @Override // com.snaptube.mixed_list.fragment.ViewPagerMultiTabFragment, com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("url", null);
        }
        String string = getString(R.string.more);
        cr3.e(string, "getString(com.wandoujia.base.R.string.more)");
        this.K = string;
        q18.a.post(new Runnable() { // from class: o.c07
            @Override // java.lang.Runnable
            public final void run() {
                SearchTabHomeFragment.V3(SearchTabHomeFragment.this);
            }
        });
        Z2(this.L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ActionBar supportActionBar;
        cr3.f(menu, "menu");
        cr3.f(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!(activity instanceof AppCompatActivity)) {
                activity = null;
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            if (appCompatActivity != null && (supportActionBar = appCompatActivity.getSupportActionBar()) != null) {
                supportActionBar.hide();
            }
        }
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.F = O2();
        this.G = true;
    }

    @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment, com.snaptube.premium.fragment.TabHostFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        T3();
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        this.F = 0;
        this.G = false;
    }

    @Override // com.snaptube.premium.home.a
    public void p1(String str, Bundle bundle) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        switch (str.hashCode()) {
            case 202936808:
                if (str.equals("/download/sub")) {
                    Context requireContext = requireContext();
                    cr3.e(requireContext, "requireContext()");
                    if (tg8.a(requireContext).d()) {
                        W2(R3(SubscriptionFragment.class), bundle);
                        return;
                    }
                    return;
                }
                return;
            case 1743222733:
                if (str.equals("/download/music")) {
                    W2(R3(YtbMusicFragment.class), bundle);
                    return;
                }
                return;
            case 1995889837:
                if (str.equals("/download/more")) {
                    int R3 = R3(MoreFragment.class);
                    W2(R3, bundle);
                    Fragment Q2 = Q2(R3);
                    if (Q2 != null) {
                        if (!(Q2 instanceof MoreFragment)) {
                            Q2 = null;
                        }
                        MoreFragment moreFragment = (MoreFragment) Q2;
                        if (moreFragment != null) {
                            moreFragment.T2(bundle);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2090330827:
                if (str.equals("/download/youtube")) {
                    W2(R3(YouTubeHomeFragment.class), bundle);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
