package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.ads.base.CommonAdSize;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.adapter.model.PangleBannerAdModel;
import net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter$listener$2;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.utils.AdFormFilterUtils;
import o.cr3;
import o.i14;
import o.ib8;
import o.jk1;
import o.tu2;
import o.w52;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000=\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u0001\u0018\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u000e8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lnet/pubnative/mediation/adapter/network/PangleBannerNetworkAdapter;", "Lnet/pubnative/mediation/adapter/network/PangleBaseNetworkAdapter;", "", "data", "<init>", "(Ljava/util/Map;)V", "Landroid/content/Context;", "context", "Lo/dd8;", "load", "(Landroid/content/Context;)V", "Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerSize;", "getPAGBannerSize", "(Landroid/content/Context;)Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerSize;", "", "getNetworkName", "()Ljava/lang/String;", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "getTestPlacementId", "TAG", "Ljava/lang/String;", "getTAG", "net/pubnative/mediation/adapter/network/PangleBannerNetworkAdapter$listener$2$1", "listener$delegate", "Lo/i14;", "getListener", "()Lnet/pubnative/mediation/adapter/network/PangleBannerNetworkAdapter$listener$2$1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public class PangleBannerNetworkAdapter extends PangleBaseNetworkAdapter {
    @NotNull
    private final String TAG;
    @NotNull
    private final i14 listener$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleBannerNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "data");
        this.TAG = w52.a("PgBannerAdapter");
        this.listener$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter$listener$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter$listener$2$1] */
            @Override // o.tu2
            @NotNull
            public final AnonymousClass1 invoke() {
                final PangleBannerNetworkAdapter pangleBannerNetworkAdapter = PangleBannerNetworkAdapter.this;
                return new PAGBannerAdLoadListener() { // from class: net.pubnative.mediation.adapter.network.PangleBannerNetworkAdapter$listener$2.1
                    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
                    public void onError(int i, @Nullable String str) {
                        AdSingleRequestException requestException;
                        String tag = PangleBannerNetworkAdapter.this.getTAG();
                        String placementAlias = PangleBannerNetworkAdapter.this.getPlacementAlias();
                        ProductionEnv.d(tag, placementAlias + " onError code: " + i + ", message: " + str);
                        PangleBannerNetworkAdapter pangleBannerNetworkAdapter2 = PangleBannerNetworkAdapter.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i);
                        sb.append(": ");
                        sb.append(str);
                        requestException = pangleBannerNetworkAdapter2.getRequestException("no_fill", sb.toString(), 6);
                        pangleBannerNetworkAdapter2.invokeFailed(requestException);
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
                    public void onAdLoaded(@Nullable PAGBannerAd pAGBannerAd) {
                        AdSingleRequestException requestException;
                        String str;
                        long j;
                        if (pAGBannerAd != null) {
                            String tag = PangleBannerNetworkAdapter.this.getTAG();
                            String placementAlias = PangleBannerNetworkAdapter.this.getPlacementAlias();
                            ProductionEnv.d(tag, placementAlias + " onAdLoaded");
                            PangleBannerNetworkAdapter pangleBannerNetworkAdapter2 = PangleBannerNetworkAdapter.this;
                            AdForm adForm = PangleBannerNetworkAdapter.this.getAdForm();
                            String networkName = PangleBannerNetworkAdapter.this.getNetworkName();
                            str = ((PubnativeNetworkAdapter) PangleBannerNetworkAdapter.this).placementId;
                            String placementAlias2 = PangleBannerNetworkAdapter.this.getPlacementAlias();
                            j = ((PubnativeNetworkAdapter) PangleBannerNetworkAdapter.this).mRequestTimestamp;
                            int andIncrementFilledOrder = PangleBannerNetworkAdapter.this.getAndIncrementFilledOrder();
                            Map<String, Object> buildReportMap = PangleBannerNetworkAdapter.this.buildReportMap();
                            cr3.e(buildReportMap, "buildReportMap()");
                            pangleBannerNetworkAdapter2.invokeLoaded(new PangleBannerAdModel(pAGBannerAd, adForm, networkName, str, placementAlias2, j, andIncrementFilledOrder, buildReportMap, PangleBannerNetworkAdapter.this.getPriceType()));
                            return;
                        }
                        String tag2 = PangleBannerNetworkAdapter.this.getTAG();
                        String placementAlias3 = PangleBannerNetworkAdapter.this.getPlacementAlias();
                        ProductionEnv.d(tag2, "onError " + placementAlias3 + ", banner ad data is empty");
                        PangleBannerNetworkAdapter pangleBannerNetworkAdapter3 = PangleBannerNetworkAdapter.this;
                        requestException = pangleBannerNetworkAdapter3.getRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, 6);
                        pangleBannerNetworkAdapter3.invokeFailed(requestException);
                    }
                };
            }
        });
    }

    private final PangleBannerNetworkAdapter$listener$2.AnonymousClass1 getListener() {
        return (PangleBannerNetworkAdapter$listener$2.AnonymousClass1) this.listener$delegate.getValue();
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public AdForm getAdForm() {
        return AdForm.BANNER;
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter, net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getNetworkName() {
        return "pangle_banner";
    }

    @NotNull
    public PAGBannerSize getPAGBannerSize(@NotNull Context context) {
        cr3.f(context, "context");
        int d = jk1.d(context, ib8.e(context));
        AdFormFilterUtils adFormFilterUtils = AdFormFilterUtils.INSTANCE;
        String placementAlias = getPlacementAlias();
        cr3.e(placementAlias, "placementAlias");
        int fixedAdLeftRightMargin = d - adFormFilterUtils.getFixedAdLeftRightMargin(placementAlias);
        CommonAdSize commonAdSize = CommonAdSize.Banner;
        return new PAGBannerSize(fixedAdLeftRightMargin, (commonAdSize.getHeight() * fixedAdLeftRightMargin) / commonAdSize.getWidth());
    }

    @NotNull
    public String getTAG() {
        return this.TAG;
    }

    @Override // net.pubnative.mediation.test.TestableAdapter
    @NotNull
    public String getTestPlacementId() {
        return "980099802";
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter
    public void load(@NotNull Context context) {
        cr3.f(context, "context");
        String tag = getTAG();
        String placementAlias = getPlacementAlias();
        String str = this.placementId;
        ProductionEnv.debugLog(tag, "ad request " + placementAlias + " " + str);
        PAGBannerAd.loadAd(this.placementId, new PAGBannerRequest(getPAGBannerSize(context)), getListener());
    }
}
