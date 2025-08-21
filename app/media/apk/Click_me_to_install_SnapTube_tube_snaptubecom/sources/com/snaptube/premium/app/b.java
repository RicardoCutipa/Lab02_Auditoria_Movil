package com.snaptube.premium.app;

import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.dywx.hybrid.handler.AdHandler;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.ad.mediation.repository.AdRepositoryManager;
import com.snaptube.ad.preload.AdResourceService;
import com.snaptube.ads.AdVastWebView;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.ads.feedback.AdFeedbackDataManager;
import com.snaptube.ads.feedback.newui.AdFeedbackFragment;
import com.snaptube.ads.mraid.MraidPresenter;
import com.snaptube.ads.mraid.MraidPresenter_MembersInjector;
import com.snaptube.ads.mraid.download.IDownloadDelegate;
import com.snaptube.ads.mraid.handler.NativeApiUrlHandler;
import com.snaptube.ads.mraid.handler.NativeApiUrlHandler_MembersInjector;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.ads.selfbuild.AdNotificationManager;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads.view.AdBanner;
import com.snaptube.ads.view.SplashAdView;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.plugin.login.IYTWebViewSignInPlugin;
import com.snaptube.mixed_list.fragment.AbstractMultiTabFragment;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.mixed_list.view.card.PlayableViewHolder;
import com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.AdRewardLoader;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel;
import com.snaptube.premium.activity.BaseMixedListActivity;
import com.snaptube.premium.activity.CleanActivity;
import com.snaptube.premium.activity.CleanSettingActivity;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.LandingActivity;
import com.snaptube.premium.activity.SimpleInterstitialAdActivity;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.activity.YtbPlaylistFragment;
import com.snaptube.premium.activity.YtbVideoDetailsFragment;
import com.snaptube.premium.activity.a;
import com.snaptube.premium.activity.i;
import com.snaptube.premium.activity.j;
import com.snaptube.premium.activity.k;
import com.snaptube.premium.app.d;
import com.snaptube.premium.dialog.DownloadAndSharePopupFragment;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.fragment.youtube.YouTubeLoginFragment;
import com.snaptube.premium.fragment.youtube.YtbWaterFallCommentsFragment;
import com.snaptube.premium.home.SearchHomeFragment;
import com.snaptube.premium.home.viewmodel.SearchHomeViewModel;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.snaptube.premium.mixed_list.view.card.YoutubeHistoryListVideoHeaderCardViewHolder;
import com.snaptube.premium.playback.detail.VideoPlaybackController;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import com.snaptube.premium.playback.detail.YoutubePlaybackTracker;
import com.snaptube.premium.playback.window.PlayerWindowController;
import com.snaptube.premium.preview.audio.AudioPreviewAdController;
import com.snaptube.premium.reyclerbin.db.AppDatabase;
import com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl;
import com.snaptube.premium.shorts.ShortsPlayViewModel;
import com.snaptube.premium.sites.SpeedDialFragment;
import com.snaptube.premium.youtube.PlaylistVideoFragment;
import com.snaptube.premium.ytb_playlist.WatchHistoryAction;
import com.snaptube.search.view.SearchResultListFragment;
import com.snaptube.search.view.YouTubeVideoListFragment;
import com.snaptube.search.viewmodel.InsSearchViewModel;
import com.snaptube.taskManager.TaskMessageCenter;
import net.pubnative.mediation.config.PubnativeConfigManager;
import net.pubnative.mediation.config.PubnativeConfigManager_MembersInjector;
import net.pubnative.mediation.dragger.PubnativeMediationDelegate;
import net.pubnative.mediation.utils.WaterfallPlugin;
import net.pubnative.mediation.utils.WaterfallPlugin_MembersInjector;
import o.a00;
import o.a15;
import o.a65;
import o.a76;
import o.ad;
import o.ae;
import o.af;
import o.ak0;
import o.an0;
import o.an3;
import o.aq;
import o.ar;
import o.au5;
import o.ax0;
import o.b15;
import o.bb3;
import o.bd;
import o.bf;
import o.bh8;
import o.bj2;
import o.bk0;
import o.bl;
import o.bo6;
import o.bq;
import o.br;
import o.bx0;
import o.cc;
import o.cf;
import o.ch8;
import o.cn3;
import o.cn5;
import o.cq;
import o.cr;
import o.d26;
import o.d87;
import o.db;
import o.df;
import o.dg7;
import o.dh8;
import o.dl1;
import o.dq;
import o.dr;
import o.e60;
import o.e89;
import o.eb;
import o.ed;
import o.ee5;
import o.ef;
import o.eg7;
import o.eh8;
import o.eo6;
import o.eq;
import o.er;
import o.er8;
import o.fc;
import o.fd;
import o.ff3;
import o.fh8;
import o.fq;
import o.fr;
import o.fw2;
import o.gg3;
import o.gh8;
import o.gm6;
import o.gn3;
import o.gq;
import o.gw2;
import o.h61;
import o.h93;
import o.hh8;
import o.hk1;
import o.hm;
import o.ho6;
import o.hq;
import o.hw;
import o.ic9;
import o.ig2;
import o.ih3;
import o.ih8;
import o.im;
import o.iq;
import o.iy6;
import o.j6;
import o.j83;
import o.jc9;
import o.jf2;
import o.jg2;
import o.jh8;
import o.jp1;
import o.jq;
import o.k10;
import o.k22;
import o.k35;
import o.k65;
import o.k7;
import o.kd6;
import o.ke;
import o.ke5;
import o.kf2;
import o.kh8;
import o.kq;
import o.l10;
import o.l22;
import o.l66;
import o.la9;
import o.lc3;
import o.ld6;
import o.le;
import o.le5;
import o.lh8;
import o.lk7;
import o.lq;
import o.m10;
import o.ma6;
import o.ma9;
import o.md6;
import o.mh8;
import o.mq;
import o.my6;
import o.n10;
import o.n34;
import o.n51;
import o.n81;
import o.n83;
import o.n99;
import o.na9;
import o.ng7;
import o.nh8;
import o.nq;
import o.ns5;
import o.o10;
import o.o51;
import o.o7;
import o.o81;
import o.o83;
import o.o96;
import o.od3;
import o.od6;
import o.oe2;
import o.og7;
import o.oh8;
import o.oq;
import o.p00;
import o.p10;
import o.p34;
import o.pb2;
import o.pe2;
import o.ph3;
import o.ph8;
import o.pq;
import o.q10;
import o.q7;
import o.qa;
import o.qa6;
import o.qb2;
import o.qf7;
import o.qh8;
import o.qq;
import o.r7;
import o.r93;
import o.r96;
import o.rh8;
import o.rq;
import o.s01;
import o.sb;
import o.sf7;
import o.sh8;
import o.sq;
import o.sq8;
import o.sy6;
import o.t01;
import o.t7;
import o.ta;
import o.tb;
import o.tb4;
import o.te;
import o.th3;
import o.th8;
import o.tl8;
import o.tq;
import o.tq8;
import o.ty6;
import o.u54;
import o.u7;
import o.u9;
import o.ua;
import o.ub4;
import o.ud;
import o.ue;
import o.uh5;
import o.ul8;
import o.uq;
import o.uu5;
import o.uv5;
import o.uy6;
import o.v4;
import o.v9;
import o.vd;
import o.ve;
import o.vf3;
import o.vh5;
import o.vp;
import o.vp8;
import o.vq;
import o.vu5;
import o.vy6;
import o.vz3;
import o.w79;
import o.w97;
import o.wb;
import o.wc3;
import o.we;
import o.we3;
import o.wp;
import o.wq;
import o.wu4;
import o.wv5;
import o.wz3;
import o.x50;
import o.xe;
import o.xp;
import o.xq;
import o.xu4;
import o.y55;
import o.y7;
import o.ye;
import o.yg0;
import o.yp;
import o.yq;
import o.z7;
import o.zc3;
import o.ze;
import o.zf3;
import o.zp;
import o.zq;
import o.zt5;
/* loaded from: classes4.dex */
public abstract class b {

    /* loaded from: classes4.dex */
    public static final class a implements a.InterfaceC0400a {
        public final c a;
        public final h b;
        public j6 c;

        @Override // com.snaptube.premium.activity.a.InterfaceC0400a
        /* renamed from: b */
        public a a(j6 j6Var) {
            this.c = (j6) d26.b(j6Var);
            return this;
        }

        @Override // com.snaptube.premium.activity.a.InterfaceC0400a
        public com.snaptube.premium.activity.a build() {
            d26.a(this.c, j6.class);
            return new C0402b(this.a, this.b, this.c);
        }

        public a(c cVar, h hVar) {
            this.a = cVar;
            this.b = hVar;
        }
    }

