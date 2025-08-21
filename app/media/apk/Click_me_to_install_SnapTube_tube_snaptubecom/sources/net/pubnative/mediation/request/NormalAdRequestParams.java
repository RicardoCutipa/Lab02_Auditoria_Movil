package net.pubnative.mediation.request;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lnet/pubnative/mediation/request/NormalAdRequestParams;", "Lnet/pubnative/mediation/request/IAdRequestParams;", MediationEventBus.PARAM_PROVIDER, "", "placementId", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "commonAdParams", "Lnet/pubnative/mediation/request/CommonAdParams;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/pubnative/mediation/request/CommonAdParams;)V", "getCommonAdParams", "()Lnet/pubnative/mediation/request/CommonAdParams;", "getPlacementId", "()Ljava/lang/String;", "getProvider", "getUnitId", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public class NormalAdRequestParams implements IAdRequestParams {
    @NotNull
    private final CommonAdParams commonAdParams;
    @NotNull
    private final String placementId;
    @NotNull
    private final String provider;
    @Nullable
    private final String unitId;

    public NormalAdRequestParams(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull CommonAdParams commonAdParams) {
        cr3.f(str, MediationEventBus.PARAM_PROVIDER);
        cr3.f(str2, "placementId");
        cr3.f(commonAdParams, "commonAdParams");
        this.provider = str;
        this.placementId = str2;
        this.unitId = str3;
        this.commonAdParams = commonAdParams;
    }

    @NotNull
    public final CommonAdParams getCommonAdParams() {
        return this.commonAdParams;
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

    public /* synthetic */ NormalAdRequestParams(String str, String str2, String str3, CommonAdParams commonAdParams, int i, nf1 nf1Var) {
        this(str, str2, (i & 4) != 0 ? "" : str3, commonAdParams);
    }
}
