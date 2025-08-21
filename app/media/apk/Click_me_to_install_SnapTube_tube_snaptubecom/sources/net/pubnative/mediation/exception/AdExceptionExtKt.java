package net.pubnative.mediation.exception;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, d2 = {"attachBaseInfo", "Lnet/pubnative/mediation/exception/AdSingleRequestException;", "adUnit", "", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "mediation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AdExceptionExtKt {
    @NotNull
    public static final AdSingleRequestException attachBaseInfo(@NotNull AdSingleRequestException adSingleRequestException, @NotNull String str, @NotNull String str2) {
        cr3.f(adSingleRequestException, "<this>");
        cr3.f(str, "adUnit");
        cr3.f(str2, CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
        adSingleRequestException.setAdPos(str);
        adSingleRequestException.putExtra("ad_placement_id", str2);
        return adSingleRequestException;
    }
}
