package com.snaptube.premium.user.me.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.recyclerview.ExposureLinearLayoutManager;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.app.d;
import com.snaptube.premium.user.me.view.MeHistoryFragment;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.List;
import kotlin.Metadata;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.bw0;
import o.cr3;
import o.dd8;
import o.fb1;
import o.gu4;
import o.hm6;
import o.iu4;
import o.vu2;
import o.w3;
import o.wc3;
import o.yj4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\b\u0005*\u0001E\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0014¢\u0006\u0004\b\"\u0010\fJ\u0019\u0010%\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J3\u00104\u001a\u0002032\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b4\u00105R\"\u0010=\u001a\u0002068\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010D\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/snaptube/premium/user/me/view/MeHistoryFragment;", "Lcom/snaptube/player_guide/view/BaseSnaptubeFragment;", "Lo/hm6;", "<init>", "()V", "Landroid/content/Context;", "context", "Lo/dd8;", "onAttach", "(Landroid/content/Context;)V", "", "v4", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "refreshing", "q4", "(Z)V", "y4", "", "v3", "()I", "W3", "(Landroid/content/Context;)Lo/hm6;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "U3", "(Landroid/content/Context;)Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "A4", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "response", "W4", "(Lcom/wandoujia/em/common/protomodel/ListPageResponse;)Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "position", "Lcom/wandoujia/em/common/protomodel/Card;", "card", "x0", "(ILcom/wandoujia/em/common/protomodel/Card;)I", "Lcom/trello/rxlifecycle/components/RxFragment;", "fragment", "Landroid/view/ViewGroup;", "parent", "viewType", "Lo/gu4;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Landroidx/recyclerview/widget/RecyclerView$a0;", "W1", "(Lcom/trello/rxlifecycle/components/RxFragment;Landroid/view/ViewGroup;ILo/gu4;)Landroidx/recyclerview/widget/RecyclerView$a0;", "Lo/wc3;", "Z", "Lo/wc3;", "x5", "()Lo/wc3;", "A5", "(Lo/wc3;)V", "mixedListDelegate", "f0", "Landroid/view/View;", "w5", "()Landroid/view/View;", "setContainer", "(Landroid/view/View;)V", "container", "com/snaptube/premium/user/me/view/MeHistoryFragment$a", "v0", "Lcom/snaptube/premium/user/me/view/MeHistoryFragment$a;", "dataObserver", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class MeHistoryFragment extends BaseSnaptubeFragment implements hm6 {
    public wc3 Z;
    public View f0;
    public final a v0 = new a();

    /* loaded from: classes4.dex */
    public static final class a extends RecyclerView.i {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            super.a();
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            h();
        }

        public final void h() {
            List t;
            iu4 iu4Var = MeHistoryFragment.this.w;
            if (iu4Var != null && (t = iu4Var.t()) != null) {
                if (t.size() > 0) {
                    View w5 = MeHistoryFragment.this.w5();
                    if (w5 != null) {
                        w5.setVisibility(0);
                        return;
                    }
                    return;
                }
                View w52 = MeHistoryFragment.this.w5();
                if (w52 != null) {
                    w52.setVisibility(8);
                }
            }
        }
    }

    public static final void y5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void z5(Throwable th) {
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean A4() {
        return false;
    }

    public final void A5(wc3 wc3Var) {
        cr3.f(wc3Var, "<set-?>");
        this.Z = wc3Var;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        return new ExposureLinearLayoutManager(context, 0, false);
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        View inflate;
        bw0 bw0Var;
        cr3.f(viewGroup, "parent");
        if (i == 15) {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.me_history_item, viewGroup, false);
            bw0Var = new yj4(rxFragment, inflate, this);
        } else {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.card_empty, viewGroup, false);
            bw0Var = null;
        }
        if (bw0Var == null) {
            bw0Var = new bw0(rxFragment, inflate, this);
        }
        bw0Var.s(i, inflate);
        return bw0Var;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        cr3.f(context, "context");
        return this;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        ListPageResponse build = super.W4(listPageResponse).newBuilder().nextOffset(null).build();
        cr3.e(build, "super.intercept(response….nextOffset(null).build()");
        return build;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        cr3.f(context, "context");
        super.onAttach(context);
        wc3 b = ((d) fb1.c(context)).b();
        cr3.e(b, "getUserScopeInjector<Use…text).mixedListDelegate()");
        A5(b);
        this.v = x5();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c g = RxBus.d().c(1015, 1055).g(A2()).g(RxBus.f);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.user.me.view.MeHistoryFragment$onCreate$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                if (!MeHistoryFragment.this.isResumed()) {
                    MeHistoryFragment.this.r = true;
                } else {
                    MeHistoryFragment.this.E0();
                }
            }
        };
        g.s0(new w3() { // from class: o.wj4
            @Override // o.w3
            public final void call(Object obj) {
                MeHistoryFragment.y5(vu2.this, obj);
            }
        }, new w3() { // from class: o.xj4
            @Override // o.w3
            public final void call(Object obj) {
                MeHistoryFragment.z5((Throwable) obj);
            }
        });
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.w.unregisterAdapterDataObserver(this.v0);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.w.registerAdapterDataObserver(this.v0);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void q4(boolean z) {
        if (z) {
            E0();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int v3() {
        return 10;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean v4() {
        return false;
    }

    public final View w5() {
        return this.f0;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        cr3.f(card, "card");
        Integer num = card.cardId;
        cr3.e(num, "card.cardId");
        return num.intValue();
    }

    public final wc3 x5() {
        wc3 wc3Var = this.Z;
        if (wc3Var != null) {
            return wc3Var;
        }
        cr3.w("mixedListDelegate");
        return null;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean y4() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        return true;
    }
}
