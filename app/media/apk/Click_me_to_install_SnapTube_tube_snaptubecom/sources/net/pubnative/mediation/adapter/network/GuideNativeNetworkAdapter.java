package net.pubnative.mediation.adapter.network;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.ads.base.CoroutineKt;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import java.util.Map;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.adapter.model.GuideNativeAdModel;
import net.pubnative.mediation.adapter.network.GuideNativeNetworkAdapter;
import o.be;
import o.nn1;
/* loaded from: classes5.dex */
public class GuideNativeNetworkAdapter extends PubnativeNetworkAdapter {
    public GuideNativeNetworkAdapter(Map map) {
        super(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$request$0(PlayerGuideAdPos playerGuideAdPos, IPlayerGuideConfig.a aVar) {
        if (playerGuideAdPos != null && aVar != null) {
            GuideNativeAdModel guideNativeAdModel = new GuideNativeAdModel(aVar, getPlacementId(), getPlacementAlias(), this.mRequestTimestamp, getAndIncrementFilledOrder(), buildReportMap(), getRequestType());
            guideNativeAdModel.adModelCreated();
            invokeLoaded(guideNativeAdModel);
            return;
        }
        invokeFailed(getRequestException("no_fill", 6));
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public AdForm getAdForm() {
        return AdForm.NATIVE;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public String getNetworkName() {
        return GuideNativeAdModel.NETWORK_NAME_NATIVE;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public String getProvider() {
        return GuideNativeAdModel.NETWORK_NAME;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public void request(Context context) {
        if (context == null) {
            invokeFailed(getRequestException("pos_info_illegal", 3));
            return;
        }
        String placementId = getPlacementId();
        if (TextUtils.isEmpty(placementId)) {
            invokeFailed(getRequestException("pos_no_config", 3));
            return;
        }
        logAdRequestEvent(context);
        final PlayerGuideAdPos a = be.a(context, placementId);
        final IPlayerGuideConfig.a g = be.b(context).c().g(a);
        CoroutineKt.b(new Runnable() { // from class: o.r03
            @Override // java.lang.Runnable
            public final void run() {
                GuideNativeNetworkAdapter.this.lambda$request$0(a, g);
            }
        }, nn1.c());
    }
}
