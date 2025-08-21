package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.random.Random;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.adapter.model.PangleInterstitialAdModel;
import net.pubnative.mediation.adapter.network.PangleInterstitialNetworkAdapter$listener$2;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import o.cr3;
import o.i14;
import o.tu2;
import o.vu0;
import o.w52;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u0001\u0015\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\t8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/pubnative/mediation/adapter/network/PangleInterstitialNetworkAdapter;", "Lnet/pubnative/mediation/adapter/network/PangleBaseNetworkAdapter;", "", "data", "<init>", "(Ljava/util/Map;)V", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "", "getNetworkName", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Lo/dd8;", "load", "(Landroid/content/Context;)V", "getTestPlacementId", "TAG", "Ljava/lang/String;", "getTAG", "net/pubnative/mediation/adapter/network/PangleInterstitialNetworkAdapter$listener$2$1", "listener$delegate", "Lo/i14;", "getListener", "()Lnet/pubnative/mediation/adapter/network/PangleInterstitialNetworkAdapter$listener$2$1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public class PangleInterstitialNetworkAdapter extends PangleBaseNetworkAdapter {
    @NotNull
    private final String TAG;
    @NotNull
    private final i14 listener$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleInterstitialNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "data");
        this.TAG = w52.a("PgInterstitialAdapter");
        this.listener$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.PangleInterstitialNetworkAdapter$listener$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [net.pubnative.mediation.adapter.network.PangleInterstitialNetworkAdapter$listener$2$1] */
            @Override // o.tu2
            @NotNull
            public final AnonymousClass1 invoke() {
                final PangleInterstitialNetworkAdapter pangleInterstitialNetworkAdapter = PangleInterstitialNetworkAdapter.this;
                return new PAGInterstitialAdLoadListener() { // from class: net.pubnative.mediation.adapter.network.PangleInterstitialNetworkAdapter$listener$2.1
                    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
                    public void onError(int i, @Nullable String str) {
                        AdSingleRequestException requestException;
                        String tag = PangleInterstitialNetworkAdapter.this.getTAG();
                        String placementAlias = PangleInterstitialNetworkAdapter.this.getPlacementAlias();
                        ProductionEnv.d(tag, placementAlias + " onError code: " + i + ", message: " + str);
                        PangleInterstitialNetworkAdapter pangleInterstitialNetworkAdapter2 = PangleInterstitialNetworkAdapter.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i);
                        sb.append("：");
                        sb.append(str);
                        requestException = pangleInterstitialNetworkAdapter2.getRequestException("no_fill", sb.toString(), 6);
                        pangleInterstitialNetworkAdapter2.invokeFailed(requestException);
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
                    public void onAdLoaded(@Nullable PAGInterstitialAd pAGInterstitialAd) {
                        AdSingleRequestException requestException;
                        String str;
                        long j;
                        PAGAdEcpmInfo winEcpm;
                        if (pAGInterstitialAd != null) {
                            String tag = PangleInterstitialNetworkAdapter.this.getTAG();
                            String placementAlias = PangleInterstitialNetworkAdapter.this.getPlacementAlias();
                            PAGRevenueInfo pAGRevenueInfo = pAGInterstitialAd.getPAGRevenueInfo();
                            String cpm = (pAGRevenueInfo == null || (winEcpm = pAGRevenueInfo.getWinEcpm()) == null) ? null : winEcpm.getCpm();
                            ProductionEnv.d(tag, placementAlias + " onAdLoaded " + cpm);
                            PangleInterstitialNetworkAdapter pangleInterstitialNetworkAdapter2 = PangleInterstitialNetworkAdapter.this;
                            str = ((PubnativeNetworkAdapter) PangleInterstitialNetworkAdapter.this).placementId;
                            String placementAlias2 = PangleInterstitialNetworkAdapter.this.getPlacementAlias();
                            j = ((PubnativeNetworkAdapter) PangleInterstitialNetworkAdapter.this).mRequestTimestamp;
                            int andIncrementFilledOrder = PangleInterstitialNetworkAdapter.this.getAndIncrementFilledOrder();
                            Map<String, Object> buildReportMap = PangleInterstitialNetworkAdapter.this.buildReportMap();
                            cr3.e(buildReportMap, "buildReportMap()");
                            pangleInterstitialNetworkAdapter2.invokeLoaded(new PangleInterstitialAdModel(pAGInterstitialAd, str, placementAlias2, j, andIncrementFilledOrder, buildReportMap, PangleInterstitialNetworkAdapter.this.getPriceType()));
                            return;
                        }
                        String tag2 = PangleInterstitialNetworkAdapter.this.getTAG();
                        String placementAlias3 = PangleInterstitialNetworkAdapter.this.getPlacementAlias();
                        ProductionEnv.d(tag2, "onError " + placementAlias3 + ", inter ad data is empty");
                        PangleInterstitialNetworkAdapter pangleInterstitialNetworkAdapter3 = PangleInterstitialNetworkAdapter.this;
                        requestException = pangleInterstitialNetworkAdapter3.getRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, 6);
                        pangleInterstitialNetworkAdapter3.invokeFailed(requestException);
                    }
                };
            }
        });
    }

    private final PangleInterstitialNetworkAdapter$listener$2.AnonymousClass1 getListener() {
        return (PangleInterstitialNetworkAdapter$listener$2.AnonymousClass1) this.listener$delegate.getValue();
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public AdForm getAdForm() {
        return AdForm.INTERSTITIAL;
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter, net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getNetworkName() {
        return "pangle_interstitial";
    }

    @NotNull
    public String getTAG() {
        return this.TAG;
    }

    @Override // net.pubnative.mediation.test.TestableAdapter
    @NotNull
    public String getTestPlacementId() {
        return (String) CollectionsKt___CollectionsKt.t0(vu0.m("980088188", "980099798"), Random.Default);
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter
    public void load(@NotNull Context context) {
        cr3.f(context, "context");
        String tag = getTAG();
        String placementAlias = getPlacementAlias();
        String str = this.placementId;
        ProductionEnv.debugLog(tag, "ad request " + placementAlias + " " + str);
        PAGInterstitialRequest pAGInterstitialRequest = new PAGInterstitialRequest();
        pAGInterstitialRequest.setMute(true);
        PAGInterstitialAd.loadAd(this.placementId, pAGInterstitialRequest, getListener());
    }
}
