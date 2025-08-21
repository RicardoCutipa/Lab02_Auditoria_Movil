package net.pubnative.mediation.adapter.model;

import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import java.util.Map;
import kotlin.Metadata;
import o.ar3;
import o.cr3;
import o.md2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002Bd\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/pubnative/mediation/adapter/model/FallbackInterstitialAdModel;", "Lnet/pubnative/mediation/adapter/model/FallbackNativeAdModel;", "Lo/ar3;", "Lo/md2;", "ad", "", "placementId", AdFbPostKey.AD_POS, "", "requestTimeStamp", "", "filledOrder", "Lcom/snaptube/ads_log_v2/AdRequestType;", "requestType", "", "", "reportMap", "Lkotlin/Function1;", "Lo/dd8;", "Lkotlin/ExtensionFunctionType;", "build", "<init>", "(Lo/md2;Ljava/lang/String;Ljava/lang/String;JILcom/snaptube/ads_log_v2/AdRequestType;Ljava/util/Map;Lo/vu2;)V", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "Lo/md2;", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class FallbackInterstitialAdModel extends FallbackNativeAdModel implements ar3 {
    @NotNull
    private final md2 ad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackInterstitialAdModel(@NotNull md2 md2Var, @NotNull String str, @NotNull String str2, long j, int i, @NotNull AdRequestType adRequestType, @NotNull Map<String, ? extends Object> map, @NotNull vu2 vu2Var) {
        super(md2Var, str, str2, j, i, adRequestType, map, vu2Var);
        cr3.f(md2Var, "ad");
        cr3.f(str, "placementId");
        cr3.f(str2, AdFbPostKey.AD_POS);
        cr3.f(adRequestType, "requestType");
        cr3.f(map, "reportMap");
        cr3.f(vu2Var, "build");
        this.ad = md2Var;
    }

    @Override // net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel, net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public AdForm getAdForm() {
        return AdForm.INTERSTITIAL;
    }
}
