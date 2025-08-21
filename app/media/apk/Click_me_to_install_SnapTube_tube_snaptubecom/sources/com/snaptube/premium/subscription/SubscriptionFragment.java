package com.snaptube.premium.subscription;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.fragment.youtube.YtbListExpandFragment;
import com.snaptube.premium.subscription.SubscriptionFragment;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.util.DeviceUtil;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.bo6;
import o.cb3;
import o.cr3;
import o.dd8;
import o.ei0;
import o.i14;
import o.jv2;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nf3;
import o.qr7;
import o.qu2;
import o.rd5;
import o.ta4;
import o.tu2;
import o.um6;
import o.uu0;
import o.uv2;
import o.ve6;
import o.vu2;
import o.w3;
import org.jetbrains.annotations.NotNull;
import rx.c;
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u000eH\u0014¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u000e*\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004R\u0016\u0010)\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001c\u00108\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/snaptube/premium/subscription/SubscriptionFragment;", "Lcom/snaptube/premium/fragment/youtube/YtbListExpandFragment;", "Lo/cb3;", "<init>", "()V", "Lo/dd8;", "t4", "M5", "T0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "useCache", "", "direction", "Lrx/c;", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "S4", "(ZI)Lrx/c;", "Landroid/view/View;", "backToTopButton", "L4", "(Landroid/view/View;)V", "g", "L1", "y3", "()Z", "f4", "c3", "x4", "Lcom/wandoujia/em/common/protomodel/Card;", "D5", "()Lcom/wandoujia/em/common/protomodel/Card;", "I5", "(Lcom/wandoujia/em/common/protomodel/ListPageResponse;)Z", "J5", "v0", "Z", "isFirstLoadData", "w0", "isNeedRefresh", "Lo/qr7;", "x0", "Lo/qr7;", "subscriptor", "Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "y0", "Lo/i14;", "F5", "()Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "accountViewModel", "H5", "()Lrx/c;", "topSubscriptionAuthors", "z0", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSubscriptionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionFragment.kt\ncom/snaptube/premium/subscription/SubscriptionFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,209:1\n84#2,6:210\n*S KotlinDebug\n*F\n+ 1 SubscriptionFragment.kt\ncom/snaptube/premium/subscription/SubscriptionFragment\n*L\n44#1:210,6\n*E\n"})
/* loaded from: classes4.dex */
public final class SubscriptionFragment extends YtbListExpandFragment implements cb3 {
    public static final a z0 = new a(null);
    public boolean w0;
    public qr7 x0;
    public boolean v0 = true;
    public final i14 y0 = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(YtbUserAccountViewModel.class), new tu2() { // from class: com.snaptube.premium.subscription.SubscriptionFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.subscription.SubscriptionFragment$special$$inlined$activityViewModels$default$2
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

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("auto_load_when_create", false);
            bundle.putBoolean("show_list_divider", false);
            return bundle;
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

    public static final Bundle E5() {
        return z0.a();
    }

    private final YtbUserAccountViewModel F5() {
        return (YtbUserAccountViewModel) this.y0.getValue();
    }

    public static final ListPageResponse G5(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return (ListPageResponse) jv2Var.invoke(obj, obj2);
    }

    public static final void K5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void L5(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    private final void M5() {
        qr7 qr7Var = this.x0;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
    }

    private final void t4() {
        M5();
        c g = RxBus.d().c(1069, 1070).g(RxBus.f).g(B2(FragmentEvent.DESTROY));
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.subscription.SubscriptionFragment$setupSubscription$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                int i = dVar.a;
                if ((i == 1069 || i == 1070) && dVar.b != 0) {
                    SubscriptionFragment.this.w0 = true;
                }
            }
        };
        this.x0 = g.s0(new w3() { // from class: o.wr7
            @Override // o.w3
            public final void call(Object obj) {
                SubscriptionFragment.K5(vu2.this, obj);
            }
        }, new w3() { // from class: o.xr7
            @Override // o.w3
            public final void call(Object obj) {
                SubscriptionFragment.L5((Throwable) obj);
            }
        });
    }

    public final Card D5() {
        Card k = ei0.x().w(1190).k();
        cr3.e(k, "newBuilder()\n      .card…PTION_EMPTY_CARD).build()");
        return k;
    }

    public final c H5() {
        return R4().d("/list/youtube/subscription/top/authors", null, -1, false, CacheControl.NORMAL);
    }

