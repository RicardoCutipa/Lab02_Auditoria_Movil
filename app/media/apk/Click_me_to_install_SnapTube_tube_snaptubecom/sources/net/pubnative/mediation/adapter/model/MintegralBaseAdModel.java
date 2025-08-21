package net.pubnative.mediation.adapter.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads_log_v2.AdForm;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.e83;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lnet/pubnative/mediation/adapter/model/MintegralBaseAdModel;", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "commonAdParams", "Lnet/pubnative/mediation/request/CommonAdParams;", "(Lnet/pubnative/mediation/request/CommonAdParams;)V", "campaignEx", "Lcom/mbridge/msdk/foundation/entity/CampaignEx;", "getCampaignEx", "()Lcom/mbridge/msdk/foundation/entity/CampaignEx;", "setCampaignEx", "(Lcom/mbridge/msdk/foundation/entity/CampaignEx;)V", "getCommonAdParams", "()Lnet/pubnative/mediation/request/CommonAdParams;", "getAdForm", "Lcom/snaptube/ads_log_v2/AdForm;", "getCreativeId", "", "getImageUrl", "getNetworkName", "getPackageName", "getProvider", "getVideoUrl", "ads_mintegral_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class MintegralBaseAdModel extends PubnativeAdModel {
    @Nullable
    private CampaignEx campaignEx;
    @NotNull
    private final CommonAdParams commonAdParams;

    public MintegralBaseAdModel(@NotNull CommonAdParams commonAdParams) {
        cr3.f(commonAdParams, "commonAdParams");
        this.commonAdParams = commonAdParams;
        this.mPlacementId = commonAdParams.getAdPlacementId();
        this.mAdPos = commonAdParams.getAdPos();
        this.mRequestTimestamp = commonAdParams.getRequestTimestamp();
        setFilledOrder(commonAdParams.getAdFilledOrder());
        putExtras(commonAdParams.getReportParams());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public AdForm getAdForm() {
        return this.commonAdParams.getAdForm();
    }

    @Nullable
    public final CampaignEx getCampaignEx() {
        return this.campaignEx;
    }

    @NotNull
    public final CommonAdParams getCommonAdParams() {
        return this.commonAdParams;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @Nullable
    public String getCreativeId() {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx != null) {
            return Long.valueOf(campaignEx.getCreativeId()).toString();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @Nullable
    public String getImageUrl() {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx != null) {
            return campaignEx.getImageUrl();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @NotNull
    public String getNetworkName() {
        return this.commonAdParams.getNetworkName();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getPackageName() {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx != null) {
            return campaignEx.getPackageName();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public String getProvider() {
        return this.commonAdParams.getAdProviderFromAdapter();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @Nullable
    public String getVideoUrl() {
        Object obj;
        Map<String, Object> extras = getExtras();
        if (extras != null) {
            obj = extras.get(CampaignEx.JSON_KEY_VIDEO_URL);
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public final void setCampaignEx(@Nullable CampaignEx campaignEx) {
        this.campaignEx = campaignEx;
    }
}
