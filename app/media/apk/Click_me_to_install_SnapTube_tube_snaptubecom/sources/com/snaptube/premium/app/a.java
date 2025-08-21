package com.snaptube.premium.app;

import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.dywx.hybrid.handler.AdHandler;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.ad.mediation.repository.AdRepositoryManager;
import com.snaptube.ad.preload.AdResourceService;
import com.snaptube.ads.AdVastWebView;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.ads.feedback.newui.AdFeedbackFragment;
import com.snaptube.ads.mraid.MraidPresenter;
import com.snaptube.ads.mraid.handler.NativeApiUrlHandler;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.ads.selfbuild.AdNotificationManager;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads.view.AdBanner;
import com.snaptube.ads.view.SplashAdView;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.AdRewardLoader;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel;
import com.snaptube.premium.activity.CleanActivity;
import com.snaptube.premium.activity.CleanSettingActivity;
import com.snaptube.premium.activity.SimpleInterstitialAdActivity;
import com.snaptube.premium.app.d;
import com.snaptube.premium.dialog.DownloadAndSharePopupFragment;
import com.snaptube.premium.preview.audio.AudioPreviewAdController;
import com.snaptube.premium.reyclerbin.db.AppDatabase;
import com.snaptube.premium.selfupgrade.incremental_upgrade.b;
import com.snaptube.search.viewmodel.InsSearchViewModel;
import com.snaptube.taskManager.task.video.g;
import net.pubnative.mediation.dragger.PubnativeMediationDependecies;
import net.pubnative.mediation.utils.WaterfallPlugin;
import o.a15;
import o.ad;
import o.bo6;
import o.db;
import o.ee5;
import o.g10;
import o.gm;
import o.hk1;
import o.ig2;
import o.k65;
import o.ke;
import o.ke5;
import o.lc3;
import o.n51;
import o.n81;
import o.o96;
import o.oe2;
import o.p00;
import o.pb2;
import o.q7;
import o.s01;
import o.sq8;
import o.t7;
import o.ta;
import o.u54;
import o.u9;
import o.ud;
import o.uh5;
import o.un;
import o.vf3;
import o.xt5;
/* loaded from: classes4.dex */
public interface a extends un, gm, g10, b.k, PubnativeMediationDependecies, xt5, pb2.c, AdView.b, SplashAdView.b, ta.b, ke.a, n51.a, bo6.g, s01.c, DownloadAndSharePopupFragment.m, o96.f, u9.a, ad.a, ud.b, q7.d, db.c, AdVastWebView.b, sq8.a, ig2.a, AdNotificationManager.f, SimpleInterstitialAdActivity.b, SplashAdActivity.c, AdHandler.a, CleanBaseActivity.b, g.d, AdBanner.e, MraidPresenter.Injector, NativeApiUrlHandler.Injector, ChooseFormatAdRewardViewModel.b, AdRewardLoader.b, AudioPreviewAdController.b, AdFeedbackFragment.b, ke5.a, SnaptubeAdModel.e, t7.b, WaterfallPlugin.Injector, AdRepositoryManager.b, AdResourceService.b {
    void E0(PhoenixApplication phoenixApplication);

    void H(n81 n81Var);

    k65 O0();

    hk1 Q();

    vf3 S();

    ee5 Y();

    void a0(CleanActivity cleanActivity);

    AppDatabase b0();

    Cache c();

    d.a c0();

    void d0(CleanSettingActivity cleanSettingActivity);

    void g0(InsSearchViewModel insSearchViewModel);

    void h0(a15 a15Var);

    void i0(com.snaptube.premium.ads.b bVar);

    lc3 j();

    u54 j0();

    void m0(uh5 uh5Var);

    p00 p0();

    void t0(oe2 oe2Var);

    com.google.android.exoplayer2.upstream.cache.a x0();
}
