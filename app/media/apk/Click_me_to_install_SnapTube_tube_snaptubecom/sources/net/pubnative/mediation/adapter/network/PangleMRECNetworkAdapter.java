package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.base.CommonAdSize;
import com.snaptube.ads_log_v2.AdForm;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.utils.AdFormFilterUtils;
import o.cr3;
import o.ib8;
import o.jk1;
import o.w52;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lnet/pubnative/mediation/adapter/network/PangleMRECNetworkAdapter;", "Lnet/pubnative/mediation/adapter/network/PangleBannerNetworkAdapter;", "map", "", "(Ljava/util/Map;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "getMap", "()Ljava/util/Map;", "getAdForm", "Lcom/snaptube/ads_log_v2/AdForm;", "getPAGBannerSize", "Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerSize;", "context", "Landroid/content/Context;", "getTestPlacementId", "ads_pangle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public class PangleMRECNetworkAdapter extends PangleBannerNetworkAdapter {
    @NotNull
    private final Map<?, ?> map;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleMRECNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "map");
        this.map = map;
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter, net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public AdForm getAdForm() {
        return AdForm.MREC;
    }

    @NotNull
    public final Map<?, ?> getMap() {
        return this.map;
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter
    @NotNull
    public PAGBannerSize getPAGBannerSize(@NotNull Context context) {
        cr3.f(context, "context");
        if (AdsPos.AUDIO_PREVIEW.pos().equals(getPlacementAlias())) {
            return new PAGBannerSize(288, 240);
        }
        int d = jk1.d(context, ib8.e(context));
        AdFormFilterUtils adFormFilterUtils = AdFormFilterUtils.INSTANCE;
        String placementAlias = getPlacementAlias();
        cr3.e(placementAlias, "placementAlias");
        int fixedAdLeftRightMargin = d - adFormFilterUtils.getFixedAdLeftRightMargin(placementAlias);
        CommonAdSize commonAdSize = CommonAdSize.MREC;
        return new PAGBannerSize(fixedAdLeftRightMargin, (commonAdSize.getHeight() * fixedAdLeftRightMargin) / commonAdSize.getWidth());
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter
    @NotNull
    public String getTAG() {
        return w52.a("PgMRECAdapter");
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter, net.pubnative.mediation.test.TestableAdapter
    @NotNull
    public String getTestPlacementId() {
        return "980088196";
    }
}