    /* renamed from: com.snaptube.premium.app.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0402b implements com.snaptube.premium.activity.a {
        public final j6 a;
        public final c b;
        public final h c;
        public final C0402b d;

        @Override // com.snaptube.search.view.YouTubeVideoListFragment.e
        public void A(YouTubeVideoListFragment youTubeVideoListFragment) {
            o0(youTubeVideoListFragment);
        }

        @Override // com.snaptube.premium.home.SearchHomeFragment.b
        public void B(SearchHomeFragment searchHomeFragment) {
            e0(searchHomeFragment);
        }

        @Override // o.y55.a
        public void C(y55 y55Var) {
            Z(y55Var);
        }

        @Override // o.ed.b
        public void D(ed edVar) {
            N(edVar);
        }

        @Override // com.snaptube.premium.activity.BaseMixedListActivity.a
        public void E(BaseMixedListActivity baseMixedListActivity) {
            O(baseMixedListActivity);
        }

        @Override // com.snaptube.premium.ytb_playlist.WatchHistoryAction.f
        public void F(WatchHistoryAction watchHistoryAction) {
            l0(watchHistoryAction);
        }

        @Override // com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder.i
        public void G(VideoDetailCardViewHolder videoDetailCardViewHolder) {
            h0(videoDetailCardViewHolder);
        }

        @Override // com.snaptube.premium.sites.SpeedDialFragment.k
        public void H(SpeedDialFragment speedDialFragment) {
        }

        @Override // com.snaptube.premium.activity.LandingActivity.a
        public void I(LandingActivity landingActivity) {
            U(landingActivity);
        }

        @Override // com.snaptube.premium.fragment.youtube.YtbWaterFallCommentsFragment.i
        public void J(YtbWaterFallCommentsFragment ytbWaterFallCommentsFragment) {
            s0(ytbWaterFallCommentsFragment);
        }

        @Override // o.kd6.a
        public void K(kd6 kd6Var) {
            c0(kd6Var);
        }

        public final AbstractMultiTabFragment L(AbstractMultiTabFragment abstractMultiTabFragment) {
            com.snaptube.mixed_list.fragment.a.c(abstractMultiTabFragment, (gm6) this.c.s.get());
            com.snaptube.mixed_list.fragment.a.b(abstractMultiTabFragment, jp1.a(this.c.l));
            com.snaptube.mixed_list.fragment.a.d(abstractMultiTabFragment, (n34) this.c.i.get());
            com.snaptube.mixed_list.fragment.a.e(abstractMultiTabFragment, (zf3) this.b.e.get());
            com.snaptube.mixed_list.fragment.a.a(abstractMultiTabFragment, (h93) this.b.O.get());
            return abstractMultiTabFragment;
        }

        public final y7 M(y7 y7Var) {
            xu4.c(y7Var, (ee5) this.c.d.get());
            xu4.e(y7Var, (zf3) this.b.e.get());
            xu4.a(y7Var, (od3) this.b.d0.get());
            xu4.d(y7Var, (uu5) this.b.l.get());
            xu4.b(y7Var, (bj2) this.c.q.get());
            z7.a(y7Var, (zc3) this.b.k.get());
            return y7Var;
        }

        public final ed N(ed edVar) {
            xu4.c(edVar, (ee5) this.c.d.get());
            xu4.e(edVar, (zf3) this.b.e.get());
            xu4.a(edVar, (od3) this.b.d0.get());
            xu4.d(edVar, (uu5) this.b.l.get());
            xu4.b(edVar, (bj2) this.c.q.get());
            fd.a(edVar, (ih3) this.b.i.get());
            return edVar;
        }

        public final BaseMixedListActivity O(BaseMixedListActivity baseMixedListActivity) {
            com.snaptube.premium.activity.c.a(baseMixedListActivity, (wc3) this.c.p.get());
            return baseMixedListActivity;
        }

        public final ak0 P(ak0 ak0Var) {
            xu4.c(ak0Var, (ee5) this.c.d.get());
            xu4.e(ak0Var, (zf3) this.b.e.get());
            xu4.a(ak0Var, (od3) this.b.d0.get());
            xu4.d(ak0Var, (uu5) this.b.l.get());
            xu4.b(ak0Var, (bj2) this.c.q.get());
            bk0.a(ak0Var, (ih3) this.b.i.get());
            return ak0Var;
        }

        public final com.snaptube.premium.fragment.youtube.a Q(com.snaptube.premium.fragment.youtube.a aVar) {
            com.snaptube.premium.fragment.youtube.b.a(aVar, (ih3) this.b.i.get());
            com.snaptube.premium.fragment.youtube.b.b(aVar, (IYouTubeDataAdapter) this.c.k.get());
            return aVar;
        }

        public final ax0 R(ax0 ax0Var) {
            bx0.a(ax0Var, (wc3) this.c.p.get());
            return ax0Var;
        }

        public final k22 S(k22 k22Var) {
            xu4.c(k22Var, (ee5) this.c.d.get());
            xu4.e(k22Var, (zf3) this.b.e.get());
            xu4.a(k22Var, (od3) this.b.d0.get());
            xu4.d(k22Var, (uu5) this.b.l.get());
            xu4.b(k22Var, (bj2) this.c.q.get());
            l22.a(k22Var, (ih3) this.b.i.get());
            return k22Var;
        }

        public final ExploreActivity T(ExploreActivity exploreActivity) {
            com.snaptube.premium.activity.f.a(exploreActivity, jp1.a(this.b.w));
            com.snaptube.premium.activity.f.e(exploreActivity, jp1.a(this.b.i));
            com.snaptube.premium.activity.f.c(exploreActivity, (wc3) this.c.p.get());
            com.snaptube.premium.activity.f.d(exploreActivity, (vf3) this.b.P.get());
            com.snaptube.premium.activity.f.b(exploreActivity, jp1.a(this.b.f0));
            return exploreActivity;
        }

        public final LandingActivity U(LandingActivity landingActivity) {
            com.snaptube.premium.activity.g.a(landingActivity, (wc3) this.c.p.get());
            return landingActivity;
        }

        public final vz3 V(vz3 vz3Var) {
            xu4.c(vz3Var, (ee5) this.c.d.get());
            xu4.e(vz3Var, (zf3) this.b.e.get());
            xu4.a(vz3Var, (od3) this.b.d0.get());
            xu4.d(vz3Var, (uu5) this.b.l.get());
            xu4.b(vz3Var, (bj2) this.c.q.get());
            wz3.a(vz3Var, (ih3) this.b.i.get());
            return vz3Var;
        }

        public final tb4 W(tb4 tb4Var) {
            xu4.c(tb4Var, (ee5) this.c.d.get());
            xu4.e(tb4Var, (zf3) this.b.e.get());
            xu4.a(tb4Var, (od3) this.b.d0.get());
            xu4.d(tb4Var, (uu5) this.b.l.get());
            xu4.b(tb4Var, (bj2) this.c.q.get());
            ub4.a(tb4Var, (ih3) this.b.i.get());
            return tb4Var;
        }

        public final MixedListFragment X(MixedListFragment mixedListFragment) {
            com.snaptube.mixed_list.fragment.b.b(mixedListFragment, (bj2) this.c.q.get());
            com.snaptube.mixed_list.fragment.b.a(mixedListFragment, (h61) this.b.d.get());
            return mixedListFragment;
        }

        public final NetworkMixedListFragment Y(NetworkMixedListFragment networkMixedListFragment) {
            com.snaptube.mixed_list.fragment.b.b(networkMixedListFragment, (bj2) this.c.q.get());
            com.snaptube.mixed_list.fragment.b.a(networkMixedListFragment, (h61) this.b.d.get());
            com.snaptube.mixed_list.fragment.c.a(networkMixedListFragment, (p34) this.c.l.get());
            com.snaptube.mixed_list.fragment.c.b(networkMixedListFragment, (wc3) this.c.p.get());
            com.snaptube.mixed_list.fragment.c.c(networkMixedListFragment, (k35) this.b.c.get());
            com.snaptube.mixed_list.fragment.c.e(networkMixedListFragment, (zf3) this.b.e.get());
            com.snaptube.mixed_list.fragment.c.d(networkMixedListFragment, (vf3) this.b.P.get());
            return networkMixedListFragment;
        }

        public final y55 Z(y55 y55Var) {
            a65.a(y55Var, (bj2) this.c.q.get());
            a65.b(y55Var, (ee5) this.c.d.get());
            return y55Var;
        }

        @Override // com.snaptube.mixed_list.fragment.MixedListFragment.j
        public void a(MixedListFragment mixedListFragment) {
            X(mixedListFragment);
        }

        public final PlayableViewHolder a0(PlayableViewHolder playableViewHolder) {
            xu4.c(playableViewHolder, (ee5) this.c.d.get());
            xu4.e(playableViewHolder, (zf3) this.b.e.get());
            xu4.a(playableViewHolder, (od3) this.b.d0.get());
            xu4.d(playableViewHolder, (uu5) this.b.l.get());
            xu4.b(playableViewHolder, (bj2) this.c.q.get());
            wz3.a(playableViewHolder, (ih3) this.b.i.get());
            ns5.a(playableViewHolder, (l66) this.c.g.get());
            return playableViewHolder;
        }

        @Override // com.snaptube.premium.activity.a
        public void b(YtbVideoDetailsFragment ytbVideoDetailsFragment) {
            r0(ytbVideoDetailsFragment);
        }

        public final PlaylistVideoFragment b0(PlaylistVideoFragment playlistVideoFragment) {
            com.snaptube.mixed_list.fragment.b.b(playlistVideoFragment, (bj2) this.c.q.get());
            com.snaptube.mixed_list.fragment.b.a(playlistVideoFragment, (h61) this.b.d.get());
            com.snaptube.mixed_list.fragment.c.a(playlistVideoFragment, (p34) this.c.l.get());
            com.snaptube.mixed_list.fragment.c.b(playlistVideoFragment, (wc3) this.c.p.get());
            com.snaptube.mixed_list.fragment.c.c(playlistVideoFragment, (k35) this.b.c.get());
            com.snaptube.mixed_list.fragment.c.e(playlistVideoFragment, (zf3) this.b.e.get());
            com.snaptube.mixed_list.fragment.c.d(playlistVideoFragment, (vf3) this.b.P.get());
            com.snaptube.premium.youtube.a.c(playlistVideoFragment, (zf3) this.b.e.get());
            com.snaptube.premium.youtube.a.b(playlistVideoFragment, (wc3) this.c.p.get());
            com.snaptube.premium.youtube.a.a(playlistVideoFragment, (com.snaptube.premium.ads.a) this.b.x.get());
            return playlistVideoFragment;
        }

        @Override // com.snaptube.premium.activity.VideoWebViewActivity.d
        public void c(VideoWebViewActivity videoWebViewActivity) {
            k0(videoWebViewActivity);
        }

        public final kd6 c0(kd6 kd6Var) {
            ld6.a(kd6Var, (p34) this.c.l.get());
            return kd6Var;
        }

        @Override // o.vz3.a
        public void d(vz3 vz3Var) {
            V(vz3Var);
        }

        public final md6 d0(md6 md6Var) {
            xu4.c(md6Var, (ee5) this.c.d.get());
            xu4.e(md6Var, (zf3) this.b.e.get());
            xu4.a(md6Var, (od3) this.b.d0.get());
            xu4.d(md6Var, (uu5) this.b.l.get());
            xu4.b(md6Var, (bj2) this.c.q.get());
            od6.a(md6Var, (bj2) this.c.q.get());
            return md6Var;
        }

        @Override // o.y7.d
        public void e(y7 y7Var) {
            M(y7Var);
        }

        public final SearchHomeFragment e0(SearchHomeFragment searchHomeFragment) {
            iy6.a(searchHomeFragment, (wc3) this.c.p.get());
            return searchHomeFragment;
        }

        @Override // com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl.c
        public void f(ShareNetworkMediaDialogLayoutImpl shareNetworkMediaDialogLayoutImpl) {
            g0(shareNetworkMediaDialogLayoutImpl);
        }

        public final SearchResultListFragment f0(SearchResultListFragment searchResultListFragment) {
            com.snaptube.mixed_list.fragment.b.b(searchResultListFragment, (bj2) this.c.q.get());
            com.snaptube.mixed_list.fragment.b.a(searchResultListFragment, (h61) this.b.d.get());
            com.snaptube.search.view.b.a(searchResultListFragment, (th3) this.b.f0.get());
            return searchResultListFragment;
        }

        @Override // com.snaptube.premium.fragment.HomePageFragment.e
        public void g(HomePageFragment homePageFragment) {
        }

        public final ShareNetworkMediaDialogLayoutImpl g0(ShareNetworkMediaDialogLayoutImpl shareNetworkMediaDialogLayoutImpl) {
            com.snaptube.premium.share.view.a.a(shareNetworkMediaDialogLayoutImpl, (ih3) this.b.i.get());
            com.snaptube.premium.share.view.a.b(shareNetworkMediaDialogLayoutImpl, (IYouTubeDataAdapter) this.c.k.get());
            return shareNetworkMediaDialogLayoutImpl;
        }

        @Override // com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder.d
        public void h(YouTubeVideoCardViewHolder youTubeVideoCardViewHolder) {
            n0(youTubeVideoCardViewHolder);
        }

        public final VideoDetailCardViewHolder h0(VideoDetailCardViewHolder videoDetailCardViewHolder) {
            xu4.c(videoDetailCardViewHolder, (ee5) this.c.d.get());
            xu4.e(videoDetailCardViewHolder, (zf3) this.b.e.get());
            xu4.a(videoDetailCardViewHolder, (od3) this.b.d0.get());
            xu4.d(videoDetailCardViewHolder, (uu5) this.b.l.get());
            xu4.b(videoDetailCardViewHolder, (bj2) this.c.q.get());
            com.snaptube.mixed_list.view.card.b.a(videoDetailCardViewHolder, (VideoDetailCardViewHolder.j) this.b.n.get());
            return videoDetailCardViewHolder;
        }

        @Override // com.snaptube.premium.activity.a
        public void i(YtbPlaylistFragment ytbPlaylistFragment) {
            q0(ytbPlaylistFragment);
        }

        public final VideoPlaybackController i0(VideoPlaybackController videoPlaybackController) {
            com.snaptube.premium.playback.detail.d.b(videoPlaybackController, (wc3) this.c.p.get());
            com.snaptube.premium.playback.detail.d.a(videoPlaybackController, (dl1) this.c.r.get());
            com.snaptube.premium.playback.detail.d.c(videoPlaybackController, (zf3) this.b.e.get());
            return videoPlaybackController;
        }

        @Override // o.tb4.b
        public void j(tb4 tb4Var) {
            W(tb4Var);
        }

        public final VideoPlaybackFragment j0(VideoPlaybackFragment videoPlaybackFragment) {
            vp8.a(videoPlaybackFragment, (tb) this.b.w.get());
            vp8.d(videoPlaybackFragment, (wc3) this.c.p.get());
            vp8.b(videoPlaybackFragment, (dl1) this.c.r.get());
            vp8.c(videoPlaybackFragment, (ih3) this.b.i.get());
            vp8.e(videoPlaybackFragment, (IYouTubeDataAdapter) this.c.k.get());
            return videoPlaybackFragment;
        }

        @Override // o.md6.c
        public void k(md6 md6Var) {
            d0(md6Var);
        }

        public final VideoWebViewActivity k0(VideoWebViewActivity videoWebViewActivity) {
            i.a(videoWebViewActivity, (zc3) this.b.k.get());
            return videoWebViewActivity;
        }

        @Override // com.snaptube.premium.fragment.youtube.a.g
        public void l(com.snaptube.premium.fragment.youtube.a aVar) {
            Q(aVar);
        }

        public final WatchHistoryAction l0(WatchHistoryAction watchHistoryAction) {
            com.snaptube.premium.ytb_playlist.a.a(watchHistoryAction, (IYouTubeDataAdapter) this.c.k.get());
            return watchHistoryAction;
        }

        @Override // o.k22.b
        public void m(k22 k22Var) {
            S(k22Var);
        }

        public final YouTubeLoginFragment m0(YouTubeLoginFragment youTubeLoginFragment) {
            com.snaptube.premium.fragment.youtube.c.b(youTubeLoginFragment, (ih3) this.b.i.get());
            com.snaptube.premium.fragment.youtube.c.c(youTubeLoginFragment, (IYTWebViewSignInPlugin) this.c.n.get());
            com.snaptube.premium.fragment.youtube.c.a(youTubeLoginFragment, (zf3) this.b.e.get());
            return youTubeLoginFragment;
        }

        @Override // com.snaptube.premium.youtube.PlaylistVideoFragment.f
        public void n(PlaylistVideoFragment playlistVideoFragment) {
            b0(playlistVideoFragment);
        }

        public final YouTubeVideoCardViewHolder n0(YouTubeVideoCardViewHolder youTubeVideoCardViewHolder) {
            xu4.c(youTubeVideoCardViewHolder, (ee5) this.c.d.get());
            xu4.e(youTubeVideoCardViewHolder, (zf3) this.b.e.get());
            xu4.a(youTubeVideoCardViewHolder, (od3) this.b.d0.get());
            xu4.d(youTubeVideoCardViewHolder, (uu5) this.b.l.get());
            xu4.b(youTubeVideoCardViewHolder, (bj2) this.c.q.get());
            com.snaptube.premium.mixed_list.view.card.a.a(youTubeVideoCardViewHolder, (ih3) this.b.i.get());
            return youTubeVideoCardViewHolder;
        }

        @Override // com.snaptube.premium.fragment.youtube.YouTubeLoginFragment.b
        public void o(YouTubeLoginFragment youTubeLoginFragment) {
            m0(youTubeLoginFragment);
        }

        public final YouTubeVideoListFragment o0(YouTubeVideoListFragment youTubeVideoListFragment) {
            com.snaptube.mixed_list.fragment.b.b(youTubeVideoListFragment, (bj2) this.c.q.get());
            com.snaptube.mixed_list.fragment.b.a(youTubeVideoListFragment, (h61) this.b.d.get());
            com.snaptube.mixed_list.fragment.c.a(youTubeVideoListFragment, (p34) this.c.l.get());
            com.snaptube.mixed_list.fragment.c.b(youTubeVideoListFragment, (wc3) this.c.p.get());
            com.snaptube.mixed_list.fragment.c.c(youTubeVideoListFragment, (k35) this.b.c.get());
            com.snaptube.mixed_list.fragment.c.e(youTubeVideoListFragment, (zf3) this.b.e.get());
            com.snaptube.mixed_list.fragment.c.d(youTubeVideoListFragment, (vf3) this.b.P.get());
            com.snaptube.search.view.c.a(youTubeVideoListFragment, (th3) this.b.f0.get());
            com.snaptube.search.view.c.c(youTubeVideoListFragment, (zf3) this.b.e.get());
            com.snaptube.search.view.c.b(youTubeVideoListFragment, (wc3) this.c.p.get());
            return youTubeVideoListFragment;
        }

        @Override // com.snaptube.premium.playback.detail.VideoPlaybackController.c0
        public void p(VideoPlaybackController videoPlaybackController) {
            i0(videoPlaybackController);
        }

        public final YoutubeHistoryListVideoHeaderCardViewHolder p0(YoutubeHistoryListVideoHeaderCardViewHolder youtubeHistoryListVideoHeaderCardViewHolder) {
            xu4.c(youtubeHistoryListVideoHeaderCardViewHolder, (ee5) this.c.d.get());
            xu4.e(youtubeHistoryListVideoHeaderCardViewHolder, (zf3) this.b.e.get());
            xu4.a(youtubeHistoryListVideoHeaderCardViewHolder, (od3) this.b.d0.get());
            xu4.d(youtubeHistoryListVideoHeaderCardViewHolder, (uu5) this.b.l.get());
            xu4.b(youtubeHistoryListVideoHeaderCardViewHolder, (bj2) this.c.q.get());
            com.snaptube.premium.mixed_list.view.card.b.a(youtubeHistoryListVideoHeaderCardViewHolder, (IYouTubeDataAdapter) this.c.k.get());
            return youtubeHistoryListVideoHeaderCardViewHolder;
        }

        @Override // com.snaptube.mixed_list.fragment.AbstractMultiTabFragment.e
        public void q(AbstractMultiTabFragment abstractMultiTabFragment) {
            L(abstractMultiTabFragment);
        }

        public final YtbPlaylistFragment q0(YtbPlaylistFragment ytbPlaylistFragment) {
            com.snaptube.mixed_list.fragment.b.b(ytbPlaylistFragment, (bj2) this.c.q.get());
            com.snaptube.mixed_list.fragment.b.a(ytbPlaylistFragment, (h61) this.b.d.get());
            com.snaptube.mixed_list.fragment.c.a(ytbPlaylistFragment, (p34) this.c.l.get());
            com.snaptube.mixed_list.fragment.c.b(ytbPlaylistFragment, (wc3) this.c.p.get());
            com.snaptube.mixed_list.fragment.c.c(ytbPlaylistFragment, (k35) this.b.c.get());
            com.snaptube.mixed_list.fragment.c.e(ytbPlaylistFragment, (zf3) this.b.e.get());
            com.snaptube.mixed_list.fragment.c.d(ytbPlaylistFragment, (vf3) this.b.P.get());
            j.a(ytbPlaylistFragment, (dl1) this.c.r.get());
            j.b(ytbPlaylistFragment, (ih3) this.b.i.get());
            return ytbPlaylistFragment;
        }

        @Override // com.snaptube.premium.mixed_list.view.card.YoutubeHistoryListVideoHeaderCardViewHolder.g
        public void r(YoutubeHistoryListVideoHeaderCardViewHolder youtubeHistoryListVideoHeaderCardViewHolder) {
            p0(youtubeHistoryListVideoHeaderCardViewHolder);
        }

        public final YtbVideoDetailsFragment r0(YtbVideoDetailsFragment ytbVideoDetailsFragment) {
            com.snaptube.mixed_list.fragment.b.b(ytbVideoDetailsFragment, (bj2) this.c.q.get());
            com.snaptube.mixed_list.fragment.b.a(ytbVideoDetailsFragment, (h61) this.b.d.get());
            com.snaptube.mixed_list.fragment.c.a(ytbVideoDetailsFragment, (p34) this.c.l.get());
            com.snaptube.mixed_list.fragment.c.b(ytbVideoDetailsFragment, (wc3) this.c.p.get());
            com.snaptube.mixed_list.fragment.c.c(ytbVideoDetailsFragment, (k35) this.b.c.get());
            com.snaptube.mixed_list.fragment.c.e(ytbVideoDetailsFragment, (zf3) this.b.e.get());
            com.snaptube.mixed_list.fragment.c.d(ytbVideoDetailsFragment, (vf3) this.b.P.get());
            k.a(ytbVideoDetailsFragment, (zc3) this.b.k.get());
            k.b(ytbVideoDetailsFragment, (dl1) this.c.r.get());
            k.c(ytbVideoDetailsFragment, (ih3) this.b.i.get());
            return ytbVideoDetailsFragment;
        }

        @Override // com.snaptube.search.view.SearchResultListFragment.d
        public void s(SearchResultListFragment searchResultListFragment) {
            f0(searchResultListFragment);
        }

        public final YtbWaterFallCommentsFragment s0(YtbWaterFallCommentsFragment ytbWaterFallCommentsFragment) {
            com.snaptube.mixed_list.fragment.b.b(ytbWaterFallCommentsFragment, (bj2) this.c.q.get());
            com.snaptube.mixed_list.fragment.b.a(ytbWaterFallCommentsFragment, (h61) this.b.d.get());
            com.snaptube.mixed_list.fragment.c.a(ytbWaterFallCommentsFragment, (p34) this.c.l.get());
            com.snaptube.mixed_list.fragment.c.b(ytbWaterFallCommentsFragment, (wc3) this.c.p.get());
            com.snaptube.mixed_list.fragment.c.c(ytbWaterFallCommentsFragment, (k35) this.b.c.get());
            com.snaptube.mixed_list.fragment.c.e(ytbWaterFallCommentsFragment, (zf3) this.b.e.get());
            com.snaptube.mixed_list.fragment.c.d(ytbWaterFallCommentsFragment, (vf3) this.b.P.get());
            com.snaptube.premium.fragment.youtube.d.a(ytbWaterFallCommentsFragment, (ih3) this.b.i.get());
            return ytbWaterFallCommentsFragment;
        }

        @Override // o.ak0.d
        public void t(ak0 ak0Var) {
            P(ak0Var);
        }

        @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder.a
        public void u(PlayableViewHolder playableViewHolder) {
            a0(playableViewHolder);
        }

        @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment.c
        public void v(NetworkMixedListFragment networkMixedListFragment) {
            Y(networkMixedListFragment);
        }

        @Override // com.snaptube.premium.activity.a
        public th3 w() {
            return (th3) this.b.f0.get();
        }

        @Override // o.ax0.a
        public void x(ax0 ax0Var) {
            R(ax0Var);
        }

        @Override // com.snaptube.premium.activity.ExploreActivity.j
        public void y(ExploreActivity exploreActivity) {
            T(exploreActivity);
        }

        @Override // com.snaptube.premium.playback.detail.VideoPlaybackFragment.b
        public void z(VideoPlaybackFragment videoPlaybackFragment) {
            j0(videoPlaybackFragment);
        }

        public C0402b(c cVar, h hVar, j6 j6Var) {
            this.d = this;
            this.b = cVar;
            this.c = hVar;
            this.a = j6Var;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements com.snaptube.premium.app.a {
        public a76 A;
        public a76 B;
        public a76 C;
        public a76 D;
        public a76 E;
        public a76 F;
        public a76 G;
        public a76 H;
        public a76 I;
        public a76 J;
        public a76 K;
        public a76 L;
        public a76 M;
        public a76 N;
        public a76 O;
        public a76 P;
        public a76 Q;
        public a76 R;
        public a76 S;
        public a76 T;
        public a76 U;
        public a76 V;
        public a76 W;
        public a76 X;
        public a76 Y;
        public a76 Z;
        public final sy6 a;
        public a76 a0;
        public final c b;
        public a76 b0;
        public a76 c;
        public a76 c0;
        public a76 d;
        public a76 d0;
        public a76 e;
        public a76 e0;
        public a76 f;
        public a76 f0;
        public a76 g;
        public a76 h;
        public a76 i;
        public a76 j;
        public a76 k;
        public a76 l;
        public a76 m;
        public a76 n;

        /* renamed from: o  reason: collision with root package name */
        public a76 f421o;
        public a76 p;
        public a76 q;
        public a76 r;
        public a76 s;
        public a76 t;
        public a76 u;
        public a76 v;
        public a76 w;
        public a76 x;
        public a76 y;
        public a76 z;

