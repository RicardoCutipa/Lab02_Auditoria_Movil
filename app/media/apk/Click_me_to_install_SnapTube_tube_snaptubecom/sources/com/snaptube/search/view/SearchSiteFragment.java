package com.snaptube.search.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.search.view.SearchSocialBaseFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.i14;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nh7;
import o.rd5;
import o.tu2;
import o.tz6;
import o.uv2;
import o.ve6;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010#\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010,\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0012¨\u0006/"}, d2 = {"Lcom/snaptube/search/view/SearchSiteFragment;", "Lcom/snaptube/base/BaseFragment;", "Lcom/snaptube/search/view/SearchSocialBaseFragment$a;", "<init>", "()V", "", "F2", "()I", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "I2", "(Landroid/view/View;)V", "q1", "onResume", "", "isVisibleToUser", "setUserVisibleHint", "(Z)V", "isSiteLogin", "refresh", "O2", "(Ljava/lang/Boolean;Z)V", "T2", "(Ljava/lang/Boolean;)V", "Lo/tz6;", f.c, "Lo/i14;", "S2", "()Lo/tz6;", "viewModel", "Lo/nh7;", "g", "R2", "()Lo/nh7;", "socialSite", h.a, "I", "reloadCount", "i", "Z", "Q2", "()Z", "U2", "guideUserCheck", "j", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSearchSiteFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchSiteFragment.kt\ncom/snaptube/search/view/SearchSiteFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n84#2,6:121\n8#3:127\n1855#4,2:128\n*S KotlinDebug\n*F\n+ 1 SearchSiteFragment.kt\ncom/snaptube/search/view/SearchSiteFragment\n*L\n22#1:121,6\n76#1:127\n106#1:128,2\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchSiteFragment extends BaseFragment implements SearchSocialBaseFragment.a {
    public static final a j = new a(null);
    public final i14 f = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(tz6.class), new tu2() { // from class: com.snaptube.search.view.SearchSiteFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.search.view.SearchSiteFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 g = kotlin.b.b(new tu2() { // from class: com.snaptube.search.view.SearchSiteFragment$socialSite$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final nh7 invoke() {
            String string;
            Bundle arguments = SearchSiteFragment.this.getArguments();
            if (arguments == null || (string = arguments.getString("search_site")) == null) {
                return null;
            }
            return nh7.g.b(string);
        }
    });
    public int h;
    public boolean i;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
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

    public static /* synthetic */ void P2(SearchSiteFragment searchSiteFragment, Boolean bool, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            nh7 R2 = searchSiteFragment.R2();
            if (R2 != null) {
                bool = Boolean.valueOf(R2.g());
            } else {
                bool = null;
            }
        }
        if ((i & 2) != 0) {
            z = false;
        }
        searchSiteFragment.O2(bool, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nh7 R2() {
        return (nh7) this.g.getValue();
    }

    @Override // com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_search_site;
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        S2().s().i(this, new b(new vu2() { // from class: com.snaptube.search.view.SearchSiteFragment$initViews$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Pair) obj);
                return dd8.a;
            }

            public final void invoke(Pair<String, Boolean> pair) {
                nh7 R2;
                nh7 R22;
                int i;
                R2 = SearchSiteFragment.this.R2();
                if (R2 == null) {
                    return;
                }
                String first = pair.getFirst();
                R22 = SearchSiteFragment.this.R2();
                if (cr3.a(first, R22 != null ? R22.b() : null)) {
                    i = SearchSiteFragment.this.h;
                    if (i < 2) {
                        SearchSiteFragment.this.O2(pair.getSecond(), pair.getSecond().booleanValue());
                    }
                }
            }
        }));
    }

    public final void O2(Boolean bool, boolean z) {
        Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag("SearchSiteFragment");
        Boolean bool2 = Boolean.TRUE;
        boolean a2 = cr3.a(bool, bool2);
        if (findFragmentByTag == null) {
            T2(Boolean.valueOf(a2));
        } else if (this.h < 2) {
            nh7 R2 = R2();
            if (R2 == null || R2.h()) {
                boolean z2 = findFragmentByTag instanceof SearchLoginGuideFragment;
                if (z2 && a2) {
                    T2(bool2);
                } else if (!z2 && !a2) {
                    T2(Boolean.FALSE);
                } else if (z) {
                    if (!(findFragmentByTag instanceof MixedListFragment)) {
                        findFragmentByTag = null;
                    }
                    MixedListFragment mixedListFragment = (MixedListFragment) findFragmentByTag;
                    if (mixedListFragment != null) {
                        mixedListFragment.E0();
                    }
                }
            }
        }
    }

    public final boolean Q2() {
        return this.i;
    }

    public final tz6 S2() {
        return (tz6) this.f.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
        if (r2.h() == true) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T2(java.lang.Boolean r5) {
        /*
            r4 = this;
            o.nh7 r0 = r4.R2()
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.d()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            o.nh7 r2 = r4.R2()
            if (r2 == 0) goto L1b
            boolean r1 = r2.g()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "updateFragment: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = " == "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            java.lang.String r1 = "SearchSiteFragment"
            com.snaptube.util.ProductionEnv.d(r1, r0)
            o.nh7 r0 = r4.R2()
            if (r0 == 0) goto L85
            androidx.fragment.app.Fragment r5 = o.oh7.a(r0, r5)
            if (r5 == 0) goto L85
            boolean r0 = r5 instanceof com.snaptube.search.view.SearchLoginGuideFragment
            if (r0 == 0) goto L6c
            android.os.Bundle r0 = new android.os.Bundle
            android.os.Bundle r2 = r4.getArguments()
            r0.<init>(r2)
            int r2 = r4.h
            r3 = 2
            if (r2 >= r3) goto L65
            o.nh7 r2 = r4.R2()
            if (r2 == 0) goto L65
            boolean r2 = r2.h()
            r3 = 1
            if (r2 != r3) goto L65
            goto L66
        L65:
            r3 = 0
        L66:
            java.lang.String r2 = "extra_show_login_guide"
            r0.putBoolean(r2, r3)
            goto L70
        L6c:
            android.os.Bundle r0 = r4.getArguments()
        L70:
            r5.setArguments(r0)
            androidx.fragment.app.FragmentManager r0 = r4.getChildFragmentManager()
            androidx.fragment.app.FragmentTransaction r0 = r0.beginTransaction()
            r2 = 2131298512(0x7f0908d0, float:1.8215E38)
            androidx.fragment.app.FragmentTransaction r5 = r0.replace(r2, r5, r1)
            r5.commitAllowingStateLoss()
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.view.SearchSiteFragment.T2(java.lang.Boolean):void");
    }

    public final void U2(boolean z) {
        this.i = z;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getChildFragmentManager().findFragmentByTag("SearchSiteFragment") != null) {
            P2(this, null, false, 3, null);
        }
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment.a
    public void q1() {
        SearchSocialBaseFragment.a.C0454a.a(this);
        int i = this.h + 1;
        this.h = i;
        if (i >= 2) {
            T2(Boolean.FALSE);
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (isAdded()) {
            List<Fragment> fragments = getChildFragmentManager().getFragments();
            cr3.e(fragments, "childFragmentManager.fragments");
            for (Fragment fragment : fragments) {
                fragment.setUserVisibleHint(z);
            }
            if (z && fragments.isEmpty()) {
                P2(this, null, false, 3, null);
            }
        }
    }
}
