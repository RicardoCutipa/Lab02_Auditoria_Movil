package com.snaptube.search.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.premium.R;
import com.snaptube.premium.fragment.GCSWebViewFragment;
import com.snaptube.search.view.SearchLoginGuideFragment;
import com.snaptube.search.view.SocialLoginPopupFragment;
import com.snaptube.util.ViewExtKt;
import com.tobiasrohloff.view.FixedNestedScrollWebView;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i14;
import o.jk1;
import o.nf1;
import o.nh7;
import o.ph7;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0006H\u0014¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0006H\u0014¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J\u0019\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00108\u001a\u0004\u0018\u0001038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001d\u0010;\u001a\u0004\u0018\u00010\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b:\u0010$R\u001b\u0010?\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00105\u001a\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/snaptube/search/view/SearchLoginGuideFragment;", "Lcom/snaptube/premium/fragment/GCSWebViewFragment;", "<init>", "()V", "", "iconRes", "Lo/dd8;", "y3", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "R2", "()I", "Ljava/lang/Class;", "S2", "()Ljava/lang/Class;", "i3", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "I2", "(Landroid/view/View;)V", "", "isVisibleToUser", "setUserVisibleHint", "(Z)V", "", "j3", "()Ljava/lang/String;", "a3", "Z2", "Y2", "onDestroyView", "B3", "z3", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "x3", "(Landroid/view/View$OnClickListener;)V", "Lcom/snaptube/search/view/SearchSiteLoginGuideView;", "v", "Lcom/snaptube/search/view/SearchSiteLoginGuideView;", "loginGuide", "Lo/nh7;", "w", "Lo/i14;", "w3", "()Lo/nh7;", "socialSite", SnapAdConstants.KEY_X, "u3", "query", SnapAdConstants.KEY_Y, "v3", "()Z", "showLoginGuide", "z", "Z", "isLoadError", "A", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSearchLoginGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchLoginGuideFragment.kt\ncom/snaptube/search/view/SearchLoginGuideFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,154:1\n283#2,2:155\n283#2,2:157\n*S KotlinDebug\n*F\n+ 1 SearchLoginGuideFragment.kt\ncom/snaptube/search/view/SearchLoginGuideFragment\n*L\n123#1:155,2\n132#1:157,2\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchLoginGuideFragment extends GCSWebViewFragment {
    public static final a A = new a(null);
    public SearchSiteLoginGuideView v;
    public final i14 w = kotlin.b.b(new tu2() { // from class: com.snaptube.search.view.SearchLoginGuideFragment$socialSite$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final nh7 invoke() {
            String string;
            Bundle arguments = SearchLoginGuideFragment.this.getArguments();
            if (arguments == null || (string = arguments.getString("search_site")) == null) {
                return null;
            }
            return nh7.g.b(string);
        }
    });
    public final i14 x = kotlin.b.b(new tu2() { // from class: com.snaptube.search.view.SearchLoginGuideFragment$query$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final String invoke() {
            Bundle arguments = SearchLoginGuideFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getString("phoenix.intent.extra.SEARCH_QUERY");
            }
            return null;
        }
    });
    public final i14 y = kotlin.b.b(new tu2() { // from class: com.snaptube.search.view.SearchLoginGuideFragment$showLoginGuide$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            Bundle arguments = SearchLoginGuideFragment.this.getArguments();
            return Boolean.valueOf(arguments != null ? arguments.getBoolean("extra_show_login_guide", true) : true);
        }
    });
    public boolean z;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void A3(SearchLoginGuideFragment searchLoginGuideFragment, View view) {
        String str;
        cr3.f(searchLoginGuideFragment, "this$0");
        SocialLoginPopupFragment.a aVar = SocialLoginPopupFragment.A;
        FragmentManager childFragmentManager = searchLoginGuideFragment.getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        SocialLoginPopupFragment.a.c(aVar, childFragmentManager, searchLoginGuideFragment.getArguments(), false, null, 12, null);
        ph7 ph7Var = ph7.a;
        nh7 w3 = searchLoginGuideFragment.w3();
        if (w3 != null) {
            str = w3.b();
        } else {
            str = null;
        }
        ph7Var.b("Click", "search_login_bar", str);
    }

    private final String u3() {
        return (String) this.x.getValue();
    }

    private final nh7 w3() {
        return (nh7) this.w.getValue();
    }

    private final void y3(int i) {
        SearchSiteLoginGuideView searchSiteLoginGuideView = this.v;
        if (searchSiteLoginGuideView != null) {
            searchSiteLoginGuideView.setLoginIcon(i);
        }
    }

    public final void B3() {
        String str;
        String u3 = u3();
        nh7 w3 = w3();
        if (w3 != null) {
            str = w3.f();
        } else {
            str = null;
        }
        this.f436o = u3 + " " + str;
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        z3();
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment
    public int R2() {
        return R.layout.fragment_search_login_guide;
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment
    public Class S2() {
        return FixedNestedScrollWebView.class;
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment
    public void Y2() {
        super.Y2();
        if (v3()) {
            SearchSiteLoginGuideView searchSiteLoginGuideView = this.v;
            if (searchSiteLoginGuideView != null) {
                searchSiteLoginGuideView.setVisibility(4);
            }
        } else {
            SearchSiteLoginGuideView searchSiteLoginGuideView2 = this.v;
            if (searchSiteLoginGuideView2 != null) {
                ViewExtKt.g(searchSiteLoginGuideView2, false);
            }
        }
        this.z = true;
    }

    @Override // com.snaptube.premium.fragment.GCSWebViewFragment, com.snaptube.premium.fragment.BaseWebViewFragment
    public void Z2() {
        super.Z2();
        if (this.z) {
            return;
        }
        if (v3()) {
            SearchSiteLoginGuideView searchSiteLoginGuideView = this.v;
            if (searchSiteLoginGuideView != null) {
                searchSiteLoginGuideView.setVisibility(0);
                return;
            }
            return;
        }
        SearchSiteLoginGuideView searchSiteLoginGuideView2 = this.v;
        if (searchSiteLoginGuideView2 != null) {
            ViewExtKt.g(searchSiteLoginGuideView2, false);
        }
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment
    public void a3() {
        this.z = false;
    }

    @Override // com.snaptube.premium.fragment.GCSWebViewFragment
    public int i3() {
        int i;
        SearchSiteLoginGuideView searchSiteLoginGuideView = this.v;
        if (searchSiteLoginGuideView != null) {
            i = searchSiteLoginGuideView.getHeight();
        } else {
            i = 0;
        }
        return i + jk1.b(getContext(), 16);
    }

    @Override // com.snaptube.premium.fragment.GCSWebViewFragment
    public String j3() {
        String d;
        nh7 w3 = w3();
        if (w3 == null || (d = w3.d()) == null) {
            return "";
        }
        return d;
    }

    @Override // com.snaptube.premium.fragment.GCSWebViewFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        B3();
    }

    @Override // com.snaptube.premium.fragment.GCSWebViewFragment, com.snaptube.premium.fragment.BaseWebViewFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        SearchSiteLoginGuideView searchSiteLoginGuideView;
        cr3.f(layoutInflater, "inflater");
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (onCreateView != null) {
            searchSiteLoginGuideView = (SearchSiteLoginGuideView) onCreateView.findViewById(R.id.login_guide);
        } else {
            searchSiteLoginGuideView = null;
        }
        this.v = searchSiteLoginGuideView;
        return onCreateView;
    }

    @Override // com.snaptube.premium.fragment.BaseWebViewFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.v = null;
        super.onDestroyView();
    }

    @Override // com.snaptube.premium.fragment.GCSWebViewFragment, com.snaptube.premium.fragment.BaseWebViewFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        super.onResume();
        ph7 ph7Var = ph7.a;
        nh7 w3 = w3();
        if (w3 != null) {
            str = w3.b();
        } else {
            str = null;
        }
        ph7Var.b("Exposure", "search_login_bar", str);
    }

    @Override // com.snaptube.premium.fragment.GCSWebViewFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        String str;
        super.setUserVisibleHint(z);
        if (isAdded() && z) {
            ph7 ph7Var = ph7.a;
            nh7 w3 = w3();
            if (w3 != null) {
                str = w3.b();
            } else {
                str = null;
            }
            ph7Var.b("Exposure", "search_login_bar", str);
        }
    }

    public final boolean v3() {
        return ((Boolean) this.y.getValue()).booleanValue();
    }

    public final void x3(View.OnClickListener onClickListener) {
        SearchSiteLoginGuideView searchSiteLoginGuideView = this.v;
        if (searchSiteLoginGuideView != null) {
            cr3.c(onClickListener);
            searchSiteLoginGuideView.setOnLoginClick(onClickListener);
        }
    }

    public final void z3() {
        nh7 w3 = w3();
        if (w3 != null) {
            y3(w3.e());
        }
        x3(new View.OnClickListener() { // from class: o.qy6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchLoginGuideFragment.A3(SearchLoginGuideFragment.this, view);
            }
        });
    }
}
