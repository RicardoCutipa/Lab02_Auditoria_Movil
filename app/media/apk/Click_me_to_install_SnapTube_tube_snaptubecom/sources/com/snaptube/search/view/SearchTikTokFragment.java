package com.snaptube.search.view;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.recyclerview.ExposureGridLayoutManager;
import com.snaptube.premium.R;
import com.snaptube.premium.log.NonFatalConsts;
import com.snaptube.premium.mixed_list.view.card.TikTokContentViewHolder;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.view.SocialLoginPopupFragment;
import com.snaptube.search.viewmodel.SearchTikTokViewModel;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ax0;
import o.cr3;
import o.hm6;
import o.i14;
import o.mt8;
import o.nt8;
import o.t28;
import o.tu2;
import o.ve6;
import o.w32;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/snaptube/search/view/SearchTikTokFragment;", "Lcom/snaptube/search/view/SearchSocialBaseFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/wandoujia/em/common/protomodel/Card;", "card", "", "D5", "(Lcom/wandoujia/em/common/protomodel/Card;)Z", "C4", "()Z", "useCache", "", "direction", "Lrx/c;", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "S4", "(ZI)Lrx/c;", "Landroid/content/Context;", "context", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "U3", "(Landroid/content/Context;)Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "Lo/hm6;", "W3", "(Landroid/content/Context;)Lo/hm6;", "", "e", "Z3", "(Ljava/lang/Throwable;)V", "Lcom/snaptube/search/viewmodel/SearchTikTokViewModel;", "y0", "Lo/i14;", "H5", "()Lcom/snaptube/search/viewmodel/SearchTikTokViewModel;", "viewModel", "z0", "I", "spanCount", "Lo/ax0;", "A0", "Lo/ax0;", "commonViewHolderFactory", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSearchTikTokFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchTikTokFragment.kt\ncom/snaptube/search/view/SearchTikTokFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,85:1\n56#2,10:86\n*S KotlinDebug\n*F\n+ 1 SearchTikTokFragment.kt\ncom/snaptube/search/view/SearchTikTokFragment\n*L\n33#1:86,10\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchTikTokFragment extends SearchSocialBaseFragment {
    public ax0 A0;
    public final i14 y0;
    public final int z0;

    /* loaded from: classes4.dex */
    public static final class a extends GridLayoutManager.c {
        public final /* synthetic */ ExposureGridLayoutManager b;

        public a(ExposureGridLayoutManager exposureGridLayoutManager) {
            this.b = exposureGridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            if (SearchTikTokFragment.this.w.getItemViewType(i) == 2048) {
                return 1;
            }
            return this.b.getSpanCount();
        }
    }

    public SearchTikTokFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.search.view.SearchTikTokFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.y0 = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(SearchTikTokViewModel.class), new tu2() { // from class: com.snaptube.search.view.SearchTikTokFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.search.view.SearchTikTokFragment$special$$inlined$viewModels$default$3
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
        this.z0 = 2;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment
    public boolean D5(Card card) {
        cr3.f(card, "card");
        Integer num = card.cardId;
        if (num != null && num.intValue() == 2047) {
            return true;
        }
        return false;
    }

    public final SearchTikTokViewModel H5() {
        return (SearchTikTokViewModel) this.y0.getValue();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        return H5().X(B5(), this.U);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        ExposureGridLayoutManager exposureGridLayoutManager = new ExposureGridLayoutManager(context, this.z0);
        exposureGridLayoutManager.setSpanSizeLookup(new a(exposureGridLayoutManager));
        return exposureGridLayoutManager;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new w32.b().d(new ax0(context, this)).e(this).b(2047, R.layout.card_search_channel_new, t28.class).b(2048, R.layout.card_search_tiktok_shorts_item, TikTokContentViewHolder.class).a();
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        super.Z3(th);
        if ((th instanceof SearchException) && ((SearchException) th).getError() == SearchError.NO_LOGIN_ERROR) {
            SocialLoginPopupFragment.a aVar = SocialLoginPopupFragment.A;
            FragmentManager childFragmentManager = getChildFragmentManager();
            cr3.e(childFragmentManager, "childFragmentManager");
            SocialLoginPopupFragment.a.c(aVar, childFragmentManager, getArguments(), false, null, 12, null);
        }
        if (!NonFatalConsts.d(th)) {
            ProductionEnv.logException("HotQueryException", th);
        }
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        this.A0 = new ax0(getContext(), this);
        SearchTikTokViewModel H5 = H5();
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("query_from");
        } else {
            str = null;
        }
        H5.b0(str);
    }
}
