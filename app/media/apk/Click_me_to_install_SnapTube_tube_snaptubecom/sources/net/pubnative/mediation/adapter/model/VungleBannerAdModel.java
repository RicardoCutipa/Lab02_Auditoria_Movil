package net.pubnative.mediation.adapter.model;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleBannerView;
import net.pubnative.mediation.request.CommonAdParams;
import o.e83;
import o.ib8;
import o.w52;
/* loaded from: classes5.dex */
public class VungleBannerAdModel extends VungleBaseAdModel {
    public static final String BANNER_TAG = "vungle_banner_tag";
    private static final String TAG = w52.a("VgBannerAdModel");
    protected final VungleBannerView vungleBannerView;

    public VungleBannerAdModel(@NonNull VungleBannerView vungleBannerView, @NonNull BaseAd baseAd, @NonNull CommonAdParams commonAdParams) {
        super(baseAd, commonAdParams);
        this.vungleBannerView = vungleBannerView;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean bindAdxBanner(ViewGroup viewGroup) {
        if (viewGroup != null) {
            AdxBannerContainer prepareAdxContainer = prepareAdxContainer(viewGroup);
            View findViewWithTag = prepareAdxContainer.findViewWithTag(BANNER_TAG);
            if (findViewWithTag != null) {
                prepareAdxContainer.removeView(findViewWithTag);
            }
            prepareAdxContainer.setBanner(new VungleBanner(prepareAdxContainer, this.vungleBannerView, null));
            prepareAdxContainer.bind(viewGroup, this);
            return true;
        }
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.q83
    public void destroy() {
        String str = TAG;
        ProductionEnv.debugLog(str, "destroy pid " + this.mPlacementId + ", createId " + this.vungleBannerView.getCreativeId());
        this.vungleBannerView.finishAd();
        this.vungleBannerView.setAdListener(null);
        ib8.k(this.vungleBannerView);
        stopTracking();
        setListener(null);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public AdForm getAdForm() {
        return AdForm.BANNER;
    }

    @Override // net.pubnative.mediation.adapter.model.VungleBaseAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getNetworkName() {
        return "vungle_banner";
    }

    public void onAdImpression() {
        invokeOnBannerAdImpressionSDKConfirmed(this.vungleBannerView);
        invokeOnAdImpressionConfirmed();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(Context context, ViewGroup viewGroup) {
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void stopTracking() {
        super.stopTracking();
    }
}
