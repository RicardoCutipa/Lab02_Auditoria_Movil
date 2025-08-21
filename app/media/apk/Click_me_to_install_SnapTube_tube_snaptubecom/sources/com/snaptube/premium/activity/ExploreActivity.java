package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.extractor.pluginlib.common.AvailabilityChecker;
import com.snaptube.mixed_list.data.youtube.YouTubeSettingCache;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activate.ActivateAppManager;
import com.snaptube.premium.activate.ActivatePos;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.ads.SplashAdManager;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.clean.CleanForegroundWatcher;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.deeplink.FirebaseDynamicLinkChecker;
import com.snaptube.premium.dialog.UpgradeDialog;
import com.snaptube.premium.dialog.coordinator.IPopElement;
import com.snaptube.premium.dialog.coordinator.PopCoordinator;
import com.snaptube.premium.dialog.coordinator.a;
import com.snaptube.premium.dialog.coordinator.element.CopyLinkPopElement;
import com.snaptube.premium.dialog.coordinator.element.UpgradePopElement;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.fragment.TabHostFragment;
import com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig;
import com.snaptube.premium.log.AppStartRecorder;
import com.snaptube.premium.log.LaunchLogger;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.lyric.LyricManager;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.premium.search.SearchConst$SearchType;
import com.snaptube.premium.search.SearchHelper;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.settings.ContentLocationFragment;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import com.snaptube.premium.views.viewanimator.DestinationType;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.CipherUtil;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.utils.ThreadPool;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.livechat.LiveChatManager;
import dagger.Lazy;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import o.a0;
import o.ai;
import o.di7;
import o.ef5;
import o.f46;
import o.f60;
import o.fb1;
import o.hb;
import o.hb9;
import o.hc0;
import o.i56;
import o.i93;
import o.ih3;
import o.ir1;
import o.j04;
import o.j3;
import o.ka3;
import o.l92;
import o.lo5;
import o.m03;
import o.no5;
import o.o58;
import o.oe2;
import o.pm4;
import o.q18;
import o.q48;
import o.qr7;
import o.s93;
import o.se1;
import o.su;
import o.t42;
import o.tb;
import o.th3;
import o.tu;
import o.uc3;
import o.ud1;
import o.uo2;
import o.v3;
import o.vb;
import o.vc3;
import o.vf3;
import o.vl3;
import o.vv7;
import o.w10;
import o.w3;
import o.wc3;
import o.wd;
import o.ws0;
import o.xj7;
import o.xp0;
import o.xu;
import o.y62;
import o.yv6;
import o.z45;
import o.zq4;
import o.zx;
/* loaded from: classes3.dex */
public class ExploreActivity extends NoSwipeBackBaseActivity implements vc3, i93, a.b, ka3, uc3, s93, uo2, w10, hc0.b {
    public static final String F = "ExploreActivity";
    public static boolean G;
    public l92 A;
    public YtbUserAccountViewModel B;
    public Pair E;
    public qr7 e;
    public zq4 h;
    public Toolbar i;
    @Inject
    Lazy<tb> k;
    @Inject
    Lazy<ih3> l;
    @Inject
    wc3 m;
    @Inject
    vf3 n;
    @Inject

    /* renamed from: o  reason: collision with root package name */
    Lazy<th3> f413o;
    public int p;
    public qr7 r;
    public qr7 u;
    public ws0 v;
    public boolean w;
    public boolean x;
    public qr7 y;
    public boolean f = true;
    public vl3 g = new zx(F, 60);
    public View j = null;
    public final t42 q = new t42(this);
    public final Handler s = new Handler();
    public boolean t = false;
    public boolean z = false;
    public Handler C = new k(Looper.myLooper());
    public SharedPreferences.OnSharedPreferenceChangeListener D = new b();

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LyricManager.T();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements SharedPreferences.OnSharedPreferenceChangeListener {
        public b() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (TextUtils.equals(GlobalConfig.KEY_SHOULD_SHOW_NEW_CONTENT_GUIDE, str)) {
                PopCoordinator.i0(ExploreActivity.this).onEvent("EVENT_RECEIVE_CONTENT_GUIDE_CONFIG");
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            ExploreActivity.this.W1();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            if (!bool.booleanValue()) {
                CipherUtil.a(PhoenixApplication.y());
            }
            ExploreActivity.this.finish();
        }
    }

    /* loaded from: classes3.dex */
    public class e implements v3 {
        public e() {
        }

