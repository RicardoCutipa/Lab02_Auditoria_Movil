package o;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.ads.R$id;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.nativead.ClickReportHelper;
import com.snaptube.ads.view.SplashAdView;
import com.snaptube.util.ProductionEnv;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.o1;
/* loaded from: classes3.dex */
public class m15 extends o1 {
    public final dl3 j;

    public m15(Activity activity, long j) {
        super(activity);
        dl3 dl3Var = new dl3("NativeDelegate");
        this.j = dl3Var;
        if (activity instanceof bl3) {
            dl3Var.g(((bl3) activity).g());
        }
    }

    @Override // o.o1
    public boolean d(String str, PubnativeAdModel pubnativeAdModel, o1.b bVar) {
        boolean z;
        int i;
        int i2;
        String str2;
        int i3;
        if (!super.d(str, pubnativeAdModel, bVar)) {
            this.j.f("valid fail");
            this.g.b(false);
            return false;
        }
        ProductionEnv.d("NativeSplashAdDelegate", "showAd() called with: placementAlias = [" + str + "], callback = [" + bVar + "]");
        this.j.f("showAd");
        i("ad_splash_add_ad_container_start");
        try {
            if (!this.d) {
                e();
            }
            boolean z2 = o1.i;
            if (!AdsPos.INTERSTITIAL_LAUNCH.pos().equals(str)) {
                z2 = this.e.H;
            }
            if (z2) {
                i = this.e.j;
            } else {
                i = this.e.k;
            }
            long j = i;
            ProductionEnv.debugLog("NativeSplashAdDelegate", "sStrategy.splashMaxLoadTime=" + this.e.F + ",loadTimeout=" + j);
            this.c.setVisibility(0);
            LayoutInflater from = LayoutInflater.from(this.a);
            if (z2) {
                i2 = this.e.d;
            } else {
                i2 = this.e.s;
            }
            z = true;
            View inflate = from.inflate(i2, this.c, true);
            SplashAdView splashAdView = (SplashAdView) inflate.findViewById(R$id.container);
            if (z2) {
                str2 = this.e.u;
            } else {
                str2 = this.e.v;
            }
            splashAdView.setCallback(this.g);
            Activity activity = this.a;
            if (activity instanceof bl3) {
                splashAdView.setImpressionSceneTracker(((bl3) activity).g());
            }
            splashAdView.setShowAdTimeout(this.e.c);
            if (this.d) {
                splashAdView.setMinSplashDuration(0L);
            } else {
                if (z2) {
                    i3 = this.e.p;
                } else {
                    i3 = this.e.q;
                }
                splashAdView.setMinSplashDuration(i3);
            }
            if (this.a.getIntent() != null && this.a.getIntent().getExtras() != null) {
                this.a.getIntent().getExtras().getLong("min_impression_seconds_for_reward", -1L);
            }
            splashAdView.setMinImpressionSecondsForReward(g(this.e.r));
            splashAdView.setLoadTimeout(j);
            splashAdView.setRenderTimeoutDuration(this.e.l);
            splashAdView.setEnableRenderProgressView(this.e.m);
            splashAdView.setCtaViewIds(this.e.e);
            splashAdView.setCtaVisible(this.e.z);
            splashAdView.setVideoDurationShow(this.e.A);
            splashAdView.setShouldIgnoreShowAdTimeout(this.e.f687o);
            splashAdView.setAutoCloseSplash(this.e.w);
            splashAdView.setSplashMaxLoadTime(this.e.F);
            ClickReportHelper.a a = new ClickReportHelper.a.C0373a().j(this.e.C).i(this.e.D).m(this.e.x).k(this.e.w).o(this.e.c).l(this.e.y).n(str2).a();
            splashAdView.setPictureCountDown(this.e.I);
            splashAdView.setVideoCountDown(this.e.J);
            ClickReportHelper.a.l(a);
            splashAdView.E2(str, pubnativeAdModel);
            splashAdView.setVisibility(8);
            try {
                i("ad_splash_add_ad_container_end");
                View findViewById = inflate.findViewById(R$id.btn_remove_ad);
                if (findViewById != null) {
                    ib8.b(findViewById, jk1.b(findViewById.getContext(), 7));
                }
                return true;
            } catch (Throwable th) {
                th = th;
                if (!z) {
                    bVar.b(false);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    @Override // o.o1
    public boolean f(String str) {
        if (b(str) != null) {
            return true;
        }
        return false;
    }

    public long g(long j) {
        long j2 = -1;
        if (this.a.getIntent() != null && this.a.getIntent().getExtras() != null) {
            j2 = this.a.getIntent().getExtras().getLong("min_impression_seconds_for_reward", -1L);
        }
        return Math.max(j, j2);
    }

    public void h() {
        SplashAdView splashAdView;
        ViewGroup viewGroup = this.c;
        if (viewGroup != null && (splashAdView = (SplashAdView) viewGroup.findViewById(R$id.container)) != null) {
            splashAdView.B2();
        }
    }

    public final void i(String str) {
        if (!o1.i) {
            return;
        }
        ((dc3) oh4.b("ILoggerManager")).i(str);
    }
}