        @Override // o.un
        public cn5 A() {
            return (cn5) this.f421o.get();
        }

        @Override // o.zt5.h
        public void A0(zt5 zt5Var) {
            Y1(zt5Var);
        }

        public final ud A1(ud udVar) {
            vd.a(udVar, (o83) this.E.get());
            return udVar;
        }

        @Override // o.pb2.c
        public void B(pb2 pb2Var) {
            N1(pb2Var);
        }

        @Override // com.snaptube.videoPlayer.preload.a.InterfaceC0468a
        public void B0(com.snaptube.videoPlayer.preload.a aVar) {
            M1(aVar);
        }

        public final com.snaptube.premium.ads.b B1(com.snaptube.premium.ads.b bVar) {
            com.snaptube.premium.ads.c.a(bVar, jp1.a(this.m));
            return bVar;
        }

        public final ke C1(ke keVar) {
            le.a(keVar, (n83) this.v.get());
            return keVar;
        }

        @Override // o.xt5
        public er8 D() {
            return (er8) this.L.get();
        }

        @Override // o.g10
        public ae D0() {
            return (ae) this.B.get();
        }

        public final AudioPreviewAdController D1(AudioPreviewAdController audioPreviewAdController) {
            hw.b(audioPreviewAdController, (tb) this.w.get());
            hw.a(audioPreviewAdController, (o7) this.N.get());
            return audioPreviewAdController;
        }

