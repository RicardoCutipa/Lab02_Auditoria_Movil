package net.pubnative.mediation.request;

import android.content.Context;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.ResourcesType;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.b;
import net.pubnative.mediation.broadcast.MediationEventBus;
import net.pubnative.mediation.exception.AdExceptionExtKt;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R'\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lnet/pubnative/mediation/request/BiddingAdRequestManager;", "", "<init>", "()V", "Lnet/pubnative/mediation/request/NormalAdRequestParams;", "normalAdRequestParams", "Lo/dd8;", "logBiddingAdRequest", "(Lnet/pubnative/mediation/request/NormalAdRequestParams;)V", "", MediationEventBus.PARAM_PROVIDER, "Lnet/pubnative/mediation/request/BiddingAdRequest;", "biddingAdRequest", "registerBiddingAdRequest", "(Ljava/lang/String;Lnet/pubnative/mediation/request/BiddingAdRequest;)V", "Landroid/content/Context;", "context", "Lnet/pubnative/mediation/request/BiddingAdRequestParams;", "biddingAdRequestParams", "Lnet/pubnative/mediation/request/CommonAdListener;", "commonAdListener", "dispatchBiddingAdRequest", "(Landroid/content/Context;Lnet/pubnative/mediation/request/BiddingAdRequestParams;Lnet/pubnative/mediation/request/CommonAdListener;)V", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "biddingAdRequestMap$delegate", "Lo/i14;", "getBiddingAdRequestMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "biddingAdRequestMap", "mediation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class BiddingAdRequestManager {
    @NotNull
    public static final String TAG = "BiddingAdRequestManager";
    @NotNull
    public static final BiddingAdRequestManager INSTANCE = new BiddingAdRequestManager();
    @NotNull
    private static final i14 biddingAdRequestMap$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.request.BiddingAdRequestManager$biddingAdRequestMap$2
        @Override // o.tu2
        @NotNull
        public final ConcurrentHashMap<String, BiddingAdRequest> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    private BiddingAdRequestManager() {
    }

    private final ConcurrentHashMap<String, BiddingAdRequest> getBiddingAdRequestMap() {
        return (ConcurrentHashMap) biddingAdRequestMap$delegate.getValue();
    }

    private final void logBiddingAdRequest(NormalAdRequestParams normalAdRequestParams) {
        AdLogV2Event.a l = AdLogV2Event.a.b(AdLogV2Action.AD_CLIENT_BIDDING_REQUEST).m(normalAdRequestParams.getCommonAdParams().getAdProviderFromAdapter()).g(normalAdRequestParams.getCommonAdParams().getAdForm()).j(normalAdRequestParams.getPlacementId()).k(normalAdRequestParams.getCommonAdParams().getAdPos()).l(AdsPos.adPosToParent(normalAdRequestParams.getCommonAdParams().getAdPos()));
        boolean z = true;
        if (normalAdRequestParams.getCommonAdParams().getPriority() != 1) {
            z = false;
        }
        com.snaptube.ads_log_v2.b.g().j(l.E(Boolean.valueOf(z)).M(ResourcesType.AD).i(Integer.valueOf(normalAdRequestParams.getCommonAdParams().getPriority())).Q(normalAdRequestParams.getCommonAdParams().getWaterfallConfig()).x(normalAdRequestParams.getCommonAdParams().getReportParams()).a());
    }

    public final void dispatchBiddingAdRequest(@NotNull Context context, @NotNull BiddingAdRequestParams biddingAdRequestParams, @NotNull CommonAdListener commonAdListener) {
        cr3.f(context, "context");
        cr3.f(biddingAdRequestParams, "biddingAdRequestParams");
        cr3.f(commonAdListener, "commonAdListener");
        ProductionEnv.debugLog(TAG, "dispatchBiddingAdRequest biddingAdRequestParams = " + biddingAdRequestParams);
        BiddingAdRequest biddingAdRequest = getBiddingAdRequestMap().get(biddingAdRequestParams.getProvider());
        if (biddingAdRequest != null) {
            INSTANCE.logBiddingAdRequest(biddingAdRequestParams);
            biddingAdRequest.requestBiddingAd(context, biddingAdRequestParams, commonAdListener);
        } else {
            biddingAdRequest = null;
        }
        if (biddingAdRequest == null) {
            String provider = biddingAdRequestParams.getProvider();
            commonAdListener.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(new AdSingleRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, "do not support " + provider + " bidding", 3), biddingAdRequestParams.getCommonAdParams().getAdPos(), biddingAdRequestParams.getPlacementId()));
        }
    }

    public final void registerBiddingAdRequest(@NotNull String str, @NotNull BiddingAdRequest biddingAdRequest) {
        cr3.f(str, MediationEventBus.PARAM_PROVIDER);
        cr3.f(biddingAdRequest, "biddingAdRequest");
        getBiddingAdRequestMap().put(str, biddingAdRequest);
    }
}
