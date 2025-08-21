package com.snaptube.search.view;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.snaptube.premium.R;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.api.facebook.FacebookSessionStore;
import com.snaptube.search.view.SocialLoginPopupFragment;
import com.snaptube.search.view.viewholder.SearchFacebookPostViewHolder;
import com.snaptube.search.viewmodel.SearchFacebookViewModel;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ax0;
import o.ax6;
import o.cr3;
import o.hm6;
import o.i14;
import o.mt8;
import o.nt8;
import o.tu2;
import o.ve6;
import o.w32;
import o.zw6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001c\u001a\u00020\u00062\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u0003J\u0019\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/snaptube/search/view/SearchFacebookFragment;", "Lcom/snaptube/search/view/SearchSocialBaseFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "", "e", "Z3", "(Ljava/lang/Throwable;)V", "", "C4", "()Z", "useCache", "", "direction", "Lrx/c;", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "S4", "(ZI)Lrx/c;", "", "Lcom/wandoujia/em/common/protomodel/Card;", "cards", "hasNext", "swap", "X3", "(Ljava/util/List;ZZI)V", "d3", "page", "V4", "(Lcom/wandoujia/em/common/protomodel/ListPageResponse;)Z", "Landroid/content/Context;", "context", "Lo/hm6;", "W3", "(Landroid/content/Context;)Lo/hm6;", "card", "D5", "(Lcom/wandoujia/em/common/protomodel/Card;)Z", "Lcom/snaptube/search/viewmodel/SearchFacebookViewModel;", "y0", "Lo/i14;", "G5", "()Lcom/snaptube/search/viewmodel/SearchFacebookViewModel;", "viewModel", "z0", "Ljava/lang/Boolean;", "hasNextPage", "", "A0", "Ljava/lang/String;", "queryFrom", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSearchFacebookFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFacebookFragment.kt\ncom/snaptube/search/view/SearchFacebookFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,113:1\n56#2,10:114\n8#3:124\n*S KotlinDebug\n*F\n+ 1 SearchFacebookFragment.kt\ncom/snaptube/search/view/SearchFacebookFragment\n*L\n30#1:114,10\n82#1:124\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchFacebookFragment extends SearchSocialBaseFragment {
    public String A0;
    public final i14 y0;
    public Boolean z0;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SearchError.values().length];
            try {
                iArr[SearchError.LOGIN_DTSG_EXPIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SearchError.LOGIN_ACCOUNT_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public SearchFacebookFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.search.view.SearchFacebookFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.y0 = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(SearchFacebookViewModel.class), new tu2() { // from class: com.snaptube.search.view.SearchFacebookFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = ((nt8) tu2.this.invoke()).getViewModelStore();
                cr3.e(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.search.view.SearchFacebookFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                d dVar = invoke instanceof d ? (d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment
    public boolean D5(Card card) {
        cr3.f(card, "card");
        Integer num = card.cardId;
        if (num != null && num.intValue() == 2049) {
            return true;
        }
        return false;
    }

    public final SearchFacebookViewModel G5() {
        return (SearchFacebookViewModel) this.y0.getValue();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        return G5().V(B5(), this.U);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public boolean V4(ListPageResponse listPageResponse) {
        Map<String, Object> map;
        Object obj;
        Boolean bool = null;
        if (listPageResponse != null && (map = listPageResponse.recommendExtras) != null && (obj = map.get("has_next_page")) != null) {
            if (obj instanceof Boolean) {
                bool = obj;
            }
            bool = bool;
        }
        this.z0 = bool;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new w32.b().d(new ax0(context, this)).e(this).b(2049, R.layout.card_search_hero, zw6.class).b(2050, R.layout.card_search_facebook_post, SearchFacebookPostViewHolder.class).b(2051, R.layout.card_search_facebook_post, ax6.class).a();
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        d3();
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        int i;
        super.Z3(th);
        if (th instanceof SearchException) {
            SearchError error = ((SearchException) th).getError();
            if (error == null) {
                i = -1;
            } else {
                i = a.a[error.ordinal()];
            }
            if (i != 1) {
                if (i == 2 && z5() && isVisible()) {
                    SocialLoginPopupFragment.a aVar = SocialLoginPopupFragment.A;
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    cr3.e(childFragmentManager, "childFragmentManager");
                    SocialLoginPopupFragment.a.c(aVar, childFragmentManager, getArguments(), false, null, 12, null);
                    return;
                }
                return;
            }
            FacebookSessionStore.a.d();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void d3() {
        if (cr3.a(this.z0, Boolean.TRUE)) {
            super.d3();
        }
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("query_from");
        } else {
            str = null;
        }
        this.A0 = str;
    }
}
