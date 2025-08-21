package net.pubnative.mediation.adapter.network;

import com.mbridge.msdk.foundation.entity.b;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads_log_v2.AdRequestType;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.model.SnaptubeInterstitialAdModel;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import o.cr3;
import o.dd8;
import o.ng7;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0003\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/pubnative/mediation/adapter/network/SnaptubeInterstitialNetworkAdapter;", "Lnet/pubnative/mediation/adapter/network/SnaptubeUnionAdapter;", "", "data", "<init>", "(Ljava/util/Map;)V", "Lo/ng7;", AdActivity.REQUEST_KEY_EXTRA, "", "Lcom/snaptube/ads/selfbuild/request/model/SnaptubeAdModel;", b.JSON_KEY_ADS, "Lo/dd8;", "onSnaptubeRequestSuccess", "(Lo/ng7;Ljava/util/List;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class SnaptubeInterstitialNetworkAdapter extends SnaptubeUnionAdapter {
    public SnaptubeInterstitialNetworkAdapter(@Nullable Map<?, ?> map) {
        super(map);
    }

    @Override // net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter, net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter, o.ng7.e
    public void onSnaptubeRequestSuccess(@Nullable ng7 ng7Var, @Nullable List<SnaptubeAdModel> list) {
        dd8 dd8Var;
        if (list != null) {
            String str = this.placementId;
            cr3.e(str, "placementId");
            String placementAlias = getPlacementAlias();
            cr3.e(placementAlias, "placementAlias");
            long j = this.mRequestTimestamp;
            int andIncrementFilledOrder = getAndIncrementFilledOrder();
            AdRequestType requestType = getRequestType();
            cr3.e(requestType, "getRequestType()");
            Map<String, Object> buildReportMap = buildReportMap();
            cr3.e(buildReportMap, "buildReportMap()");
            SnaptubeNativeAdModel snaptubeInterstitialAdModel = new SnaptubeInterstitialAdModel(list, str, placementAlias, j, andIncrementFilledOrder, requestType, buildReportMap);
            if (snaptubeInterstitialAdModel.isBiddingSuccess()) {
                onBiddingSuccess(snaptubeInterstitialAdModel);
            } else {
                String adxBannerHtml = snaptubeInterstitialAdModel.getAdxBannerHtml();
                if (adxBannerHtml != null && adxBannerHtml.length() != 0) {
                    invokeFailed(getRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, 3));
                } else {
                    snaptubeInterstitialAdModel.adModelCreated();
                    invokeLoaded(snaptubeInterstitialAdModel);
                }
            }
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            invokeFailed(getRequestException("no_fill", 6));
        }
    }
}
