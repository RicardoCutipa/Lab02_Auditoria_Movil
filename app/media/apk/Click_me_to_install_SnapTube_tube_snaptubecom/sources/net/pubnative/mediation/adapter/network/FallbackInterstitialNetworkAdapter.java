package net.pubnative.mediation.adapter.network;

import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdRequestType;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.model.FallbackInterstitialAdModel;
import net.pubnative.mediation.adapter.model.FallbackNativeAdModel;
import o.cr3;
import o.md2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jl\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110\u00022\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/pubnative/mediation/adapter/network/FallbackInterstitialNetworkAdapter;", "Lnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter;", "", "map", "<init>", "(Ljava/util/Map;)V", "Lo/md2;", "ad", "", "placementId", AdFbPostKey.AD_POS, "", "requestTimeStamp", "", "filledOrder", "Lcom/snaptube/ads_log_v2/AdRequestType;", "requestType", "", "reportMap", "Lkotlin/Function1;", "Lnet/pubnative/mediation/adapter/model/FallbackNativeAdModel;", "Lo/dd8;", "Lkotlin/ExtensionFunctionType;", "build", "generateAdModel", "(Lo/md2;Ljava/lang/String;Ljava/lang/String;JILcom/snaptube/ads_log_v2/AdRequestType;Ljava/util/Map;Lo/vu2;)Lnet/pubnative/mediation/adapter/model/FallbackNativeAdModel;", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class FallbackInterstitialNetworkAdapter extends FallbackNetworkAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackInterstitialNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "map");
    }

    @Override // net.pubnative.mediation.adapter.network.FallbackNetworkAdapter
    @NotNull
    public FallbackNativeAdModel generateAdModel(@NotNull md2 md2Var, @NotNull String str, @NotNull String str2, long j, int i, @NotNull AdRequestType adRequestType, @NotNull Map<String, ? extends Object> map, @NotNull vu2 vu2Var) {
        cr3.f(md2Var, "ad");
        cr3.f(str, "placementId");
        cr3.f(str2, AdFbPostKey.AD_POS);
        cr3.f(adRequestType, "requestType");
        cr3.f(map, "reportMap");
        cr3.f(vu2Var, "build");
        return new FallbackInterstitialAdModel(md2Var, str, str2, j, i, adRequestType, map, vu2Var);
    }
}
