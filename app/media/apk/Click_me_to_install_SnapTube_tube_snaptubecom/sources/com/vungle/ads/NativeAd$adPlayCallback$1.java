package com.vungle.ads;

import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAd$adPlayCallback$1;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.presenter.AdPlayCallback;
import com.vungle.ads.internal.util.ThreadUtil;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/vungle/ads/NativeAd$adPlayCallback$1", "Lcom/vungle/ads/internal/presenter/AdPlayCallback;", "", "id", "Lo/dd8;", "onAdStart", "(Ljava/lang/String;)V", "onAdImpression", "onAdEnd", "onAdClick", "onAdRewarded", "onAdLeftApplication", "Lcom/vungle/ads/VungleError;", "error", "onFailure", "(Lcom/vungle/ads/VungleError;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class NativeAd$adPlayCallback$1 implements AdPlayCallback {
    final /* synthetic */ NativeAd this$0;

    public NativeAd$adPlayCallback$1(NativeAd nativeAd) {
        this.this$0 = nativeAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onAdClick$lambda-3  reason: not valid java name */
    public static final void m246onAdClick$lambda3(NativeAd nativeAd) {
        cr3.f(nativeAd, "this$0");
        BaseAdListener adListener = nativeAd.getAdListener();
        if (adListener != null) {
            adListener.onAdClicked(nativeAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onAdEnd$lambda-2  reason: not valid java name */
    public static final void m247onAdEnd$lambda2(NativeAd nativeAd) {
        cr3.f(nativeAd, "this$0");
        BaseAdListener adListener = nativeAd.getAdListener();
        if (adListener != null) {
            adListener.onAdEnd(nativeAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onAdImpression$lambda-1  reason: not valid java name */
    public static final void m248onAdImpression$lambda1(NativeAd nativeAd) {
        cr3.f(nativeAd, "this$0");
        BaseAdListener adListener = nativeAd.getAdListener();
        if (adListener != null) {
            adListener.onAdImpression(nativeAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onAdLeftApplication$lambda-4  reason: not valid java name */
    public static final void m249onAdLeftApplication$lambda4(NativeAd nativeAd) {
        cr3.f(nativeAd, "this$0");
        BaseAdListener adListener = nativeAd.getAdListener();
        if (adListener != null) {
            adListener.onAdLeftApplication(nativeAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onAdStart$lambda-0  reason: not valid java name */
    public static final void m250onAdStart$lambda0(NativeAd nativeAd) {
        cr3.f(nativeAd, "this$0");
        BaseAdListener adListener = nativeAd.getAdListener();
        if (adListener != null) {
            adListener.onAdStart(nativeAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onFailure$lambda-5  reason: not valid java name */
    public static final void m251onFailure$lambda5(NativeAd nativeAd, VungleError vungleError) {
        cr3.f(nativeAd, "this$0");
        cr3.f(vungleError, "$error");
        BaseAdListener adListener = nativeAd.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToPlay(nativeAd, vungleError);
        }
    }

    @Override // com.vungle.ads.internal.presenter.AdPlayCallback
    public void onAdClick(@Nullable String str) {
        ThreadUtil threadUtil = ThreadUtil.INSTANCE;
        final NativeAd nativeAd = this.this$0;
        threadUtil.runOnUiThread(new Runnable() { // from class: o.x05
            @Override // java.lang.Runnable
            public final void run() {
                NativeAd$adPlayCallback$1.m246onAdClick$lambda3(NativeAd.this);
            }
        });
        this.this$0.getDisplayToClickMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getDisplayToClickMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
    }

    @Override // com.vungle.ads.internal.presenter.AdPlayCallback
    public void onAdEnd(@Nullable String str) {
        this.this$0.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.FINISHED);
        ThreadUtil threadUtil = ThreadUtil.INSTANCE;
        final NativeAd nativeAd = this.this$0;
        threadUtil.runOnUiThread(new Runnable() { // from class: o.t05
            @Override // java.lang.Runnable
            public final void run() {
                NativeAd$adPlayCallback$1.m247onAdEnd$lambda2(NativeAd.this);
            }
        });
        this.this$0.getShowToCloseMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getShowToCloseMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
    }

    @Override // com.vungle.ads.internal.presenter.AdPlayCallback
    public void onAdImpression(@Nullable String str) {
        ThreadUtil threadUtil = ThreadUtil.INSTANCE;
        final NativeAd nativeAd = this.this$0;
        threadUtil.runOnUiThread(new Runnable() { // from class: o.s05
            @Override // java.lang.Runnable
            public final void run() {
                NativeAd$adPlayCallback$1.m248onAdImpression$lambda1(NativeAd.this);
            }
        });
        this.this$0.getPresentToDisplayMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getPresentToDisplayMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        this.this$0.getDisplayToClickMetric$vungle_ads_release().markStart();
    }

    @Override // com.vungle.ads.internal.presenter.AdPlayCallback
    public void onAdLeftApplication(@Nullable String str) {
        ThreadUtil threadUtil = ThreadUtil.INSTANCE;
        final NativeAd nativeAd = this.this$0;
        threadUtil.runOnUiThread(new Runnable() { // from class: o.w05
            @Override // java.lang.Runnable
            public final void run() {
                NativeAd$adPlayCallback$1.m249onAdLeftApplication$lambda4(NativeAd.this);
            }
        });
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getLeaveApplicationMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
    }

    @Override // com.vungle.ads.internal.presenter.AdPlayCallback
    public void onAdRewarded(@Nullable String str) {
    }

    @Override // com.vungle.ads.internal.presenter.AdPlayCallback
    public void onAdStart(@Nullable String str) {
        this.this$0.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.PLAYING);
        this.this$0.getSignalManager$vungle_ads_release().increaseSessionDepthCounter();
        this.this$0.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        this.this$0.getPresentToDisplayMetric$vungle_ads_release().markStart();
        ThreadUtil threadUtil = ThreadUtil.INSTANCE;
        final NativeAd nativeAd = this.this$0;
        threadUtil.runOnUiThread(new Runnable() { // from class: o.v05
            @Override // java.lang.Runnable
            public final void run() {
                NativeAd$adPlayCallback$1.m250onAdStart$lambda0(NativeAd.this);
            }
        });
    }

    @Override // com.vungle.ads.internal.presenter.AdPlayCallback
    public void onFailure(@NotNull final VungleError vungleError) {
        cr3.f(vungleError, "error");
        this.this$0.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
        ThreadUtil threadUtil = ThreadUtil.INSTANCE;
        final NativeAd nativeAd = this.this$0;
        threadUtil.runOnUiThread(new Runnable() { // from class: o.u05
            @Override // java.lang.Runnable
            public final void run() {
                NativeAd$adPlayCallback$1.m251onFailure$lambda5(NativeAd.this, vungleError);
            }
        });
        this.this$0.getShowToFailMetric$vungle_ads_release().markEnd();
        AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(this.this$0.getShowToFailMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), String.valueOf(vungleError.getCode()));
    }
}
