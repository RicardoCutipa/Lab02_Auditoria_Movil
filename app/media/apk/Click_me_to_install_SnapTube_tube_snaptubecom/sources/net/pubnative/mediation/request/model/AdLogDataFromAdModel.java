package net.pubnative.mediation.request.model;

import androidx.annotation.NonNull;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.ads_log_v2.ResourcesType;
import java.util.List;
import java.util.Map;
import o.h83;
/* loaded from: classes5.dex */
public class AdLogDataFromAdModel implements h83 {
    private PubnativeAdModel adModel;

    public AdLogDataFromAdModel(@NonNull PubnativeAdModel pubnativeAdModel) {
        this.adModel = pubnativeAdModel;
    }

    @Deprecated
    public static String adPosToParent(String str) {
        return AdsPos.adPosToParent(str);
    }

    @Override // o.h83
    public String getAdBannerUrl() {
        return this.adModel.getBannerUrl();
    }

    @Override // o.h83
    public String getAdCTA() {
        return this.adModel.getCallToAction();
    }

    @Override // o.h83
    public AdForm getAdForm() {
        return this.adModel.getAdForm();
    }

    @Override // o.h83
    public String getAdIconUrl() {
        return this.adModel.getIconUrl();
    }

    @Override // o.h83
    public String getAdPlacementId() {
        return this.adModel.getPlacementId();
    }

    @Override // o.h83
    public String getAdPos() {
        return this.adModel.getAdPos();
    }

    @Override // o.h83
    public String getAdPosParent() {
        return adPosToParent(getAdPos());
    }

    @Override // o.h83
    public String getAdProvider() {
        return this.adModel.getProvider();
    }

    @Override // o.h83
    public String getAdSubtitle() {
        return this.adModel.getDescription();
    }

    @Override // o.h83
    public String getAdTitle() {
        return this.adModel.getTitle();
    }

    @Override // o.h83
    public List<String> getClickCallbacks() {
        return this.adModel.mClickCallbacks;
    }

    @Override // o.h83
    public Map<String, Object> getExtras() {
        return this.adModel.getExtras();
    }

    @Override // o.h83
    public Integer getFilledOrder() {
        return Integer.valueOf(this.adModel.getFilledOrder());
    }

    @Override // o.h83
    public String getGlobalId() {
        return this.adModel.getAdGlobalId();
    }

    @Override // o.h83
    public String getGroupId() {
        return this.adModel.getGroupId();
    }

    @Override // o.h83
    public String getGuideType() {
        return this.adModel.getGuideType();
    }

    @Override // o.h83
    public List<String> getImpressionCallbacks() {
        return this.adModel.mImpressionCallbacks;
    }

    @Override // o.h83
    public Integer getLayerIndex() {
        return Integer.valueOf(this.adModel.getPriority());
    }

    @Override // o.h83
    public String getPackageName() {
        return this.adModel.getPackageName();
    }

    @Override // o.h83
    public Float getPrice() {
        return Float.valueOf(this.adModel.getPrice());
    }

    @Override // o.h83
    public String getRealAdPos() {
        return this.adModel.getRealAdPos();
    }

    @Override // o.h83
    public String getReportAdPosName() {
        return this.adModel.getAdPos();
    }

    @Override // o.h83
    public AdRequestType getRequestType() {
        return this.adModel.getAdRequestType();
    }

    @Override // o.h83
    public String getResourcesSubtype() {
        return null;
    }

    @Override // o.h83
    public ResourcesType getResourcesType() {
        return ResourcesType.AD;
    }

    @Override // o.h83
    public String getUrlType() {
        return null;
    }

    @Override // o.h83
    public String getVideoDesc() {
        return this.adModel.getVideoDesc();
    }

    @Override // o.h83
    public String getVideoTitle() {
        return this.adModel.getVideoTitle();
    }

    @Override // o.h83
    public String getWaterfallConfig() {
        return this.adModel.getWaterfallConfig();
    }

    @Override // o.h83
    public Boolean isVirtualRequest() {
        return Boolean.valueOf(this.adModel.isVirtualRequest());
    }
}
