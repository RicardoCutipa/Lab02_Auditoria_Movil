package com.snaptube.search.view;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.snaptube.ktx.FlowKt;
import com.snaptube.premium.R;
import com.snaptube.search.view.SocialLoginPopupFragment;
import com.snaptube.search.viewmodel.InsSearchViewModel;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ax0;
import o.cr3;
import o.dd8;
import o.hm6;
import o.i14;
import o.mo2;
import o.mt8;
import o.nn1;
import o.nt8;
import o.ny6;
import o.oy6;
import o.tu2;
import o.ve6;
import o.vu2;
import o.vv7;
import o.w32;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010$\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/snaptube/search/view/InsSearchFragment;", "Lcom/snaptube/search/view/SearchSocialBaseFragment;", "<init>", "()V", "", "useCache", "", "direction", "Lo/dd8;", "e5", "(ZI)V", "", "e", "Z3", "(Ljava/lang/Throwable;)V", "C4", "()Z", "Landroid/content/Context;", "context", "Lo/hm6;", "W3", "(Landroid/content/Context;)Lo/hm6;", "Lcom/wandoujia/em/common/protomodel/Card;", "card", "D5", "(Lcom/wandoujia/em/common/protomodel/Card;)Z", "Lcom/snaptube/search/viewmodel/InsSearchViewModel;", "y0", "Lo/i14;", "H5", "()Lcom/snaptube/search/viewmodel/InsSearchViewModel;", "viewModel", "value", "G5", "I5", "(Z)V", "guideUserCheck", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nInsSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsSearchFragment.kt\ncom/snaptube/search/view/InsSearchFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,85:1\n56#2,10:86\n8#3:96\n8#3:97\n*S KotlinDebug\n*F\n+ 1 InsSearchFragment.kt\ncom/snaptube/search/view/InsSearchFragment\n*L\n29#1:86,10\n31#1:96\n33#1:97\n*E\n"})
/* loaded from: classes4.dex */
public final class InsSearchFragment extends SearchSocialBaseFragment {
    public final i14 y0;

    public InsSearchFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.search.view.InsSearchFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.y0 = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(InsSearchViewModel.class), new tu2() { // from class: com.snaptube.search.view.InsSearchFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.search.view.InsSearchFragment$special$$inlined$viewModels$default$3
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

    private final boolean G5() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof SearchSiteFragment)) {
                parentFragment = null;
            }
            SearchSiteFragment searchSiteFragment = (SearchSiteFragment) parentFragment;
            if (searchSiteFragment != null) {
                return searchSiteFragment.Q2();
            }
        }
        return false;
    }

    private final void I5(boolean z) {
        Fragment parentFragment = getParentFragment();
        SearchSiteFragment searchSiteFragment = null;
        if (parentFragment != null) {
            if (!(parentFragment instanceof SearchSiteFragment)) {
                parentFragment = null;
            }
            searchSiteFragment = (SearchSiteFragment) parentFragment;
        }
        if (searchSiteFragment != null) {
            searchSiteFragment.U2(z);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment
    public boolean D5(Card card) {
        cr3.f(card, "card");
        Integer num = card.cardId;
        if (num != null && num.intValue() == 2045) {
            return true;
        }
        return false;
    }

    public final InsSearchViewModel H5() {
        return (InsSearchViewModel) this.y0.getValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new w32.b().d(new ax0(context, this)).e(this).b(2045, R.layout.card_search_ins_user, oy6.class).b(2046, R.layout.card_search_ins_hashtag, ny6.class).a();
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        super.Z3(th);
        if (th instanceof HttpException) {
            HttpException httpException = (HttpException) th;
            if ((httpException.code() == 400 || httpException.code() == 401) && z5() && !G5() && isVisible()) {
                SocialLoginPopupFragment.a aVar = SocialLoginPopupFragment.A;
                FragmentManager childFragmentManager = getChildFragmentManager();
                cr3.e(childFragmentManager, "childFragmentManager");
                SocialLoginPopupFragment.a.c(aVar, childFragmentManager, getArguments(), false, null, 12, null);
                I5(true);
            }
        }
    }

    @Override // com.snaptube.search.view.SearchSocialBaseFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void e5(boolean z, int i) {
        Bundle arguments;
        String string;
        if (vv7.U(getContext()) && (arguments = getArguments()) != null && (string = arguments.getString("phoenix.intent.extra.SEARCH_QUERY")) != null) {
            E5();
            FlowKt.b(mo2.I(H5().S(string), nn1.b()), this, new vu2() { // from class: com.snaptube.search.view.InsSearchFragment$sendReq$1$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull Throwable th) {
                    cr3.f(th, "e");
                    InsSearchFragment.this.Z3(th);
                }
            }, new vu2() { // from class: com.snaptube.search.view.InsSearchFragment$sendReq$1$2
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ListPageResponse) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull ListPageResponse listPageResponse) {
                    cr3.f(listPageResponse, "res");
                    InsSearchFragment.this.X3(listPageResponse.card, false, true, 0);
                    InsSearchFragment.this.g5(null);
                }
            });
        }
    }
}
