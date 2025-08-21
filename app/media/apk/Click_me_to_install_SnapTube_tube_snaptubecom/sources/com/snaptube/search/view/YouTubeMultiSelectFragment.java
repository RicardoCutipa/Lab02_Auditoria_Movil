package com.snaptube.search.view;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel;
import com.snaptube.premium.search.model.PlaylistInfo;
import com.snaptube.search.SearchResult;
import com.snaptube.search.view.YouTubeMultiSelectFragment;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import o.ax0;
import o.e08;
import o.gu4;
import o.hm6;
import o.l21;
import o.nr7;
import o.pu2;
import o.q18;
import o.qr7;
import o.ri0;
import o.sx4;
import o.th3;
import o.vc3;
import o.w3;
import o.yc3;
import o.yh;
import o.yv6;
import o.zr7;
import o.zx4;
import rx.c;
/* loaded from: classes4.dex */
public class YouTubeMultiSelectFragment extends YouTubeVideoListFragment implements hm6, yv6, yc3 {
    public zx4 Z0;
    public int a1;
    public int b1;
    public String c1;
    public PlaylistInfo d1;
    public String e1;
    public String f1;
    public String g1;
    public hm6 h1;
    public qr7 i1;
    public final String j1 = "https://s.ytimg.com/yts/img/no_thumbnail-vfl4t3-4R.jpg";

    /* loaded from: classes4.dex */
    public class a implements pu2 {
        public a() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(Card card) {
            boolean z;
            if (card.action != null) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements pu2 {
        public b() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(SearchResult searchResult) {
            if (searchResult != null && searchResult.getEntities() != null && searchResult.getEntities().size() > 0 && searchResult.getEntities().get(0).isPlaylistInfo()) {
                YouTubeMultiSelectFragment.this.d1 = searchResult.getEntities().get(0).getPlaylistInfo();
            }
            YouTubeMultiSelectFragment.this.i6(searchResult);
            return rx.c.I(YouTubeMultiSelectFragment.this.J0);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements c.a {
        public final /* synthetic */ th3 a;
        public final /* synthetic */ String b;

        /* loaded from: classes4.dex */
        public class a implements w3 {
            public final /* synthetic */ nr7 a;

            public a(nr7 nr7Var) {
                this.a = nr7Var;
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(SearchResult searchResult) {
                if (this.a.isUnsubscribed()) {
                    return;
                }
                if (TextUtils.isEmpty(searchResult.getNextOffset())) {
                    this.a.onCompleted();
                    return;
                }
                nr7 nr7Var = this.a;
                c cVar = c.this;
                nr7Var.onNext(YouTubeMultiSelectFragment.this.v6(cVar.a, cVar.b, searchResult.getNextOffset()).w(c.this.b(this.a)));
            }
        }

        public c(th3 th3Var, String str) {
            this.a = th3Var;
            this.b = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            if (nr7Var.isUnsubscribed()) {
                return;
            }
            nr7Var.onNext(YouTubeMultiSelectFragment.this.v6(this.a, this.b, null).w(b(nr7Var)));
        }

        public w3 b(nr7 nr7Var) {
            return new a(nr7Var);
        }
    }

    @Override // o.yc3
    public boolean D0(Card card) {
        return x6(card);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return this.Z0.s();
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment, com.snaptube.premium.fragment.AutoPlayableListFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        this.Z0.N(this.w);
        RecyclerView w3 = w3();
        if (w3 != null) {
            w3.setItemAnimator(null);
        }
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        this.Z0.K();
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment, o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        return this.Z0.G(rxFragment, viewGroup, i, gu4Var);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void a4(View view, boolean z) {
        super.a4(view, z);
        this.Z0.J(view, z);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public float g3() {
        return 0.0f;
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment
    public boolean n6() {
        return false;
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.h1 = new ax0(context, (vc3) context);
        this.X0 = false;
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment, com.snaptube.premium.fragment.PlayableListFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ChooseFormatAdRewardViewModel.j.d();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.a1 = arguments.getInt("batch_select_size");
            this.b1 = arguments.getInt("list_size");
            this.c1 = arguments.getString(BaseYoutubeDataAdapter.YTB_PLAYLIST);
            this.e1 = arguments.getString("action_type");
            this.g1 = arguments.getString("query");
            this.f1 = arguments.getString("query_from");
        }
        zx4 a2 = sx4.a(this.e1, this, this.H0, this, this.T0, this.U0, this.a1, this.b1);
        this.Z0 = a2;
        a2.Q(this.I0);
        this.Z0.P(this.c1);
        this.Z0.R(this.g1);
        this.Z0.S(this.f1);
        this.Z0.U(this.h1);
        this.Z0.E(bundle);
        V1().B0(this.g1, this.f1);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.Z0.F(super.onCreateView(layoutInflater, viewGroup, bundle));
    }

    @Override // com.snaptube.premium.fragment.AutoPlayableListFragment, com.snaptube.premium.fragment.PlayableListFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.Z0.I();
        zr7.a(this.i1);
        super.onDestroyView();
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void onLoadMore() {
        if (this.Z0.x()) {
            super.onLoadMore();
            return;
        }
        d4();
        zr7.a(this.i1);
        l21 f0 = u6(this.S0, this.H0).C(new a()).f0();
        f0.A0(w6()).W(yh.c()).O0().g(B2(FragmentEvent.DESTROY_VIEW)).s0(new w3() { // from class: o.y79
            @Override // o.w3
            public final void call(Object obj) {
                YouTubeMultiSelectFragment.this.y6((List) obj);
            }
        }, this.Y0);
        this.i1 = f0.Y0();
    }

    public final rx.c u6(th3 th3Var, String str) {
        return rx.c.i(rx.c.m(new c(th3Var, str))).k(new b()).x0(q18.c);
    }

    public rx.c v6(th3 th3Var, String str, String str2) {
        if (YouTubeVideoListFragment.l6(this.F0)) {
            return th3.a.a(th3Var, str, str2);
        }
        return th3.a.b(th3Var, str, str2);
    }

    public final int w6() {
        int n;
        if (this.Z0.n() >= Integer.MAX_VALUE - v3()) {
            n = this.Z0.n();
        } else {
            n = this.Z0.n() + v3();
        }
        int i = this.b1;
        if (i > 0) {
            return Math.min(n, i);
        }
        return n;
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment, o.hm6
    public int x0(int i, Card card) {
        return this.Z0.r(i, card);
    }

    public boolean x6(Card card) {
        if (card == null || !this.Z0.w(card.action) || TextUtils.isEmpty(ri0.h(card, 20004)) || TextUtils.equals(ri0.h(card, 20002), "https://s.ytimg.com/yts/img/no_thumbnail-vfl4t3-4R.jpg")) {
            return false;
        }
        String h = ri0.h(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
        if (TextUtils.isEmpty(h) || (h.startsWith("[") && h.endsWith("]") && e08.f("\\[", h) == 1 && e08.f("\\]", h) == 1)) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ void y6(List list) {
        X3(list, !TextUtils.isEmpty(this.G0), false, 1);
        this.Z0.g();
        this.Z0.W();
    }

    @Override // com.snaptube.search.view.YouTubeVideoListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
