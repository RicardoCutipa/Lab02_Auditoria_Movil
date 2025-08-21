package com.vungle.ads.internal.load;

import androidx.core.app.NotificationCompat;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AdRetryError;
import com.vungle.ads.SingleValueMetric;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.load.DefaultAdLoader;
import com.vungle.ads.internal.load.DefaultAdLoader$fetchAdMetadata$1;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.Call;
import com.vungle.ads.internal.network.Callback;
import com.vungle.ads.internal.network.Response;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J/\u0010\b\u001a\u00020\u00072\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\f\u001a\u00020\u00072\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/vungle/ads/internal/load/DefaultAdLoader$fetchAdMetadata$1", "Lcom/vungle/ads/internal/network/Callback;", "Lcom/vungle/ads/internal/model/AdPayload;", "Lcom/vungle/ads/internal/network/Call;", NotificationCompat.CATEGORY_CALL, "Lcom/vungle/ads/internal/network/Response;", "response", "Lo/dd8;", "onResponse", "(Lcom/vungle/ads/internal/network/Call;Lcom/vungle/ads/internal/network/Response;)V", "", "t", "onFailure", "(Lcom/vungle/ads/internal/network/Call;Ljava/lang/Throwable;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class DefaultAdLoader$fetchAdMetadata$1 implements Callback<AdPayload> {
    final /* synthetic */ Placement $placement;
    final /* synthetic */ DefaultAdLoader this$0;

    public DefaultAdLoader$fetchAdMetadata$1(DefaultAdLoader defaultAdLoader, Placement placement) {
        this.this$0 = defaultAdLoader;
        this.$placement = placement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onFailure$lambda-1  reason: not valid java name */
    public static final void m309onFailure$lambda1(DefaultAdLoader defaultAdLoader, Throwable th) {
        VungleError retrofitToVungleError;
        cr3.f(defaultAdLoader, "this$0");
        retrofitToVungleError = defaultAdLoader.retrofitToVungleError(th);
        defaultAdLoader.onAdLoadFailed(retrofitToVungleError.setLogEntry$vungle_ads_release(defaultAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onResponse$lambda-0  reason: not valid java name */
    public static final void m310onResponse$lambda0(DefaultAdLoader defaultAdLoader, Placement placement, Response response) {
        AdPayload adPayload;
        cr3.f(defaultAdLoader, "this$0");
        cr3.f(placement, "$placement");
        if (defaultAdLoader.getVungleApiClient().getRetryAfterHeaderValue(placement.getReferenceId()) > 0) {
            defaultAdLoader.onAdLoadFailed(new AdRetryError().setLogEntry$vungle_ads_release(defaultAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        } else if (response != null && !response.isSuccessful()) {
            defaultAdLoader.onAdLoadFailed(new APIFailedStatusCodeError("ads API: " + response.code()).setLogEntry$vungle_ads_release(defaultAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        } else {
            AdPayload.AdUnit adUnit = null;
            if (response != null) {
                adPayload = (AdPayload) response.body();
            } else {
                adPayload = null;
            }
            if (adPayload != null) {
                adUnit = adPayload.adUnit();
            }
            if (adUnit == null) {
                defaultAdLoader.onAdLoadFailed(new AdResponseEmptyError("Ad response is empty").setLogEntry$vungle_ads_release(defaultAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            } else {
                defaultAdLoader.handleAdMetaData$vungle_ads_release(adPayload, new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_AD_LOAD));
            }
        }
    }

    @Override // com.vungle.ads.internal.network.Callback
    public void onFailure(@Nullable Call<AdPayload> call, @Nullable final Throwable th) {
        VungleThreadPoolExecutor backgroundExecutor = this.this$0.getSdkExecutors().getBackgroundExecutor();
        final DefaultAdLoader defaultAdLoader = this.this$0;
        backgroundExecutor.execute(new Runnable() { // from class: o.ye1
            @Override // java.lang.Runnable
            public final void run() {
                DefaultAdLoader$fetchAdMetadata$1.m309onFailure$lambda1(DefaultAdLoader.this, th);
            }
        });
    }

    @Override // com.vungle.ads.internal.network.Callback
    public void onResponse(@Nullable Call<AdPayload> call, @Nullable final Response<AdPayload> response) {
        VungleThreadPoolExecutor backgroundExecutor = this.this$0.getSdkExecutors().getBackgroundExecutor();
        final DefaultAdLoader defaultAdLoader = this.this$0;
        final Placement placement = this.$placement;
        backgroundExecutor.execute(new Runnable() { // from class: o.ze1
            @Override // java.lang.Runnable
            public final void run() {
                DefaultAdLoader$fetchAdMetadata$1.m310onResponse$lambda0(DefaultAdLoader.this, placement, response);
            }
        });
    }
}
