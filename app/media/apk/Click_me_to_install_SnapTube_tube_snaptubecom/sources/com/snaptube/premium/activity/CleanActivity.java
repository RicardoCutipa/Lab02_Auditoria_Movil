package com.snaptube.premium.activity;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads_log_v2.AdImpressionSceneTrack;
import com.snaptube.base.ktx.AdFrequencyControlException;
import com.snaptube.base.ktx.AdFrequencyControlService;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.media.model.IPlaylist;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.CleanActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.share.GenericFileProvider;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.MediaScanUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import javax.inject.Inject;
import net.pubnative.mediation.config.AdBlockRuleConfigKt;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.ac5;
import o.af7;
import o.dd8;
import o.di2;
import o.eg2;
import o.ek8;
import o.fb1;
import o.gw5;
import o.hj3;
import o.j50;
import o.lc3;
import o.n6;
import o.o7;
import o.pm4;
import o.pu2;
import o.pu6;
import o.qe3;
import o.qr7;
import o.r6;
import o.sp0;
import o.t57;
import o.t6;
import o.tb;
import o.tu2;
import o.uc;
import o.vb;
import o.vv7;
import o.wp0;
import o.xp0;
import o.xs0;
import o.yh;
import o.zr7;
/* loaded from: classes3.dex */
public class CleanActivity extends CleanBaseActivity implements wp0 {
    public static final /* synthetic */ int u = 0;
    @Inject
    lc3 n;
    @Inject

    /* renamed from: o  reason: collision with root package name */
    IPlayerGuide f411o;
    @Inject
    tb p;
    @Inject
    o7 q;
    public qr7 r;
    public t6 s;
    public Timer t;

