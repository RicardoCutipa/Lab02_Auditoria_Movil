package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.YouTubePlugin;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.mixed_list.recyclerview.ExposureGridLayoutManager;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.youtube.YouTubeHomeFragment;
import com.snaptube.premium.log.LaunchLogger;
import com.snaptube.util.DeviceUtil;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import o.aa9;
import o.aj0;
import o.ax0;
import o.ef5;
import o.ei0;
import o.gi0;
import o.gn6;
import o.gu4;
import o.h36;
import o.hm6;
import o.iu4;
import o.ja9;
import o.jk1;
import o.k93;
import o.o79;
import o.pg5;
import o.ph1;
import o.pu2;
import o.pu6;
import o.q18;
import o.q66;
import o.qu2;
import o.r25;
import o.ru0;
import o.ul3;
import o.w3;
import o.wx1;
import o.xe3;
import o.yh;
/* loaded from: classes4.dex */
public class YouTubeHomeFragment extends YtbListExpandFragment implements ef5, hm6, xe3, k93, gi0 {
    public static final String B0 = "YouTubeHomeFragment";
    public static final String C0 = Uri.parse("/list/banners").buildUpon().appendQueryParameter(TtmlNode.TAG_STYLE, "single").build().toString();
    public xe3 A0;
    public ax0 v0;
    public GridLayoutManager.c x0;
    public RecyclerView.q z0;
    public boolean w0 = true;
    public boolean y0 = false;

