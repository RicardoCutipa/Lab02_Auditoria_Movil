package net.pubnative.mediation.adapter.network;

import androidx.annotation.NonNull;
import com.snaptube.ads_log_v2.AdForm;
import java.util.Map;
/* loaded from: classes5.dex */
public class VungleInterstitialNetworkAdapter extends VungleBaseAdapter {
    public VungleInterstitialNetworkAdapter(Map map) {
        super(map);
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public AdForm getAdForm() {
        return AdForm.INTERSTITIAL;
    }

    @Override // net.pubnative.mediation.adapter.network.VungleBaseAdapter, net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public String getNetworkName() {
        return "vungle_interstitial";
    }

    @Override // net.pubnative.mediation.test.TestableAdapter
    @NonNull
    public String getTestPlacementId() {
        return "DEFAULT-5328102";
    }
}
