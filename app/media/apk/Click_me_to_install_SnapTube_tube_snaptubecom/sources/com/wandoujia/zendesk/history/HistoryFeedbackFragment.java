package com.wandoujia.zendesk.history;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.base.aseventbus.ActivityScopeEventBus;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.premium.base.ui.R$anim;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.feedback.R$id;
import com.wandoujia.feedback.R$layout;
import com.wandoujia.zendesk.FeedbackViewModel;
import com.wandoujia.zendesk.history.HistoryFeedbackFragment;
import com.wandoujia.zendesk.main.ReplyOrAddFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.av0;
import o.ax0;
import o.bw0;
import o.cr3;
import o.dd8;
import o.ef5;
import o.eg2;
import o.gv6;
import o.hm6;
import o.hv6;
import o.i14;
import o.iu4;
import o.k93;
import o.li0;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nt8;
import o.rd5;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu2;
import o.w32;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 02\u00020\u00012\u00020\u00022\u00020\u0003:\u00011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0005J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010$\u001a\u00020\u000e2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u000bR\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u0010/\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+¨\u00062"}, d2 = {"Lcom/wandoujia/zendesk/history/HistoryFeedbackFragment;", "Lcom/snaptube/mixed_list/fragment/NetworkMixedListFragment;", "Lo/k93;", "Lo/ef5;", "<init>", "()V", "", "v3", "()I", "", "C4", "()Z", "F2", "s3", "Lo/dd8;", "b4", "Landroid/content/Context;", "context", "Lo/hm6;", "W3", "(Landroid/content/Context;)Lo/hm6;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "I2", "(Landroid/view/View;)V", "useCache", "direction", "Lrx/c;", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "S4", "(ZI)Lrx/c;", "", "Lcom/wandoujia/em/common/protomodel/Card;", "cards", "hasNext", "swap", "X3", "(Ljava/util/List;ZZI)V", "onBackPressed", "Lcom/wandoujia/zendesk/FeedbackViewModel;", "W", "Lo/i14;", "p5", "()Lcom/wandoujia/zendesk/FeedbackViewModel;", "viewModel", "X", "o5", "fragmentViewModel", "Y", "a", "feedback_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nHistoryFeedbackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryFeedbackFragment.kt\ncom/wandoujia/zendesk/history/HistoryFeedbackFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,142:1\n84#2,6:143\n56#2,10:149\n*S KotlinDebug\n*F\n+ 1 HistoryFeedbackFragment.kt\ncom/wandoujia/zendesk/history/HistoryFeedbackFragment\n*L\n39#1:143,6\n40#1:149,10\n*E\n"})
/* loaded from: classes4.dex */
public final class HistoryFeedbackFragment extends NetworkMixedListFragment implements k93, ef5 {
    public static final a Y = new a(null);
    public final i14 W = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(FeedbackViewModel.class), new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 X;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(FragmentManager fragmentManager) {
            if (fragmentManager.findFragmentByTag("HistoryFeedbackFragment") != null) {
                return true;
            }
            return false;
        }

        public final void b(FragmentManager fragmentManager) {
            cr3.f(fragmentManager, "fm");
            if (a(fragmentManager)) {
                return;
            }
            fragmentManager.beginTransaction().setCustomAnimations(R$anim.activity_open_enter, 0, 0, R$anim.activity_close_exit).addToBackStack("HistoryFeedbackFragment").add(R$id.content, new HistoryFeedbackFragment(), "HistoryFeedbackFragment").commitAllowingStateLoss();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements hv6 {
        public b() {
        }

        @Override // o.hv6
        public void onEvent(@NotNull gv6 gv6Var) {
            cr3.f(gv6Var, NotificationCompat.CATEGORY_EVENT);
            if (gv6Var.a() == 1000) {
                HistoryFeedbackFragment.this.q4(true);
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

    public HistoryFeedbackFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.X = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(FeedbackViewModel.class), new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackFragment$special$$inlined$viewModels$default$3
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

    private final FeedbackViewModel o5() {
        return (FeedbackViewModel) this.X.getValue();
    }

    private final FeedbackViewModel p5() {
        return (FeedbackViewModel) this.W.getValue();
    }

    public static final void q5(HistoryFeedbackFragment historyFeedbackFragment, View view) {
        cr3.f(historyFeedbackFragment, "this$0");
        historyFeedbackFragment.onBackPressed();
    }

    public static final void r5(HistoryFeedbackFragment historyFeedbackFragment, View view) {
        cr3.f(historyFeedbackFragment, "this$0");
        ReplyOrAddFragment.a aVar = ReplyOrAddFragment.z;
        FragmentManager parentFragmentManager = historyFeedbackFragment.getParentFragmentManager();
        cr3.e(parentFragmentManager, "parentFragmentManager");
        ReplyOrAddFragment.a.b(aVar, parentFragmentManager, 2, null, null, null, null, 16, null);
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
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.y33
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HistoryFeedbackFragment.q5(HistoryFeedbackFragment.this, view2);
                }
            });
        }
        RecyclerView w3 = w3();
        if (w3 != null) {
            w3.setOverScrollMode(2);
        }
        ActivityScopeEventBus.d(this, new b());
        o5().g0().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackFragment$initViews$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                iu4 iu4Var;
                iu4 iu4Var2;
                cr3.e(num, "it");
                if (num.intValue() >= 0) {
                    iu4Var = HistoryFeedbackFragment.this.w;
                    Card s = iu4Var.s(num.intValue());
                    if (s != null) {
                        HistoryFeedbackFragment historyFeedbackFragment = HistoryFeedbackFragment.this;
                        ArrayList arrayList = new ArrayList();
                        List<CardAnnotation> list = s.annotation;
                        cr3.e(list, "annotation");
                        arrayList.addAll(list);
                        av0.E(arrayList, new vu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackFragment$initViews$3$1$1
                            @Override // o.vu2
                            @NotNull
                            public final Boolean invoke(@NotNull CardAnnotation cardAnnotation) {
                                cr3.f(cardAnnotation, "anno");
                                Integer num2 = cardAnnotation.annotationId;
                                return Boolean.valueOf(num2 != null && num2.intValue() == 20108);
                            }
                        });
                        Card k = li0.f(s).j(arrayList).i(20108, true).k();
                        iu4Var2 = historyFeedbackFragment.w;
                        iu4Var2.L(num.intValue(), k);
                    }
                }
            }
        }));
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        return p5().q0(this.U);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new w32.b().d(new ax0(context, this)).e(this).b(4000, R$layout.card_feedback_list_item, HistoryFeedbackCardViewHolder.class).b(4001, R$layout.card_feedback_list_tail, bw0.class).a();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        if (list != null) {
            p5().A0(list);
            p5().x0(list);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void b4() {
        View findViewById;
        View view = getView();
        if (view != null && (findViewById = view.findViewById(R$id.tv_feedback)) != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.z33
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HistoryFeedbackFragment.r5(HistoryFeedbackFragment.this, view2);
                }
            });
        }
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
        eg2.a.o("history_feedback_back", null, null);
        return true;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int s3() {
        return R$layout.view_feedback_history_no_data_tips_view;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int v3() {
        return 10;
    }
}
