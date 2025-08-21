package com.snaptube.ads.utils;

import android.app.Activity;
import android.app.Application;
import com.snaptube.ads.utils.ClickResponseCollector;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.b;
import com.snaptube.base.BaseApplication;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import kotlin.collections.d;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.ca8;
import o.cr3;
import o.dd8;
import o.go3;
import o.nf1;
import o.qr7;
import o.ta7;
import o.vu2;
import o.w3;
import o.wq7;
import o.yh;
import rx.c;
/* loaded from: classes3.dex */
public final class ClickResponseCollector extends ta7 {
    public static final a e = new a(null);
    public final PubnativeAdModel a;
    public final String b;
    public qr7 c;
    public final long d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(PubnativeAdModel pubnativeAdModel) {
            String str;
            String str2;
            AppRes.b guideTask;
            AppRes.b guideTask2;
            String str3;
            String str4;
            AppRes.a baseInfo;
            AppRes.b guideTask3;
            String str5;
            AppRes.a baseInfo2;
            cr3.f(pubnativeAdModel, "ad");
            boolean z = pubnativeAdModel instanceof SnaptubeNativeAdModel;
            if (z) {
                Application a = BaseApplication.e.a();
                AppRes appRes = ((SnaptubeNativeAdModel) pubnativeAdModel).getAppRes();
                if (appRes != null && (baseInfo2 = appRes.getBaseInfo()) != null) {
                    str5 = baseInfo2.a;
                } else {
                    str5 = null;
                }
                if (go3.d(a, str5)) {
                    new ClickResponseCollector(pubnativeAdModel, "active_app", null);
                    return;
                }
            }
            if (z) {
                SnaptubeNativeAdModel snaptubeNativeAdModel = (SnaptubeNativeAdModel) pubnativeAdModel;
                AppRes appRes2 = snaptubeNativeAdModel.getAppRes();
                if (appRes2 != null && (guideTask3 = appRes2.getGuideTask()) != null) {
                    str3 = guideTask3.a;
                } else {
                    str3 = null;
                }
                if (wq7.y(str3, "apk", false, 2, null)) {
                    Application a2 = BaseApplication.e.a();
                    AppRes appRes3 = snaptubeNativeAdModel.getAppRes();
                    if (appRes3 != null && (baseInfo = appRes3.getBaseInfo()) != null) {
                        str4 = baseInfo.a;
                    } else {
                        str4 = null;
                    }
                    if (!go3.d(a2, str4)) {
                        new ClickResponseCollector(pubnativeAdModel, "apk_download_start", null);
                        return;
                    }
                }
            }
            if (z) {
                SnaptubeNativeAdModel snaptubeNativeAdModel2 = (SnaptubeNativeAdModel) pubnativeAdModel;
                AppRes appRes4 = snaptubeNativeAdModel2.getAppRes();
                if (appRes4 != null && (guideTask2 = appRes4.getGuideTask()) != null) {
                    str = guideTask2.a;
                } else {
                    str = null;
                }
                if (wq7.y(str, "url", false, 2, null)) {
                    AppRes appRes5 = snaptubeNativeAdModel2.getAppRes();
                    if (appRes5 != null && (guideTask = appRes5.getGuideTask()) != null) {
                        str2 = guideTask.h;
                    } else {
                        str2 = null;
                    }
                    if (wq7.y(str2, "inside", false, 2, null)) {
                        new ClickResponseCollector(pubnativeAdModel, "inner_browser", null);
                        return;
                    }
                }
            }
            new ClickResponseCollector(pubnativeAdModel, "jump_outer", null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ ClickResponseCollector(PubnativeAdModel pubnativeAdModel, String str, nf1 nf1Var) {
        this(pubnativeAdModel, str);
    }

    public static final void c(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void d(ClickResponseCollector clickResponseCollector, Throwable th) {
        cr3.f(clickResponseCollector, "this$0");
        clickResponseCollector.g();
    }

    public static final void i(PubnativeAdModel pubnativeAdModel) {
        e.a(pubnativeAdModel);
    }

    public final void g() {
        qr7 qr7Var = this.c;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        BaseApplication.e.a().unregisterActivityLifecycleCallbacks(this);
    }

    public final void h() {
        b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_CLICK_RESPONSE).R(new AdLogDataFromAdModel(this.a)).x(d.j(ca8.a("client_click_time", Long.valueOf(this.d)), ca8.a("type", this.b))).a());
    }

    @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        cr3.f(activity, "activity");
        ProductionEnv.d("ClickResponseCollector", "onActivityStopped: ");
        h();
        g();
    }

    public ClickResponseCollector(PubnativeAdModel pubnativeAdModel, String str) {
        this.a = pubnativeAdModel;
        this.b = str;
        this.d = System.currentTimeMillis();
        if (cr3.a(str, "apk_download_start")) {
            c W = RxBus.d().c(1244).W(yh.c());
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.ads.utils.ClickResponseCollector.1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((RxBus.d) obj);
                    return dd8.a;
                }

                public final void invoke(RxBus.d dVar) {
                    ClickResponseCollector.this.h();
                    ClickResponseCollector.this.g();
                }
            };
            this.c = W.s0(new w3() { // from class: o.dt0
                @Override // o.w3
                public final void call(Object obj) {
                    ClickResponseCollector.c(vu2.this, obj);
                }
            }, new w3() { // from class: o.et0
                @Override // o.w3
                public final void call(Object obj) {
                    ClickResponseCollector.d(ClickResponseCollector.this, (Throwable) obj);
                }
            });
            return;
        }
        BaseApplication.e.a().registerActivityLifecycleCallbacks(this);
    }
}