        @Override // com.snaptube.ads.activity.SplashAdActivity.c
        public void E(SplashAdActivity splashAdActivity) {
            i2(splashAdActivity);
        }

        @Override // com.snaptube.premium.app.a
        public void E0(PhoenixApplication phoenixApplication) {
            X1(phoenixApplication);
        }

        public final x50 E1(x50 x50Var) {
            e60.b(x50Var, (ph3) this.G.get());
            e60.a(x50Var, (ee5) this.m.get());
            return x50Var;
        }

        @Override // o.s01.c
        public void F(s01 s01Var) {
            I1(s01Var);
        }

        @Override // o.un
        public tb F0() {
            return (tb) this.w.get();
        }

        public final ChooseFormatAdRewardViewModel F1(ChooseFormatAdRewardViewModel chooseFormatAdRewardViewModel) {
            an0.a(chooseFormatAdRewardViewModel, (o7) this.N.get());
            return chooseFormatAdRewardViewModel;
        }

        @Override // o.un
        public bb3 G() {
            return (bb3) this.z.get();
        }

        @Override // o.j10
        public gg3 G0() {
            return (gg3) this.f.get();
        }

        public final CleanActivity G1(CleanActivity cleanActivity) {
            com.snaptube.premium.activity.d.c(cleanActivity, (lc3) this.R.get());
            com.snaptube.premium.activity.d.d(cleanActivity, (IPlayerGuide) this.g.get());
            com.snaptube.premium.activity.d.b(cleanActivity, (tb) this.w.get());
            com.snaptube.premium.activity.d.a(cleanActivity, (o7) this.N.get());
            return cleanActivity;
        }