    /* loaded from: classes4.dex */
    public class a extends RecyclerView.q {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends GridLayoutManager.c {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            int itemViewType = YouTubeHomeFragment.this.o3().getItemViewType(i);
            if (itemViewType != 1174 && itemViewType != 1176) {
                return 2;
            }
            return 1;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ListPageResponse listPageResponse) {
            if (listPageResponse != null && this.a == 0) {
                YouTubeHomeFragment.this.Z5(listPageResponse);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements pu2 {
        public final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(ListPageResponse listPageResponse) {
            if (this.a == 0) {
                return YouTubeHomeFragment.this.b6(listPageResponse);
            }
            return listPageResponse;
        }
    }

    /* loaded from: classes4.dex */
    public class e extends wx1 {
        public e() {
        }

        @Override // o.wx1, o.qd5
        public void onError(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public class f implements Callable {
        public final /* synthetic */ ListPageResponse a;

        public f(ListPageResponse listPageResponse) {
            this.a = listPageResponse;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            gn6.g("YTB_3");
            q66.b(YouTubeHomeFragment.this.M5(), this.a);
            return null;
        }
    }

    public static /* synthetic */ Boolean P5(ListPageResponse listPageResponse) {
        String str;
        List<Card> list;
        if (listPageResponse != null && (list = listPageResponse.card) != null) {
            boolean z = false;
            if (!list.isEmpty() && listPageResponse.card.get(0) != null && listPageResponse.card.get(0).cardId.intValue() == 2011) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        if (listPageResponse == null) {
            str = "page=null";
        } else {
            str = "page.card=null";
        }
        throw new RuntimeException(str);
    }

    public static /* synthetic */ ListPageResponse Q5(Throwable th) {
        ProductionEnv.toastExceptionForDebugging("RequestApiException", new RuntimeException("banner request fail", th));
        return null;
    }

    public static /* synthetic */ ListPageResponse S5(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
        return null;
    }

    public static /* synthetic */ Boolean T5(ListPageResponse listPageResponse) {
        boolean z;
        if (listPageResponse != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean U5(RxBus.d dVar) {
        boolean z;
        Object obj = dVar.d;
        if ((obj instanceof String) && TextUtils.equals((String) obj, PluginId.YOUTUBE_DATA_ADAPTER.getName())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    public final ListPageResponse J5(ListPageResponse listPageResponse) {
        return listPageResponse.newBuilder().putExtra("preload_cache_key", "preload_cache_key").build();
    }

    public final ListPageResponse K5(ListPageResponse listPageResponse, ListPageResponse listPageResponse2) {
        if (listPageResponse == null) {
            return listPageResponse2;
        }
        Card card = listPageResponse.card.get(0);
        if (card != null && listPageResponse2 != null) {
            ArrayList arrayList = new ArrayList(listPageResponse2.card);
            arrayList.add(0, ei0.y(card).i(16, true).k());
            return listPageResponse2.newBuilder().card(arrayList).build();
        }
        return listPageResponse2;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.premium.fragment.TabHostFragment.c
    public void L1() {
        if (w3() != null && !w3().canScrollVertically(-1) && this.q) {
            q4(true);
            return;
        }
        super.L1();
        q4(true);
    }

    public final rx.c L5(int i) {
        if (i != 0 && this.w.t() != null) {
            return rx.c.O(null);
        }
        if (!X5()) {
            return rx.c.O(null);
        }
        if (ProductionEnv.isLoggable()) {
            String str = B0;
            ProductionEnv.v(str, "send banner request url:" + C0);
        }
        return R4().d(C0, null, -1, false, CacheControl.NORMAL).x0(q18.c).W(yh.c()).C(new pu2() { // from class: o.m79
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean P5;
                P5 = YouTubeHomeFragment.P5((ListPageResponse) obj);
                return P5;
            }
        }).I0(5L, TimeUnit.SECONDS).e0(new pu2() { // from class: o.n79
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse Q5;
                Q5 = YouTubeHomeFragment.Q5((Throwable) obj);
                return Q5;
            }
        });
    }

    public final File M5() {
        return q66.a(PhoenixApplication.B(), YouTubePlugin.YOUTUBE_FIRST_PAGE_CACHE);
    }

    public final rx.c N5() {
        if (!this.w0) {
            return rx.c.O(null);
        }
        this.w0 = false;
        return rx.c.K(new Callable() { // from class: o.k79
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ListPageResponse R5;
                R5 = YouTubeHomeFragment.this.R5();
                return R5;
            }
        }).x0(pu6.d()).e0(new pu2() { // from class: o.l79
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse S5;
                S5 = YouTubeHomeFragment.S5((Throwable) obj);
                return S5;
            }
        });
    }

    public final boolean O5(ListPageResponse listPageResponse) {
        if (listPageResponse.extras.get("preload_cache_key") != null) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ ListPageResponse R5() {
        ListPageResponse a2 = new h36().a();
        if (a2 != null) {
            return J5(a2);
        }
        return null;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        return rx.c.j(N5(), c6(z, i)).C(new pu2() { // from class: o.i79
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean T5;
                T5 = YouTubeHomeFragment.T5((ListPageResponse) obj);
                return T5;
            }
        });
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        ExposureGridLayoutManager exposureGridLayoutManager = new ExposureGridLayoutManager(context, 2);
        b bVar = new b();
        this.x0 = bVar;
        exposureGridLayoutManager.setSpanSizeLookup(bVar);
        return exposureGridLayoutManager;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public iu4 V3() {
        return new r25(this, requireContext(), this.v);
    }

    public final /* synthetic */ void V5(RxBus.d dVar) {
        if (N3()) {
            L1();
        }
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        if (i == 2011) {
            View a2 = ul3.a(viewGroup.getContext(), R.layout.card_carousel_container_yt, viewGroup);
            aj0 aj0Var = new aj0(rxFragment, a2, this);
            aj0Var.s(i, a2);
            return aj0Var;
        } else if (i == 2040) {
            View a3 = ul3.a(viewGroup.getContext(), R.layout.card_login_youtube, viewGroup);
            ja9 ja9Var = new ja9(rxFragment, a3, this);
            ja9Var.s(i, a3);
            return ja9Var;
        } else if (i == 1178) {
            View a4 = ul3.a(viewGroup.getContext(), R.layout.youtube_card_big_cover_video, viewGroup);
            aa9 aa9Var = new aa9(rxFragment, a4, this);
            aa9Var.s(i, a4);
            return aa9Var;
        } else {
            return this.v0.W1(this, viewGroup, i, gu4Var);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        boolean O5 = O5(listPageResponse);
        String str = B0;
        ProductionEnv.d(str, "intercept: " + O5);
        if (O5) {
            return b6(listPageResponse);
        }
        return super.W4(listPageResponse);
    }

    @Override // com.snaptube.premium.fragment.youtube.AdCardInjectFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        if (i == 0 && !Y5()) {
            w3().scrollToPosition(0);
        }
    }

    public final boolean X5() {
        return false;
    }

    public final boolean Y5() {
        if (this.y0 || getActivity() == null || getActivity().getIntent() == null) {
            return false;
        }
        this.y0 = true;
        return getActivity().getIntent().getBooleanExtra("from_theme_night_mode", false);
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
        int b2 = jk1.b(getContext(), 4);
        boolean z = getContext().getResources().getBoolean(R.bool.is_right_to_left);
        o79 o79Var = new o79(getContext(), b2, 2, this.x0);
        o79Var.k(z);
        w3().addItemDecoration(o79Var);
    }

    public final void Z5(ListPageResponse listPageResponse) {
        rx.c.K(new f(listPageResponse)).x0(pu6.d()).v0(new e());
    }

    public final void a6() {
        RxBus.d().c(1110).C(new pu2() { // from class: o.f79
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean U5;
                U5 = YouTubeHomeFragment.U5((RxBus.d) obj);
                return U5;
            }
        }).g(RxBus.f).g(B2(FragmentEvent.DESTROY_VIEW)).s0(new w3() { // from class: o.g79
            @Override // o.w3
            public final void call(Object obj) {
                YouTubeHomeFragment.this.V5((RxBus.d) obj);
            }
        }, new w3() { // from class: o.h79
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.throwExceptForDebugging((Throwable) obj);
            }
        });
    }

    public final ListPageResponse b6(ListPageResponse listPageResponse) {
        ArrayList arrayList = new ArrayList();
        if (!ru0.c(listPageResponse.card)) {
            Card card = null;
            for (Card card2 : listPageResponse.card) {
                if (card2.cardId.intValue() == 2044) {
                    card = card2;
                } else {
                    arrayList.add(card2);
                }
            }
            if (card != null) {
                arrayList.add(Math.min(2, arrayList.size()), card);
            }
        }
        return listPageResponse.newBuilder().card(arrayList).build();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean c3() {
        return false;
    }

    public final rx.c c6(boolean z, int i) {
        return rx.c.S0(L5(i), super.S4(z, i).S(new d(i)).w(new c(i)), new qu2() { // from class: o.j79
            @Override // o.qu2
            public final Object a(Object obj, Object obj2) {
                ListPageResponse K5;
                K5 = YouTubeHomeFragment.this.K5((ListPageResponse) obj, (ListPageResponse) obj2);
                return K5;
            }
        });
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void d4() {
        super.d4();
        PhoenixApplication.E.K("feedStreamRequest");
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void d5(boolean z, int i) {
        if (i == 0 && Z4()) {
            return;
        }
        if (i == 0) {
            g5(null);
        }
        super.d5(z, i);
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String str;
        if (context != null && card != null && intent != null) {
            str = intent.getAction();
        } else {
            str = "";
        }
        if (!"phoenix.intent.action.foryou.list_expand".equals(str) && !"phoenix.intent.action.video.list_expand".equals(str)) {
            return super.g0(context, card, intent);
        }
        return u5(card);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void g4(List list, int i) {
        super.g4(list, i);
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.j("feedStreamRequest");
        launchLogger.C("feedStreamRequest");
    }

    @Override // o.xe3
    public rx.c j2(VideoDetailInfo videoDetailInfo) {
        return this.A0.j2(videoDetailInfo);
    }

    @Override // o.gi0
    public boolean o1(Card card) {
        if (card.cardId.intValue() != 2044) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.v0 = new ax0(context, this);
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        if (w3() != null && w3().canScrollVertically(-1) && this.q && Config.Z4()) {
            super.L1();
            q4(true);
            return true;
        }
        return false;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a6();
        this.A0 = ph1.a;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (w3() != null) {
            w3().removeOnScrollListener(this.z0);
            w3().setAdapter(null);
        }
        j3();
        super.onDestroyView();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void onLoadMore() {
        d5(true, !N3());
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        b5();
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (w3() != null) {
            this.z0 = new a();
            w3().addOnScrollListener(this.z0);
            pg5.b(w3(), "feed_stream_one_rendering");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        iu4 iu4Var = this.w;
        if (iu4Var != null && !iu4Var.u()) {
            ((r25) this.w).k0();
        }
        super.onViewStateRestored(bundle);
    }

    @Override // o.xe3
    public void u0(VideoDetailInfo videoDetailInfo) {
        this.A0.u0(videoDetailInfo);
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean x4() {
        if (DeviceUtil.f() && N3()) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
