package net.pubnative.mediation.request;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdForm;
import kotlin.Metadata;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006 "}, d2 = {"Lnet/pubnative/mediation/request/BiddingWinnerInfo;", "", MediationEventBus.PARAM_PROVIDER, "", "biddingWinnerId", "placementId", AdFbPostKey.AD_FORM, "Lcom/snaptube/ads_log_v2/AdForm;", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "adm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/snaptube/ads_log_v2/AdForm;Ljava/lang/String;Ljava/lang/String;)V", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "getAdm", "()Ljava/lang/String;", "getBiddingWinnerId", "getPlacementId", "getProvider", "getUnitId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BiddingWinnerInfo {
    @NotNull
    private final AdForm adForm;
    @Nullable
    private final String adm;
    @NotNull
    private final String biddingWinnerId;
    @NotNull
    private final String placementId;
    @NotNull
    private final String provider;
    @Nullable
    private final String unitId;

    public BiddingWinnerInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull AdForm adForm, @Nullable String str4, @Nullable String str5) {
        cr3.f(str, MediationEventBus.PARAM_PROVIDER);
        cr3.f(str2, "biddingWinnerId");
        cr3.f(str3, "placementId");
        cr3.f(adForm, AdFbPostKey.AD_FORM);
        this.provider = str;
        this.biddingWinnerId = str2;
        this.placementId = str3;
        this.adForm = adForm;
        this.unitId = str4;
        this.adm = str5;
    }

    public static /* synthetic */ BiddingWinnerInfo copy$default(BiddingWinnerInfo biddingWinnerInfo, String str, String str2, String str3, AdForm adForm, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = biddingWinnerInfo.provider;
        }
        if ((i & 2) != 0) {
            str2 = biddingWinnerInfo.biddingWinnerId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = biddingWinnerInfo.placementId;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            adForm = biddingWinnerInfo.adForm;
        }
        AdForm adForm2 = adForm;
        if ((i & 16) != 0) {
            str4 = biddingWinnerInfo.unitId;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = biddingWinnerInfo.adm;
        }
        return biddingWinnerInfo.copy(str, str6, str7, adForm2, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.provider;
    }

    @NotNull
    public final String component2() {
        return this.biddingWinnerId;
    }

    @NotNull
    public final String component3() {
        return this.placementId;
    }

    @NotNull
    public final AdForm component4() {
        return this.adForm;
    }

    @Nullable
    public final String component5() {
        return this.unitId;
    }

    @Nullable
    public final String component6() {
        return this.adm;
    }

    @NotNull
    public final BiddingWinnerInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull AdForm adForm, @Nullable String str4, @Nullable String str5) {
        cr3.f(str, MediationEventBus.PARAM_PROVIDER);
        cr3.f(str2, "biddingWinnerId");
        cr3.f(str3, "placementId");
        cr3.f(adForm, AdFbPostKey.AD_FORM);
        return new BiddingWinnerInfo(str, str2, str3, adForm, str4, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BiddingWinnerInfo) {
            BiddingWinnerInfo biddingWinnerInfo = (BiddingWinnerInfo) obj;
            return cr3.a(this.provider, biddingWinnerInfo.provider) && cr3.a(this.biddingWinnerId, biddingWinnerInfo.biddingWinnerId) && cr3.a(this.placementId, biddingWinnerInfo.placementId) && this.adForm == biddingWinnerInfo.adForm && cr3.a(this.unitId, biddingWinnerInfo.unitId) && cr3.a(this.adm, biddingWinnerInfo.adm);
        }
        return false;
    }

    @NotNull
    public final AdForm getAdForm() {
        return this.adForm;
    }

    @Nullable
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    public final String getBiddingWinnerId() {
        return this.biddingWinnerId;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    public final String getProvider() {
        return this.provider;
    }

    @Nullable
    public final String getUnitId() {
        return this.unitId;
    }

    public int hashCode() {
        int hashCode = ((((((this.provider.hashCode() * 31) + this.biddingWinnerId.hashCode()) * 31) + this.placementId.hashCode()) * 31) + this.adForm.hashCode()) * 31;
        String str = this.unitId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.adm;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.provider;
        String str2 = this.biddingWinnerId;
        String str3 = this.placementId;
        AdForm adForm = this.adForm;
        String str4 = this.unitId;
        String str5 = this.adm;
        return "BiddingWinnerInfo(provider=" + str + ", biddingWinnerId=" + str2 + ", placementId=" + str3 + ", adForm=" + adForm + ", unitId=" + str4 + ", adm=" + str5 + ")";
    }

    public /* synthetic */ BiddingWinnerInfo(String str, String str2, String str3, AdForm adForm, String str4, String str5, int i, nf1 nf1Var) {
        this(str, str2, str3, adForm, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5);
    }
}