        @Override // com.snaptube.premium.app.a
        public void H(n81 n81Var) {
            K1(n81Var);
        }

        @Override // o.t7.b
        public void H0(t7 t7Var) {
            n1(t7Var);
        }

        public final CleanSettingActivity H1(CleanSettingActivity cleanSettingActivity) {
            com.snaptube.premium.activity.e.a(cleanSettingActivity, (lc3) this.R.get());
            return cleanSettingActivity;
        }

        @Override // o.x50.a
        public void I(x50 x50Var) {
            E1(x50Var);
        }

        @Override // com.dywx.hybrid.handler.AdHandler.a
        public void I0(AdHandler adHandler) {
            p1(adHandler);
        }

        public final s01 I1(s01 s01Var) {
            t01.a(s01Var, (ee5) this.m.get());
            return s01Var;
        }

        @Override // com.snaptube.ads.view.AdBanner.e
        public void J(AdBanner adBanner) {
            l1(adBanner);
        }

        @Override // o.qf7.e
        public void J0(qf7 qf7Var) {
            e2(qf7Var);
        }

        public final n51 J1(n51 n51Var) {
            o51.a(n51Var, (h93) this.O.get());
            o51.b(n51Var, (zf3) this.e.get());
            return n51Var;
        }

        @Override // o.un
        public zc3 K() {
            return (zc3) this.k.get();
        }

        @Override // o.j10
        public zf3 K0() {
            return (zf3) this.e.get();
        }

        public final n81 K1(n81 n81Var) {
            o81.a(n81Var, (ee5) this.m.get());
            return n81Var;
        }

        @Override // o.bo6.g
        public void L0(bo6 bo6Var) {
            c2(bo6Var);
        }

        public final DownloadAndSharePopupFragment L1(DownloadAndSharePopupFragment downloadAndSharePopupFragment) {
            com.snaptube.premium.dialog.a.a(downloadAndSharePopupFragment, (a00) this.y.get());
            com.snaptube.premium.dialog.a.b(downloadAndSharePopupFragment, (bb3) this.z.get());
            return downloadAndSharePopupFragment;
        }

        @Override // com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel.e
        public void M(SnaptubeAdModel snaptubeAdModel) {
            f2(snaptubeAdModel);
        }

        @Override // o.j10
        public IPlayerGuide M0() {
            return (IPlayerGuide) this.g.get();
        }

