package com.snaptube.ads.activity;

import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads_log_v2.AdImpressionSceneTrack;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.base.ktx.AdFrequencyControlException;
import com.snaptube.base.ktx.AdFrequencyControlService;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.d;
import net.pubnative.mediation.config.AdBlockRuleConfigKt;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.al3;
import o.ca8;
import o.cl3;
import o.cr3;
import o.dd8;
import o.m83;
import o.oh4;
import o.uc;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class SplashImpressionSceneTracker implements al3 {
    public final String a;
    public boolean d;
    public boolean e;
    public boolean f;
    public PubnativeAdModel g;
    public boolean i;
    public String b = "start";
    public String c = "";
    public long h = System.currentTimeMillis();

    public SplashImpressionSceneTracker(String str) {
        this.a = str;
    }

    @Override // o.al3
    public void a() {
        String str;
        if (!this.i) {
            this.i = true;
            if (this.f) {
                str = "internal impression";
            } else if (this.d) {
                str = "internal impression fail";
            } else if (this.g == null) {
                str = k();
            } else {
                str = "internal error";
            }
            uc.b bVar = new uc.b(str, this.b);
            AdImpressionSceneTrack adImpressionSceneTrack = AdImpressionSceneTrack.a;
            String str2 = this.a;
            if (str2 == null) {
                str2 = "";
            }
            adImpressionSceneTrack.b(str2, bVar, new vu2() { // from class: com.snaptube.ads.activity.SplashImpressionSceneTracker$tryReport$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AdLogV2Event.a) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull AdLogV2Event.a aVar) {
                    PubnativeAdModel pubnativeAdModel;
                    long j;
                    boolean l;
                    String str3;
                    cr3.f(aVar, "it");
                    pubnativeAdModel = SplashImpressionSceneTracker.this.g;
                    if (pubnativeAdModel != null) {
                        aVar.R(new AdLogDataFromAdModel(pubnativeAdModel));
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j = SplashImpressionSceneTracker.this.h;
                    aVar.f(Long.valueOf(currentTimeMillis - j));
                    l = SplashImpressionSceneTracker.this.l();
                    Pair a = ca8.a("arg1", l ? MetricTracker.Action.LOADED : SnapAdConstants.VALUE_CONTAINER_STATUS_LOADING);
                    str3 = SplashImpressionSceneTracker.this.c;
                    aVar.x(d.j(a, ca8.a("arg5", str3)));
                }
            });
        }
    }

    @Override // o.al3
    public void b(PubnativeAdModel pubnativeAdModel) {
        this.g = pubnativeAdModel;
    }

    @Override // o.al3
    public void c() {
        this.f = true;
    }

    @Override // o.al3
    public void d() {
        this.d = true;
    }

    @Override // o.al3
    public void e() {
        this.e = true;
    }

    @Override // o.al3
    public void f(String str) {
        cr3.f(str, "trackInfo");
        this.b = str;
        if (!this.d) {
            this.c = str;
        }
    }

    public final String k() {
        List list;
        list = cl3.a;
        if (!list.contains(this.a)) {
            return "internal no cache";
        }
        try {
            AdFrequencyControlService a = AdFrequencyControlService.f.a();
            String str = this.a;
            if (str == null) {
                str = "";
            }
            a.b(str, AdBlockRuleConfigKt.DEFAULT_ALL_REGION);
            return "internal no cache";
        } catch (AdFrequencyControlException unused) {
            return "internal no cache by frequency";
        }
    }

    public final boolean l() {
        return ((m83) oh4.b("IAdsManager")).b().a(this.a);
    }
}
