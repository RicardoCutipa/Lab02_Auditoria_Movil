package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.YtbPlaylistFragment;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.comment.CommentDealController;
import com.snaptube.premium.onlineaudio.OnlineAudioUtils;
import com.snaptube.premium.playback.PlaylistViewModel;
import com.snaptube.premium.playback.detail.VideoPlaybackController;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import com.snaptube.premium.views.PlayerListInfoViewHolder;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.snaptube.premium.youtube.b;
import com.snaptube.premium.youtube.comment.RecommendsRepository;
import com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import o.a83;
import o.ax0;
import o.b32;
import o.b89;
import o.bl1;
import o.ct2;
import o.dl1;
import o.ee1;
import o.ei0;
import o.fb1;
import o.gu4;
import o.hd9;
import o.he3;
import o.hm6;
import o.ih3;
import o.ij;
import o.jm8;
import o.lh3;
import o.ma9;
import o.nh3;
import o.og8;
import o.p34;
import o.q18;
import o.rd5;
import o.re3;
import o.ri0;
import o.ru0;
import o.sh5;
import o.v7;
import o.vc3;
import o.vm8;
import o.vv7;
import o.w3;
import o.wu4;
import o.wv0;
import o.x7;
import o.xd7;
import o.xv0;
import o.y69;
import o.yd7;
import o.zd3;
/* loaded from: classes3.dex */
public class YtbPlaylistFragment extends BaseSnaptubeFragment implements hm6, re3, a83, y69.d {
    public ma9 A0;
    public String B0;
    public d C0;
    public Card D0;
    public boolean E0;
    public String F0;
    public String G0;
    public xd7 H0;
    public View I0;
    public String M0;
    public String N0;
    public String O0;
    public com.snaptube.premium.youtube.comment.a R0;
    public RecommendsRepository S0;
    public PlaylistViewModel T0;
    public b.C0449b U0;
    public WeakReference V0;
    public List W0;
    public List X0;
    public CommentDealController Z;
    public boolean Z0;
    public ax0 v0;
    public nh3 w0;
    public ct2 x0;
    @Inject
    dl1 y0;
    @Inject
    ih3 z0;
    public wu4 f0 = null;
    public boolean J0 = true;
    public boolean K0 = false;
    public Card L0 = null;
    public boolean P0 = false;
    public boolean Q0 = false;
    public boolean Y0 = true;

    /* loaded from: classes3.dex */
    public class a implements RecommendsRepository.c {
        public a() {
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void a() {
            YtbPlaylistFragment.this.r6();
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void b() {
            YtbPlaylistFragment.this.r6();
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void c() {
            YtbPlaylistFragment.this.r6();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YtbPlaylistFragment.this.onLoadMore();
        }
    }

    /* loaded from: classes3.dex */
    public class c extends wu4 {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g0(View view) {
            if (YtbPlaylistFragment.this.S0 != null) {
                YtbPlaylistFragment.this.S0.o();
            }
        }

        @Override // o.wu4, o.xc3
        public void m(Card card) {
        }

        @Override // o.xc3
        public void s(int i, View view) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.qc9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    YtbPlaylistFragment.c.this.g0(view2);
                }
            });
        }

        public c(RxFragment rxFragment, View view, vc3 vc3Var) {
            super(rxFragment, view, vc3Var);
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
        void a();

        void b();
    }