        public final com.snaptube.videoPlayer.preload.a M1(com.snaptube.videoPlayer.preload.a aVar) {
            com.snaptube.videoPlayer.preload.b.b(aVar, (com.google.android.exoplayer2.upstream.cache.a) this.K.get());
            com.snaptube.videoPlayer.preload.b.c(aVar, (Cache) this.J.get());
            com.snaptube.videoPlayer.preload.b.a(aVar, (a00) this.y.get());
            com.snaptube.videoPlayer.preload.b.f(aVar, (zf3) this.e.get());
            com.snaptube.videoPlayer.preload.b.d(aVar, (er8) this.L.get());
            com.snaptube.videoPlayer.preload.b.e(aVar, (bb3) this.z.get());
            return aVar;
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel.b
        public void N(ChooseFormatAdRewardViewModel chooseFormatAdRewardViewModel) {
            F1(chooseFormatAdRewardViewModel);
        }

        @Override // com.snaptube.premium.dialog.DownloadAndSharePopupFragment.m
        public void N0(DownloadAndSharePopupFragment downloadAndSharePopupFragment) {
            L1(downloadAndSharePopupFragment);
        }

        public final pb2 N1(pb2 pb2Var) {
            qb2.a(pb2Var, (zf3) this.e.get());
            qb2.b(pb2Var, (gg3) this.f.get());
            return pb2Var;
        }

        @Override // o.u9.a
        public void O(u9 u9Var) {
            q1(u9Var);
        }

        @Override // com.snaptube.premium.app.a
        public k65 O0() {
            return (k65) this.t.get();
        }

        public final oe2 O1(oe2 oe2Var) {
            pe2.a(oe2Var, (ee5) this.m.get());
            return oe2Var;
        }

        @Override // o.n51.a
        public void P(n51 n51Var) {
            J1(n51Var);
        }

        @Override // o.ta.b
        public void P0(ta taVar) {
            s1(taVar);
        }

        public final ig2 P1(ig2 ig2Var) {
            jg2.a(ig2Var, (zf3) this.e.get());
            return ig2Var;
        }

        @Override // com.snaptube.premium.app.a
        public hk1 Q() {
            return (hk1) this.Y.get();
        }

        @Override // o.un
        public v4 Q0() {
            return (v4) this.r.get();
        }

        public final fw2 Q1(fw2 fw2Var) {
            gw2.a(fw2Var, (ae) this.B.get());
            return fw2Var;
        }

        @Override // o.ke5.a
        public void R(ke5 ke5Var) {
            V1(ke5Var);
        }

        @Override // com.snaptube.premium.selfupgrade.incremental_upgrade.b.k
        public void R0(com.snaptube.premium.selfupgrade.incremental_upgrade.b bVar) {
        }

        public final InsSearchViewModel R1(InsSearchViewModel insSearchViewModel) {
            gn3.a(insSearchViewModel, n2());
            return insSearchViewModel;
        }

        @Override // com.snaptube.premium.app.a
        public vf3 S() {
            return (vf3) this.P.get();
        }

        public final MraidPresenter S1(MraidPresenter mraidPresenter) {
            MraidPresenter_MembersInjector.injectNativeAdManager(mraidPresenter, (zc3) this.k.get());
            MraidPresenter_MembersInjector.injectAdCache(mraidPresenter, (o7) this.N.get());
            MraidPresenter_MembersInjector.injectAdResourceService(mraidPresenter, (j83) this.S.get());
            MraidPresenter_MembersInjector.injectDownloadDelegate(mraidPresenter, (IDownloadDelegate) this.T.get());
            return mraidPresenter;
        }

        @Override // com.snaptube.premium.preview.audio.AudioPreviewAdController.b
        public void T(AudioPreviewAdController audioPreviewAdController) {
            D1(audioPreviewAdController);
        }

        public final a15 T1(a15 a15Var) {
            b15.a(a15Var, jp1.a(this.Q));
            return a15Var;
        }

        @Override // o.un
        public ho6 U() {
            return (ho6) this.p.get();
        }

        public final NativeApiUrlHandler U1(NativeApiUrlHandler nativeApiUrlHandler) {
            NativeApiUrlHandler_MembersInjector.injectNetworkProvider(nativeApiUrlHandler, (qa) this.C.get());
            NativeApiUrlHandler_MembersInjector.injectAdPreloadSource(nativeApiUrlHandler, (j83) this.S.get());
            return nativeApiUrlHandler;
        }

        @Override // o.un
        public VideoDetailCardViewHolder.j V() {
            return (VideoDetailCardViewHolder.j) this.n.get();
        }

        public final ke5 V1(ke5 ke5Var) {
            le5.a(ke5Var, (ee5) this.m.get());
            return ke5Var;
        }

        @Override // o.un
        public TaskMessageCenter W() {
            return (TaskMessageCenter) this.j.get();
        }

        public final uh5 W1(uh5 uh5Var) {
            vh5.a(uh5Var, jp1.a(this.m));
            return uh5Var;
        }

        @Override // com.snaptube.premium.activity.SimpleInterstitialAdActivity.b
        public void X(SimpleInterstitialAdActivity simpleInterstitialAdActivity) {
            d2(simpleInterstitialAdActivity);
        }

        public final PhoenixApplication X1(PhoenixApplication phoenixApplication) {
            com.snaptube.premium.app.c.c(phoenixApplication, jp1.a(this.i));
            com.snaptube.premium.app.c.b(phoenixApplication, jp1.a(this.m));
            com.snaptube.premium.app.c.a(phoenixApplication, jp1.a(this.R));
            com.snaptube.premium.app.c.d(phoenixApplication, jp1.a(this.H));
            return phoenixApplication;
        }

        @Override // com.snaptube.premium.app.a
        public ee5 Y() {
            return (ee5) this.m.get();
        }

        public final zt5 Y1(zt5 zt5Var) {
            au5.b(zt5Var, (zf3) this.e.get());
            au5.a(zt5Var, (ff3) this.M.get());
            return zt5Var;
        }

        public final uu5 Z1(uu5 uu5Var) {
            vu5.f(uu5Var, jp1.a(this.H));
            vu5.a(uu5Var, jp1.a(this.y));
            vu5.b(uu5Var, jp1.a(this.K));
            vu5.c(uu5Var, jp1.a(this.J));
            vu5.e(uu5Var, jp1.a(this.L));
            vu5.d(uu5Var, jp1.a(this.z));
            return uu5Var;
        }

        @Override // com.snaptube.taskManager.task.video.g.d
        public void a(com.snaptube.taskManager.task.video.g gVar) {
            k2(gVar);
        }

        @Override // com.snaptube.premium.app.a
        public void a0(CleanActivity cleanActivity) {
            G1(cleanActivity);
        }

        public final o96 a2(o96 o96Var) {
            r96.b(o96Var, (o7) this.N.get());
            r96.e(o96Var, (ae) this.B.get());
            r96.d(o96Var, (j83) this.S.get());
            r96.c(o96Var, (tb) this.w.get());
            r96.a(o96Var, (gg3) this.f.get());
            return o96Var;
        }

        @Override // com.snaptube.premium.app.a
        public AppDatabase b0() {
            return (AppDatabase) this.X.get();
        }

        public final PubnativeConfigManager b2(PubnativeConfigManager pubnativeConfigManager) {
            PubnativeConfigManager_MembersInjector.injectPubnativeMediationDelegate(pubnativeConfigManager, (PubnativeMediationDelegate) this.D.get());
            return pubnativeConfigManager;
        }

        @Override // com.snaptube.premium.app.a
        public Cache c() {
            return (Cache) this.J.get();
        }

        @Override // com.snaptube.premium.app.a
        public d.a c0() {
            return new g(this.b);
        }

        public final bo6 c2(bo6 bo6Var) {
            eo6.a(bo6Var, jp1.a(this.i));
            return bo6Var;
        }

        @Override // o.un
        public d87 d() {
            return (d87) this.q.get();
        }

        @Override // com.snaptube.premium.app.a
        public void d0(CleanSettingActivity cleanSettingActivity) {
            H1(cleanSettingActivity);
        }

        public final SimpleInterstitialAdActivity d2(SimpleInterstitialAdActivity simpleInterstitialAdActivity) {
            com.snaptube.premium.activity.h.a(simpleInterstitialAdActivity, (vf3) this.P.get());
            return simpleInterstitialAdActivity;
        }

        @Override // o.ud.b
        public void e(ud udVar) {
            A1(udVar);
        }

        public final qf7 e2(qf7 qf7Var) {
            sf7.b(qf7Var, (uu5) this.l.get());
            sf7.a(qf7Var, (a00) this.y.get());
            return qf7Var;
        }

        @Override // o.fw2.d
        public void f(fw2 fw2Var) {
            Q1(fw2Var);
        }

        @Override // o.sq8.a
        public void f0(sq8 sq8Var) {
            l2(sq8Var);
        }

        public final SnaptubeAdModel f2(SnaptubeAdModel snaptubeAdModel) {
            com.snaptube.ads.selfbuild.request.model.a.a(snaptubeAdModel, (ae) this.B.get());
            return snaptubeAdModel;
        }

        @Override // o.db.c
        public void g(db dbVar) {
            t1(dbVar);
        }

        @Override // com.snaptube.premium.app.a
        public void g0(InsSearchViewModel insSearchViewModel) {
            R1(insSearchViewModel);
        }

        public final dg7 g2(dg7 dg7Var) {
            eg7.b(dg7Var, (gg3) this.f.get());
            eg7.a(dg7Var, (ae) this.B.get());
            eg7.c(dg7Var, (qa) this.C.get());
            return dg7Var;
        }

        @Override // o.un
        public bl h() {
            return (bl) this.s.get();
        }

        @Override // com.snaptube.premium.app.a
        public void h0(a15 a15Var) {
            T1(a15Var);
        }

        public final ng7 h2(ng7 ng7Var) {
            og7.a(ng7Var, (r93) this.h.get());
            return ng7Var;
        }

        @Override // o.un
        public com.snaptube.premium.ads.a i() {
            return (com.snaptube.premium.ads.a) this.x.get();
        }

        @Override // com.snaptube.premium.app.a
        public void i0(com.snaptube.premium.ads.b bVar) {
            B1(bVar);
        }

        public final SplashAdActivity i2(SplashAdActivity splashAdActivity) {
            com.snaptube.ads.activity.a.c(splashAdActivity, (vf3) this.P.get());
            com.snaptube.ads.activity.a.a(splashAdActivity, (o7) this.N.get());
            com.snaptube.ads.activity.a.b(splashAdActivity, (tb) this.w.get());
            return splashAdActivity;
        }

        @Override // com.snaptube.ads.mraid.MraidPresenter.Injector
        public void inject(MraidPresenter mraidPresenter) {
            S1(mraidPresenter);
        }

        @Override // net.pubnative.mediation.config.PubnativeConfigManager.Injector
        public void injector(PubnativeConfigManager pubnativeConfigManager) {
            b2(pubnativeConfigManager);
        }

        @Override // com.snaptube.premium.app.a
        public lc3 j() {
            return (lc3) this.R.get();
        }

        @Override // com.snaptube.premium.app.a
        public u54 j0() {
            return (u54) this.a0.get();
        }

        public final SplashAdView j2(SplashAdView splashAdView) {
            lk7.d(splashAdView, (zc3) this.k.get());
            lk7.a(splashAdView, (o7) this.N.get());
            lk7.b(splashAdView, (tb) this.w.get());
            lk7.c(splashAdView, (ae) this.B.get());
            return splashAdView;
        }

        @Override // o.o96.f
        public void k(o96 o96Var) {
            a2(o96Var);
        }

        public final void k1(k10 k10Var, vp vpVar, hm hmVar, te teVar, sy6 sy6Var) {
            this.c = jp1.b(p10.a(k10Var));
            this.d = jp1.b(o10.b(k10Var));
            this.e = jp1.b(zq.a(vpVar));
            this.f = jp1.b(br.a(vpVar));
            this.g = jp1.b(sq.a(vpVar));
            this.h = jp1.b(n10.b(k10Var));
            this.i = jp1.b(im.a(hmVar));
            this.j = jp1.b(cr.a(vpVar));
            this.k = jp1.b(cf.a(teVar));
            this.l = jp1.b(tq.a(vpVar));
            a76 b = jp1.b(l10.b(k10Var, this.c));
            this.m = b;
            this.n = jp1.b(fr.a(vpVar, b));
            this.f421o = jp1.b(qq.a(vpVar, this.m, this.c));
            this.p = jp1.b(xq.a(vpVar, this.m));
            this.q = jp1.b(ar.a(vpVar, this.m));
            this.r = jp1.b(wp.b(vpVar, this.m));
            this.s = jp1.b(aq.b(vpVar, this.m));
            this.t = jp1.b(oq.a(vpVar));
            this.u = jp1.b(hq.b(vpVar, this.m));
            this.v = jp1.b(zp.b(vpVar));
            a76 b2 = jp1.b(xe.b(teVar));
            this.w = b2;
            this.x = jp1.b(yp.b(vpVar, this.v, this.k, b2));
            this.y = jp1.b(dq.b(vpVar));
            this.z = jp1.b(kq.a(vpVar));
            this.A = jp1.b(ye.b(teVar));
            this.B = jp1.b(ze.b(teVar));
            this.C = jp1.b(we.b(teVar));
            this.D = jp1.b(ef.a(teVar));
            this.E = jp1.b(xp.b(vpVar));
            this.F = jp1.b(ve.b(teVar, this.k));
            this.G = jp1.b(dr.a(vpVar));
            this.H = jp1.b(uq.a(vpVar));
            this.I = jp1.b(q10.a(k10Var, this.c));
            a76 b3 = jp1.b(jq.a(vpVar));
            this.J = b3;
            this.K = jp1.b(gq.b(vpVar, this.I, b3, this.y));
            this.L = jp1.b(er.a(vpVar));
            this.M = jp1.b(wq.a(vpVar));
            this.N = jp1.b(ue.b(teVar));
            this.O = jp1.b(fq.b(vpVar));
            this.P = jp1.b(yq.a(vpVar));
            this.Q = jp1.b(df.a(teVar, this.m));
            this.R = jp1.b(mq.a(vpVar));
            this.S = jp1.b(af.a(teVar));
            this.T = jp1.b(bf.a(teVar));
            this.U = jp1.b(rq.a(vpVar));
            this.V = jp1.b(nq.a(vpVar));
            this.W = jp1.b(ty6.a(sy6Var, this.m));
            a76 b4 = jp1.b(bq.b(vpVar));
            this.X = b4;
            this.Y = jp1.b(iq.a(vpVar, b4));
            this.Z = jp1.b(m10.b(k10Var, this.c));
            this.a0 = jp1.b(lq.a(vpVar));
            a76 b5 = jp1.b(cq.b(vpVar));
            this.b0 = b5;
            this.c0 = jp1.b(eq.b(vpVar, b5));
            this.d0 = jp1.b(pq.a(vpVar));
            this.e0 = jp1.b(vq.a(vpVar));
            this.f0 = jp1.b(vy6.a(sy6Var, this.m));
        }

        public final com.snaptube.taskManager.task.video.g k2(com.snaptube.taskManager.task.video.g gVar) {
            com.snaptube.taskManager.task.video.h.a(gVar, (er8) this.L.get());
            return gVar;
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.AdRewardLoader.b
        public void l(AdRewardLoader adRewardLoader) {
            w1(adRewardLoader);
        }

        @Override // o.uu5.a
        public void l0(uu5 uu5Var) {
            Z1(uu5Var);
        }

        public final AdBanner l1(AdBanner adBanner) {
            k7.a(adBanner, (j83) this.S.get());
            return adBanner;
        }

        public final sq8 l2(sq8 sq8Var) {
            tq8.a(sq8Var, (gg3) this.f.get());
            return sq8Var;
        }

        @Override // com.snaptube.premium.app.a
        public void m0(uh5 uh5Var) {
            W1(uh5Var);
        }

        public final q7 m1(q7 q7Var) {
            r7.b(q7Var, (Cache) this.J.get());
            r7.a(q7Var, (com.google.android.exoplayer2.upstream.cache.a) this.K.get());
            return q7Var;
        }

        public final WaterfallPlugin m2(WaterfallPlugin waterfallPlugin) {
            WaterfallPlugin_MembersInjector.injectPlacementHandler(waterfallPlugin, (WaterfallPlugin.PlacementHandler) this.U.get());
            WaterfallPlugin_MembersInjector.injectNetworkHandler(waterfallPlugin, (WaterfallPlugin.NetworkHandler) this.V.get());
            return waterfallPlugin;
        }

        @Override // o.ke.a
        public void n(ke keVar) {
            C1(keVar);
        }

        @Override // o.dg7.f
        public void n0(dg7 dg7Var) {
            g2(dg7Var);
        }

        public final t7 n1(t7 t7Var) {
            u7.a(t7Var, (tb) this.w.get());
            return t7Var;
        }

        public final cn3 n2() {
            return uy6.a(this.a, (an3) this.W.get());
        }

        @Override // com.dayuwuxian.clean.ui.base.CleanBaseActivity.b
        public void o(CleanBaseActivity cleanBaseActivity) {
        }

        @Override // com.snaptube.ads.feedback.newui.AdFeedbackFragment.b
        public void o0(AdFeedbackFragment adFeedbackFragment) {
        }

        public final AdFeedbackDataManager o1(AdFeedbackDataManager adFeedbackDataManager) {
            com.snaptube.ads.feedback.a.b(adFeedbackDataManager, (ae) this.B.get());
            com.snaptube.ads.feedback.a.a(adFeedbackDataManager, (qa) this.C.get());
            return adFeedbackDataManager;
        }

        @Override // o.ig2.a
        public void p(ig2 ig2Var) {
            P1(ig2Var);
        }

        @Override // com.snaptube.premium.app.a
        public p00 p0() {
            return (p00) this.c0.get();
        }

        public final AdHandler p1(AdHandler adHandler) {
            com.dywx.hybrid.handler.a.b(adHandler, (com.snaptube.premium.ads.a) this.x.get());
            com.dywx.hybrid.handler.a.c(adHandler, (zc3) this.k.get());
            com.dywx.hybrid.handler.a.a(adHandler, (o7) this.N.get());
            return adHandler;
        }

        @Override // o.ng7.d
        public void q(ng7 ng7Var) {
            h2(ng7Var);
        }

        @Override // o.un
        public yg0 q0() {
            return (yg0) this.u.get();
        }

        public final u9 q1(u9 u9Var) {
            v9.a(u9Var, (n83) this.v.get());
            return u9Var;
        }

        @Override // o.gm
        public ih3 r() {
            return (ih3) this.i.get();
        }

        @Override // o.ad.a
        public void r0(ad adVar) {
            z1(adVar);
        }

        public final AdNotificationManager r1(AdNotificationManager adNotificationManager) {
            com.snaptube.ads.selfbuild.a.a(adNotificationManager, (zf3) this.e.get());
            return adNotificationManager;
        }

        @Override // com.snaptube.ad.mediation.repository.AdRepositoryManager.b
        public void s(AdRepositoryManager adRepositoryManager) {
            u1(adRepositoryManager);
        }

        @Override // com.snaptube.ads.feedback.AdFeedbackDataManager.b
        public void s0(AdFeedbackDataManager adFeedbackDataManager) {
            o1(adFeedbackDataManager);
        }

        public final ta s1(ta taVar) {
            ua.a(taVar, (o7) this.N.get());
            return taVar;
        }

        @Override // o.un
        public a00 t() {
            return (a00) this.y.get();
        }

        @Override // com.snaptube.premium.app.a
        public void t0(oe2 oe2Var) {
            O1(oe2Var);
        }

        public final db t1(db dbVar) {
            eb.b(dbVar, (com.google.android.exoplayer2.upstream.cache.a) this.K.get());
            eb.a(dbVar, (o7) this.N.get());
            return dbVar;
        }

        @Override // com.snaptube.ad.preload.AdResourceService.b
        public void u(AdResourceService adResourceService) {
            v1(adResourceService);
        }

        @Override // com.snaptube.ads.AdVastWebView.b
        public void u0(AdVastWebView adVastWebView) {
            x1(adVastWebView);
        }

        public final AdRepositoryManager u1(AdRepositoryManager adRepositoryManager) {
            sb.a(adRepositoryManager, (wb) this.A.get());
            return adRepositoryManager;
        }

        @Override // o.q7.d
        public void v(q7 q7Var) {
            m1(q7Var);
        }

        @Override // com.snaptube.ads.view.SplashAdView.b
        public void v0(SplashAdView splashAdView) {
            j2(splashAdView);
        }

        public final AdResourceService v1(AdResourceService adResourceService) {
            cc.a(adResourceService, (qa) this.C.get());
            return adResourceService;
        }

        public final AdRewardLoader w1(AdRewardLoader adRewardLoader) {
            fc.c(adRewardLoader, (com.snaptube.premium.ads.a) this.x.get());
            fc.b(adRewardLoader, (zc3) this.k.get());
            fc.a(adRewardLoader, (o7) this.N.get());
            fc.d(adRewardLoader, (tb) this.w.get());
            return adRewardLoader;
        }

        @Override // com.snaptube.premium.app.a
        public com.google.android.exoplayer2.upstream.cache.a x0() {
            return (com.google.android.exoplayer2.upstream.cache.a) this.K.get();
        }

        public final AdVastWebView x1(AdVastWebView adVastWebView) {
            com.snaptube.ads.a.a(adVastWebView, (o7) this.N.get());
            return adVastWebView;
        }

        @Override // com.snaptube.ads.nativead.AdView.b
        public void y(AdView adView) {
            y1(adView);
        }

        public final AdView y1(AdView adView) {
            com.snaptube.ads.nativead.a.a(adView, (zc3) this.k.get());
            com.snaptube.ads.nativead.a.c(adView, (o7) this.N.get());
            com.snaptube.ads.nativead.a.b(adView, (tb) this.w.get());
            return adView;
        }

        @Override // o.j10
        public r93 z() {
            return (r93) this.h.get();
        }

        @Override // com.snaptube.ads.selfbuild.AdNotificationManager.f
        public void z0(AdNotificationManager adNotificationManager) {
            r1(adNotificationManager);
        }

        public final ad z1(ad adVar) {
            bd.a(adVar, (gg3) this.f.get());
            return adVar;
        }

        public c(k10 k10Var, vp vpVar, hm hmVar, te teVar, sy6 sy6Var) {
            this.b = this;
            this.a = sy6Var;
            k1(k10Var, vpVar, hmVar, teVar, sy6Var);
        }

        @Override // com.snaptube.ads.mraid.handler.NativeApiUrlHandler.Injector
        public void inject(NativeApiUrlHandler nativeApiUrlHandler) {
            U1(nativeApiUrlHandler);
        }

        @Override // net.pubnative.mediation.utils.WaterfallPlugin.Injector
        public void inject(WaterfallPlugin waterfallPlugin) {
            m2(waterfallPlugin);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d {
        public k10 a;
        public vp b;
        public hm c;
        public te d;
        public sy6 e;

        public d a(te teVar) {
            this.d = (te) d26.b(teVar);
            return this;
        }

        public d b(hm hmVar) {
            this.c = (hm) d26.b(hmVar);
            return this;
        }

        public d c(vp vpVar) {
            this.b = (vp) d26.b(vpVar);
            return this;
        }

        public d d(k10 k10Var) {
            this.a = (k10) d26.b(k10Var);
            return this;
        }

        public com.snaptube.premium.app.a e() {
            d26.a(this.a, k10.class);
            d26.a(this.b, vp.class);
            d26.a(this.c, hm.class);
            d26.a(this.d, te.class);
            d26.a(this.e, sy6.class);
            return new c(this.a, this.b, this.c, this.d, this.e);
        }

        public d f(sy6 sy6Var) {
            this.e = (sy6) d26.b(sy6Var);
            return this;
        }

        public d() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements jf2.a {
        public final c a;
        public final h b;

        @Override // o.jf2.a
        /* renamed from: b */
        public e a(kf2 kf2Var) {
            d26.b(kf2Var);
            return this;
        }

        @Override // o.jf2.a
        public jf2 build() {
            return new f(this.a, this.b);
        }

        public e(c cVar, h hVar) {
            this.a = cVar;
            this.b = hVar;
        }
    }

    /* loaded from: classes4.dex */
    public static final class f implements jf2 {
        public final c a;
        public final h b;
        public final f c;

        private ax0 c(ax0 ax0Var) {
            bx0.a(ax0Var, (wc3) this.b.p.get());
            return ax0Var;
        }

        private MixedListFragment d(MixedListFragment mixedListFragment) {
            com.snaptube.mixed_list.fragment.b.b(mixedListFragment, (bj2) this.b.q.get());
            com.snaptube.mixed_list.fragment.b.a(mixedListFragment, (h61) this.a.d.get());
            return mixedListFragment;
        }

        private NetworkMixedListFragment e(NetworkMixedListFragment networkMixedListFragment) {
            com.snaptube.mixed_list.fragment.b.b(networkMixedListFragment, (bj2) this.b.q.get());
            com.snaptube.mixed_list.fragment.b.a(networkMixedListFragment, (h61) this.a.d.get());
            com.snaptube.mixed_list.fragment.c.a(networkMixedListFragment, (p34) this.b.l.get());
            com.snaptube.mixed_list.fragment.c.b(networkMixedListFragment, (wc3) this.b.p.get());
            com.snaptube.mixed_list.fragment.c.c(networkMixedListFragment, (k35) this.a.c.get());
            com.snaptube.mixed_list.fragment.c.e(networkMixedListFragment, (zf3) this.a.e.get());
            com.snaptube.mixed_list.fragment.c.d(networkMixedListFragment, (vf3) this.a.P.get());
            return networkMixedListFragment;
        }

        @Override // com.snaptube.mixed_list.fragment.MixedListFragment.j
        public void a(MixedListFragment mixedListFragment) {
            d(mixedListFragment);
        }

        @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment.c
        public void v(NetworkMixedListFragment networkMixedListFragment) {
            e(networkMixedListFragment);
        }

        @Override // o.ax0.a
        public void x(ax0 ax0Var) {
            c(ax0Var);
        }

        public f(c cVar, h hVar) {
            this.c = this;
            this.a = cVar;
            this.b = hVar;
        }
    }

    /* loaded from: classes4.dex */
    public static final class g implements d.a {
        public final c a;
        public bh8 b;
        public rh8 c;

        @Override // com.snaptube.premium.app.d.a
        public com.snaptube.premium.app.d build() {
            d26.a(this.b, bh8.class);
            d26.a(this.c, rh8.class);
            return new h(this.a, this.b, this.c);
        }

        @Override // com.snaptube.premium.app.d.a
        /* renamed from: c */
        public g b(bh8 bh8Var) {
            this.b = (bh8) d26.b(bh8Var);
            return this;
        }

        @Override // com.snaptube.premium.app.d.a
        /* renamed from: d */
        public g a(rh8 rh8Var) {
            this.c = (rh8) d26.b(rh8Var);
            return this;
        }

        public g(c cVar) {
            this.a = cVar;
        }
    }

    /* loaded from: classes4.dex */
    public static final class h implements com.snaptube.premium.app.d {
        public final c a;
        public final h b;
        public a76 c;
        public a76 d;
        public a76 e;
        public a76 f;
        public a76 g;
        public a76 h;
        public a76 i;
        public a76 j;
        public a76 k;
        public a76 l;
        public a76 m;
        public a76 n;

        /* renamed from: o  reason: collision with root package name */
        public a76 f422o;
        public a76 p;
        public a76 q;
        public a76 r;
        public a76 s;

        @Override // o.sg8
        public dl1 C() {
            return (dl1) this.r.get();
        }

        @Override // com.snaptube.premium.app.d
        public void C0(com.snaptube.premium.playback.window.c cVar) {
        }

        @Override // com.snaptube.premium.app.d
        public void L(YoutubePlaybackTracker youtubePlaybackTracker) {
            n0(youtubePlaybackTracker);
        }

        public final void N(bh8 bh8Var, rh8 rh8Var) {
            this.c = jp1.b(dh8.b(bh8Var));
            a76 b = jp1.b(jh8.a(bh8Var, this.a.i, this.a.c, this.c));
            this.d = b;
            this.e = jp1.b(lh8.a(bh8Var, b));
            a76 b2 = jp1.b(kh8.a(bh8Var, this.d));
            this.f = b2;
            this.g = jp1.b(th8.a(rh8Var, this.e, b2));
            this.h = jp1.b(ch8.b(bh8Var, this.d));
            this.i = jp1.b(hh8.a(bh8Var));
            a76 b3 = jp1.b(oh8.a(bh8Var, this.d, this.a.i));
            this.j = b3;
            this.k = jp1.b(nh8.a(bh8Var, b3));
            this.l = jp1.b(ih8.a(bh8Var, this.d, this.h, this.i, this.a.i, this.k, this.g));
            a76 b4 = jp1.b(ph8.a(bh8Var));
            this.m = b4;
            this.n = jp1.b(qh8.a(bh8Var, b4));
            this.f422o = jp1.b(mh8.a(bh8Var, this.k));
            this.p = jp1.b(eh8.a(bh8Var, this.d));
            this.q = jp1.b(fh8.a(bh8Var));
            this.r = jp1.b(sh8.a(rh8Var, this.l));
            this.s = jp1.b(gh8.a(bh8Var, this.p));
        }

        public final wu4 O(wu4 wu4Var) {
            xu4.c(wu4Var, (ee5) this.d.get());
            xu4.e(wu4Var, (zf3) this.a.e.get());
            xu4.a(wu4Var, (od3) this.a.d0.get());
            xu4.d(wu4Var, (uu5) this.a.l.get());
            xu4.b(wu4Var, (bj2) this.q.get());
            return wu4Var;
        }

        public final uv5 P(uv5 uv5Var) {
            e60.b(uv5Var, (ph3) this.a.G.get());
            e60.a(uv5Var, (ee5) this.a.m.get());
            wv5.c(uv5Var, (we3) this.a.e0.get());
            wv5.b(uv5Var, (Cache) this.a.J.get());
            wv5.a(uv5Var, (u54) this.a.a0.get());
            wv5.d(uv5Var, (IYouTubeDataAdapter) this.k.get());
            return uv5Var;
        }

        public final ma6 R(ma6 ma6Var) {
            qa6.a(ma6Var, (p34) this.l.get());
            return ma6Var;
        }

        public final SearchHomeViewModel T(SearchHomeViewModel searchHomeViewModel) {
            my6.a(searchHomeViewModel, jp1.a(this.l));
            return searchHomeViewModel;
        }

        public final ShortsPlayViewModel X(ShortsPlayViewModel shortsPlayViewModel) {
            w97.a(shortsPlayViewModel, (IYouTubeDataAdapter) this.k.get());
            return shortsPlayViewModel;
        }

        @Override // com.snaptube.premium.app.d
        public void Z(ShortsPlayViewModel shortsPlayViewModel) {
            X(shortsPlayViewModel);
        }

        @Override // o.wu4.a
        public void a(wu4 wu4Var) {
            O(wu4Var);
        }

        @Override // o.sg8
        public wc3 b() {
            return (wc3) this.p.get();
        }

        @Override // o.ma6.b
        public void e(ma6 ma6Var) {
            R(ma6Var);
        }

        @Override // com.snaptube.premium.app.d
        public void e0(VideoWebViewFragment videoWebViewFragment) {
            l0(videoWebViewFragment);
        }

        @Override // o.ma9.c
        public void f(ma9 ma9Var) {
            o0(ma9Var);
        }

        public final tl8 f0(tl8 tl8Var) {
            ul8.a(tl8Var, (wc3) this.p.get());
            return tl8Var;
        }

        @Override // o.ah8
        public n99 g() {
            return (n99) this.j.get();
        }

        @Override // o.ah8
        public w79 k() {
            return (w79) this.m.get();
        }

        @Override // com.snaptube.premium.app.d
        public a.InterfaceC0400a k0() {
            return new a(this.a, this.b);
        }

        @Override // o.tl8.c
        public void l(tl8 tl8Var) {
            f0(tl8Var);
        }

        public final VideoWebViewFragment l0(VideoWebViewFragment videoWebViewFragment) {
            com.snaptube.premium.fragment.c.a(videoWebViewFragment, (ih3) this.a.i.get());
            com.snaptube.premium.fragment.c.b(videoWebViewFragment, (wc3) this.p.get());
            com.snaptube.premium.fragment.c.c(videoWebViewFragment, (IYouTubeDataAdapter) this.k.get());
            return videoWebViewFragment;
        }

        @Override // com.snaptube.premium.app.d
        public l66 m() {
            return (l66) this.g.get();
        }

        @Override // o.uv5.h
        public void n(uv5 uv5Var) {
            P(uv5Var);
        }

        public final YoutubePlaybackTracker n0(YoutubePlaybackTracker youtubePlaybackTracker) {
            la9.a(youtubePlaybackTracker, (IYouTubeDataAdapter) this.k.get());
            return youtubePlaybackTracker;
        }

        @Override // o.ah8
        public p34 o() {
            return (p34) this.l.get();
        }

        public final ma9 o0(ma9 ma9Var) {
            na9.a(ma9Var, (p34) this.l.get());
            return ma9Var;
        }

        @Override // o.ah8
        public IYTWebViewSignInPlugin p() {
            return (IYTWebViewSignInPlugin) this.n.get();
        }

        @Override // o.ah8
        public e89 q() {
            return (e89) this.f422o.get();
        }

        @Override // o.gm
        public ih3 r() {
            return (ih3) this.a.i.get();
        }

        public final ic9 r0(ic9 ic9Var) {
            jc9.a(ic9Var, (IYouTubeDataAdapter) this.k.get());
            return ic9Var;
        }

        @Override // o.ah8
        public IYouTubeDataAdapter s() {
            return (IYouTubeDataAdapter) this.k.get();
        }

        @Override // o.ah8
        public l66 u() {
            return (l66) this.g.get();
        }

        @Override // com.snaptube.premium.app.d
        public void w(PlayerWindowController playerWindowController) {
        }

        @Override // com.snaptube.premium.app.d
        public jf2.a w0() {
            return new e(this.a, this.b);
        }

        @Override // com.snaptube.premium.app.d
        public void x(SearchHomeViewModel searchHomeViewModel) {
            T(searchHomeViewModel);
        }

        @Override // com.snaptube.premium.app.d
        public void y0(ic9 ic9Var) {
            r0(ic9Var);
        }

        public h(c cVar, bh8 bh8Var, rh8 rh8Var) {
            this.b = this;
            this.a = cVar;
            N(bh8Var, rh8Var);
        }
    }

    public static d a() {
        return new d();
    }
}
