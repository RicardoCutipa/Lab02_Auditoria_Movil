package net.pubnative.mediation.adapter.model;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.base.view.AdxBannerContainer;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleBannerView;
import net.pubnative.mediation.request.CommonAdParams;
import o.e83;
import o.k83;
import o.w52;
/* loaded from: classes5.dex */
public class VungleMRECAdModel extends VungleBannerAdModel {
    public static final String BANNER_TAG = w52.a("vungle_mrec_tag");
    public static final int MREC_BANNER_STYLE_FULL_SCREEN = 1;
    public static final int MREC_BANNER_STYLE_NORMAL = 0;
    public static final int MREC_BANNER_STYLE_SPLASH = 2;
    private int bannerStyle;

    public VungleMRECAdModel(@NonNull VungleBannerView vungleBannerView, @NonNull BaseAd baseAd, @NonNull CommonAdParams commonAdParams) {
        super(vungleBannerView, baseAd, commonAdParams);
        this.bannerStyle = 0;
    }

    @Override // net.pubnative.mediation.adapter.model.VungleBannerAdModel, net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean bindAdxBanner(ViewGroup viewGroup) {
        k83 k83Var;
        VungleBannerView vungleBannerView = this.vungleBannerView;
        if (viewGroup != null && vungleBannerView != null) {
            AdxBannerContainer prepareAdxContainer = prepareAdxContainer(viewGroup);
            View findViewWithTag = prepareAdxContainer.findViewWithTag(BANNER_TAG);
            if (findViewWithTag != null) {
                prepareAdxContainer.removeView(findViewWithTag);
            }
            int i = this.bannerStyle;
            if (i == 1) {
                prepareAdxContainer.setBanner(new VungleMRECFullBanner(prepareAdxContainer, vungleBannerView));
            } else if (i == 2) {
                prepareAdxContainer.setBanner(new VungleMRECSplashBanner(prepareAdxContainer, vungleBannerView, this));
            } else {
                VungleBannerView vungleBannerView2 = this.vungleBannerView;
                if (viewGroup instanceof k83) {
                    k83Var = (k83) viewGroup;
                } else {
                    k83Var = null;
                }
                prepareAdxContainer.setBanner(new VungleBanner(prepareAdxContainer, vungleBannerView2, k83Var));
            }
            prepareAdxContainer.bind(viewGroup, this);
            return true;
        }
        return false;
    }

    @Override // net.pubnative.mediation.adapter.model.VungleBannerAdModel, net.pubnative.mediation.request.model.PubnativeAdModel
    public AdForm getAdForm() {
        return AdForm.MREC;
    }

    @Override // net.pubnative.mediation.adapter.model.VungleBannerAdModel, net.pubnative.mediation.adapter.model.VungleBaseAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    @Override // net.pubnative.mediation.adapter.model.VungleBannerAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getNetworkName() {
        return "vungle_mrec";
    }

    public void setBannerStyle(int i) {
        this.bannerStyle = i;
    }
}
