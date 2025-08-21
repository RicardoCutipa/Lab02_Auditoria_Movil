package net.pubnative.mediation.adapter.network;

import com.snaptube.ads.base.PriceType;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import o.w52;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lnet/pubnative/mediation/adapter/network/PangleClientBiddingMRECNetworkAdapter;", "Lnet/pubnative/mediation/adapter/network/PangleMRECNetworkAdapter;", "data", "", "(Ljava/util/Map;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "getPriceType", "Lcom/snaptube/ads/base/PriceType;", "getTestPlacementId", "ads_pangle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PangleClientBiddingMRECNetworkAdapter extends PangleMRECNetworkAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleClientBiddingMRECNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "data");
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter
    @NotNull
    public PriceType getPriceType() {
        return PriceType.CLIENT_BIDDING;
    }

    @Override // net.pubnative.mediation.adapter.network.PangleMRECNetworkAdapter, net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter
    @NotNull
    public String getTAG() {
        return w52.a("PangleClientBiddingMRECNetworkAdapter");
    }

    @Override // net.pubnative.mediation.adapter.network.PangleMRECNetworkAdapter, net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter, net.pubnative.mediation.test.TestableAdapter
    @NotNull
    public String getTestPlacementId() {
        return "";
    }
}
