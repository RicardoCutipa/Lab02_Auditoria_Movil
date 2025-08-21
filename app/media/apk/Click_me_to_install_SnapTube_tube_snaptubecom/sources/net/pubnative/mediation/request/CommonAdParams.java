package net.pubnative.mediation.request;

import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0019\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\u0089\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u000bHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R!\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001b¨\u0006:"}, d2 = {"Lnet/pubnative/mediation/request/CommonAdParams;", "", AdFbPostKey.AD_POS, "", AdFbPostKey.AD_PLACEMENT_ID, "adProviderFromAdapter", AdFbPostKey.AD_FORM, "Lcom/snaptube/ads_log_v2/AdForm;", "waterfallConfig", "networkName", "priority", "", "requestTimestamp", "", "adFilledOrder", "requestType", "Lcom/snaptube/ads_log_v2/AdRequestType;", "reportParams", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/snaptube/ads_log_v2/AdForm;Ljava/lang/String;Ljava/lang/String;IJILcom/snaptube/ads_log_v2/AdRequestType;Ljava/util/Map;)V", "getAdFilledOrder", "()I", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "setAdForm", "(Lcom/snaptube/ads_log_v2/AdForm;)V", "getAdPlacementId", "()Ljava/lang/String;", "getAdPos", "getAdProviderFromAdapter", "getNetworkName", "getPriority", "getReportParams", "()Ljava/util/Map;", "getRequestTimestamp", "()J", "getRequestType", "()Lcom/snaptube/ads_log_v2/AdRequestType;", "setRequestType", "(Lcom/snaptube/ads_log_v2/AdRequestType;)V", "getWaterfallConfig", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CommonAdParams {
    private final int adFilledOrder;
    @NotNull
    private AdForm adForm;
    @NotNull
    private final String adPlacementId;
    @NotNull
    private final String adPos;
    @NotNull
    private final String adProviderFromAdapter;
    @NotNull
    private final String networkName;
    private final int priority;
    @Nullable
    private final Map<String, Object> reportParams;
    private final long requestTimestamp;
    @Nullable
    private AdRequestType requestType;
    @NotNull
    private final String waterfallConfig;

    public CommonAdParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull AdForm adForm, @NotNull String str4, @NotNull String str5, int i, long j, int i2, @Nullable AdRequestType adRequestType, @Nullable Map<String, ? extends Object> map) {
        cr3.f(str, AdFbPostKey.AD_POS);
        cr3.f(str2, AdFbPostKey.AD_PLACEMENT_ID);
        cr3.f(str3, "adProviderFromAdapter");
        cr3.f(adForm, AdFbPostKey.AD_FORM);
        cr3.f(str4, "waterfallConfig");
        cr3.f(str5, "networkName");
        this.adPos = str;
        this.adPlacementId = str2;
        this.adProviderFromAdapter = str3;
        this.adForm = adForm;
        this.waterfallConfig = str4;
        this.networkName = str5;
        this.priority = i;
        this.requestTimestamp = j;
        this.adFilledOrder = i2;
        this.requestType = adRequestType;
        this.reportParams = map;
    }

    @NotNull
    public final String component1() {
        return this.adPos;
    }

    @Nullable
    public final AdRequestType component10() {
        return this.requestType;
    }

    @Nullable
    public final Map<String, Object> component11() {
        return this.reportParams;
    }

    @NotNull
    public final String component2() {
        return this.adPlacementId;
    }

    @NotNull
    public final String component3() {
        return this.adProviderFromAdapter;
    }

    @NotNull
    public final AdForm component4() {
        return this.adForm;
    }

    @NotNull
    public final String component5() {
        return this.waterfallConfig;
    }

    @NotNull
    public final String component6() {
        return this.networkName;
    }

    public final int component7() {
        return this.priority;
    }

    public final long component8() {
        return this.requestTimestamp;
    }

    public final int component9() {
        return this.adFilledOrder;
    }

    @NotNull
    public final CommonAdParams copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull AdForm adForm, @NotNull String str4, @NotNull String str5, int i, long j, int i2, @Nullable AdRequestType adRequestType, @Nullable Map<String, ? extends Object> map) {
        cr3.f(str, AdFbPostKey.AD_POS);
        cr3.f(str2, AdFbPostKey.AD_PLACEMENT_ID);
        cr3.f(str3, "adProviderFromAdapter");
        cr3.f(adForm, AdFbPostKey.AD_FORM);
        cr3.f(str4, "waterfallConfig");
        cr3.f(str5, "networkName");
        return new CommonAdParams(str, str2, str3, adForm, str4, str5, i, j, i2, adRequestType, map);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonAdParams) {
            CommonAdParams commonAdParams = (CommonAdParams) obj;
            return cr3.a(this.adPos, commonAdParams.adPos) && cr3.a(this.adPlacementId, commonAdParams.adPlacementId) && cr3.a(this.adProviderFromAdapter, commonAdParams.adProviderFromAdapter) && this.adForm == commonAdParams.adForm && cr3.a(this.waterfallConfig, commonAdParams.waterfallConfig) && cr3.a(this.networkName, commonAdParams.networkName) && this.priority == commonAdParams.priority && this.requestTimestamp == commonAdParams.requestTimestamp && this.adFilledOrder == commonAdParams.adFilledOrder && this.requestType == commonAdParams.requestType && cr3.a(this.reportParams, commonAdParams.reportParams);
        }
        return false;
    }

    public final int getAdFilledOrder() {
        return this.adFilledOrder;
    }

    @NotNull
    public final AdForm getAdForm() {
        return this.adForm;
    }

    @NotNull
    public final String getAdPlacementId() {
        return this.adPlacementId;
    }

    @NotNull
    public final String getAdPos() {
        return this.adPos;
    }

    @NotNull
    public final String getAdProviderFromAdapter() {
        return this.adProviderFromAdapter;
    }

    @NotNull
    public final String getNetworkName() {
        return this.networkName;
    }

    public final int getPriority() {
        return this.priority;
    }

    @Nullable
    public final Map<String, Object> getReportParams() {
        return this.reportParams;
    }

    public final long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    @Nullable
    public final AdRequestType getRequestType() {
        return this.requestType;
    }

    @NotNull
    public final String getWaterfallConfig() {
        return this.waterfallConfig;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((this.adPos.hashCode() * 31) + this.adPlacementId.hashCode()) * 31) + this.adProviderFromAdapter.hashCode()) * 31) + this.adForm.hashCode()) * 31) + this.waterfallConfig.hashCode()) * 31) + this.networkName.hashCode()) * 31) + this.priority) * 31) + gq5.a(this.requestTimestamp)) * 31) + this.adFilledOrder) * 31;
        AdRequestType adRequestType = this.requestType;
        int hashCode2 = (hashCode + (adRequestType == null ? 0 : adRequestType.hashCode())) * 31;
        Map<String, Object> map = this.reportParams;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final void setAdForm(@NotNull AdForm adForm) {
        cr3.f(adForm, "<set-?>");
        this.adForm = adForm;
    }

    public final void setRequestType(@Nullable AdRequestType adRequestType) {
        this.requestType = adRequestType;
    }

    @NotNull
    public String toString() {
        String str = this.adPos;
        String str2 = this.adPlacementId;
        String str3 = this.adProviderFromAdapter;
        AdForm adForm = this.adForm;
        String str4 = this.waterfallConfig;
        String str5 = this.networkName;
        int i = this.priority;
        long j = this.requestTimestamp;
        int i2 = this.adFilledOrder;
        AdRequestType adRequestType = this.requestType;
        Map<String, Object> map = this.reportParams;
        return "CommonAdParams(adPos=" + str + ", adPlacementId=" + str2 + ", adProviderFromAdapter=" + str3 + ", adForm=" + adForm + ", waterfallConfig=" + str4 + ", networkName=" + str5 + ", priority=" + i + ", requestTimestamp=" + j + ", adFilledOrder=" + i2 + ", requestType=" + adRequestType + ", reportParams=" + map + ")";
    }

    public /* synthetic */ CommonAdParams(String str, String str2, String str3, AdForm adForm, String str4, String str5, int i, long j, int i2, AdRequestType adRequestType, Map map, int i3, nf1 nf1Var) {
        this(str, str2, str3, adForm, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? "" : str5, i, j, i2, (i3 & 512) != 0 ? null : adRequestType, (i3 & 1024) != 0 ? null : map);
    }
}
