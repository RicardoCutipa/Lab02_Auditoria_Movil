package com.dywx.hybrid.handler;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.dywx.hybrid.event.EventBase;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.aa;
import o.c10;
import o.fb1;
import o.g6;
import o.nv3;
import o.o7;
import o.u9;
import o.zc3;
/* loaded from: classes2.dex */
public class AdHandler extends BaseUrlHandler {
    public static final List l = Collections.singletonList(SplashAdActivity.class.getCanonicalName());
    public final AdEvent f = new AdEvent();
    public final Map g = new HashMap();
    public String h;
    @Inject
    com.snaptube.premium.ads.a i;
    @Inject
    zc3 j;
    @Inject
    o7 k;

    /* loaded from: classes2.dex */
    public class AdEvent extends EventBase {
        public final Application.ActivityLifecycleCallbacks g = new a();
        public final aa h = new b();

        @Keep
        /* loaded from: classes2.dex */
        public class Event {
            String action;
            nv3 args;

            public Event(String str, nv3 nv3Var) {
                this.action = str;
                this.args = nv3Var;
            }
        }

        /* loaded from: classes2.dex */
        public class a implements Application.ActivityLifecycleCallbacks {
            public a() {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                if (AdHandler.l.contains(activity.getClass().getCanonicalName()) && !TextUtils.isEmpty(AdHandler.this.h)) {
                    AdEvent.this.h.onAdClose(AdHandler.this.h);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }
        }

        /* loaded from: classes2.dex */
        public class b extends c10 {
            public b() {
            }

            @Override // o.c10, o.aa
            public void onAdClick(String str, String str2, String str3) {
                AdHandler.this.getAdEvent().onAdClick(str);
            }

            @Override // o.c10, o.aa
            public void onAdClose(String str) {
                if (android.text.TextUtils.equals(str, AdHandler.this.h)) {
                    AdHandler.this.getAdEvent().onAdClose(str);
                    AdHandler.this.removeAdCache(str);
                    AdHandler.this.h = null;
                }
            }

            @Override // o.c10, o.aa
            public void onAdError(String str, Throwable th) {
                if (AdHandler.this.j.a(str)) {
                    AdHandler.this.getAdEvent().onAdError(str, AdError.UNKNOWN);
                } else {
                    AdHandler.this.getAdEvent().onAdFailedToLoad(str);
                }
                AdHandler.this.removeAdCache(str);
            }

            @Override // o.c10, o.aa
            public void onAdFill(String str, String str2, String str3) {
                AdHandler.this.getAdEvent().onAdLoaded(str);
            }

            @Override // o.c10, o.aa
            public void onAdImpression(String str, String str2, String str3) {
                AdHandler.this.getAdEvent().onAdImpression(str);
            }

            @Override // o.c10, o.aa
            public void onAdRewarded(String str) {
                AdHandler.this.getAdEvent().onAdRewarded(str);
            }

            @Override // o.c10, o.aa
            public void onAdSkip(String str) {
                AdHandler.this.getAdEvent().onAdSkip(str);
            }
        }

        public AdEvent() {
        }

        private nv3 appendErrorArgs(nv3 nv3Var, AdError adError) {
            if (nv3Var == null) {
                nv3Var = new nv3();
            }
            nv3 nv3Var2 = new nv3();
            nv3Var2.s("errorCode", Integer.valueOf(adError.code));
            nv3Var2.t("msg", adError.msg);
            nv3Var.p("error", nv3Var2);
            return nv3Var;
        }

        private nv3 appendEventArgs(nv3 nv3Var, String str) {
            String str2;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (nv3Var == null) {
                nv3Var = new nv3();
            }
            AdForm adForm = getAdForm(str);
            if (adForm != null) {
                AdForm adForm2 = AdForm.REWARDED;
                if (adForm == adForm2) {
                    str2 = adForm2.name;
                } else {
                    str2 = AdForm.INTERSTITIAL.name;
                }
                nv3Var.t(SnaptubeAdModel.KEY_FORMAT, str2);
            }
            nv3Var.t("placement", AdLogDataFromAdModel.adPosToParent(str));
            return nv3Var;
        }

        private AdForm getAdForm(String str) {
            u9 a2 = AdHandler.this.k.a(str);
            if (a2 != null && a2.d().isValid()) {
                PubnativeAdModel pubnativeAdModel = a2.c;
                if (pubnativeAdModel instanceof PubnativeAdModel) {
                    return pubnativeAdModel.getAdForm();
                }
                return null;
            }
            return null;
        }

        private void onEventWithOptions(String str, String str2, AdError adError) {
            nv3 appendEventArgs = appendEventArgs((nv3) AdHandler.this.g.get(str2), str2);
            if (adError != null) {
                appendEventArgs = appendErrorArgs(appendEventArgs, adError);
            }
            onEvent(new Event(str, appendEventArgs));
        }

        public void onAdClick(String str) {
            onEventWithOptions("onAdClick", str, null);
        }

        public void onAdClose(String str) {
            onEventWithOptions("onAdClose", str, null);
        }

        public void onAdError(String str, AdError adError) {
            onEventWithOptions("onAdError", str, adError);
        }

        public void onAdFailedToLoad(String str) {
            onEventWithOptions("onAdFailedToLoad", str, AdError.NO_FILL);
        }

        public void onAdImpression(String str) {
            onEventWithOptions("onAdImpression", str, null);
        }

        public void onAdLoaded(String str) {
            onEventWithOptions("onAdLoaded", str, null);
        }

        public void onAdRewarded(String str) {
            onEventWithOptions("onAdRewarded", str, null);
        }

        public void onAdSkip(String str) {
            onEventWithOptions("onAdSkip", str, null);
        }

        @Override // com.dywx.hybrid.event.EventBase
        public void onListen() {
            super.onListen();
            AdHandler.this.j.i(this.h);
            AdHandler.this.getApplication().registerActivityLifecycleCallbacks(this.g);
        }

        @Override // com.dywx.hybrid.event.EventBase
        public void onRemoveListen() {
            super.onRemoveListen();
            AdHandler.this.j.d(this.h);
            AdHandler.this.getApplication().unregisterActivityLifecycleCallbacks(this.g);
        }
    }

    /* loaded from: classes2.dex */
    public interface a {
        void I0(AdHandler adHandler);
    }

    public AdHandler() {
        ((a) fb1.a(getApplication().getApplicationContext())).I0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Application getApplication() {
        return PhoenixApplication.B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAdCache(String str) {
        this.k.c(str);
    }

    private void updatePlacementOptions(String str, nv3 nv3Var) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (nv3Var == null) {
            this.g.remove(str);
        } else {
            this.g.put(str, nv3Var);
        }
    }

    public AdEvent getAdEvent() {
        return this.f;
    }

    @HandlerMethod
    public void preloadAd(@Parameter("placement") String str, @Parameter("options") nv3 nv3Var) {
        updatePlacementOptions(str, nv3Var);
        if (this.j.a(str)) {
            getAdEvent().onAdLoaded(str);
        } else {
            this.i.b(str);
        }
    }

    @HandlerMethod
    public void showAd(@Parameter("placement") String str, @Parameter("options") nv3 nv3Var) {
        if (this.j.a(str)) {
            this.h = str;
            SplashAdActivity.j1(g6.d(), "hybrid", str, null);
            return;
        }
        getAdEvent().onAdError(str, AdError.NO_AD);
    }
}
