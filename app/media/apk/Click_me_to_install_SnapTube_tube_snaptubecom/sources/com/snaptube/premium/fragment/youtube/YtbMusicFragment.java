package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.fragment.youtube.YtbMusicFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.DeviceUtil;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ax0;
import o.b44;
import o.bo6;
import o.cr3;
import o.dd8;
import o.hm6;
import o.i14;
import o.ic9;
import o.iu4;
import o.mt8;
import o.nt8;
import o.pu2;
import o.q18;
import o.r25;
import o.ri0;
import o.tu2;
import o.vc3;
import o.ve6;
import o.vu2;
import o.w3;
import o.w32;
import o.wa9;
import o.yy4;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J#\u0010\u001d\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010 J\u000f\u0010)\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010\u0003J\u001f\u0010+\u001a\u00020*2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00112\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010;\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R8\u0010?\u001a&\u0012\f\u0012\n <*\u0004\u0018\u00010\t0\t <*\u0012\u0012\f\u0012\n <*\u0004\u0018\u00010\t0\t\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R8\u0010A\u001a&\u0012\f\u0012\n <*\u0004\u0018\u00010\t0\t <*\u0012\u0012\f\u0012\n <*\u0004\u0018\u00010\t0\t\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>¨\u0006B"}, d2 = {"Lcom/snaptube/premium/fragment/youtube/YtbMusicFragment;", "Lcom/snaptube/premium/fragment/youtube/YtbChannelFeaturedFragment;", "<init>", "()V", "", "useCache", "", "direction", "Lrx/c;", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "S4", "(ZI)Lrx/c;", "", "Lcom/wandoujia/em/common/protomodel/Card;", "cards", "hasNext", "swap", "Lo/dd8;", "X3", "(Ljava/util/List;ZZI)V", "Landroid/content/Context;", "context", "Lo/hm6;", "W3", "(Landroid/content/Context;)Lo/hm6;", "onResume", "card", "Landroid/content/Intent;", "intent", "v5", "(Lcom/wandoujia/em/common/protomodel/Card;Landroid/content/Intent;)V", "x4", "()Z", "Lo/iu4;", "V3", "()Lo/iu4;", "Landroid/os/Bundle;", "savedInstanceState", "onViewStateRestored", "(Landroid/os/Bundle;)V", "c3", "J5", "", "M5", "(Ljava/util/List;)Ljava/lang/String;", "S5", "(Ljava/util/List;)V", "Lo/ic9;", "x0", "Lo/i14;", "R5", "()Lo/ic9;", "viewModel", "y0", "Ljava/lang/String;", "feedMusicNext", "z0", "ytbMusicNext", "A0", "musicChannelNext", "kotlin.jvm.PlatformType", "B0", "Lrx/c;", "feedMusicObservable", "C0", "ytbMusicObservable", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nYtbMusicFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YtbMusicFragment.kt\ncom/snaptube/premium/fragment/youtube/YtbMusicFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n56#2,10:195\n1855#3:205\n1855#3,2:206\n1856#3:208\n*S KotlinDebug\n*F\n+ 1 YtbMusicFragment.kt\ncom/snaptube/premium/fragment/youtube/YtbMusicFragment\n*L\n36#1:195,10\n113#1:205\n118#1:206,2\n113#1:208\n*E\n"})
/* loaded from: classes4.dex */
public final class YtbMusicFragment extends YtbChannelFeaturedFragment {
    public String A0;
    public final rx.c B0;
    public final rx.c C0;
    public final i14 x0;
    public String y0;
    public String z0;