    public final boolean I5(ListPageResponse listPageResponse) {
        List<Card> list;
        if (listPageResponse != null && (list = listPageResponse.card) != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void J5() {
        this.v0 = false;
        this.w0 = false;
        RecyclerView w3 = w3();
        if (w3 != null) {
            w3.scrollToPosition(0);
        }
        q4(true);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.premium.fragment.TabHostFragment.c
    public void L1() {
        RecyclerView w3 = w3();
        if ((w3 == null || !w3.canScrollVertically(-1)) && this.q) {
            q4(true);
            return;
        }
        super.L1();
        q4(true);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void L4(View view) {
        cr3.f(view, "backToTopButton");
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public c S4(boolean z, int i) {
        if (!TextUtils.isEmpty(this.U) && i == 1) {
            c S4 = super.S4(z, i);
            cr3.e(S4, "{\n      super.getListObs…seCache, direction)\n    }");
            return S4;
        }
        c H5 = H5();
        c S42 = super.S4(z, i);
        final jv2 jv2Var = new jv2() { // from class: com.snaptube.premium.subscription.SubscriptionFragment$getListObserver$1
            {
                super(2);
            }

            @Override // o.jv2
            public final ListPageResponse invoke(ListPageResponse listPageResponse, ListPageResponse listPageResponse2) {
                boolean I5;
                boolean I52;
                Card D5;
                String str;
                Card D52;
                ArrayList arrayList = new ArrayList();
                I5 = SubscriptionFragment.this.I5(listPageResponse);
                if (!I5) {
                    Card card = listPageResponse.card.get(0);
                    cr3.e(card, "authorList.card[0]");
                    arrayList.add(card);
                }
                I52 = SubscriptionFragment.this.I5(listPageResponse2);
                if (I52) {
                    D5 = SubscriptionFragment.this.D5();
                    arrayList.add(D5);
                    str = null;
                } else {
                    List<Card> list = listPageResponse2.card;
                    cr3.e(list, "videoList.card");
                    arrayList.addAll(list);
                    str = listPageResponse2.nextOffset;
                }
                if (arrayList.isEmpty()) {
                    ListPageResponse.Builder builder = new ListPageResponse.Builder();
                    D52 = SubscriptionFragment.this.D5();
                    return builder.card(uu0.d(D52)).clear(Boolean.FALSE).build();
                }
                return new ListPageResponse.Builder().card(arrayList).nextOffset(str).clear(Boolean.FALSE).build();
            }
        };
        c S0 = c.S0(H5, S42, new qu2() { // from class: o.yr7
            @Override // o.qu2
            public final Object a(Object obj, Object obj2) {
                ListPageResponse G5;
                G5 = SubscriptionFragment.G5(jv2.this, obj, obj2);
                return G5;
            }
        });
        cr3.e(S0, "override fun getListObse…build()\n      }\n    }\n  }");
        return S0;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        bo6.K().h("/download/sub", null);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean c3() {
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void f4() {
        Context context = getContext();
        if (context != null) {
            NavigationManager.l1(context, "");
        }
    }

    @Override // o.cb3
    public void g() {
        bo6.K().h("/download/sub", null);
        if (this.v0) {
            this.v0 = false;
            this.w0 = false;
            super.F4();
        }
        if (this.w0) {
            J5();
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.S = Uri.parse("/list/youtube/subscription/videos").buildUpon().appendQueryParameter(IntentUtil.POS, "download_sub").build().toString();
        t4();
        F5().S().i(this, new b(new vu2() { // from class: com.snaptube.premium.subscription.SubscriptionFragment$onCreate$1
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
                    SubscriptionFragment.this.w0 = true;
                }
            }
        }));
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint() && this.w0) {
            J5();
        }
        b5();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean x4() {
        if (!DeviceUtil.f()) {
            return false;
        }
        return super.x4();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean y3() {
        if (YtbLoginStatusHelper.l()) {
            r4(true, R.id.list_login_expired_view);
            ta4.a(new vu2() { // from class: com.snaptube.premium.subscription.SubscriptionFragment$handle401Error$1
                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((nf3) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull nf3 nf3Var) {
                    cr3.f(nf3Var, "$this$reportEvent");
                    nf3Var.setEventName("Exposure");
                    nf3Var.setAction("ytb_401expired_page");
                }
            });
            return true;
        }
        return false;
    }
}
