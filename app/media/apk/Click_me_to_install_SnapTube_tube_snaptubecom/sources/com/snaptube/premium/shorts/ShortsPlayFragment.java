package com.snaptube.premium.shorts;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.dataadapter.model.ReelWatchInfo;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.premium.shorts.ShortsPlayFragment;
import com.snaptube.premium.shorts.preload.ShortsPreloadHelper;
import com.snaptube.premium.shorts.viewholder.ShortsPlayViewHolder;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ae3;
import o.ax0;
import o.cr3;
import o.dd8;
import o.gu4;
import o.hc0;
import o.hm6;
import o.i14;
import o.io7;
import o.k93;
import o.li0;
import o.m97;
import o.mt8;
import o.mv2;
import o.nf1;
import o.ns2;
import o.nt8;
import o.rd5;
import o.sa3;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu2;
import o.w32;
import o.x97;
import o.xe3;
import o.z35;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001wB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001e\u0010\u0007J\u000f\u0010\u001f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010 \u001a\u00020\bH\u0014¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0014¢\u0006\u0004\b%\u0010!J\u0019\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b)\u0010*J'\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0019H\u0016¢\u0006\u0004\b/\u00100J7\u00106\u001a\u00020\n2\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0019H\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0019H\u0016¢\u0006\u0004\b8\u0010\u001bJ\u0011\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b:\u0010;J\u0011\u0010<\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\nH\u0016¢\u0006\u0004\b=\u0010\u0007J\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010\u0007J\u000f\u0010?\u001a\u00020\bH\u0014¢\u0006\u0004\b?\u0010!J!\u0010C\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u00192\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ!\u0010H\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010-2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u00020\n2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010O\u001a\u00020\n2\u0006\u0010L\u001a\u00020\b2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\n2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u001d\u0010Z\u001a\u00020\n2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\n0XH\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\nH\u0002¢\u0006\u0004\b\\\u0010\u0007J\u0015\u0010^\u001a\b\u0012\u0004\u0012\u0002020]H\u0002¢\u0006\u0004\b^\u0010_R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u001b\u0010i\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001b\u0010m\u001a\u00020j8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010f\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010f\u001a\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006x"}, d2 = {"Lcom/snaptube/premium/shorts/ShortsPlayFragment;", "Lcom/snaptube/player_guide/view/BaseSnaptubeFragment;", "Lo/ae3;", "Lo/k93;", "Lo/xe3;", "Lo/x97;", "<init>", "()V", "", SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN, "Lo/dd8;", "onHiddenChanged", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "F2", "()I", "I2", "(Landroid/view/View;)V", "G3", "K4", "C4", "()Z", "Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;", "r3", "()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;", "w4", "Landroid/content/Context;", "context", "Lo/hm6;", "W3", "(Landroid/content/Context;)Lo/hm6;", "useCache", "direction", "Lrx/c;", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "S4", "(ZI)Lrx/c;", "", "Lcom/wandoujia/em/common/protomodel/Card;", "cards", "hasNext", "swap", "X3", "(Ljava/util/List;ZZI)V", "u3", "Lo/sa3;", "L0", "()Lo/sa3;", "y0", "onResume", "onStop", "x4", "position", "", "id", "v0", "(ILjava/lang/String;)V", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "Ljava/lang/Void;", "j2", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)Lrx/c;", "u0", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "login", "Landroid/content/Intent;", "actionAfterLogin", "M", "(ZLandroid/content/Intent;)V", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "G2", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "Lcom/snaptube/dataadapter/model/ReelWatchInfo;", "reelWatchInfo", "I5", "(Lcom/snaptube/dataadapter/model/ReelWatchInfo;)V", "Lkotlin/Function0;", "action", "G5", "(Lo/tu2;)V", "D5", "", "z5", "()Ljava/util/List;", "Lo/ns2;", "Z", "Lo/ns2;", "binding", "Lcom/snaptube/premium/shorts/ShortsPlayViewModel;", "f0", "Lo/i14;", "C5", "()Lcom/snaptube/premium/shorts/ShortsPlayViewModel;", "viewModel", "Lcom/snaptube/premium/shorts/preload/ShortsPreloadHelper;", "B5", "()Lcom/snaptube/premium/shorts/preload/ShortsPreloadHelper;", "preloadHelper", "Lcom/snaptube/premium/shorts/ShortPlayVideoController;", "w0", "A5", "()Lcom/snaptube/premium/shorts/ShortPlayVideoController;", "playBackController", "Lcom/snaptube/premium/shorts/ShortsFocusController;", "x0", "Lcom/snaptube/premium/shorts/ShortsFocusController;", "shortsFocusController", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nShortsPlayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortsPlayFragment.kt\ncom/snaptube/premium/shorts/ShortsPlayFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 FragmentActivity.kt\ncom/snaptube/ktx/activity/FragmentActivityKt\n*L\n1#1,306:1\n56#2,10:307\n8#3:317\n8#3:328\n8#3:329\n1#4:318\n350#5,7:319\n15#6:326\n15#6:327\n*S KotlinDebug\n*F\n+ 1 ShortsPlayFragment.kt\ncom/snaptube/premium/shorts/ShortsPlayFragment\n*L\n57#1:307,10\n68#1:317\n251#1:328\n258#1:329\n100#1:319,7\n234#1:326\n241#1:327\n*E\n"})
/* loaded from: classes4.dex */
public final class ShortsPlayFragment extends BaseSnaptubeFragment implements ae3, k93, xe3, x97 {
    public static final a y0 = new a(null);
    public static boolean z0;
    public ns2 Z;
    public final i14 f0;
    public final i14 v0;
    public final i14 w0;
    public ShortsFocusController x0;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a() {
            return ShortsPlayFragment.z0;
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

    public ShortsPlayFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.f0 = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(ShortsPlayViewModel.class), new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$special$$inlined$viewModels$default$3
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
        this.v0 = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$preloadHelper$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ShortsPreloadHelper invoke() {
                return new ShortsPreloadHelper(new WeakReference(ShortsPlayFragment.this), null, 2, null);
            }
        });
        this.w0 = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$playBackController$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ShortPlayVideoController invoke() {
                ShortsPlayFragment shortsPlayFragment = ShortsPlayFragment.this;
                FragmentActivity requireActivity = shortsPlayFragment.requireActivity();
                cr3.e(requireActivity, "requireActivity()");
                return new ShortPlayVideoController(shortsPlayFragment, requireActivity);
            }
        });
    }

    private final ShortsPlayViewModel C5() {
        return (ShortsPlayViewModel) this.f0.getValue();
    }

    public static final void E5(ShortsPlayFragment shortsPlayFragment, View view) {
        cr3.f(shortsPlayFragment, "this$0");
        FragmentActivity activity = shortsPlayFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void F5(ShortsPlayFragment shortsPlayFragment) {
        cr3.f(shortsPlayFragment, "this$0");
        FragmentActivity activity = shortsPlayFragment.getActivity();
        if (activity != null) {
            if (!(activity instanceof hc0.b)) {
                activity = null;
            }
            hc0.b bVar = (hc0.b) activity;
            if (bVar != null) {
                bVar.i(false);
            }
        }
    }

    public static final void H5(tu2 tu2Var) {
        cr3.f(tu2Var, "$tmp0");
        tu2Var.invoke();
    }

    public final ShortPlayVideoController A5() {
        return (ShortPlayVideoController) this.w0.getValue();
    }

    public final ShortsPreloadHelper B5() {
        return (ShortsPreloadHelper) this.v0.getValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    public final void D5() {
        c g = RxBus.d().c(1194).g(B2(FragmentEvent.DESTROY_VIEW));
        cr3.e(g, "getInstance()\n      .fil…gmentEvent.DESTROY_VIEW))");
        ObservableKt.i(g, new vu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$initRxBus$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                ShortPlayVideoController A5;
                if (dVar.a == 1194) {
                    A5 = ShortsPlayFragment.this.A5();
                    A5.Y(true);
                }
            }
        });
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_shorts_play;
    }

    @Override // com.snaptube.base.BaseFragment
    public UiDarkConfig G2() {
        final Context context = getContext();
        if (context != null) {
            return new UiDarkConfig(new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$getUiDarkConfig$1$1
                @Override // o.tu2
                @NotNull
                public final Boolean invoke() {
                    return Boolean.TRUE;
                }
            }, new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$getUiDarkConfig$1$2
                @Override // o.tu2
                @NotNull
                public final Boolean invoke() {
                    return Boolean.TRUE;
                }
            }, new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$getUiDarkConfig$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final Integer invoke() {
                    return Integer.valueOf(context.getResources().getColor(R.color.bg_dark));
                }
            }, new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$getUiDarkConfig$1$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final Integer invoke() {
                    return Integer.valueOf(context.getResources().getColor(R.color.bg_dark));
                }
            });
        }
        return UiDarkConfig.e.b();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void G3() {
        if (this.x0 == null) {
            super.G3();
            RecyclerView w3 = w3();
            if (w3 != null) {
                h hVar = new h();
                hVar.b(w3);
                this.x0 = ShortsFocusController.j.a(this, w3, hVar);
            }
        }
    }

    public final void G5(final tu2 tu2Var) {
        RecyclerView w3 = w3();
        if (w3 != null) {
            if (w3.isComputingLayout()) {
                w3.post(new Runnable() { // from class: o.l97
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShortsPlayFragment.H5(tu2.this);
                    }
                });
            } else {
                tu2Var.invoke();
            }
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        ns2 ns2Var = this.Z;
        ns2 ns2Var2 = null;
        if (ns2Var == null) {
            cr3.w("binding");
            ns2Var = null;
        }
        View view2 = ns2Var.h;
        cr3.e(view2, "binding.statusBarView");
        io7.m(view2, 0, 1, null);
        ns2 ns2Var3 = this.Z;
        if (ns2Var3 == null) {
            cr3.w("binding");
        } else {
            ns2Var2 = ns2Var3;
        }
        ns2Var2.d.setOnClickListener(new View.OnClickListener() { // from class: o.k97
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ShortsPlayFragment.E5(ShortsPlayFragment.this, view3);
            }
        });
        D5();
    }

    public final void I5(ReelWatchInfo reelWatchInfo) {
        List list;
        String str;
        gu4 o3 = o3();
        if (o3 != null) {
            list = o3.t();
        } else {
            list = null;
        }
        if (list == null) {
            return;
        }
        Iterator it2 = list.iterator();
        final int i = 0;
        while (true) {
            if (it2.hasNext()) {
                Card card = (Card) it2.next();
                cr3.e(card, "it");
                VideoDetailInfo g = li0.g(card);
                if (g != null) {
                    str = g.b;
                } else {
                    str = null;
                }
                if (cr3.a(str, reelWatchInfo.getId())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            ShortsPlayViewModel C5 = C5();
            Bundle arguments = getArguments();
            Object obj = list.get(i);
            cr3.e(obj, "cards[index]");
            final Card z02 = C5.z0(arguments, (Card) obj, reelWatchInfo);
            G5(new tu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$updateReelInfo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m195invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m195invoke() {
                    gu4 o32 = ShortsPlayFragment.this.o3();
                    if (o32 != null) {
                        o32.L(i, z02);
                    }
                }
            });
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void K4() {
    }

    @Override // o.ae3
    public sa3 L0() {
        FragmentActivity activity = getActivity();
        if (activity != null && (activity.isFinishing() || activity.getLifecycle().b() == Lifecycle.State.DESTROYED)) {
            return null;
        }
        return A5();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.xe5
    public void M(boolean z, Intent intent) {
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public c S4(boolean z, int i) {
        if (Y4()) {
            if (!z35.B(getContext())) {
                return c.O(ListPageResponse.EMPTY);
            }
            List<Card> z5 = z5();
            if (!z5.isEmpty()) {
                return c.O(new ListPageResponse.Builder().card(z5).nextOffset("dummy_next").build());
            }
        }
        ShortsPlayViewModel C5 = C5();
        Bundle arguments = getArguments();
        return C5.r0((arguments == null || (r3 = arguments.getString(IntentUtil.POS)) == null) ? "" : "");
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new w32.b().d(new ax0(context, this)).e(this).b(1503, R.layout.card_short_play, ShortsPlayViewHolder.class).a();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        int i2;
        List t = this.w.t();
        if (t != null) {
            i2 = t.size();
        } else {
            i2 = 0;
        }
        super.X3(list, z, z2, i);
        if (i2 == 1 && list != null && (!list.isEmpty())) {
            RecyclerView w3 = w3();
            if (w3 != null) {
                w3.scrollToPosition(0);
            }
            B5().f(1);
        }
    }

    @Override // o.xe3
    public c j2(VideoDetailInfo videoDetailInfo) {
        return B5().j2(videoDetailInfo);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        PlayerService.a aVar = PlayerService.j;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        aVar.m(requireContext, PlayerType.LOCAL);
        ns2 ns2Var = this.Z;
        if (ns2Var != null) {
            if (ns2Var == null) {
                cr3.w("binding");
                ns2Var = null;
            }
            return ns2Var.b();
        }
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (onCreateView == null) {
            return null;
        }
        ns2 a2 = ns2.a(onCreateView);
        cr3.e(a2, "bind(it)");
        this.Z = a2;
        return onCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (!(activity instanceof hc0.b)) {
                    activity = null;
                }
                hc0.b bVar = (hc0.b) activity;
                if (bVar != null) {
                    bVar.i(false);
                }
            }
            A5().Y(true);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        super.onResume();
        z0 = true;
        Bundle arguments = getArguments();
        hc0.b bVar = null;
        if (arguments != null) {
            str = arguments.getString(IntentUtil.POS);
        } else {
            str = null;
        }
        m97.a(str);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (activity instanceof hc0.b) {
                bVar = activity;
            }
            hc0.b bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.i(true);
            }
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        View decorView;
        super.onStop();
        z0 = false;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.postDelayed(new Runnable() { // from class: o.j97
                @Override // java.lang.Runnable
                public final void run() {
                    ShortsPlayFragment.F5(ShortsPlayFragment.this);
                }
            }, 50L);
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        C5().v0().i(getViewLifecycleOwner(), new b(new vu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$onViewCreated$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ReelWatchInfo) obj);
                return dd8.a;
            }

            public final void invoke(ReelWatchInfo reelWatchInfo) {
                if (reelWatchInfo != null) {
                    ShortsPlayFragment.this.I5(reelWatchInfo);
                }
            }
        }));
        C5().u0().i(getViewLifecycleOwner(), new b(new vu2() { // from class: com.snaptube.premium.shorts.ShortsPlayFragment$onViewCreated$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                cr3.e(bool, "it");
                if (bool.booleanValue()) {
                    ShortsPlayFragment.this.J4();
                }
            }
        }));
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.ItemAnimator r3() {
        return null;
    }

    @Override // o.xe3
    public void u0(VideoDetailInfo videoDetailInfo) {
        B5().u0(videoDetailInfo);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int u3() {
        return R.layout.shorts_play_no_network_tips_view;
    }

    @Override // o.x97
    public void v0(int i, String str) {
        B5().f(i + 1);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean w4() {
        RecyclerView.LayoutManager layoutManager;
        int findLastVisibleItemPosition;
        RecyclerView w3 = w3();
        if (w3 != null) {
            layoutManager = w3.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof LinearLayoutManager) && (findLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition()) != -1) {
            if (findLastVisibleItemPosition >= this.w.getItemCount() - 2) {
                return true;
            }
            return false;
        }
        return super.w4();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean x4() {
        if (super.x4() && Y4()) {
            return true;
        }
        return false;
    }

    @Override // o.ae3
    public sa3 y0() {
        FragmentActivity activity = getActivity();
        if (activity != null && (activity.isFinishing() || activity.getLifecycle().b() == Lifecycle.State.DESTROYED)) {
            return null;
        }
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        return new ShortPlayVideoController(this, requireActivity);
    }

    public final List z5() {
        return C5().p0(getArguments());
    }
}