        @Override // o.v3
        public void call() {
        }
    }

    /* loaded from: classes3.dex */
    public class f implements v3 {
        public f() {
        }

        @Override // o.v3
        public void call() {
            String countryCode = YouTubeSettingCache.getCountryCode();
            if (!TextUtils.isEmpty(countryCode)) {
                ContentLocationFragment.f3(countryCode);
            }
            AvailabilityChecker.with(PhoenixApplication.y()).forceCheck();
            ExploreActivity.this.Z1(1000L);
        }
    }

    /* loaded from: classes3.dex */
    public class g implements w3 {
        public g() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ExploreActivity.this.Z1(1000L);
        }
    }

    /* loaded from: classes3.dex */
    public class h implements w3 {
        public h() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            NotificationToolBarHelper.a.X(ExploreActivity.this.getApplicationContext(), false);
        }
    }

    /* loaded from: classes3.dex */
    public class i implements w3 {
        public i() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.logException(ExploreActivity.F, th);
        }
    }

    /* loaded from: classes3.dex */
    public interface j {
        void y(ExploreActivity exploreActivity);
    }

    /* loaded from: classes3.dex */
    public static class k extends z45 {
        @Override // o.z45
        /* renamed from: b */
        public void a(ExploreActivity exploreActivity, Message message) {
            int i = message.what;
            if (i != 2) {
                if (i == 5) {
                    exploreActivity.k2();
                    return;
                } else if (i == 6) {
                    ThreadPool.a(new Runnable() { // from class: o.j92
                        @Override // java.lang.Runnable
                        public final void run() {
                            SearchHelper.e();
                        }
                    });
                    return;
                } else {
                    return;
                }
            }
            oe2.c().e();
        }

        public k(ExploreActivity exploreActivity, Looper looper) {
            super(exploreActivity, looper);
        }
    }

    public static /* synthetic */ void G1() {
        ActivateAppManager.w().p(ActivatePos.OPEN_DIRECT);
    }

    public static /* synthetic */ void H1() {
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.K("main_content_drawn");
        launchLogger.j("main_content_drawn");
        launchLogger.C("main_content_drawn");
    }

    private void b1() {
        PopCoordinator.i0(this).d().a(3).b(new se1(this)).b(new CopyLinkPopElement(this, this.f413o)).b(new UpgradePopElement(this)).complete().g(this);
    }

    private void p2() {
        y0(RxBus.d().c(1097, 1096, 1120, 1049, 1160, 1266).g(RxBus.f).s0(new w3() { // from class: o.f92
            @Override // o.w3
            public final void call(Object obj) {
                ExploreActivity.this.O1((RxBus.d) obj);
            }
        }, new w3() { // from class: o.g92
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.logException("ExploreActivityEventException", (Throwable) obj);
            }
        }));
    }

    private void x1() {
        this.y = RxBus.d().c(1250).g(RxBus.f).s0(new w3() { // from class: o.i92
            @Override // o.w3
            public final void call(Object obj) {
                ExploreActivity.this.I1((RxBus.d) obj);
            }
        }, new a0());
    }

    public final boolean A1() {
        HomePageFragment homePageFragment = (HomePageFragment) getSupportFragmentManager().findFragmentById(R.id.multi_tab_fragment);
        if (homePageFragment != null) {
            return homePageFragment.H3();
        }
        return false;
    }

    public final boolean B1() {
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.multi_tab_fragment);
        String str = F;
        ProductionEnv.debugLog(str, "isInHomeTab fragment: " + findFragmentById);
        if (!(findFragmentById instanceof HomePageFragment)) {
            return false;
        }
        int O2 = ((HomePageFragment) findFragmentById).O2();
        ProductionEnv.debugLog(str, "isInHomeTab pageFragment: " + O2);
        if (O2 != 0) {
            return false;
        }
        return true;
    }

    public final boolean C1() {
        Intent intent = getIntent();
        if (!isTaskRoot() && intent != null && (intent.getFlags() & 32768) == 0 && intent.hasCategory("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(intent.getAction())) {
            finish();
            return true;
        }
        return false;
    }

    public final /* synthetic */ void D1(Map map) {
        HomePageFragment.Q3(this, map);
    }

    @Override // o.w10
    public View F() {
        return findViewById(R.id.bottom_btn_container);
    }

    public final /* synthetic */ void F1(Bundle bundle, View view, int i2, ViewGroup viewGroup) {
        if (!this.t && !isFinishing() && !this.x) {
            this.A = l92.a(view);
            setContentView(view);
            y1(bundle);
            u1();
        }
    }

    public final /* synthetic */ void I1(RxBus.d dVar) {
        V1((List) dVar.d);
    }

    @Override // o.s93
    public int J1() {
        return R.id.fl_container;
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, o.xe5
    public void M(boolean z, Intent intent) {
        super.M(z, intent);
        ((j) fb1.a(this)).y(this);
        j3.a(this, z, intent);
        if (this.B == null) {
            this.B = (YtbUserAccountViewModel) new n(this).a(YtbUserAccountViewModel.class);
        }
        this.B.W();
    }

    public final /* synthetic */ void M1(String str) {
        int i2;
        List list;
        b.d Z = PhoenixApplication.B().x().Z(AdsPos.NATIVE_MYFILE_ALL_PLAY_LIST.pos());
        if (Z != null && (list = Z.c) != null && list.size() > 0) {
            i2 = Z.a + ((Integer) Z.c.get(0)).intValue();
        } else {
            i2 = 2;
        }
        List y0 = TaskInfoDBUtils.y0(new ud1(i2));
        if (y0 != null && y0.size() >= i2) {
            ((tb) this.k.get()).c(vb.e(str).a("ad_request_scene", "launch"));
        }
    }

    public final /* synthetic */ void O1(RxBus.d dVar) {
        int i2 = dVar.a;
        if (i2 != 1049) {
            if (i2 != 1096) {
                if (i2 != 1120) {
                    if (i2 != 1160) {
                        if (i2 == 1266) {
                            t1();
                            q18.a.postDelayed(new Runnable() { // from class: o.z82
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nh4.b(true);
                                }
                            }, 500L);
                            return;
                        }
                        return;
                    } else if (this.t && this.w) {
                        LiveChatManager.a.c(false);
                        return;
                    } else {
                        return;
                    }
                }
                n1(dVar);
                return;
            }
            t1();
            return;
        }
        s1(dVar);
    }

    public final /* synthetic */ void R1() {
        NotificationToolBarHelper.a.X(getApplicationContext(), false);
    }

    public final boolean T1(Bundle bundle) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentById(R.id.multi_tab_fragment) != null) {
            return false;
        }
        HomePageFragment homePageFragment = new HomePageFragment();
        Bundle arguments = homePageFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (bundle != null) {
            arguments.putAll(bundle);
        }
        homePageFragment.setArguments(arguments);
        supportFragmentManager.beginTransaction().replace(R.id.multi_tab_fragment, homePageFragment, "fragment_home").commitNowAllowingStateLoss();
        return true;
    }

    public final void U1(Intent intent, BottomTabConfig bottomTabConfig) {
        HomePageFragment homePageFragment = (HomePageFragment) getSupportFragmentManager().findFragmentById(R.id.multi_tab_fragment);
        if (homePageFragment != null) {
            homePageFragment.y3(bottomTabConfig, intent);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("arg_init_tab", bottomTabConfig.getTitle());
        bundle.putAll(HomePageFragment.f4(intent));
        Bundle extras = intent.getExtras();
        if (extras != null) {
            bundle.putAll(extras);
        }
        T1(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V1(java.util.List r3) {
        /*
            r2 = this;
            java.util.Iterator r3 = r3.iterator()
        L4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "android.permission.WRITE_EXTERNAL_STORAGE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L20
            java.lang.String r1 = "android.permission.MANAGE_EXTERNAL_STORAGE"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4
        L20:
            boolean r3 = o.no5.c()
            if (r3 != 0) goto L32
            boolean r3 = o.ai.c()
            if (r3 == 0) goto L3b
            boolean r3 = o.no5.b()
            if (r3 == 0) goto L3b
        L32:
            com.snaptube.media.MediaFileScanner r3 = com.snaptube.premium.app.PhoenixApplication.D()
            com.snaptube.media.MediaFileScanner$From r0 = com.snaptube.media.MediaFileScanner.From.FILES_ACTIVITY_START
            r3.B(r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.activity.ExploreActivity.V1(java.util.List):void");
    }

    public void W1() {
        for (AdsPos adsPos : hb.a.b()) {
            if (hb.a.a(adsPos.pos())) {
                ((tb) this.k.get()).c(vb.e(adsPos.pos()));
            }
        }
    }

    public final void Y1() {
        if (!this.z) {
            this.z = true;
            if (wd.c(AdsPos.START_DOWNLOAD_INTERSTITIAL.pos())) {
                StartDownloadAdViewModel.A("launch");
            }
            Lazy<tb> lazy = this.k;
            if (lazy != null && lazy.get() != null) {
                AdsPos adsPos = AdsPos.NATIVE_YOUTUBE_DETAILS_TOP_BANNER;
                if (wd.c(adsPos.pos())) {
                    ((tb) this.k.get()).c(vb.e(adsPos.pos()).a("ad_request_scene", "launch"));
                }
                String subPos = AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER.subPos(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                if (wd.c(subPos)) {
                    ((tb) this.k.get()).c(vb.e(subPos).a("ad_request_scene", "launch"));
                }
                final String subPos2 = AdsPos.NATIVE_MYFILE_ALL_PLAY_LIST.subPos(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                if (wd.c(subPos2)) {
                    ThreadPool.a(new Runnable() { // from class: o.e92
                        @Override // java.lang.Runnable
                        public final void run() {
                            ExploreActivity.this.M1(subPos2);
                        }
                    });
                }
            }
        }
    }

    public final void Z1(long j2) {
        this.C.removeMessages(6);
        this.C.sendEmptyMessageDelayed(6, j2);
    }

    public boolean a1() {
        View view = this.j;
        if (view != null && view.getVisibility() == 0) {
            return false;
        }
        return true;
    }

    public final void b2(Intent intent) {
        if (g0(this, null, intent)) {
            return;
        }
        NavigationManager.q1(this, intent);
    }

    public final void c1() {
        if (this.f) {
            s2();
            this.f = false;
        }
    }

    public final void c2() {
        this.u = RxBus.d().c(1143, 1145).g(RxBus.f).s0(new h(), new i());
    }

    public final void d1() {
    }

    public final void d2() {
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.multi_tab_fragment);
        if (findFragmentById instanceof HomePageFragment) {
            Fragment N2 = ((HomePageFragment) findFragmentById).N2();
            if (N2 instanceof TabHostFragment) {
                Fragment N22 = ((TabHostFragment) N2).N2();
                if (N22 instanceof yv6) {
                    ((yv6) N22).T0();
                }
            }
        }
    }

    @Override // o.uo2
    public View e1(DestinationType destinationType) {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof uo2) {
                return ((uo2) fragment).e1(destinationType);
            }
        }
        return null;
    }

    public final void e2() {
        if (this.n.c()) {
            d2();
        }
    }

    public final void f1() {
        Pair pair = this.E;
        if (pair == null) {
            return;
        }
        q1(this, (Card) pair.first, (Intent) pair.second);
        this.E = null;
    }

    public final void f2() {
        com.snaptube.premium.selfupgrade.incremental_upgrade.b.y();
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        RxBus.d().f(1047);
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean fitsSystemWindowForRoot() {
        return false;
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        if (getLifecycle().b() != Lifecycle.State.RESUMED) {
            g1(card, intent);
            return true;
        }
        return q1(context, card, intent);
    }

    public final void g1(Card card, Intent intent) {
        this.E = new Pair(card, intent);
    }

    @Override // o.w10
    public TextView getActionView() {
        return (TextView) findViewById(R.id.tv_action);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    @Nullable
    public ActionBar getSupportActionBar() {
        if (this.i == null) {
            return null;
        }
        return super.getSupportActionBar();
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (TextUtils.equals(str, "InflatePool")) {
            w1();
            return this.h;
        }
        return super.getSystemService(str);
    }

    public final boolean h1(final Bundle bundle) {
        if (Build.VERSION.SDK_INT < 35) {
            PhoenixApplication.B().I().b(new xu.b() { // from class: o.y82
                @Override // o.xu.b
                public final void a(Map map) {
                    ExploreActivity.this.D1(map);
                }
            });
        }
        ((j) fb1.a(this)).y(this);
        G = true;
        getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).registerOnSharedPreferenceChangeListener(this.D);
        if (bundle == null) {
            new su(this).a(R.layout.explore_activity, null, new tu() { // from class: o.a92
                @Override // o.tu
                public final void a(View view, int i2, ViewGroup viewGroup) {
                    ExploreActivity.this.F1(bundle, view, i2, viewGroup);
                }
            });
        } else {
            l92 c2 = l92.c(getLayoutInflater());
            this.A = c2;
            setContentView(c2.b());
            y1(bundle);
            u1();
        }
        c2();
        c1();
        this.s.post(new Runnable() { // from class: o.b92
            @Override // java.lang.Runnable
            public final void run() {
                ExploreActivity.G1();
            }
        });
        androidx.lifecycle.j.l().getLifecycle().a(new CleanForegroundWatcher());
        this.s.postDelayed(new a(), TimeUnit.SECONDS.toMillis(20L));
        getWindow().getDecorView().post(new Runnable() { // from class: o.c92
            @Override // java.lang.Runnable
            public final void run() {
                ExploreActivity.H1();
            }
        });
        return false;
    }

    @Override // o.hc0.b
    public void i(boolean z) {
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.multi_tab_fragment);
        if (findFragmentById instanceof HomePageFragment) {
            ((HomePageFragment) findFragmentById).l3(z);
        }
    }

    public final boolean i1() {
        this.w = true;
        o2();
        lo5.b(this);
        if (SplashAdManager.d0().C0()) {
            PhoenixApplication.E.K("feed_first_card_exposure_after_splash_ad");
        }
        if (xp0.D() && xp0.C() && xp0.F() && A1()) {
            r2();
            xp0.y0(false);
            xp0.w0(false);
        }
        xp0.u0(true);
        if (this.t) {
            LiveChatManager.a.c(false);
        }
        return false;
    }

    public final void j1(Context context, Intent intent) {
        boolean z = false;
        if (intent != null) {
            this.p = intent.getIntExtra("crack_code", 0);
        }
        B0();
        if (this.p == 1) {
            z = true;
        }
        l1(context, z);
    }

    public final void j2(long j2) {
        qr7 qr7Var = this.r;
        if ((qr7Var == null || qr7Var.isUnsubscribed()) && TextUtils.isEmpty(Config.C())) {
            this.C.sendEmptyMessageDelayed(5, TimeUnit.SECONDS.toMillis(j2));
        }
    }

    public final void k2() {
        if (TextUtils.isEmpty(Config.C())) {
            this.r = YouTubeSettingCache.requestYoutubeSetting(PhoenixApplication.B().b().q(), new e(), new f(), new g());
        }
    }

    public final void l1(Context context, boolean z) {
        int i2;
        if (context != null) {
            if (z) {
                i2 = R.string.debug_not_allowed;
            } else {
                i2 = R.string.update_for_crack;
            }
            try {
                q48.e(context, i2);
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(e2);
                return;
            }
        }
        rx.c.O(Boolean.valueOf(z)).q(2L, TimeUnit.SECONDS).r0(new d());
    }

    @Override // com.snaptube.premium.dialog.coordinator.a.b
    public void m(IPopElement iPopElement) {
        String str = F;
        ProductionEnv.debugLog(str, "onDismiss popElement: " + iPopElement);
        boolean e2 = PopCoordinator.i0(this).e();
        ProductionEnv.debugLog(str, "onDismiss isFullViewPop: " + e2);
        if (!e2) {
            e2();
        }
    }

    public final Bundle m1(Intent intent) {
        Bundle bundle;
        String str = null;
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        if (data != null && data.getLastPathSegment() != null) {
            str = String.valueOf(data.getLastPathSegment());
        }
        if (intent.getExtras() == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(intent.getExtras());
        }
        bundle.putString("arg_init_tab", HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD).getTitle());
        bundle.putString("url", intent.getStringExtra("url"));
        bundle.putString("launch_from", "notification_push");
        bundle.putString("tab_name", str);
        return bundle;
    }

    public final void m2(boolean z, String str, String str2, Intent intent, boolean z2) {
        n2(z, str, str2, intent, z2, false);
    }

    public final void n1(RxBus.d dVar) {
        pm4.e((String) dVar.d, false, null);
    }

    public final void n2(boolean z, String str, String str2, Intent intent, boolean z2, boolean z3) {
        int i2;
        int i3;
        Intent launchIntentForPackage = getApplicationContext().getPackageManager().getLaunchIntentForPackage(getApplicationContext().getPackageName());
        if (launchIntentForPackage == null) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("intent is null when restart MainActivity"));
            return;
        }
        launchIntentForPackage.putExtra("phoenix.intent.extra.EXTRA_IS_LOGIN_RESTART", z);
        if (!TextUtils.isEmpty(str)) {
            launchIntentForPackage.putExtra("arg_init_tab", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            launchIntentForPackage.putExtra("url_of_default_tab", str2);
        }
        if (intent != null) {
            launchIntentForPackage.putExtra("action_after_restart", intent);
        }
        launchIntentForPackage.addFlags(268533760);
        if (z3) {
            i2 = R.anim.anim_fade_in;
            i3 = R.anim.anim_fade_out;
        } else {
            i2 = 0;
            i3 = 0;
        }
        overridePendingTransition(i2, i3);
        startActivity(launchIntentForPackage);
        overridePendingTransition(i2, i3);
    }

    public boolean o1(Intent intent) {
        return p1(intent, false);
    }

    public final void o2() {
        this.e = RxBus.d().c(1025, 1026, 1062).g(RxBus.f).r0(new c());
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ProductionEnv.debugLog(F, "onBackPressed isShowingSplashAd");
        if (com.snaptube.premium.activity.b.y(this)) {
            return;
        }
        if (getSupportFragmentManager().getBackStackEntryCount() >= 1) {
            if (getSupportFragmentManager().isStateSaved()) {
                return;
            }
            getSupportFragmentManager().popBackStack();
            return;
        }
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.multi_tab_fragment);
        if ((findFragmentById instanceof ef5) && ((ef5) findFragmentById).onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.P4_Theme_Splash_Explore);
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.K("activity_onCreate");
        super.onCreate(bundle);
        this.q.e();
        if (C1()) {
            return;
        }
        h1(bundle);
        launchLogger.j("activity_onCreate");
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.x = true;
        this.q.d();
        RxBus.d().e();
        G = false;
        getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).unregisterOnSharedPreferenceChangeListener(this.D);
        qr7 qr7Var = this.r;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        z2();
        qr7 qr7Var2 = this.y;
        if (qr7Var2 != null && !qr7Var2.isUnsubscribed()) {
            this.y.unsubscribe();
        }
        super.onDestroy();
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (isFinishing()) {
            return;
        }
        LiveChatManager liveChatManager = LiveChatManager.a;
        if (liveChatManager.a(intent)) {
            liveChatManager.b();
        } else {
            o1(intent);
        }
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.w = false;
        qr7 qr7Var = this.e;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.e = null;
        }
        if (this.t) {
            LiveChatManager.a.c(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        f1();
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.K("activity_onResume");
        super.onResume();
        if (i1()) {
            return;
        }
        launchLogger.j("activity_onResume");
        launchLogger.d();
        launchLogger.B();
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.K("activity_onStart");
        y62.a();
        super.onStart();
        launchLogger.j("activity_onStart");
    }

    @Override // com.snaptube.premium.activity.NoSwipeBackBaseActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        String str = F;
        ProductionEnv.d(str, "onWindowFocusChanged: " + z);
        if (z) {
            LaunchLogger launchLogger = PhoenixApplication.E;
            launchLogger.K("main_content_visible");
            launchLogger.j("main_content_visible");
            launchLogger.C("main_content_visible");
            this.s.post(new Runnable() { // from class: o.d92
                @Override // java.lang.Runnable
                public final void run() {
                    nh4.b(true);
                }
            });
            x2();
            Y1();
            PhoenixApplication.B().s();
        }
    }

    @Override // com.snaptube.premium.dialog.coordinator.a.b
    public void p(IPopElement iPopElement) {
        boolean e2 = PopCoordinator.i0(this).e();
        String str = F;
        ProductionEnv.debugLog(str, "onPop popElement: " + iPopElement + " isFullViewPop: " + e2 + " popType: " + iPopElement.c());
        if (e2) {
            this.n.a();
        }
    }

    public boolean p1(Intent intent, boolean z) {
        if (intent == null || !this.t) {
            return false;
        }
        if (intent.hasExtra("app_start_pos_new")) {
            AppStartRecorder.h(intent);
        }
        intent.setExtrasClassLoader(getClass().getClassLoader());
        String stringExtra = intent.getStringExtra("launch_from");
        if (TextUtils.equals(stringExtra, "shortcut") || TextUtils.equals(stringExtra, NavigationManager.b)) {
            new ReportPropertyBuilder().setEventName("behavior").setAction("app_start").setProperty("from", stringExtra).reportEvent();
        }
        if (A0()) {
            j1(this, intent);
            return false;
        }
        String action = intent.getAction();
        if ("snaptube.intent.action.MOVE_TASK_TO_BACK".equals(action)) {
            RxBus.d().f(1047);
            try {
                moveTaskToBack(true);
            } catch (Exception e2) {
                ProductionEnv.logException("MoveTaskToBackException", e2);
            }
            PopCoordinator.i0(this).a(false);
            return true;
        } else if ("phoenix.intent.action.EXIT_FOR_CRACK".equals(action)) {
            j1(this, intent);
            return true;
        } else if ("phoenix.intent.action.ACTION_SELF_UPDATE_AVAILABLE".equals(action)) {
            T1(null);
            CheckSelfUpgradeManager.S("notification", true);
            CheckSelfUpgradeManager.q(this, "click_notification_upgrade");
            return true;
        } else if ("phoenix.intent.action.EXPLORE_NAVIGATE".equals(action)) {
            if (T1(m1(intent))) {
                return true;
            }
            return g0(this, null, intent);
        } else if ("snaptube.intent.action.ACTION_RESTART_ACTIVITY".equals(action)) {
            m2(false, intent.getStringExtra("arg_init_tab"), null, null, false);
            return true;
        } else if ("snaptube.intent.action.ACTION_EXIT_PROCESS".equals(action)) {
            System.exit(0);
            return true;
        } else if ("snaptube.intent.action.SHOW_UPGRADE_DIALOG".equals(action)) {
            v2(intent.toUri(1));
            return true;
        } else if ("phoenix.intent.action.SEARCH_TAB_NAVIGATE".equals(action)) {
            U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD));
            return true;
        } else if ("phoenix.intent.action.MY_THINGS_NAVIGATE".equals(action)) {
            U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_FILE));
            return true;
        } else if ("phoenix.intent.action.ME_NAVIGATE".equals(action)) {
            U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_ME));
            return true;
        } else if ("android.intent.action.SEND".equals(action)) {
            String b2 = ir1.b(intent);
            if (b2 == null || z) {
                return false;
            }
            NavigationManager.X0(this, b2, b2, intent.getBooleanExtra("is_auto_autoDownload", hb9.p(this)), "intent", null, true);
            return true;
        } else {
            if ("phoenix.intent.action.HOME_TOOLBAR".equals(action)) {
                U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD));
                o58.a("click_toolsbar_st");
            }
            if ("phoenix.intent.action.MY_FILES_TOOLBAR".equals(action)) {
                U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_FILE));
                o58.a("click_toolsbar_myfiles");
                return true;
            }
            if ("phoenix.intent.action.MY_FILES_SHORT_CUT_TOOLBAR".equals(action)) {
                U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_FILE));
                o58.a("click_shortcut_myfiles");
            }
            if ("phoenix.intent.action.SEARCH_TOOLBAR".equals(action)) {
                if (TextUtils.equals(intent.getStringExtra("from"), "from_short_cut")) {
                    o58.a("click_shortcut_search");
                } else {
                    o58.a("click_toolsbar_search");
                }
                xj7.a(intent);
                NavigationManager.i0(this, SearchConst$SearchType.VIDEO);
                return true;
            } else if ("phoenix.intent.action.CLEAN_TOOLBAR".equals(action)) {
                String stringExtra2 = intent.getStringExtra("clean_from");
                if (TextUtils.isEmpty(stringExtra2)) {
                    stringExtra2 = "shortcut_click";
                }
                if (no5.g()) {
                    NavigationManager.X(getApplicationContext(), stringExtra2, CleanBaseActivity.d);
                } else {
                    o58.d("click_toolsbar_cleaner", "toolbar_clean_request_permission");
                    if (this.B == null) {
                        this.B = (YtbUserAccountViewModel) new n(this).a(YtbUserAccountViewModel.class);
                    }
                    this.B.X(true);
                    U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_ME));
                }
                return true;
            } else if ("phoenix.intent.action.BOOST_TOOLBAR".equals(action)) {
                NavigationManager.X(getApplicationContext(), "boost_from_toolbar", CleanBaseActivity.f);
                return true;
            } else if ("phoenix.intent.action.MORE_TOOLBAR".equals(action)) {
                o58.a("click_toolsbar_more");
                U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_ME));
                return true;
            } else if ("phoenix.intent.action.BLANK_TOOLBAR".equals(action)) {
                o58.a("click_toolsbar_blank");
                U1(intent, HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_ME));
                return true;
            } else if ("phoenix.intent.action.VAULT_SHORT_CUT".equals(action)) {
                NavigationManager.D0(this, "homescreen");
                return true;
            } else {
                T1(intent.getExtras());
                Parcelable parcelableExtra = intent.getParcelableExtra("action_after_restart");
                if (parcelableExtra instanceof Intent) {
                    b2((Intent) parcelableExtra);
                }
                return true;
            }
        }
    }

    @Override // o.i93
    public int q() {
        return 0;
    }

    public final boolean q1(Context context, Card card, Intent intent) {
        if (intent.getBooleanExtra("extra.key.explore_mark", false)) {
            ProductionEnv.errorLog(F, "the intent lost handler");
            return true;
        }
        intent.putExtra("extra.key.explore_mark", true);
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.multi_tab_fragment);
        if ((findFragmentById instanceof vc3) && ((vc3) findFragmentById).g0(context, card, intent)) {
            return true;
        }
        if (TextUtils.equals(intent.getAction(), "phoenix.intent.action.EXPLORE_NAVIGATE")) {
            return false;
        }
        return this.m.g0(context, card, intent);
    }

    public final void r2() {
        IPlayerGuide b0 = m03.b0();
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.ClEANER_UPGRADE_HOME_DIALOG;
        if (!b0.v(playerGuideAdPos) || PopCoordinator.i0(this).f() != 0) {
            return;
        }
        ws0 ws0Var = this.v;
        if (ws0Var != null && ws0Var.isShowing()) {
            return;
        }
        ws0 ws0Var2 = new ws0(this);
        this.v = ws0Var2;
        ws0Var2.show();
        m03.b0().a(playerGuideAdPos);
    }

    public final void s1(RxBus.d dVar) {
        if (vv7.U(this)) {
            try {
                invalidateOptionsMenu();
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(e2);
            }
        }
        j04.b(this);
        j2(3L);
        FirebaseDynamicLinkChecker.f(this);
    }

    public final void s2() {
        this.s.postDelayed(new Runnable() { // from class: o.h92
            @Override // java.lang.Runnable
            public final void run() {
                ExploreActivity.this.R1();
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public void setSupportActionBar(Toolbar toolbar) {
        super.setSupportActionBar(toolbar);
        this.i = toolbar;
    }

    public final void t1() {
        d1();
    }

    @Override // o.ka3
    public boolean u(f60 f60Var) {
        Intent intent = getIntent();
        String str = F;
        ProductionEnv.debugLog(str, "canPop popElement: " + f60Var + " intent: " + intent + " this: " + this);
        if (intent != null && "android.intent.action.MAIN".equals(intent.getAction()) && B1()) {
            return true;
        }
        return false;
    }

    public final void u1() {
        Config.a();
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.y();
        launchLogger.N();
        f2();
        if (Config.U6()) {
            this.f413o.get();
        }
        f46.b().j();
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean useThemeColor() {
        return false;
    }

    public final void v2(String str) {
        new UpgradeDialog().G2(getSupportFragmentManager());
        CheckSelfUpgradeManager.U(str);
    }

    public final void w1() {
        if (this.h == null) {
            LinkedList linkedList = new LinkedList();
            if (di7.a().d()) {
                linkedList.add(this.g);
            }
            Object c2 = PhoenixApplication.B().I().c(vl3.class, null);
            if (c2 != null) {
                linkedList.add((vl3) c2);
            }
            this.h = new zq4(linkedList);
        }
    }

    public final void w2(Bundle bundle) {
        boolean z;
        String str = F;
        ProductionEnv.debugLog(str, "current region: " + i56.c(this));
        p2();
        Intent intent = getIntent();
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        p1(intent, z);
        T1(null);
        SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        snapTubeLoggerManager.checkLogcat(timeUnit.toMillis(5L));
        this.C.sendEmptyMessageDelayed(2, timeUnit.toMillis(3L));
        j2(0L);
        if (!TextUtils.isEmpty(Config.C())) {
            Z1(1000L);
        }
    }

    public final void x2() {
        if (ai.e() && !no5.k("android.permission.POST_NOTIFICATIONS") && !GlobalConfig.isNotificationPermissionAsked()) {
            PermissionHelper.a.i(this, new a.C0382a().g("android.permission.POST_NOTIFICATIONS").d(1).b(true).i("manual_trigger").a(), null);
        }
    }

    public final void y1(Bundle bundle) {
        this.t = true;
        getWindow().clearFlags(1024);
        getWindow().setBackgroundDrawableResource(R.color.background_block_normal_color);
        w2(bundle);
        b1();
        LiveChatManager.a.c(false);
        x1();
    }

    public final void z2() {
        qr7 qr7Var = this.u;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.u.unsubscribe();
            this.u = null;
        }
    }
}
