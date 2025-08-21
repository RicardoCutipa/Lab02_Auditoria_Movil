package net.pubnative.mediation.adapter.network;

import androidx.annotation.NonNull;
import com.snaptube.ads_log_v2.AdForm;
import java.util.Map;
/* loaded from: classes5.dex */
public class VungleBannerNetworkAdapter extends VungleBaseAdapter {
    public VungleBannerNetworkAdapter(Map map) {
        super(map);
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public AdForm getAdForm() {
        return AdForm.BANNER;
    }

    @Override // net.pubnative.mediation.adapter.network.VungleBaseAdapter, net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public String getNetworkName() {
        return "vungle_banner";
    }

    @Override // net.pubnative.mediation.test.TestableAdapter
    @NonNull
    public String getTestPlacementId() {
        return "BANNER-8078835";
    }
}