    public YtbMusicFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.fragment.youtube.YtbMusicFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.x0 = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(ic9.class), new tu2() { // from class: com.snaptube.premium.fragment.youtube.YtbMusicFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.fragment.youtube.YtbMusicFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                androidx.lifecycle.d dVar = invoke instanceof androidx.lifecycle.d ? (androidx.lifecycle.d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        rx.c K = rx.c.K(new Callable() { // from class: o.yb9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ListPageResponse K5;
                K5 = YtbMusicFragment.K5(YtbMusicFragment.this);
                return K5;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.fragment.youtube.YtbMusicFragment$feedMusicObservable$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ListPageResponse) obj);
                return dd8.a;
            }

            public final void invoke(ListPageResponse listPageResponse) {
                YtbMusicFragment.this.y0 = listPageResponse.nextOffset;
            }
        };
        this.B0 = K.w(new w3() { // from class: o.zb9
            @Override // o.w3
            public final void call(Object obj) {
                YtbMusicFragment.L5(vu2.this, obj);
            }
        });
        rx.c K2 = rx.c.K(new Callable() { // from class: o.ac9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ListPageResponse T5;
                T5 = YtbMusicFragment.T5(YtbMusicFragment.this);
                return T5;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.fragment.youtube.YtbMusicFragment$ytbMusicObservable$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ListPageResponse) obj);
                return dd8.a;
            }

            public final void invoke(ListPageResponse listPageResponse) {
                YtbMusicFragment.this.z0 = listPageResponse.nextOffset;
            }
        };
        this.C0 = K2.w(new w3() { // from class: o.bc9
            @Override // o.w3
            public final void call(Object obj) {
                YtbMusicFragment.U5(vu2.this, obj);
            }
        });
    }

    public static final ListPageResponse K5(YtbMusicFragment ytbMusicFragment) {
        cr3.f(ytbMusicFragment, "this$0");
        return ytbMusicFragment.R5().t(ytbMusicFragment.U);
    }

    public static final void L5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final rx.c N5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (rx.c) vu2Var.invoke(obj);
    }

    public static final rx.c O5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (rx.c) vu2Var.invoke(obj);
    }

    public static final rx.c P5(final YtbMusicFragment ytbMusicFragment, boolean z, int i) {
        rx.c S4 = super.S4(z, i);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.fragment.youtube.YtbMusicFragment$getListObserver$musicChannelObservable$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ListPageResponse) obj);
                return dd8.a;
            }

            public final void invoke(ListPageResponse listPageResponse) {
                YtbMusicFragment.this.A0 = listPageResponse.nextOffset;
            }
        };
        return S4.w(new w3() { // from class: o.ec9
            @Override // o.w3
            public final void call(Object obj) {
                YtbMusicFragment.Q5(vu2.this, obj);
            }
        });
    }

    public static final void Q5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final ListPageResponse T5(YtbMusicFragment ytbMusicFragment) {
        cr3.f(ytbMusicFragment, "this$0");
        return ytbMusicFragment.R5().y(ytbMusicFragment.U);
    }

    public static final void U5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final void J5() {
        this.y0 = null;
        this.z0 = null;
        this.A0 = null;
    }

    public final String M5(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Card card = (Card) it2.next();
                String m = ri0.m(card);
                if (m != null) {
                    cr3.e(m, "position");
                    if (m.length() > 0) {
                        cr3.e(m, "position");
                        return m;
                    }
                }
                List<Card> list2 = card.subcard;
                if (list2 != null) {
                    cr3.e(list2, "subcard");
                    for (Card card2 : list2) {
                        String m2 = ri0.m(card2);
                        if (m2 != null) {
                            cr3.e(m2, IntentUtil.POS);
                            if (m2.length() > 0) {
                                cr3.e(m2, IntentUtil.POS);
                                return m2;
                            }
                        }
                    }
                    continue;
                }
            }
            return "youtube_channel_home";
        }
        return "youtube_channel_home";
    }

    public final ic9 R5() {
        return (ic9) this.x0.getValue();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        rx.c I0;
        if (!N3() && i != 0) {
            String str = this.z0;
            if (str != null && str.length() != 0) {
                I0 = this.C0;
            } else {
                String str2 = this.y0;
                if (str2 != null && str2.length() != 0) {
                    I0 = this.B0;
                } else {
                    I0 = P5(this, z, i);
                }
            }
        } else {
            J5();
            rx.c cVar = this.C0;
            final YtbMusicFragment$getListObserver$request1$1 ytbMusicFragment$getListObserver$request1$1 = new vu2() { // from class: com.snaptube.premium.fragment.youtube.YtbMusicFragment$getListObserver$request1$1
                @Override // o.vu2
                public final rx.c<? extends ListPageResponse> invoke(ListPageResponse listPageResponse) {
                    if (b44.a(listPageResponse)) {
                        return rx.c.B(new RuntimeException("YTM empty"));
                    }
                    return rx.c.O(listPageResponse);
                }
            };
            rx.c F = cVar.F(new pu2() { // from class: o.cc9
                @Override // o.pu2
                public final Object call(Object obj) {
                    rx.c N5;
                    N5 = YtbMusicFragment.N5(vu2.this, obj);
                    return N5;
                }
            });
            rx.c cVar2 = this.B0;
            final YtbMusicFragment$getListObserver$request2$1 ytbMusicFragment$getListObserver$request2$1 = new vu2() { // from class: com.snaptube.premium.fragment.youtube.YtbMusicFragment$getListObserver$request2$1
                @Override // o.vu2
                public final rx.c<? extends ListPageResponse> invoke(ListPageResponse listPageResponse) {
                    if (b44.a(listPageResponse)) {
                        return rx.c.B(new RuntimeException("Youtube music tab empty"));
                    }
                    return rx.c.O(listPageResponse);
                }
            };
            I0 = F.d0(cVar2.F(new pu2() { // from class: o.dc9
                @Override // o.pu2
                public final Object call(Object obj) {
                    rx.c O5;
                    O5 = YtbMusicFragment.O5(vu2.this, obj);
                    return O5;
                }
            })).d0(P5(this, z, i)).I0(60L, TimeUnit.SECONDS);
        }
        rx.c x0 = I0.x0(q18.c);
        cr3.e(x0, "if (isListEmpty || direc…eOn(Threads.netScheduler)");
        return x0;
    }

    public final void S5(List list) {
        ReportPropertyBuilder.e().setEventName("Exposure").setAction("music_tab_exposure").setProperty("from", M5(list)).reportEvent();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public iu4 V3() {
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        vc3 vc3Var = this.v;
        cr3.e(vc3Var, "actionListener");
        return new r25(this, requireContext, vc3Var);
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbChannelFeaturedFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new w32.b().d(new ax0(context, this)).e(this).b(1546, R.layout.card_music_mix_horizontal_list, wa9.class).b(1203, R.layout.card_playlist_middle, yy4.class).a();
    }

    @Override // com.snaptube.premium.fragment.youtube.AdCardInjectFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        if (i == 0 && K3()) {
            S5(list);
        }
        super.X3(list, z, z2, i);
        if (Y4() && z) {
            d3();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean c3() {
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.w.u()) {
            S5(this.w.t());
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setProperty("full_url", this.S);
        bo6.K().h("/list/youtube/music", reportPropertyBuilder);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        r25 r25Var;
        iu4 iu4Var = this.w;
        if (iu4Var != null && !iu4Var.u()) {
            iu4 iu4Var2 = this.w;
            if (iu4Var2 instanceof r25) {
                r25Var = (r25) iu4Var2;
            } else {
                r25Var = null;
            }
            if (r25Var != null) {
                r25Var.k0();
            }
        }
        super.onViewStateRestored(bundle);
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment
    public void v5(Card card, Intent intent) {
        String m = ri0.m(card);
        if (m != null && m.length() > 0) {
            if (intent != null) {
                intent.putExtra(IntentUtil.POS, m);
                return;
            }
            return;
        }
        super.v5(card, intent);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean x4() {
        if (!DeviceUtil.f()) {
            return false;
        }
        return super.x4();
    }
}
