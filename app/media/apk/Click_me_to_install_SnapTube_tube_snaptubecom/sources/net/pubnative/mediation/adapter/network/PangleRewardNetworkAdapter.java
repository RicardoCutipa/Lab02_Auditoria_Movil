package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.random.Random;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.adapter.model.PangleRewardAdModel;
import net.pubnative.mediation.adapter.network.PangleRewardNetworkAdapter$listener$2;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import o.cr3;
import o.i14;
import o.tu2;
import o.vu0;
import o.w52;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u0001\u0015\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\t8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/pubnative/mediation/adapter/network/PangleRewardNetworkAdapter;", "Lnet/pubnative/mediation/adapter/network/PangleBaseNetworkAdapter;", "", "data", "<init>", "(Ljava/util/Map;)V", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "", "getNetworkName", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Lo/dd8;", "load", "(Landroid/content/Context;)V", "getTestPlacementId", "TAG", "Ljava/lang/String;", "getTAG", "net/pubnative/mediation/adapter/network/PangleRewardNetworkAdapter$listener$2$1", "listener$delegate", "Lo/i14;", "getListener", "()Lnet/pubnative/mediation/adapter/network/PangleRewardNetworkAdapter$listener$2$1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public class PangleRewardNetworkAdapter extends PangleBaseNetworkAdapter {
    @NotNull
    private final String TAG;
    @NotNull
    private final i14 listener$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleRewardNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "data");
        this.TAG = w52.a("PgRewardAdapter");
        this.listener$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.PangleRewardNetworkAdapter$listener$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [net.pubnative.mediation.adapter.network.PangleRewardNetworkAdapter$listener$2$1] */
            @Override // o.tu2
            @NotNull
            public final AnonymousClass1 invoke() {
                final PangleRewardNetworkAdapter pangleRewardNetworkAdapter = PangleRewardNetworkAdapter.this;
                return new PAGRewardedAdLoadListener() { // from class: net.pubnative.mediation.adapter.network.PangleRewardNetworkAdapter$listener$2.1
                    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
                    public void onError(int i, @Nullable String str) {
                        AdSingleRequestException requestException;
                        String tag = PangleRewardNetworkAdapter.this.getTAG();
                        String placementAlias = PangleRewardNetworkAdapter.this.getPlacementAlias();
                        ProductionEnv.d(tag, placementAlias + " onError code: " + i + ", message: " + str);
                        PangleRewardNetworkAdapter pangleRewardNetworkAdapter2 = PangleRewardNetworkAdapter.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i);
                        sb.append("：");
                        sb.append(str);
                        requestException = pangleRewardNetworkAdapter2.getRequestException("no_fill", sb.toString(), 6);
                        pangleRewardNetworkAdapter2.invokeFailed(requestException);
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
                    public void onAdLoaded(@Nullable PAGRewardedAd pAGRewardedAd) {
                        String str;
                        AdSingleRequestException requestException;
                        String str2;
                        long j;
                        if (pAGRewardedAd != null) {
                            String tag = PangleRewardNetworkAdapter.this.getTAG();
                            String placementAlias = PangleRewardNetworkAdapter.this.getPlacementAlias();
                            ProductionEnv.d(tag, placementAlias + " onAdLoaded");
                            PangleRewardNetworkAdapter pangleRewardNetworkAdapter2 = PangleRewardNetworkAdapter.this;
                            str2 = ((PubnativeNetworkAdapter) PangleRewardNetworkAdapter.this).placementId;
                            String placementAlias2 = PangleRewardNetworkAdapter.this.getPlacementAlias();
                            j = ((PubnativeNetworkAdapter) PangleRewardNetworkAdapter.this).mRequestTimestamp;
                            int andIncrementFilledOrder = PangleRewardNetworkAdapter.this.getAndIncrementFilledOrder();
                            Map<String, Object> buildReportMap = PangleRewardNetworkAdapter.this.buildReportMap();
                            cr3.e(buildReportMap, "buildReportMap()");
                            pangleRewardNetworkAdapter2.invokeLoaded(new PangleRewardAdModel(pAGRewardedAd, str2, placementAlias2, j, andIncrementFilledOrder, buildReportMap, PangleRewardNetworkAdapter.this.getPriceType()));
                            return;
                        }
                        String tag2 = PangleRewardNetworkAdapter.this.getTAG();
                        String placementAlias3 = PangleRewardNetworkAdapter.this.getPlacementAlias();
                        ProductionEnv.d(tag2, "onError " + placementAlias3 + ", reward ad data is empty");
                        PangleRewardNetworkAdapter pangleRewardNetworkAdapter3 = PangleRewardNetworkAdapter.this;
                        str = ((PubnativeNetworkAdapter) pangleRewardNetworkAdapter3).placementId;
                        requestException = pangleRewardNetworkAdapter3.getRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, "Pangle: reward ad is not load " + str, 6);
                        pangleRewardNetworkAdapter3.invokeFailed(requestException);
                    }
                };
            }
        });
    }

    private final PangleRewardNetworkAdapter$listener$2.AnonymousClass1 getListener() {
        return (PangleRewardNetworkAdapter$listener$2.AnonymousClass1) this.listener$delegate.getValue();
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public AdForm getAdForm() {
        return AdForm.REWARDED;
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter, net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getNetworkName() {
        return "pangle_reward";
    }

    @NotNull
    public String getTAG() {
        return this.TAG;
    }

    @Override // net.pubnative.mediation.test.TestableAdapter
    @NotNull
    public String getTestPlacementId() {
        return (String) CollectionsKt___CollectionsKt.t0(vu0.m("980088192", "980099801"), Random.Default);
    }

    @Override // net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter
    public void load(@NotNull Context context) {
        cr3.f(context, "context");
        String tag = getTAG();
        String placementAlias = getPlacementAlias();
        String str = this.placementId;
        ProductionEnv.debugLog(tag, "ad request " + placementAlias + " " + str);
        PAGRewardedAd.loadAd(this.placementId, new PAGRewardedRequest(), getListener());
    }
}
