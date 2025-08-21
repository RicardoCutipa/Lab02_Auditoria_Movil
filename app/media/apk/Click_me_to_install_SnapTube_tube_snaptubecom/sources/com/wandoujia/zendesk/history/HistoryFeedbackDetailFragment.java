package com.wandoujia.zendesk.history;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.premium.base.ui.R$anim;
import com.wandoujia.base.R$string;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.feedback.R$id;
import com.wandoujia.feedback.R$layout;
import com.wandoujia.zendesk.FeedbackViewModel;
import com.wandoujia.zendesk.history.HistoryFeedbackDetailFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ax0;
import o.cr3;
import o.dd8;
import o.eg2;
import o.hm6;
import o.i14;
import o.iu4;
import o.k93;
import o.mt8;
import o.mv2;
import o.nf1;
import o.rd5;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu2;
import o.w32;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\u0007J\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010!\u001a\u00020\u00132\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0005H\u0014¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/wandoujia/zendesk/history/HistoryFeedbackDetailFragment;", "Lcom/snaptube/mixed_list/fragment/NetworkMixedListFragment;", "Lo/k93;", "<init>", "()V", "", "v3", "()I", "", "C4", "()Z", "F2", "Landroid/content/Context;", "context", "Lo/hm6;", "W3", "(Landroid/content/Context;)Lo/hm6;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "I2", "(Landroid/view/View;)V", "useCache", "direction", "Lrx/c;", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "S4", "(ZI)Lrx/c;", "", "Lcom/wandoujia/em/common/protomodel/Card;", "cards", "hasNext", "swap", "X3", "(Ljava/util/List;ZZI)V", "Lcom/wandoujia/zendesk/FeedbackViewModel;", "W", "Lo/i14;", "n5", "()Lcom/wandoujia/zendesk/FeedbackViewModel;", "viewModel", "X", "a", "feedback_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nHistoryFeedbackDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryFeedbackDetailFragment.kt\ncom/wandoujia/zendesk/history/HistoryFeedbackDetailFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,140:1\n84#2,6:141\n*S KotlinDebug\n*F\n+ 1 HistoryFeedbackDetailFragment.kt\ncom/wandoujia/zendesk/history/HistoryFeedbackDetailFragment\n*L\n31#1:141,6\n*E\n"})
/* loaded from: classes4.dex */
public final class HistoryFeedbackDetailFragment extends NetworkMixedListFragment implements k93 {
    public static final a X = new a(null);
    public final i14 W = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(FeedbackViewModel.class), new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailFragment$special$$inlined$activityViewModels$default$2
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

        public final boolean a(FragmentManager fragmentManager) {
            if (fragmentManager.findFragmentByTag("HistoryFeedbackDetailFragment") != null) {
                return true;
            }
            return false;
        }

        public final void b(FragmentManager fragmentManager, long j, long j2, String str, boolean z, String str2, long j3) {
            cr3.f(fragmentManager, "fm");
            cr3.f(str2, IntentUtil.POS);
            if (a(fragmentManager)) {
                return;
            }
            FragmentTransaction addToBackStack = fragmentManager.beginTransaction().setCustomAnimations(R$anim.activity_open_enter, 0, 0, R$anim.activity_close_exit).addToBackStack("HistoryFeedbackDetailFragment");
            int i = R$id.content;
            HistoryFeedbackDetailFragment historyFeedbackDetailFragment = new HistoryFeedbackDetailFragment();
            FragmentKt.b(historyFeedbackDetailFragment).putLong("ticket_id", j);
            FragmentKt.b(historyFeedbackDetailFragment).putLong("author_id", j2);
            FragmentKt.b(historyFeedbackDetailFragment).putLong("zid", j3);
            FragmentKt.b(historyFeedbackDetailFragment).putString("email", str);
            FragmentKt.b(historyFeedbackDetailFragment).putBoolean("is_read", z);
            FragmentKt.b(historyFeedbackDetailFragment).putString("position_source", str2);
            dd8 dd8Var = dd8.a;
            addToBackStack.add(i, historyFeedbackDetailFragment, "HistoryFeedbackDetailFragment").commitAllowingStateLoss();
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

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedbackViewModel n5() {
        return (FeedbackViewModel) this.W.getValue();
    }

    public static final void o5(HistoryFeedbackDetailFragment historyFeedbackDetailFragment, View view) {
        cr3.f(historyFeedbackDetailFragment, "this$0");
        FragmentActivity activity = historyFeedbackDetailFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R$layout.fragment_history_feedback;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_exit);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.w33
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HistoryFeedbackDetailFragment.o5(HistoryFeedbackDetailFragment.this, view2);
                }
            });
        }
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        if (textView != null) {
            textView.setText(getString(R$string.details));
        }
        RecyclerView w3 = w3();
        if (w3 != null) {
            w3.setOverScrollMode(2);
        }
        n5().f0().i(getViewLifecycleOwner(), new b(new vu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailFragment$initViews$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable List<Card> list) {
                iu4 iu4Var;
                iu4 iu4Var2;
                iu4 iu4Var3;
                iu4 iu4Var4;
                iu4 iu4Var5;
                FeedbackViewModel n5;
                iu4 iu4Var6;
                if (list != null) {
                    iu4Var = HistoryFeedbackDetailFragment.this.w;
                    if (iu4Var.t().size() > 0) {
                        iu4Var2 = HistoryFeedbackDetailFragment.this.w;
                        iu4Var3 = HistoryFeedbackDetailFragment.this.w;
                        iu4Var2.y(iu4Var3.t().size() - 1);
                        iu4Var4 = HistoryFeedbackDetailFragment.this.w;
                        iu4Var5 = HistoryFeedbackDetailFragment.this.w;
                        iu4Var4.n(iu4Var5.t().size(), list);
                        RecyclerView w32 = HistoryFeedbackDetailFragment.this.w3();
                        if (w32 != null) {
                            iu4Var6 = HistoryFeedbackDetailFragment.this.w;
                            w32.smoothScrollToPosition(iu4Var6.t().size());
                        }
                        n5 = HistoryFeedbackDetailFragment.this.n5();
                        n5.b0();
                    }
                }
            }
        }));
        eg2.a.n("history_feedback_details", String.valueOf(FragmentKt.b(this).getLong("zid")), Boolean.valueOf(!FragmentKt.b(this).getBoolean("is_read")), FragmentKt.b(this).getString("position_source"));
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public c S4(boolean z, int i) {
        return n5().n0(FragmentKt.b(this).getLong("ticket_id"), FragmentKt.b(this).getLong("author_id"), FragmentKt.b(this).getString("email"), FragmentKt.b(this).getLong("zid"), this.U);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new w32.b().d(new ax0(context, this)).e(this).b(4002, R$layout.card_feedback_detail_item, HistoryFeedbackDetailCardViewHolder.class).b(4003, R$layout.card_feedback_detail_tail, HistoryFeedbackDetailTailViewHolder.class).a();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        List t;
        super.X3(list, z, z2, i);
        iu4 iu4Var = this.w;
        if (iu4Var != null && (t = iu4Var.t()) != null) {
            int size = t.size();
            RecyclerView w3 = w3();
            if (w3 != null) {
                w3.smoothScrollToPosition(size);
            }
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int v3() {
        return 10;
    }
}