    private int I5() {
        List t;
        gu4 o3 = o3();
        if (o3 != null && (t = o3.t()) != null && !t.isEmpty()) {
            for (int i = 0; i < t.size(); i++) {
                Card card = (Card) t.get(i);
                if (card != null && card.cardId.intValue() == 1) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    private int J5(int i) {
        if (ri0.G(i)) {
            return R.layout.card_ad_unit;
        }
        if (i != 1004) {
            if (i != 1023) {
                if (i != 1178) {
                    if (i != 1183) {
                        if (i != 1206) {
                            if (i != 2015) {
                                if (i != 1174) {
                                    if (i != 1175) {
                                        if (i != 1193) {
                                            if (i != 1194) {
                                                if (i != 1203) {
                                                    if (i != 1204) {
                                                        return ax0.a(i);
                                                    }
                                                    return R.layout.youtube_card_recommend;
                                                }
                                                return R.layout.watch_recommend_card_playlist_big;
                                            }
                                            return R.layout.ytb_card_comment_item;
                                        }
                                        return R.layout.ytb_card_comment_header;
                                    }
                                    return R.layout.card_playlist_info;
                                }
                                return R.layout.youtube_card_recommend;
                            }
                            return R.layout.card_snaplist_horizontal_play;
                        }
                        return R.layout.watch_recommend_card_playlist_big;
                    }
                    return R.layout.card_watch_header_ytb;
                }
                return R.layout.youtube_watch_recommend_big_cover_video;
            }
            return R.layout.card_youtube_video_header_auto_play;
        }
        return R.layout.card_video_details;
    }

    public static /* synthetic */ void S5(VideoPlaybackController videoPlaybackController, View view, he3 he3Var, View view2) {
        String E0 = videoPlaybackController.E0();
        if (view != null && E0 != null) {
            ViewAnimatorHelper.G(he3Var.getActivity(), view, view2, E0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W5(RxBus.d dVar) {
        int i = dVar.a;
        if (i != 1013 && i != 1014) {
            if (i == 1263) {
                this.D0 = (Card) dVar.d;
                return;
            }
            return;
        }
        nh3 nh3Var = this.w0;
        if (nh3Var != null) {
            nh3Var.X();
        }
    }

    private void Z5(String str) {
        this.U = null;
        PlaylistViewModel playlistViewModel = this.T0;
        if (playlistViewModel != null) {
            playlistViewModel.a = str;
        }
        this.Z0 = true;
        this.Y0 = true;
        this.Z.d.clear();
    }

    private void l6() {
        s4(o3(), v7.a, 3);
    }

    private void q6() {
        AdsPos adsPos = AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER;
        b.d Z = PhoenixApplication.B().x().Z(adsPos.pos());
        if (this.R0 != null) {
            int H5 = H5();
            int I5 = I5();
            if (I5 != -1) {
                v7.i(o3(), adsPos.pos(), Z, -1, false, H5, I5);
            } else {
                v7.j(o3(), adsPos.pos(), Z, -1, false, H5);
            }
        }
        s4(o3(), v7.a, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r6() {
        Card T = this.R0.T();
        Card i0 = this.R0.i0();
        if (i0 == null) {
            o3().z(T);
        } else {
            o3().M(T, i0);
        }
    }

    private void t4() {
        RxBus.d().c(1013, 1014, 1263).g(A2()).g(RxBus.f).s0(new w3() { // from class: o.mc9
            @Override // o.w3
            public final void call(Object obj) {
                YtbPlaylistFragment.this.W5((RxBus.d) obj);
            }
        }, new w3() { // from class: o.nc9
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.logException("RxjavaExecuteException", (Throwable) obj);
            }
        });
    }

    public final boolean B5() {
        if (ru0.c(this.w.t()) || this.w.t().size() != 1 || this.w.s(0) != this.L0) {
            return false;
        }
        return true;
    }

    public final void C5() {
        ei0 A = ei0.x().w(1175).A(ei0.x().w(1175).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, this.M0).k());
        if (!TextUtils.isEmpty(this.S)) {
            Intent intent = new Intent("snaptube.intent.action.DOWNLOAD_ALL", Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/youtube/playlist").appendQueryParameter("url", Uri.parse(this.S).getQueryParameter("url")).build());
            intent.putExtra(IntentUtil.POS, this.G0);
            A.c(30006, intent.toUri(1));
        }
        Card k = A.k();
        this.L0 = k;
        this.w.k(0, k);
    }

    public final void D5() {
        RecommendsRepository X = this.R0.X();
        this.S0 = X;
        if (X == null) {
            return;
        }
        X.g(R4(), new a());
    }

    public final void E5() {
        final VideoPlaybackController k;
        com.snaptube.premium.minibar.c cVar = com.snaptube.premium.minibar.c.a;
        cVar.x(vv7.i(getContext()));
        List c2 = OnlineAudioUtils.c(o3().t(), 1204);
        OnlineAudioUtils.a(c2, false, L5(c2, this.B0), this.B0);
        final he3 O5 = O5();
        if (O5 == null || (k = O5.k()) == null) {
            return;
        }
        final BasePlayerView J0 = k.J0();
        final View f = cVar.f(requireActivity());
        if (f == null) {
            return;
        }
        f.post(new Runnable() { // from class: o.lc9
            @Override // java.lang.Runnable
            public final void run() {
                YtbPlaylistFragment.S5(VideoPlaybackController.this, J0, O5, f);
            }
        });
        O5.J();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_video_playlist;
    }

    public final void F5() {
        if (this.D0 == null) {
            this.D0 = ei0.x().w(1183).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, ri0.h(this.A0.j(), Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).k();
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof he3) {
            ((he3) parentFragment).A0();
        }
    }

    public final List G5(List list) {
        if (!this.E0 && this.w.getItemCount() > 0 && !ru0.c(list) && !B5()) {
            this.E0 = false;
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Card card = (Card) it2.next();
                if (card.cardId.intValue() != 1175) {
                    arrayList.add(card);
                }
            }
            return arrayList;
        }
        this.E0 = false;
        return k6(list);
    }

    public final int H5() {
        gu4 o3;
        if (!this.Q0 || ru0.c(this.W0) || (o3 = o3()) == null) {
            return -1;
        }
        List t = o3.t();
        if (ru0.c(t)) {
            return -1;
        }
        for (int i = 0; i < t.size(); i++) {
            Card card = (Card) t.get(i);
            if (card != null && card.cardId.intValue() == 1178) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        this.Z.N(view);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean I3(boolean z, int i, int i2) {
        if (this.Q0 && this.P0 && !z) {
            return true;
        }
        return false;
    }

    public final WeakReference K5() {
        for (Fragment parentFragment = getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof lh3) {
                return new WeakReference((lh3) parentFragment);
            }
        }
        return null;
    }

    public final long L5(List list, String str) {
        if (TextUtils.isEmpty(str) && !list.isEmpty()) {
            str = ((sh5) list.get(0)).l();
        }
        if (this.w0 != null && !TextUtils.isEmpty(str)) {
            return this.w0.y(str);
        }
        return 0L;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.xe5
    public void M(boolean z, Intent intent) {
        this.E0 = true;
        ma9 ma9Var = this.A0;
        if (ma9Var != null) {
            ma9Var.M(z, intent);
        }
        this.Z.V();
        d6();
    }

    public Card M5() {
        int size;
        List t = this.w.t();
        if (t == null) {
            size = 0;
        } else {
            size = t.size();
        }
        for (int i = 0; i < size; i++) {
            Card card = (Card) t.get(i);
            if (card.cardId.intValue() == 1174 || card.cardId.intValue() == 1204) {
                return card;
            }
        }
        return null;
    }

    public final String N5() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof VideoPlaybackFragment) {
            return ((VideoPlaybackFragment) parentFragment).E3();
        }
        return null;
    }

    public final he3 O5() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof he3) {
            return (he3) parentFragment;
        }
        return null;
    }

    public Card P5() {
        return this.D0;
    }

    public final void Q5() {
        ma9 ma9Var = this.A0;
        if (ma9Var != null) {
            ma9Var.m(null);
        }
        ma9 v = this.y0.v(m(), this.B0);
        this.A0 = v;
        v.m(this);
    }

    public final boolean R5(Throwable th) {
        while (th != null) {
            if ("cannot find playlist".equals(th.getMessage())) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        int v3;
        if (this.Q0) {
            if (TextUtils.isEmpty(this.T0.a)) {
                return vm8.d();
            }
            boolean isEmpty = TextUtils.isEmpty(this.U);
            this.Z0 = isEmpty;
            if (isEmpty) {
                this.U = this.T0.a;
            }
            p34 R4 = R4();
            String str = this.U;
            if (this.Z0) {
                v3 = 0;
            } else {
                v3 = v3();
            }
            return R4.d("/youtube/comment", str, v3, true, CacheControl.NORMAL);
        }
        return this.A0.i(z, i);
    }

    public final /* synthetic */ void T5() {
        yd7.a(this.H0);
        this.K0 = false;
    }

    public final /* synthetic */ void U5(Boolean bool) {
        boolean z;
        if (bool.booleanValue()) {
            D5();
            return;
        }
        this.P0 = false;
        gu4 o3 = o3();
        if (w3() != null && w3().isComputingLayout()) {
            z = true;
        } else {
            z = false;
        }
        o3.r(false, z);
    }

    public final /* synthetic */ void V5(List list) {
        boolean z;
        gu4 o3 = o3();
        if (w3() != null && w3().isComputingLayout()) {
            z = true;
        } else {
            z = false;
        }
        o3.r(false, z);
        if (ru0.c(list)) {
            this.P0 = false;
            return;
        }
        this.P0 = true;
        this.W0 = list;
        n4(Boolean.TRUE);
        if (this.Q0) {
            m6();
        }
    }

    @Override // o.re3
    public void W0() {
        if (!this.w.v()) {
            return;
        }
        onLoadMore();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        if (this.Q0) {
            this.T0.a = listPageResponse.nextOffset;
        }
        return listPageResponse;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        d dVar;
        if (this.Q0) {
            a6(list, z, z2, i);
            return;
        }
        super.X3(G5(list), z, z2, i);
        this.X0 = this.w.t();
        this.x0.h.setVisibility(0);
        l6();
        o6();
        n6();
        this.y0.d();
        nh3 nh3Var = this.w0;
        if (nh3Var != null) {
            nh3Var.X();
        }
        if (z2 && (dVar = this.C0) != null) {
            dVar.b();
        }
        if (!this.Q0) {
            this.Q0 = h4();
        }
        if (this.Q0) {
            Y5();
        }
    }

    public final void Y5() {
        boolean z;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof he3) {
            this.y0.f(((he3) parentFragment).getIntent());
        }
        this.T0.T(this.y0, this.V0, this.U0, this.R0);
        gu4 o3 = o3();
        if (w3() != null && w3().isComputingLayout()) {
            z = true;
        } else {
            z = false;
        }
        o3.r(true, z);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        super.Z3(th);
        d dVar = this.C0;
        if (dVar != null) {
            dVar.a();
        }
        if (R5(th) && getActivity() != null && !TextUtils.isEmpty(this.B0)) {
            NavigationManager.T0(getActivity(), og8.n(Uri.parse(this.B0), "list").toString(), "playlist_not_find");
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void a4(View view, boolean z) {
        View view2;
        if (B5()) {
            i6();
        } else if (!z && !this.K0 && (view2 = this.I0) != null) {
            this.K0 = true;
            ViewAnimator.i(view2).b(1.0f, 0.0f).f(250L).m(new ij() { // from class: o.kc9
                @Override // o.ij
                public final void onStop() {
                    YtbPlaylistFragment.this.T5();
                }
            }).s(100L).r();
        } else {
            super.a4(view, z);
        }
    }

    public final void a6(List list, boolean z, boolean z2, int i) {
        boolean z3;
        boolean z4 = true;
        if (!ru0.c(list) && list.size() == 1 && ((Card) list.get(0)).cardId.intValue() == 1198) {
            o3().r(false, (w3() == null || !w3().isComputingLayout()) ? false : false);
            return;
        }
        if (!vm8.e(list) && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        super.X3(list, z, z3, 1);
        if (!ru0.c(list)) {
            if (!vm8.e(list)) {
                this.Z0 = false;
            } else {
                o3().r(false, (w3() == null || !w3().isComputingLayout()) ? false : false);
            }
            this.Z.d.addAll(list);
        }
    }

    @Override // o.hm6
    /* renamed from: b6 */
    public wu4 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 jm8Var;
        wu4 wu4Var;
        int J5 = J5(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(J5, viewGroup, false);
        ee1.f(inflate, J5);
        if (i == 1175) {
            wu4Var = new PlayerListInfoViewHolder(this, inflate, this, gu4Var, this.A0);
        } else if (ri0.G(i)) {
            wu4Var = new x7(this, inflate, this);
        } else {
            if (i == 1023) {
                jm8Var = new bl1(rxFragment, inflate, this.v);
            } else if (i != 1174 && i != 1204) {
                if (i == 1193) {
                    jm8Var = new y69(rxFragment, inflate, this, this);
                } else if (i == 1194) {
                    jm8Var = new YouTubeCommentViewHolder(rxFragment, inflate, this);
                } else if (i == 1192) {
                    jm8Var = new c(rxFragment, inflate, this);
                } else if (i == 1198) {
                    jm8Var = new wv0(rxFragment, inflate, this.v);
                } else if (i == 1178) {
                    jm8Var = new b89(rxFragment, inflate, this);
                } else if (i != 1203 && i != 1206) {
                    wu4Var = null;
                } else {
                    jm8Var = new hd9(rxFragment, inflate, this.v);
                }
            } else {
                jm8Var = new jm8(rxFragment, inflate, this, this.A0);
            }
            wu4Var = jm8Var;
        }
        if (wu4Var != null) {
            wu4Var.s(i, inflate);
        } else {
            wu4Var = this.v0.W1(this, viewGroup, i, gu4Var);
        }
        if (wu4Var instanceof b32) {
            View view = wu4Var.itemView;
            view.setBackgroundColor(view.getResources().getColor(R.color.bg_dark));
        }
        return wu4Var;
    }

    public final void c6() {
        VideoPlaybackController k;
        he3 O5 = O5();
        if (O5 == null || (k = O5.k()) == null) {
            return;
        }
        k.A1();
    }

    public final void d6() {
        if (this.Q0) {
            e6();
            Y5();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void e5(boolean z, int i) {
        if (this.J0) {
            this.J0 = false;
            C5();
            c4(z);
            return;
        }
        if (this.Q0 && this.P0 && this.Y0) {
            this.Y0 = false;
            this.U = null;
        }
        super.e5(z, i);
    }

    public final void e6() {
        this.P0 = false;
        this.Y0 = true;
        if (!ru0.c(this.W0)) {
            this.W0.clear();
        }
        this.Z.d.clear();
        this.Z.r();
        m6();
    }

    public void f6(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Bundle arguments;
        if (getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = getArguments();
        }
        arguments.putString("recommend_url", str);
        arguments.putString(CampaignEx.JSON_KEY_VIDEO_URL, str2);
        arguments.putString("query", str3);
        arguments.putString("query_from", str4);
        arguments.putString(IntentUtil.VIDEO_TITLE, str5);
        arguments.putString(IntentUtil.POS, str6);
        arguments.putString("playlistTitle", str7);
        setArguments(arguments);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String str;
        String path;
        if (card != null && 2 == card.cardId.intValue() && this.Q0 && !this.P0) {
            RecommendsRepository recommendsRepository = this.S0;
            if (recommendsRepository != null) {
                recommendsRepository.o();
            }
            return true;
        }
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if ("android.intent.action.VIEW".equals(str)) {
            if (intent.getData() == null) {
                path = "";
            } else {
                path = intent.getData().getPath();
            }
            if (path != null && path.startsWith("/watch")) {
                intent.putExtra("isPlaylist", true);
            }
        } else if ("action_click_more".equals(str)) {
            F5();
        } else if ("action_click_listen_all".equals(str)) {
            E5();
        } else if ("snaptube.intent.action.DOWNLOAD".equals(str)) {
            c6();
        }
        intent.putExtra("from_playlist", true);
        intent.putExtra("query", this.F0);
        intent.putExtra("query_from", this.G0);
        if (!intent.hasExtra("from")) {
            intent.putExtra("from", N5());
        }
        return super.g0(context, card, intent);
    }

    public void g6(d dVar) {
        this.C0 = dVar;
    }

    public final void h6() {
        this.T0.N().i(getViewLifecycleOwner(), new rd5() { // from class: o.oc9
            @Override // o.rd5
            public final void onChanged(Object obj) {
                YtbPlaylistFragment.this.U5((Boolean) obj);
            }
        });
        this.R0.C();
        this.R0.W().i(getViewLifecycleOwner(), new rd5() { // from class: o.pc9
            @Override // o.rd5
            public final void onChanged(Object obj) {
                YtbPlaylistFragment.this.V5((List) obj);
            }
        });
    }

    @Override // o.y69.d
    public void i0(String str) {
        if (this.w == null) {
            return;
        }
        xv0.g();
        this.w.A(this.Z.d);
        Z5(str);
        J4();
    }

    @Override // o.y69.d
    public void i1(int i) {
        this.Z.h = i;
    }

    public final void i6() {
        xd7 xd7Var = this.H0;
        if (xd7Var == null) {
            this.H0 = yd7.b(D2(R.id.skeleton_view_place_holder), R.layout.layout_skeleton_ytb_play_list);
        } else {
            xd7Var.a();
        }
        this.I0 = D2(R.id.skeleton_ytb_play_list);
    }

    public final Card j6(Card card) {
        String B = ri0.B(card);
        if (!TextUtils.isEmpty(B) && TextUtils.equals(this.M0, B)) {
            return card;
        }
        ArrayList arrayList = new ArrayList(card.annotation);
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((CardAnnotation) it2.next()).annotationId.intValue() == 20001) {
                it2.remove();
                break;
            }
        }
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(this.M0).build());
        return card.newBuilder().annotation(arrayList).build();
    }

    public final List k6(List list) {
        if (!TextUtils.isEmpty(this.M0) && !ru0.c(list)) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Card card = (Card) it2.next();
                if (card.cardId.intValue() == 1175) {
                    arrayList.add(j6(card));
                } else {
                    arrayList.add(card);
                }
            }
            return arrayList;
        }
        return list;
    }

    public void m6() {
        if (ru0.c(this.X0)) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.X0);
        if (!ru0.c(this.W0)) {
            arrayList.addAll(this.W0);
        }
        if (!ru0.c(this.Z.d)) {
            arrayList.addAll(this.Z.d);
        }
        o3().q(arrayList);
        q6();
    }

    public final void n6() {
        if (this.w.t() != null && !this.w.t().isEmpty()) {
            this.x0.b.setVisibility(0);
        } else {
            this.x0.b.setVisibility(8);
        }
    }

    public final void o6() {
        if (this.A0.h() != null && this.A0.f() <= 0 && this.w.v()) {
            q18.a.post(new b());
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ((com.snaptube.premium.activity.a) fb1.a(context)).i(this);
        this.R0 = (com.snaptube.premium.youtube.comment.a) new n(requireActivity()).a(com.snaptube.premium.youtube.comment.a.class);
        this.T0 = (PlaylistViewModel) new n(requireActivity()).a(PlaylistViewModel.class);
        this.U0 = com.snaptube.premium.youtube.b.a(requireActivity());
        this.V0 = K5();
        this.v0 = new ax0(context, this);
        if (getParentFragment() instanceof zd3) {
            this.w0 = ((zd3) getParentFragment()).k();
        }
        t4();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Z = new CommentDealController(this, this.z0, this.R0);
        getLifecycle().a(this.Z);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.B0 = arguments.getString(CampaignEx.JSON_KEY_VIDEO_URL, null);
            this.F0 = arguments.getString("query");
            this.G0 = arguments.getString("query_from");
            this.N0 = arguments.getString(IntentUtil.VIDEO_TITLE);
            this.M0 = arguments.getString("playlistTitle");
            this.O0 = arguments.getString(IntentUtil.POS);
        }
        Q5();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        ma9 ma9Var = this.A0;
        if (ma9Var != null) {
            ma9Var.m(null);
            this.A0 = null;
        }
        RecommendsRepository recommendsRepository = this.S0;
        if (recommendsRepository != null) {
            recommendsRepository.q();
        }
        super.onDestroy();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.Z.W();
        yd7.a(this.H0);
        this.H0 = null;
        this.I0 = null;
        this.x0 = null;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        w3().setVerticalScrollBarEnabled(false);
        h6();
        this.x0 = ct2.a(view);
        o6();
    }

    public void p6(String str, String str2, VideoDetailInfo videoDetailInfo) {
        if (this.w != null && !TextUtils.isEmpty(str2) && !str2.equals(this.B0)) {
            this.B0 = str2;
            if (videoDetailInfo != null) {
                this.M0 = videoDetailInfo.S;
                this.N0 = videoDetailInfo.l;
                this.O0 = videoDetailInfo.g;
            }
            this.D0 = null;
            Q5();
            this.y0.d();
            nh3 nh3Var = this.w0;
            if (nh3Var != null) {
                nh3Var.X();
            }
            this.w.notifyDataSetChanged();
            if (this.Q0) {
                e6();
            }
            Y5();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int s3() {
        return R.layout.video_detail_no_data_tips_view;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int u3() {
        return R.layout.no_network_tips_view;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