    public static /* synthetic */ List Z0(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            IMediaFile f = ((qe3) it2.next()).f();
            if (f != null && !f.t0() && di2.c(f.z())) {
                j50 j50Var = new j50();
                j50Var.o(f.M());
                j50Var.l(f.v0());
                int i = 2;
                if (f.getMediaType() != 2) {
                    i = 1;
                }
                j50Var.p(i);
                j50Var.m(f.z());
                j50Var.j(new File(f.z()).lastModified());
                j50Var.k(f.getDuration());
                j50Var.i(f.U());
                j50Var.n(f.L());
                arrayList.add(j50Var);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ dd8 b1(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
        return dd8.a;
    }

    public static /* synthetic */ dd8 c1(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
        return dd8.a;
    }

    public static /* synthetic */ dd8 d1(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
        return dd8.a;
    }

    public static /* synthetic */ dd8 f1(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
        return dd8.a;
    }

    @Override // o.wp0
    public void E(Context context, String str) {
        i1();
        NavigationManager.X(context, str, CleanBaseActivity.i);
    }

    @Override // o.wp0
    public void E1(Context context) {
        NavigationManager.P0(this, 1);
    }

    @Override // o.wp0
    public void I0(Context context, String str) {
        i1();
        NavigationManager.X(context, str, CleanBaseActivity.h);
    }

    @Override // o.wp0
    public long J0() {
        long y;
        String K = Config.K();
        if (di2.Q(GlobalConfig.getAppContext(), K)) {
            y = vv7.o();
        } else {
            y = di2.y(K);
        }
        return ((float) y) / 1048576.0f;
    }

    @Override // o.wp0
    public boolean K(String str) {
        return false;
    }

    @Override // o.wp0
    public void K0() {
        ac5.n(this, "Channel_Id_Tools_Bar", true);
        NotificationToolBarHelper.a.X(this, true);
    }

    @Override // o.wp0
    public void L(AdsPos adsPos, String str) {
        this.p.c(vb.e(adsPos.pos()).a("ad_request_scene", str));
    }

    @Override // o.tp0
    public IPlayerGuideConfig O() {
        return this.f411o.c();
    }

    @Override // o.wp0
    public void P1(ImageView imageView, j50 j50Var) {
        if (2 == j50Var.f()) {
            g1(imageView, j50Var);
        } else {
            h1(imageView, j50Var);
        }
    }

    @Override // o.tp0
    public void R(PlayerGuideAdPos playerGuideAdPos) {
        this.f411o.e(playerGuideAdPos);
    }

    @Override // o.wp0
    public void R0(Context context, String str) {
        ac5.n(context, "Channel_Id_Tools_Bar", true);
        Timer timer = this.t;
        if (timer != null) {
            timer.cancel();
        }
        this.t = t57.p(this, STNotification.TOOLS_BAR.getChannelId(), null);
    }

    public boolean T0() {
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("fragment_name");
            if (K(stringExtra) && !"shortcut_entrance".equals(this.b)) {
                j1(this.b, stringExtra);
                finish();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // o.wp0
    public rx.c V(int i, int i2) {
        return this.n.M(i, i2).S(new pu2() { // from class: o.lp0
            @Override // o.pu2
            public final Object call(Object obj) {
                List X0;
                X0 = CleanActivity.this.X0((IPlaylist) obj);
                return X0;
            }
        }).S(new pu2() { // from class: o.mp0
            @Override // o.pu2
            public final Object call(Object obj) {
                List Z0;
                Z0 = CleanActivity.Z0((List) obj);
                return Z0;
            }
        }).x0(pu6.d()).W(yh.c());
    }

    @Override // o.wp0
    public void W(Context context, List list, final Runnable runnable, final Runnable runnable2, final Runnable runnable3, final Runnable runnable4) {
        ek8.a.d(context, true, list, new tu2() { // from class: o.op0
            @Override // o.tu2
            public final Object invoke() {
                dd8 b1;
                b1 = CleanActivity.b1(runnable);
                return b1;
            }
        }, new tu2() { // from class: o.pp0
            @Override // o.tu2
            public final Object invoke() {
                dd8 c1;
                c1 = CleanActivity.c1(runnable3);
                return c1;
            }
        }, new tu2() { // from class: o.qp0
            @Override // o.tu2
            public final Object invoke() {
                dd8 d1;
                d1 = CleanActivity.d1(runnable2);
                return d1;
            }
        }, new tu2() { // from class: o.rp0
            @Override // o.tu2
            public final Object invoke() {
                dd8 f1;
                f1 = CleanActivity.f1(runnable4);
                return f1;
            }
        });
    }

    public final boolean W0(String str) {
        if (!TextUtils.isEmpty(str) && (str.equals("clean_finish_page") || str.equals("clean_phone_boost_result_page") || str.equals("battery_saver_result_page"))) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ List X0(IPlaylist iPlaylist) {
        return gw5.b(this, gw5.c(iPlaylist));
    }

    @Override // o.wp0
    public void Y(Context context, String str) {
        i1();
        NavigationManager.O(context, str);
    }

    public final /* synthetic */ void a1(ActivityResult activityResult) {
        if (activityResult.b() == -1) {
            finish();
        }
    }

    @Override // o.wp0
    public void a2(List list) {
        pm4.f(list, false, null);
    }

    @Override // o.wp0
    public void b0(Context context, String str) {
        if (!TextUtils.equals(str, "from_card_scan")) {
            NavigationManager.F0(context, str);
            return;
        }
        i1();
        Intent intent = new Intent(this, CleanActivity.class);
        intent.putExtra("clean_from", str);
        intent.putExtra("fragment_name", CleanBaseActivity.d);
        this.s.launch(intent);
    }

    @Override // o.wp0
    public void c0(Context context, String str) {
        i1();
        NavigationManager.S(context, str);
    }

    public final void g1(ImageView imageView, j50 j50Var) {
        String b = j50Var.b();
        if (TextUtils.isEmpty(b)) {
            b = j50Var.g();
        }
        if (!TextUtils.isEmpty(b)) {
            hj3.g(imageView, b, R.drawable.pic_default_music_cover);
        } else {
            hj3.i(imageView, j50Var.z(), R.drawable.pic_default_music_cover);
        }
    }

    public final void h1(ImageView imageView, j50 j50Var) {
        String g = j50Var.g();
        if (!TextUtils.isEmpty(g)) {
            hj3.g(imageView, g, R.drawable.pic_default_video_cover);
        } else {
            hj3.k(imageView, j50Var.z(), R.drawable.pic_default_video_cover);
        }
    }

    public final void i1() {
        if (W0(this.b)) {
            overridePendingTransition(0, 0);
        }
    }

    public void j0(AdsPos adsPos, String str, sp0 sp0Var) {
        PubnativeAdModel e = this.p.e(vb.e(adsPos.pos()));
        if (e != null) {
            this.q.b(adsPos.pos(), e);
            sp0Var.a(SplashAdActivity.l1(this, true, str, adsPos.pos()));
            return;
        }
        try {
            AdFrequencyControlService.f.a().b(adsPos.pos(), AdBlockRuleConfigKt.DEFAULT_ALL_REGION);
            AdImpressionSceneTrack.a.a(adsPos.pos(), new uc.b("no cache", ""));
        } catch (AdFrequencyControlException e2) {
            AdImpressionSceneTrack.a.a(adsPos.pos(), new uc.b("in frequency limit", e2.getDetails()));
        }
        sp0Var.a(false);
    }

    public void j1(String str, String str2) {
        af7.a(this, str, str2);
    }

    @Override // o.wp0
    public rx.c l(int i, int i2) {
        return this.n.l(i, i2);
    }

    @Override // o.wp0
    public void l2(Context context, String str) {
        i1();
        NavigationManager.e1(context, str);
    }

    @Override // o.wp0
    public void m0(Context context, String str) {
        i1();
        NavigationManager.p0(context, str);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Timer timer = this.t;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.CleanBaseActivity, com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((com.snaptube.premium.app.a) fb1.a(getApplicationContext())).a0(this);
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("fragment_name");
            if (!TextUtils.isEmpty(this.b)) {
                xs0.c(xs0.b(this.b, stringExtra));
                if (xs0.a(this.b)) {
                    xp0.y0(true);
                }
            }
        }
        this.s = registerForActivityResult(new r6(), new n6() { // from class: o.np0
            @Override // o.n6
            public final void onActivityResult(Object obj) {
                CleanActivity.this.a1((ActivityResult) obj);
            }
        });
    }

    @Override // com.dayuwuxian.clean.ui.base.CleanBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        zr7.a(this.r);
        this.r = null;
        Timer timer = this.t;
        if (timer != null) {
            timer.cancel();
        }
        super.onDestroy();
    }

    @Override // o.wp0
    public void q2(File file) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(GenericFileProvider.c(this, file), MediaScanUtil.a(file.getAbsolutePath()));
        intent.addFlags(1);
        try {
            if (!AppUtil.Q(this, intent)) {
                intent.setType("*/*");
            }
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            ProductionEnv.logException("CleanActivity", e);
        }
    }

    @Override // o.tp0
    public void r0(PlayerGuideAdPos playerGuideAdPos, View view) {
        this.f411o.j(playerGuideAdPos, view);
    }

    @Override // o.wp0
    public void r1(Context context, String str) {
        String str2;
        i1();
        if (TextUtils.equals("clean_home_page", str)) {
            str2 = CleanBaseActivity.m;
        } else {
            str2 = CleanBaseActivity.f;
        }
        NavigationManager.X(context, str, str2);
    }

    @Override // o.wp0
    public int t0() {
        return Config.z();
    }

    @Override // o.tp0
    public boolean t2(PlayerGuideAdPos playerGuideAdPos) {
        return false;
    }

    @Override // o.tp0
    public void u2(PlayerGuideAdPos playerGuideAdPos) {
        this.f411o.a(playerGuideAdPos);
    }

    @Override // com.dayuwuxian.clean.ui.base.CleanBaseActivity
    public void v0() {
        if (T0()) {
            return;
        }
        super.v0();
    }

    @Override // o.wp0
    public void y2(Context context) {
        eg2.f("clean_home_page", Boolean.FALSE);
        NavigationManager.K(context, "clean", Config.O3());
    }
}
