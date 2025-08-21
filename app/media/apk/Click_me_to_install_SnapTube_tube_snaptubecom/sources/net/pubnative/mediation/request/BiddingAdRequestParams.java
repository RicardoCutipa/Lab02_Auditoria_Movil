package net.pubnative.mediation.request;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lnet/pubnative/mediation/request/BiddingAdRequestParams;", "Lnet/pubnative/mediation/request/NormalAdRequestParams;", "biddingId", "", MediationEventBus.PARAM_PROVIDER, "placementId", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "adm", "commonAdParams", "Lnet/pubnative/mediation/request/CommonAdParams;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/pubnative/mediation/request/CommonAdParams;)V", "getAdm", "()Ljava/lang/String;", "getBiddingId", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BiddingAdRequestParams extends NormalAdRequestParams {
    @Nullable
    private final String adm;
    @NotNull
    private final String biddingId;

    public /* synthetic */ BiddingAdRequestParams(String str, String str2, String str3, String str4, String str5, CommonAdParams commonAdParams, int i, nf1 nf1Var) {
        this(str, str2, str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, commonAdParams);
    }

    @Nullable
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    public final String getBiddingId() {
        return this.biddingId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiddingAdRequestParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull CommonAdParams commonAdParams) {
        super(str2, str3, str4, commonAdParams);
        cr3.f(str, "biddingId");
        cr3.f(str2, MediationEventBus.PARAM_PROVIDER);
        cr3.f(str3, "placementId");
        cr3.f(commonAdParams, "commonAdParams");
        this.biddingId = str;
        this.adm = str5;
    }
}
