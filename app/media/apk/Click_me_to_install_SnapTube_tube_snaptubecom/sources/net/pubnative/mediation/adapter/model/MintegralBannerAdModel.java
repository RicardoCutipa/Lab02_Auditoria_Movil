package net.pubnative.mediation.adapter.model;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbanner.a.a;
import com.mbridge.msdk.mbbanner.common.c.c;
import com.mbridge.msdk.out.MBBannerView;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.premium.web.WebViewExtKt;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.MintegralUtils;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.dd8;
import o.e83;
import o.i14;
import o.ne6;
import o.p83;
import o.q83;
import o.ts8;
import o.tu2;
import o.w52;
import o.x6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R+\u0010(\u001a\u0012\u0012\f\u0012\n #*\u0004\u0018\u00010\"0\"\u0018\u00010!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lnet/pubnative/mediation/adapter/model/MintegralBannerAdModel;", "Lnet/pubnative/mediation/adapter/model/MintegralBaseAdModel;", "Lo/q83;", "Lcom/mbridge/msdk/out/MBBannerView;", "mbBannerView", "Lnet/pubnative/mediation/request/CommonAdParams;", "commonAdParams", "<init>", "(Lcom/mbridge/msdk/out/MBBannerView;Lnet/pubnative/mediation/request/CommonAdParams;)V", "Lo/dd8;", "registerActivityLifecycleCallback", "()V", "unregisterActivityLifecycleCallback", "onImpression", "Landroid/view/ViewGroup;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "bindAdxBanner", "(Landroid/view/ViewGroup;)Z", "Landroid/content/Context;", "context", "adView", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "getView", "()Lcom/mbridge/msdk/out/MBBannerView;", "canScaling", "()Z", "destroy", "Lcom/mbridge/msdk/out/MBBannerView;", "", "TAG", "Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "kotlin.jvm.PlatformType", "currentActivity$delegate", "Lo/i14;", "getCurrentActivity", "()Ljava/lang/ref/WeakReference;", "currentActivity", "Landroid/app/Application$ActivityLifecycleCallbacks;", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "ads_mintegral_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMintegralBannerAdModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MintegralBannerAdModel.kt\nnet/pubnative/mediation/adapter/model/MintegralBannerAdModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
/* loaded from: classes5.dex */
public final class MintegralBannerAdModel extends MintegralBaseAdModel implements q83 {
    @NotNull
    private final String TAG;
    @Nullable
    private Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
    @NotNull
    private final i14 currentActivity$delegate;
    @NotNull
    private final MBBannerView mbBannerView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MintegralBannerAdModel(@NotNull MBBannerView mBBannerView, @NotNull CommonAdParams commonAdParams) {
        super(commonAdParams);
        a aVar;
        c cVar;
        CampaignEx campaignEx;
        cr3.f(mBBannerView, "mbBannerView");
        cr3.f(commonAdParams, "commonAdParams");
        this.mbBannerView = mBBannerView;
        this.TAG = w52.a("MintegralBannerAdModel");
        this.currentActivity$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.adapter.model.MintegralBannerAdModel$currentActivity$2
            @Override // o.tu2
            @Nullable
            public final WeakReference<Activity> invoke() {
                Activity c = x6.c();
                if (c != null) {
                    return new WeakReference<>(c);
                }
                return null;
            }
        });
        WebView a = ts8.a(mBBannerView);
        if (a != null) {
            WebViewExtKt.c(a);
        }
        try {
            Result.a aVar2 = Result.Companion;
            Object i = ne6.n(mBBannerView).f("controller").i();
            dd8 dd8Var = null;
            if (i instanceof a) {
                aVar = (a) i;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                Object i2 = ne6.n(aVar).f("n").i();
                if (i2 instanceof c) {
                    cVar = (c) i2;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    Object i3 = ne6.n(cVar).f("b").i();
                    if (i3 instanceof CampaignEx) {
                        campaignEx = (CampaignEx) i3;
                    } else {
                        campaignEx = null;
                    }
                    if (campaignEx != null) {
                        MintegralUtils.INSTANCE.fillMtgMetaInfo(campaignEx, commonAdParams.getReportParams());
                        super.setCampaignEx(campaignEx);
                        putExtras(commonAdParams.getReportParams());
                        dd8Var = dd8.a;
                    }
                }
            }
            Result.m508constructorimpl(dd8Var);
        } catch (Throwable th) {
            Result.a aVar3 = Result.Companion;
            Result.m508constructorimpl(kotlin.c.a(th));
        }
    }

    private final WeakReference<Activity> getCurrentActivity() {
        return (WeakReference) this.currentActivity$delegate.getValue();
    }

    private final void registerActivityLifecycleCallback() {
        final Activity activity;
        WeakReference<Activity> currentActivity = getCurrentActivity();
        if (currentActivity != null && (activity = currentActivity.get()) != null) {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: net.pubnative.mediation.adapter.model.MintegralBannerAdModel$registerActivityLifecycleCallback$1$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(@NotNull Activity activity2, @Nullable Bundle bundle) {
                    cr3.f(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(@NotNull Activity activity2) {
                    cr3.f(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(@NotNull Activity activity2) {
                    String str;
                    MBBannerView mBBannerView;
                    cr3.f(activity2, "activity");
                    if (cr3.a(activity2, activity)) {
                        str = this.TAG;
                        ProductionEnv.debugLog(str, activity2 + " onActivityPaused");
                        mBBannerView = this.mbBannerView;
                        mBBannerView.onPause();
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(@NotNull Activity activity2) {
                    String str;
                    MBBannerView mBBannerView;
                    cr3.f(activity2, "activity");
                    if (cr3.a(activity2, activity)) {
                        str = this.TAG;
                        ProductionEnv.debugLog(str, activity2 + " onActivityResumed");
                        mBBannerView = this.mbBannerView;
                        mBBannerView.onResume();
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(@NotNull Activity activity2, @NotNull Bundle bundle) {
                    cr3.f(activity2, "activity");
                    cr3.f(bundle, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(@NotNull Activity activity2) {
                    cr3.f(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(@NotNull Activity activity2) {
                    cr3.f(activity2, "activity");
                }
            };
            activity.getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            this.activityLifecycleCallbacks = activityLifecycleCallbacks;
        }
    }

    private final void unregisterActivityLifecycleCallback() {
        Activity activity;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        Application application;
        WeakReference<Activity> currentActivity = getCurrentActivity();
        if (currentActivity != null && (activity = currentActivity.get()) != null && (activityLifecycleCallbacks = this.activityLifecycleCallbacks) != null && (application = activity.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    @Override // o.q83
    public /* bridge */ /* synthetic */ void asInterstitial() {
        p83.a(this);
    }

    @Override // o.q83
    public /* bridge */ /* synthetic */ void bind(ViewGroup viewGroup, PubnativeAdModel pubnativeAdModel) {
        p83.b(this, viewGroup, pubnativeAdModel);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean bindAdxBanner(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null) {
            AdxBannerContainer prepareAdxContainer = prepareAdxContainer(viewGroup);
            prepareAdxContainer.setBanner(this);
            prepareAdxContainer.bind(viewGroup, this);
            return true;
        }
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean canScaling() {
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.q83
    public void destroy() {
        ViewGroup viewGroup;
        unregisterActivityLifecycleCallback();
        ViewParent parent = this.mbBannerView.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.mbBannerView);
        }
        this.mbBannerView.release();
    }

    @Override // net.pubnative.mediation.adapter.model.MintegralBaseAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    public final void onImpression() {
        String str = this.TAG;
        String str2 = this.mPlacementId;
        ProductionEnv.debugLog(str, str2 + " onImpression");
        registerActivityLifecycleCallback();
        invokeOnBannerAdImpressionSDKConfirmed(this.mbBannerView);
        invokeOnAdImpressionConfirmed();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@Nullable Context context, @Nullable ViewGroup viewGroup) {
    }

    @Override // o.q83
    public /* bridge */ /* synthetic */ void unbind() {
        p83.c(this);
    }

    @Override // o.q83
    @NotNull
    public MBBannerView getView() {
        return this.mbBannerView;
    }
}
